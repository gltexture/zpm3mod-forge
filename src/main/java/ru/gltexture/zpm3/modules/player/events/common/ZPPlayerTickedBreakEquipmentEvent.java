/*
 *
 *  * zpm3forge
 *  * Copyright (C) 2026 gltexture
 *  *
 *  * This program is free software: you can redistribute it and/or modify
 *  * it under the terms of the GNU General Public License as published by
 *  * the Free Software Foundation, either version 3 of the License, or
 *  * (at your option) any later version.
 *  *
 *  * This program is distributed in the hope that it will be useful,
 *  * but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 *  * GNU General Public License for more details.
 *  *
 *  * You should have received a copy of the GNU General Public License
 *  * along with this program. If not, see <https://www.gnu.org/licenses/>.
 *
 */

package ru.gltexture.zpm3.modules.player.events.common;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.gltexture.zpm3.engine.core.ZPSide;
import ru.gltexture.zpm3.engine.events.ZPForgeEventHandlerClass;

import java.util.*;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class ZPPlayerTickedBreakEquipmentEvent implements ZPForgeEventHandlerClass {
    private static final Map<ArmorItem, ArmorBreakPredicate> armorBreakConditions = new HashMap<>();
    private static final Map<Item, ItemBreakPredicate> itemBreakConditions = new HashMap<>();

    private static final Map<TagKey<Item>, ArmorBreakPredicate> armorTagBreakConditions = new LinkedHashMap<>();
    private static final Map<TagKey<Item>, ItemBreakPredicate> itemTagBreakConditions = new LinkedHashMap<>();

    private static @Nullable Map<Supplier<ArmorItem>, ArmorBreakPredicate> TEMP_armorBreakConditions = new HashMap<>();
    private static @Nullable Map<Supplier<Item>, ItemBreakPredicate> TEMP_itemBreakConditions = new HashMap<>();

    public static void registerArmorBreakPerTickCondition(@NotNull Supplier<ArmorItem> armorItem, @NotNull ArmorBreakPredicate armorBreakPredicate) {
        Objects.requireNonNull(ZPPlayerTickedBreakEquipmentEvent.TEMP_armorBreakConditions).put(armorItem, armorBreakPredicate);
    }

    public static void registerItemBreakPerTickCondition(@NotNull Supplier<Item> item, @NotNull ItemBreakPredicate itemBreakPredicate) {
        Objects.requireNonNull(ZPPlayerTickedBreakEquipmentEvent.TEMP_itemBreakConditions).put(item, itemBreakPredicate);
    }

    public static void registerArmorBreakPerTickCondition(@NotNull TagKey<Item> tag, @NotNull ArmorBreakPredicate predicate) {
        ZPPlayerTickedBreakEquipmentEvent.armorTagBreakConditions.put(Objects.requireNonNull(tag), Objects.requireNonNull(predicate));
    }

    public static void registerItemBreakPerTickCondition(@NotNull TagKey<Item> tag, @NotNull ItemBreakPredicate predicate) {
        ZPPlayerTickedBreakEquipmentEvent.itemTagBreakConditions.put(Objects.requireNonNull(tag), Objects.requireNonNull(predicate));
    }

    private static void LAZY_INIT() {
        if (ZPPlayerTickedBreakEquipmentEvent.TEMP_armorBreakConditions != null) {
            ZPPlayerTickedBreakEquipmentEvent.TEMP_armorBreakConditions.forEach((supplier, predicate) -> {
                ZPPlayerTickedBreakEquipmentEvent.armorBreakConditions.put(supplier.get(), predicate);
            });
            ZPPlayerTickedBreakEquipmentEvent.TEMP_armorBreakConditions.clear();
            ZPPlayerTickedBreakEquipmentEvent.TEMP_armorBreakConditions = null;
        }

        if (ZPPlayerTickedBreakEquipmentEvent.TEMP_itemBreakConditions != null) {
            ZPPlayerTickedBreakEquipmentEvent.TEMP_itemBreakConditions.forEach((supplier, predicate) -> {
                ZPPlayerTickedBreakEquipmentEvent.itemBreakConditions.put(supplier.get(), predicate);
            });
            ZPPlayerTickedBreakEquipmentEvent.TEMP_itemBreakConditions.clear();
            ZPPlayerTickedBreakEquipmentEvent.TEMP_itemBreakConditions = null;
        }
    }
    public ZPPlayerTickedBreakEquipmentEvent() {
    }

    private static boolean shouldDamageArmor(Player player, ItemStack stack, ArmorItem armor, EquipmentSlot slot, int tick) {
        ArmorBreakPredicate direct = ZPPlayerTickedBreakEquipmentEvent.armorBreakConditions.get(armor);
        if (direct != null && direct.canBreak(player, armor, slot, tick)) {
            return true;
        }
        for (var entry : ZPPlayerTickedBreakEquipmentEvent.armorTagBreakConditions.entrySet()) {
            if (stack.is(entry.getKey()) && entry.getValue().canBreak(player, armor, slot, tick)) {
                return true;
            }
        }
        return false;
    }

    private static boolean shouldDamageItem(Player player, ItemStack stack, int tick) {
        Item item = stack.getItem();
        ItemBreakPredicate direct = ZPPlayerTickedBreakEquipmentEvent.itemBreakConditions.get(item);
        if (direct != null && direct.canBreak(player, stack, item, tick)) {
            return true;
        }
        for (var entry : ZPPlayerTickedBreakEquipmentEvent.itemTagBreakConditions.entrySet()) {
            if (stack.is(entry.getKey()) && entry.getValue().canBreak(player, stack, item, tick)) {
                return true;
            }
        }
        return false;
    }

    @SubscribeEvent
    public static void tick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide()) {
            return;
        }
        if (ZPPlayerTickedBreakEquipmentEvent.TEMP_itemBreakConditions != null ||  ZPPlayerTickedBreakEquipmentEvent.TEMP_armorBreakConditions != null) {
            ZPPlayerTickedBreakEquipmentEvent.LAZY_INIT();
        }
        Player player = event.player;
        int tick = player.tickCount;
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (slot.getType() != EquipmentSlot.Type.ARMOR) {
                continue;
            }
            ItemStack stack = player.getItemBySlot(slot);
            if (stack.isEmpty() || !(stack.getItem() instanceof ArmorItem armorItem)) {
                continue;
            }
            if (ZPPlayerTickedBreakEquipmentEvent.shouldDamageArmor(player, stack, armorItem, slot, tick)) {
                stack.hurtAndBreak(1, player, e -> {e.broadcastBreakEvent(slot);});
            }
        }
        for (ItemStack stack : Stream.concat(player.getInventory().items.stream(), player.getInventory().offhand.stream()).toArray(ItemStack[]::new)) {
            if (stack.isEmpty()) {
                continue;
            }
            if (ZPPlayerTickedBreakEquipmentEvent.shouldDamageItem(player, stack, tick)) {
                stack.hurtAndBreak(1, player, e -> {});
                if (stack.isEmpty()) {
                    player.level().playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.ITEM_BREAK, SoundSource.PLAYERS, 0.8F, 0.8F + player.getRandom().nextFloat() * 0.4F);
                }
            }
        }
    }

    @FunctionalInterface
    public interface ArmorBreakPredicate {
        boolean canBreak(Entity entity, ArmorItem armorItem, EquipmentSlot slot, int tick);
    }

    @FunctionalInterface
    public interface ItemBreakPredicate {
        boolean canBreak(Entity entity, ItemStack stack, Item item, int tick);
    }

    @Override
    public @NotNull ZPSide getSide() {
        return ZPSide.COMMON;
    }

    @Override
    public @NotNull Mod.EventBusSubscriber.Bus getBus() {
        return Mod.EventBusSubscriber.Bus.FORGE;
    }
}