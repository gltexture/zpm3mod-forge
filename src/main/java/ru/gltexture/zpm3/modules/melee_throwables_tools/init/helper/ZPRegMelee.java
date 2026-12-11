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

package ru.gltexture.zpm3.modules.melee_throwables_tools.init.helper;

import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import ru.gltexture.zpm3.modules.common.init.ZPTabs;
import ru.gltexture.zpm3.engine.helpers.gen.data.ZPGenTextureData;
import ru.gltexture.zpm3.engine.instances.items.ZPItemAxe;
import ru.gltexture.zpm3.engine.instances.items.ZPItemPickaxe;
import ru.gltexture.zpm3.engine.instances.items.ZPItemSword;
import ru.gltexture.zpm3.modules.common.init.ZPTags;
import ru.gltexture.zpm3.modules.melee_throwables_tools.instances.items.ZPCrowbarSword;
import ru.gltexture.zpm3.modules.melee_throwables_tools.instances.melee.ZPBroomSword;
import ru.gltexture.zpm3.modules.melee_throwables_tools.tiers.ZPCommonToolMeleeTiers;
import ru.gltexture.zpm3.engine.helpers.gen.ZPDataGenHelper;
import ru.gltexture.zpm3.engine.helpers.ZPItemTabAddHelper;
import ru.gltexture.zpm3.engine.registry.ZPCommonRegistry;
import ru.gltexture.zpm3.engine.service.ZPUtility;
import ru.gltexture.zpm3.modules.melee_throwables_tools.init.ZPMeleeThrowableToolsItems;

public abstract class ZPRegMelee {
    public static void init(@NotNull ZPCommonRegistry.ZPRegSupplier<Item> regSupplier) {
        ZPMeleeThrowableToolsItems.bat = regSupplier.register("bat", () -> new ZPItemSword(ZPCommonToolMeleeTiers.ZP_WOOD, 6, -2.6F, new Item.Properties())
        ).afterCreated((e, utils) -> {
            ZPUtility.sides().onlyClient(() -> {
                ZPItemTabAddHelper.addItemInTab(e, ZPTabs.zp_melee_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_MELEE, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.MELEE_ITEMS_DIRECTORY);
            });
            utils.items().setItemDistanceBonus(e.getId(), 0.2f);
        }).end();

        ZPMeleeThrowableToolsItems.iron_club = regSupplier.register("iron_club", () -> new ZPItemSword(ZPCommonToolMeleeTiers.ZP_IRON_2, 3, -1.5F, new Item.Properties())
        ).afterCreated((e, utils) -> {
                    ZPUtility.sides().onlyClient(() -> {
                        utils.items().addItemInTab(e, ZPTabs.zp_melee_tab);
                        utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_MELEE, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.MELEE_ITEMS_DIRECTORY);
                    });
            utils.items().setItemDistanceBonus(e.getId(),0.3f);
        }).end();

        ZPMeleeThrowableToolsItems.pipe = regSupplier.register("pipe", () -> new ZPItemSword(ZPCommonToolMeleeTiers.ZP_IRON_1, 3, -2.0F, new Item.Properties())
        ).afterCreated((e, utils) -> {
                    ZPUtility.sides().onlyClient(() -> {
                        utils.items().addItemInTab(e, ZPTabs.zp_melee_tab);
                        utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_MELEE, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.MELEE_ITEMS_DIRECTORY);
                    });
            utils.items().setItemDistanceBonus(e.getId(),0.35f);
        }).end();

        ZPMeleeThrowableToolsItems.golf_club = regSupplier.register("golf_club", () -> new ZPItemSword(ZPCommonToolMeleeTiers.ZP_IRON_1, 4, -1.2F, new Item.Properties())
        ).afterCreated((e, utils) -> {
                    ZPUtility.sides().onlyClient(() -> {
                        utils.items().addItemInTab(e, ZPTabs.zp_melee_tab);
                        utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_MELEE, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.MELEE_ITEMS_DIRECTORY);
                    });
            utils.items().setItemDistanceBonus(e.getId(), 0.25f);
        }).end();

        ZPMeleeThrowableToolsItems.crowbar = regSupplier.register("crowbar", () -> new ZPCrowbarSword(ZPCommonToolMeleeTiers.ZP_IRON_3, 4, -0.8F, new Item.Properties())
        ).afterCreated((e, utils) -> {
                    ZPUtility.sides().onlyClient(() -> {
                        utils.items().addTagToItem(e, ZPTags.I_CAN_MINE_SCRAP);
                        utils.items().addItemInTab(e, ZPTabs.zp_melee_tab);
                        utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_MELEE, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.MELEE_ITEMS_DIRECTORY);
                    });
            utils.items().setItemDistanceBonus(e.getId(), -0.1f);
        }).end();

        ZPMeleeThrowableToolsItems.cleaver = regSupplier.register("cleaver", () -> new ZPItemSword(ZPCommonToolMeleeTiers.ZP_IRON_1, 2, -0.1F, new Item.Properties())
        ).afterCreated((e, utils) -> {
                    ZPUtility.sides().onlyClient(() -> {
                        utils.items().addItemInTab(e, ZPTabs.zp_melee_tab);
                        utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_MELEE, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.MELEE_ITEMS_DIRECTORY);
                    });
            utils.items().setItemDistanceBonus(e.getId(), -0.15f);
        }).end();

        ZPMeleeThrowableToolsItems.broom = regSupplier.register("broom", () -> new ZPBroomSword(ZPCommonToolMeleeTiers.ZP_WOOD_FUN, 1, 0.0F, new Item.Properties())
        ).afterCreated((e, utils) -> {
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_melee_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_BRUSH, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.MELEE_ITEMS_DIRECTORY);
            });
            utils.items().setItemDistanceBonus(e.getId(), 0.125f);
        }).end();

        ZPMeleeThrowableToolsItems.hatchet = regSupplier.register("hatchet", () -> new ZPItemAxe(ZPCommonToolMeleeTiers.ZP_IRON_3, 5.0f, -1.8F, new Item.Properties())
        ).afterCreated((e, utils) -> {
                    ZPUtility.sides().onlyClient(() -> {
                        utils.items().addItemInTab(e, ZPTabs.zp_melee_tab);
                        utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_MELEE, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.MELEE_ITEMS_DIRECTORY);
                    });
            utils.items().setItemDistanceBonus(e.getId(), 0.175f);
        }).end();

        ZPMeleeThrowableToolsItems.sledgehammer = regSupplier.register("sledgehammer", () -> new ZPItemPickaxe(ZPCommonToolMeleeTiers.ZP_IRON_3, 7, -2.8F, new Item.Properties())
        ).afterCreated((e, utils) -> {
                    ZPUtility.sides().onlyClient(() -> {
                        utils.items().addItemInTab(e, ZPTabs.zp_melee_tab);
                        utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_MELEE, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.MELEE_ITEMS_DIRECTORY);
                    });
            utils.items().setItemDistanceBonus(e.getId(), 0.175f);
        }).end();
    }

    /*
     public static final EItem WOODEN_SWORD = registerItem("wooden_sword", new SwordItem(Tiers.WOOD, 3, -2.4F, new EItem.Properties()));
   public static final EItem WOODEN_SHOVEL = registerItem("wooden_shovel", new ShovelItem(Tiers.WOOD, 1.5F, -3.0F, new EItem.Properties()));
   public static final EItem WOODEN_PICKAXE = registerItem("wooden_pickaxe", new PickaxeItem(Tiers.WOOD, 1, -2.8F, new EItem.Properties()));
   public static final EItem WOODEN_AXE = registerItem("wooden_axe", new AxeItem(Tiers.WOOD, 6.0F, -3.2F, new EItem.Properties()));
   public static final EItem WOODEN_HOE = registerItem("wooden_hoe", new HoeItem(Tiers.WOOD, 0, -3.0F, new EItem.Properties()));
   public static final EItem STONE_SWORD = registerItem("stone_sword", new SwordItem(Tiers.STONE, 3, -2.4F, new EItem.Properties()));
   public static final EItem STONE_SHOVEL = registerItem("stone_shovel", new ShovelItem(Tiers.STONE, 1.5F, -3.0F, new EItem.Properties()));
   public static final EItem STONE_PICKAXE = registerItem("stone_pickaxe", new PickaxeItem(Tiers.STONE, 1, -2.8F, new EItem.Properties()));
   public static final EItem STONE_AXE = registerItem("stone_axe", new AxeItem(Tiers.STONE, 7.0F, -3.2F, new EItem.Properties()));
   public static final EItem STONE_HOE = registerItem("stone_hoe", new HoeItem(Tiers.STONE, -1, -2.0F, new EItem.Properties()));
   public static final EItem GOLDEN_SWORD = registerItem("golden_sword", new SwordItem(Tiers.GOLD, 3, -2.4F, new EItem.Properties()));
   public static final EItem GOLDEN_SHOVEL = registerItem("golden_shovel", new ShovelItem(Tiers.GOLD, 1.5F, -3.0F, new EItem.Properties()));
   public static final EItem GOLDEN_PICKAXE = registerItem("golden_pickaxe", new PickaxeItem(Tiers.GOLD, 1, -2.8F, new EItem.Properties()));
   public static final EItem GOLDEN_AXE = registerItem("golden_axe", new AxeItem(Tiers.GOLD, 6.0F, -3.0F, new EItem.Properties()));
   public static final EItem GOLDEN_HOE = registerItem("golden_hoe", new HoeItem(Tiers.GOLD, 0, -3.0F, new EItem.Properties()));
   public static final EItem IRON_SWORD = registerItem("iron_sword", new SwordItem(Tiers.IRON, 3, -2.4F, new EItem.Properties()));
   public static final EItem IRON_SHOVEL = registerItem("iron_shovel", new ShovelItem(Tiers.IRON, 1.5F, -3.0F, new EItem.Properties()));
   public static final EItem IRON_PICKAXE = registerItem("iron_pickaxe", new PickaxeItem(Tiers.IRON, 1, -2.8F, new EItem.Properties()));
   public static final EItem IRON_AXE = registerItem("iron_axe", new AxeItem(Tiers.IRON, 6.0F, -3.1F, new EItem.Properties()));
   public static final EItem IRON_HOE = registerItem("iron_hoe", new HoeItem(Tiers.IRON, -2, -1.0F, new EItem.Properties()));
   public static final EItem DIAMOND_SWORD = registerItem("diamond_sword", new SwordItem(Tiers.DIAMOND, 3, -2.4F, new EItem.Properties()));
   public static final EItem DIAMOND_SHOVEL = registerItem("diamond_shovel", new ShovelItem(Tiers.DIAMOND, 1.5F, -3.0F, new EItem.Properties()));
   public static final EItem DIAMOND_PICKAXE = registerItem("diamond_pickaxe", new PickaxeItem(Tiers.DIAMOND, 1, -2.8F, new EItem.Properties()));
   public static final EItem DIAMOND_AXE = registerItem("diamond_axe", new AxeItem(Tiers.DIAMOND, 5.0F, -3.0F, new EItem.Properties()));
   public static final EItem DIAMOND_HOE = registerItem("diamond_hoe", new HoeItem(Tiers.DIAMOND, -3, 0.0F, new EItem.Properties()));
   public static final EItem NETHERITE_SWORD = registerItem("netherite_sword", new SwordItem(Tiers.NETHERITE, 3, -2.4F, (new EItem.Properties()).fireResistant()));
   public static final EItem NETHERITE_SHOVEL = registerItem("netherite_shovel", new ShovelItem(Tiers.NETHERITE, 1.5F, -3.0F, (new EItem.Properties()).fireResistant()));
   public static final EItem NETHERITE_PICKAXE = registerItem("netherite_pickaxe", new PickaxeItem(Tiers.NETHERITE, 1, -2.8F, (new EItem.Properties()).fireResistant()));
   public static final EItem NETHERITE_AXE = registerItem("netherite_axe", new AxeItem(Tiers.NETHERITE, 5.0F, -3.0F, (new EItem.Properties()).fireResistant()));
   public static final EItem NETHERITE_HOE = registerItem("netherite_hoe", new HoeItem(Tiers.NETHERITE, -4, 0.0F, (new EItem.Properties()).fireResistant()));
     */
}
