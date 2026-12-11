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

package ru.gltexture.zpm3.modules.guns.processing.logic;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import org.joml.Vector3i;

import ru.gltexture.zpm3.engine.client.rendering.callbacks.ZPClientCallbacksManager;
import ru.gltexture.zpm3.engine.core.ZP_EventsManager;
import ru.gltexture.zpm3.engine.core.api.events.ZPEventDef;
import ru.gltexture.zpm3.engine.core.api.events.client.ZPEventBus_ClientGuns;
import ru.gltexture.zpm3.engine.core.api.events.common.ZPEventBus_Guns;
import ru.gltexture.zpm3.engine.core.config.builtin.ZPNetworkConfig;
import ru.gltexture.zpm3.modules.common.init.ZPSounds;
import ru.gltexture.zpm3.modules.entity.util.ZPEntityUtil;
import ru.gltexture.zpm3.modules.guns.item.ZPBaseGun;
import ru.gltexture.zpm3.modules.guns.processing.bullet.VirtualBullet;
import ru.gltexture.zpm3.modules.guns.processing.input.ZPClientGunClientTickProcessing;
import ru.gltexture.zpm3.modules.net_pack.packets.S2C.ZPBulletBloodFXPacket;
import ru.gltexture.zpm3.modules.net_pack.packets.S2C.ZPBulletHitPacket;
import ru.gltexture.zpm3.modules.net_pack.packets.S2C.ZPBulletTracePacket;
import ru.gltexture.zpm3.modules.net_pack.packets.MIXED.ZPGunActionPacket;
import ru.gltexture.zpm3.engine.client.rendering.crosshair.ZPClientCrosshairRecoilManager;
import ru.gltexture.zpm3.engine.core.ZombiePlague3;
import ru.gltexture.zpm3.engine.core.random.ZPRandom;
import ru.gltexture.zpm3.engine.service.ZPUtility;
import ru.gltexture.zpm3.modules.player.events.client.ZPPlayerLyingClientCheckEvent;
import ru.gltexture.zpm3.modules.player.mixins.ext.IZPPlayerMixinExt;

public abstract class ZPDefaultGunLogicFunctions {
    @Deprecated(forRemoval = true)
    public record GunClientData_Shot(boolean isRightHand, float recoilStrength, float muzzleflashTime) {}

    @Deprecated(forRemoval = true)
    public record GunActionData_Reload(boolean isRightHand) {}

    public static float inaccuracyReduction(@NotNull Player player) {
        if ((player instanceof IZPPlayerMixinExt ext) && ext.zpm3forge$isLying()) {
            return 0.8f;
        }
        if (player.isCrouching()) {
            return 0.9f;
        }
        return 1.0f;
    }

    @OnlyIn(Dist.CLIENT)
    public static float recoilReduction(@NotNull Player player) {
        if (ZPPlayerLyingClientCheckEvent.isLocalPlayerInLyingAnimationNow) {
            return 0.7f;
        }
        if (player.isCrouching()) {
            return 0.85f;
        }
        return 1.0f;
    }

    // CLIENT
    @OnlyIn(Dist.CLIENT) public static boolean CLIENT_SHUTTER_ANIMATED_GUN_SHOT(@NotNull IGunLogicProcessor gunLogicProcessor, @NotNull Level level, @NotNull Player player, @NotNull ZPBaseGun item, @NotNull ItemStack itemStack, boolean isRightHand) {
        final int shootCooldownNominal = item.getGunProperties().getShootCooldown();
        final int currentAmmo = item.getCurrentAmmo(player, itemStack);

        if (player.equals(Minecraft.getInstance().player)) {
            if (ZPEntityUtil.isUsingShield(Minecraft.getInstance().player)) {
                return false;
            }
            if (item.getCurrentTimeBeforeShoot(player, itemStack) > 0) {
                return false;
            }
            if (!item.isUnloadingOrReloading(player, itemStack) && item.getCurrentShootCooldown(player, itemStack) <= 0) {
                if (currentAmmo > 0 && !item.isJammed(player, itemStack)) {
                    float recoil = item.getGunProperties().getClientVerticalRecoil();
                    if (item.getGunProperties().getHeldType().equals(ZPBaseGun.GunProperties.HeldType.RIFLE)) {
                        if (!isRightHand || !player.getOffhandItem().isEmpty()) {
                            recoil *= 2.0f;
                        }
                    }
                    final float recoilStrength = ZPClientCrosshairRecoilManager.applyVerticalRecoil(recoil);
                    final ZPEventDef.Cancellable cancellable = new ZPEventBus_ClientGuns.ClientGunShotEvent(player, item, itemStack, new GunClientData_Shot(isRightHand, ZPDefaultGunLogicFunctions.recoilReduction(player) * recoilStrength, 0.25f));
                    ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
                    if (cancellable.isCancelled()) {
                        return false;
                    }
                    {
                        ZombiePlague3.netClient().sendToServer(new ZPGunActionPacket(player.getId(), ZPGunActionPacket.SHOT, isRightHand));
                        item.setCurrentShootCooldown(player, itemStack, shootCooldownNominal);
                        ((ZPClientCallbacksManager) ZombiePlague3.getClientManager().getCallbacksManager()).triggerGunShots(player, item, itemStack, new GunClientData_Shot(isRightHand, ZPDefaultGunLogicFunctions.recoilReduction(player) * recoilStrength, 0.25f));
                        item.setCurrentAmmo(player, itemStack, item.getCurrentAmmo(player, itemStack) - 1);
                        item.setClientSyncCooldown(itemStack, item.getCurrentAmmo(player, itemStack) <= 0 ? 0 : ZPClientGunClientTickProcessing.TICK_SYNC_INTERVAL);
                        item.setCurrentTimeBeforeReload(player, itemStack, 10);
                        if (item.getGunProperties().getFireSound() != null) {
                            ZPDefaultGunLogicFunctions.localSound(item.getGunProperties().getFireSound().get(), item);
                        }
                    }
                } else {
                    if (!item.isJammed(player, itemStack)) {
                        if (item.getGunProperties().getAmmo() != null && player.getInventory().countItem(item.getGunProperties().getAmmo()) > 0) {
                            if (item.getCurrentTimeBeforeReload(player, itemStack) > 0 || gunLogicProcessor.tryToReload(level, player, item, itemStack, false, isRightHand)) {
                                return false;
                            }
                        }
                    }
                    final ZPEventDef.Cancellable cancellable = new ZPEventBus_ClientGuns.ClientGunEmptyShotEvent(player, item, itemStack, isRightHand);
                    ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
                    if (cancellable.isCancelled()) {
                        return false;
                    }
                    {
                        ZombiePlague3.netClient().sendToServer(new ZPGunActionPacket(player.getId(), ZPGunActionPacket.SHOT, isRightHand));
                        ZPDefaultGunLogicFunctions.localSound(item.emptyAmmoSound(), item);
                        item.setCurrentShootCooldown(player, itemStack, 4);
                        ((ZPClientCallbacksManager) ZombiePlague3.getClientManager().getCallbacksManager()).triggerGunShots(player, item, itemStack, new GunClientData_Shot(isRightHand, -1f, -1f));
                    }
                }
                return true;
            }
        } else {
            final ZPEventDef.Cancellable cancellable = new ZPEventBus_ClientGuns.ClientGunShotEvent(player, item, itemStack, new GunClientData_Shot(isRightHand, -1, 0.25f));
            ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
            if (cancellable.isCancelled()) {
                return false;
            }
            if (item.getGunProperties().getFireSound() != null) {
                ZPDefaultGunLogicFunctions.globalSound(item.getGunProperties().getFireSound().get(), item, player);
            }
            ((ZPClientCallbacksManager) ZombiePlague3.getClientManager().getCallbacksManager()).triggerGunShots(player, item, itemStack, new GunClientData_Shot(isRightHand, 1, 0.25f));
            return true;
        }
        return false;
    }
    @OnlyIn(Dist.CLIENT) public static boolean CLIENT_DEFAULT_SHOT(@NotNull IGunLogicProcessor gunLogicProcessor, @NotNull Level level, @NotNull Player player, @NotNull ZPBaseGun item, @NotNull ItemStack itemStack, boolean isRightHand) {
        final int shootCooldownNominal = item.getGunProperties().getShootCooldown();
        final int currentAmmo = item.getCurrentAmmo(player, itemStack);

        if (player.equals(Minecraft.getInstance().player)) {
            if (ZPEntityUtil.isUsingShield(Minecraft.getInstance().player)) {
                return false;
            }
            if (item.getCurrentTimeBeforeShoot(player, itemStack) > 0) {
                return false;
            }
            if (!item.isUnloadingOrReloading(player, itemStack) && item.getCurrentShootCooldown(player, itemStack) <= 0) {
                if (currentAmmo > 0 && !item.isJammed(player, itemStack)) {
                    float recoil = item.getGunProperties().getClientVerticalRecoil();
                    if (item.getGunProperties().getHeldType().equals(ZPBaseGun.GunProperties.HeldType.RIFLE)) {
                        if (!isRightHand || !player.getOffhandItem().isEmpty()) {
                            recoil *= 2.0f;
                        }
                    }
                    final float recoilStrength = ZPClientCrosshairRecoilManager.applyVerticalRecoil(recoil);
                    final ZPEventDef.Cancellable cancellable = new ZPEventBus_ClientGuns.ClientGunShotEvent(player, item, itemStack, new GunClientData_Shot(isRightHand, ZPDefaultGunLogicFunctions.recoilReduction(player) * recoilStrength, 0.25f));
                    ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
                    if (cancellable.isCancelled()) {
                        return false;
                    }
                    {
                        if (item.getGunProperties().getFireSound() != null) {
                            ZPDefaultGunLogicFunctions.localSound(item.getGunProperties().getFireSound().get(), item);
                        }
                        ZombiePlague3.netClient().sendToServer(new ZPGunActionPacket(player.getId(), ZPGunActionPacket.SHOT, isRightHand));
                        item.setCurrentShootCooldown(player, itemStack, shootCooldownNominal);
                        ((ZPClientCallbacksManager) ZombiePlague3.getClientManager().getCallbacksManager()).triggerGunShots(player, item, itemStack, new GunClientData_Shot(isRightHand, ZPDefaultGunLogicFunctions.recoilReduction(player) * recoilStrength, 0.25f));
                        item.setCurrentAmmo(player, itemStack, item.getCurrentAmmo(player, itemStack) - 1);
                        item.setClientSyncCooldown(itemStack, item.getCurrentAmmo(player, itemStack) <= 0 ? 0 : ZPClientGunClientTickProcessing.TICK_SYNC_INTERVAL);
                        item.setCurrentTimeBeforeReload(player, itemStack, 10);
                    }
                } else {
                    if (!item.isJammed(player, itemStack)) {
                        if (item.getGunProperties().getAmmo() != null && player.getInventory().countItem(item.getGunProperties().getAmmo()) > 0) {
                            if (item.getCurrentTimeBeforeReload(player, itemStack) > 0 || gunLogicProcessor.tryToReload(level, player, item, itemStack, false, isRightHand)) {
                                return false;
                            }
                        }
                    }
                    final ZPEventDef.Cancellable cancellable = new ZPEventBus_ClientGuns.ClientGunShotEvent(player, item, itemStack, new GunClientData_Shot(isRightHand, item.getGunProperties().getClientVerticalRecoil(), 0.25f));
                    ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
                    if (cancellable.isCancelled()) {
                        return false;
                    }
                    {
                        ZombiePlague3.netClient().sendToServer(new ZPGunActionPacket(player.getId(), ZPGunActionPacket.SHOT, isRightHand));
                        ZPDefaultGunLogicFunctions.localSound(item.emptyAmmoSound(), item);
                        item.setCurrentShootCooldown(player, itemStack, 4);
                        ((ZPClientCallbacksManager) ZombiePlague3.getClientManager().getCallbacksManager()).triggerGunShots(player, item, itemStack, new GunClientData_Shot(isRightHand, -1f, -1f));
                    }
                }
                return true;
            }
        } else {
            final ZPEventDef.Cancellable cancellable = new ZPEventBus_ClientGuns.ClientGunShotEvent(player, item, itemStack, new GunClientData_Shot(isRightHand, -1, 0.25f));
            ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
            if (cancellable.isCancelled()) {
                return false;
            }
            if (item.getGunProperties().getFireSound() != null) {
                ZPDefaultGunLogicFunctions.globalSound(item.getGunProperties().getFireSound().get(), item, player);
            }
            ((ZPClientCallbacksManager) ZombiePlague3.getClientManager().getCallbacksManager()).triggerGunShots(player, item, itemStack, new GunClientData_Shot(isRightHand, 1, 0.25f));
            return true;
        }

        return false;
    }

    @OnlyIn(Dist.CLIENT) public static boolean CLIENT_SHUTTER_ANIMATED_GUN_RELOAD(@NotNull IGunLogicProcessor gunLogicProcessor, @NotNull Level level, @NotNull Player player, @NotNull ZPBaseGun item, @NotNull ItemStack itemStack, boolean unload, boolean isRightHand) {
        if (player.equals(Minecraft.getInstance().player)) {
            if (item.getCurrentTimeBeforeReload(player, itemStack) > 0) {
                return false;
            }
            final int currentAmmo = item.getCurrentAmmo(player, itemStack);
            final int ammoBeforeLoad = item.getAmmoBeforeReload(player, itemStack);
            if (!ZPDefaultGunLogicFunctions.isAnythingReloading(player)) {
                if (!item.isJammed(player, itemStack)) {
                    if (unload) {
                        if (currentAmmo <= 0) {
                            return false;
                        }
                    } else {
                        if (currentAmmo >= item.getGunProperties().getMaxAmmo() || (item.getGunProperties().getAmmo() != null && player.getInventory().countItem(item.getGunProperties().getAmmo()) <= 0)) {
                            return false;
                        }
                    }
                } else if (unload) {
                    return false;
                }
                ZombiePlague3.netClient().sendToServer(new ZPGunActionPacket(player.getId(), unload ? ZPGunActionPacket.UNLOAD : ZPGunActionPacket.RELOAD, isRightHand));
                final ZPEventDef.Cancellable cancellable = new ZPEventBus_Guns.GunReloadStartEvent(player, item, itemStack, new GunActionData_Reload(isRightHand));
                ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
                if (cancellable.isCancelled()) {
                    return false;
                }
                {
                    if (item.getGunProperties().getReloadSound() != null) {
                        ZPDefaultGunLogicFunctions.localSound(item.getGunProperties().getReloadSound().get(), item);
                    }
                    ((ZPClientCallbacksManager) ZombiePlague3.getClientManager().getCallbacksManager()).triggerReloadingStart(player, item, itemStack, new GunActionData_Reload(isRightHand));
                    if (unload) {
                        item.setUnloading(player, itemStack, true);
                    } else {
                        item.setReloading(player, itemStack, true);
                    }
                    item.setAmmoBeforeReload(player, itemStack, currentAmmo);
                    item.setClientSyncCooldown(itemStack, Math.max(ZPClientGunClientTickProcessing.TICK_SYNC_INTERVAL, item.getGunProperties().getReloadTime()));
                    item.setCurrentReloadCooldown(player, itemStack, 1);
                }
                return true;
            } else if (currentAmmo != ammoBeforeLoad) {
                item.setCurrentTimeBeforeReload(player, itemStack, 10);
                ZombiePlague3.netClient().sendToServer(new ZPGunActionPacket(player.getId(), ZPGunActionPacket.RELOAD_STOP, isRightHand));
                return true;
            }
        } else {
            if (item.getGunProperties().getReloadSound() != null) {
                ZPDefaultGunLogicFunctions.globalSound(item.getGunProperties().getReloadSound().get(), item, player, true);
            }
            ((ZPClientCallbacksManager) ZombiePlague3.getClientManager().getCallbacksManager()).triggerReloadingStart(player, item, itemStack, new GunActionData_Reload(isRightHand));
            return true;
        }

        return false;
    }

    public static boolean isAnythingReloading(@NotNull Player player) {
        @Nullable final ItemStack itemStackInRightHand = player.getMainHandItem();
        @Nullable final ItemStack itemStackInLeftHand = player.getOffhandItem();

        if (itemStackInRightHand.getItem() instanceof ZPBaseGun baseGun) {
            if (baseGun.isUnloadingOrReloading(player, itemStackInRightHand)) {
                return true;
            }
        }

        if (itemStackInLeftHand.getItem() instanceof ZPBaseGun baseGun) {
            if (baseGun.isUnloadingOrReloading(player, itemStackInLeftHand)) {
                return true;
            }
        }

        return false;
    }

    @OnlyIn(Dist.CLIENT) public static boolean CLIENT_DEFAULT_RELOAD(@NotNull IGunLogicProcessor gunLogicProcessor, @NotNull Level level, @NotNull Player player, @NotNull ZPBaseGun item, @NotNull ItemStack itemStack, boolean unload, boolean isRightHand) {
        if (player.equals(Minecraft.getInstance().player)) {
            if (!ZPDefaultGunLogicFunctions.isAnythingReloading(player)) {
                ZombiePlague3.netClient().sendToServer(new ZPGunActionPacket(player.getId(), unload ? ZPGunActionPacket.UNLOAD : ZPGunActionPacket.RELOAD, isRightHand));
                final ZPEventDef.Cancellable cancellable = new ZPEventBus_Guns.GunReloadStartEvent(player, item, itemStack, new GunActionData_Reload(isRightHand));
                ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
                if (cancellable.isCancelled()) {
                    return false;
                }
                if (item.getCurrentTimeBeforeReload(player, itemStack) > 0) {
                    return false;
                }
                final int currentAmmo = item.getCurrentAmmo(player, itemStack);
                if (!item.isJammed(player, itemStack)) {
                    if (unload) {
                        if (currentAmmo <= 0) {
                            return false;
                        }
                    } else {
                        if (currentAmmo >= item.getGunProperties().getMaxAmmo() || (item.getGunProperties().getAmmo() != null && player.getInventory().countItem(item.getGunProperties().getAmmo()) <= 0)) {
                            return false;
                        }
                    }
                } else if (unload) {
                    return false;
                }
                {
                    if (item.getGunProperties().getReloadSound() != null) {
                        ZPDefaultGunLogicFunctions.localSound(item.getGunProperties().getReloadSound().get(), item);
                    }
                    ((ZPClientCallbacksManager) ZombiePlague3.getClientManager().getCallbacksManager()).triggerReloadingStart(player, item, itemStack, new GunActionData_Reload(isRightHand));
                    if (unload) {
                        item.setUnloading(player, itemStack, true);
                    } else {
                        item.setReloading(player, itemStack, true);
                    }
                    item.setClientSyncCooldown(itemStack, Math.max(ZPClientGunClientTickProcessing.TICK_SYNC_INTERVAL, item.getGunProperties().getReloadTime()));
                }
                return true;
            }
        } else {
            if (item.getGunProperties().getReloadSound() != null) {
                ZPDefaultGunLogicFunctions.globalSound(item.getGunProperties().getReloadSound().get(), item, player, true);
            }
            ((ZPClientCallbacksManager) ZombiePlague3.getClientManager().getCallbacksManager()).triggerReloadingStart(player, item, itemStack, new GunActionData_Reload(isRightHand));
            return true;
        }

        return false;
    }

    @OnlyIn(Dist.CLIENT) public static void CLIENT_DEFAULT_SHUTTER_ANIMATED_GUN_TICK(@NotNull IGunLogicProcessor gunLogicProcessor, @NotNull ItemStack pStack, @NotNull Level pLevel, @NotNull ZPBaseGun item, @NotNull Entity pEntity, int pSlotId, boolean pIsSelected, boolean offHand) {
        int shootCd = item.getCurrentShootCooldown(pEntity, pStack);
        if (shootCd > 0) {
            item.setCurrentShootCooldown(pEntity, pStack, shootCd - 1);
        }
        int timeBeforeReload = item.getCurrentTimeBeforeReload(pEntity, pStack);
        if (timeBeforeReload > 0) {
            item.setCurrentTimeBeforeReload(pEntity, pStack, timeBeforeReload - 1);
        }

        final ZPBaseGun.GunProperties props = item.getGunProperties();
        final int reloadCd = item.getCurrentReloadCooldown(pEntity, pStack);

        if (reloadCd > 0) {
            final int ammoBeforeReload = item.getAmmoBeforeReload(pEntity, pStack);
            final int currentAmmo = item.getCurrentAmmo(pEntity, pStack);

            if (!item.isJammed(pEntity, pStack) && ammoBeforeReload != currentAmmo) {
                ZPDefaultGunLogicFunctions.localSound(ZPSounds.shell_insert.get(), item);
            }
            item.setAmmoBeforeReload(pEntity, pStack, currentAmmo);

            if (!item.isUnloadingOrReloading(pEntity, pStack)) {
                if (props.getReloadSound() != null) {
                    ZPDefaultGunLogicFunctions.localSound(props.getReloadSound().get(), item);
                }
                item.setCurrentReloadCooldown(pEntity, pStack, 0);
            }
        }

        if (item.isUnloadingOrReloading(pEntity, pStack)) {
            item.setCurrentTimeBeforeShoot(pEntity, pStack, 10);
        } else {
            int currentShootTime = item.getCurrentTimeBeforeShoot(pEntity, pStack);
            if (currentShootTime > 0) {
                item.setCurrentTimeBeforeShoot(pEntity, pStack, currentShootTime - 1);
            }
        }

        if (!pIsSelected && !offHand) {
            item.setCurrentTimeBeforeShoot(pEntity, pStack, 10);
            item.setCurrentReloadCooldown(pEntity, pStack, 0);
            item.setReloading(pEntity, pStack, false);
            item.setUnloading(pEntity, pStack, false);
        }
    }
    @OnlyIn(Dist.CLIENT) public static void CLIENT_DEFAULT_TICK(@NotNull IGunLogicProcessor gunLogicProcessor, @NotNull ItemStack pStack, @NotNull Level pLevel, @NotNull ZPBaseGun item, @NotNull Entity pEntity, int pSlotId, boolean pIsSelected, boolean offHand) {
        int shootCd = item.getCurrentShootCooldown(pEntity, pStack);
        if (shootCd > 0) {
            item.setCurrentShootCooldown(pEntity, pStack, shootCd - 1);
        }
        int timeBeforeReload = item.getCurrentTimeBeforeReload(pEntity, pStack);
        if (timeBeforeReload > 0) {
            item.setCurrentTimeBeforeReload(pEntity, pStack, timeBeforeReload - 1);
        }

        if (item.isUnloadingOrReloading(pEntity, pStack)) {
            item.setCurrentTimeBeforeShoot(pEntity, pStack, 10);
        } else {
            if (item.getCurrentTimeBeforeShoot(pEntity, pStack) > 0) {
                item.setCurrentTimeBeforeShoot(pEntity, pStack, item.getCurrentTimeBeforeShoot(pEntity, pStack) - 1);
            }
        }

        if (!pIsSelected && !offHand) {
            item.setCurrentTimeBeforeShoot(pEntity, pStack, 10);
            item.setCurrentReloadCooldown(pEntity, pStack, 0);
            item.setReloading(pEntity, pStack, false);
            item.setUnloading(pEntity, pStack, false);
        }
    }

    public static void PLAY_EMPTY_SHOT_ON_SEVER(@NotNull Level level, @NotNull Player player, @NotNull ZPBaseGun item, @NotNull ItemStack itemStack, boolean isRightHand) {
        final ZPEventDef.Cancellable cancellable = new ZPEventBus_ClientGuns.ClientGunShotEvent(player, item, itemStack, new GunClientData_Shot(isRightHand, item.getGunProperties().getClientVerticalRecoil(), 0.25f));
        ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
        if (cancellable.isCancelled()) {
            return;
        }
        if (item.getCurrentShootCooldown(player, itemStack) > 0) {
            return;
        }
        {
            item.setCurrentShootCooldown(player, itemStack, 4);
            level.playSound(player, new BlockPos(player.blockPosition()), item.emptyAmmoSound(), SoundSource.MASTER, 1.0f, 1.0f);
        }
    }

    // SERVER
    public static boolean SERVER_DEFAULT_SHOT(@NotNull IGunLogicProcessor gunLogicProcessor, @NotNull Level level, @NotNull Player player, @NotNull ZPBaseGun item, @NotNull ItemStack itemStack, boolean isRightHand) {
        final int shootCooldownNominal = item.getGunProperties().getShootCooldown();
        final int currentAmmo = item.getCurrentAmmo(player, itemStack);
        if (ZPEntityUtil.isUsingShield(player)) {
            return false;
        }
        if (!item.isUnloadingOrReloading(player, itemStack) && item.getCurrentShootCooldown(player, itemStack) <= 0 && !item.isJammed(player, itemStack)) {
            final ZPEventDef.Cancellable cancellable = new ZPEventBus_Guns.GunShotEvent(player, item, itemStack, isRightHand);
            ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
            if (cancellable.isCancelled()) {
                return false;
            }
            Vector3f startPos = new Vector3f(player.position().toVector3f().add(0.0f, player.getEyeHeight(), 0.0f));
            float inaccuracy = item.getGunProperties().getInaccuracy();
            if (item.getGunProperties().getHeldType().equals(ZPBaseGun.GunProperties.HeldType.RIFLE)) {
                if (!isRightHand || !player.getOffhandItem().isEmpty()) {
                    inaccuracy *= 2.0f;
                }
            }
            VirtualBullet virtualBullet = new VirtualBullet(player, startPos, ZPDefaultGunLogicFunctions.inaccuracyReduction(player) * inaccuracy, item.getGunProperties().getDamage(), 256.0f);
            virtualBullet.simulate();
            VirtualBullet.VirtualBulletHitResult virtualBulletHitResult = virtualBullet.getVirtualBulletHitResult();
            if (virtualBulletHitResult != null) {
                Vector3f pos = virtualBulletHitResult.hitPoint();
                Vector3i blockPos = virtualBulletHitResult.blockPos() == null ? new Vector3i(0) : new Vector3i(virtualBulletHitResult.blockPos().x, virtualBulletHitResult.blockPos().y, virtualBulletHitResult.blockPos().z);
                ServerLevel serverLevel = (ServerLevel) player.level();
                final Vector3f motion = new Vector3f(startPos.x, startPos.y, startPos.z).sub(new Vector3f(pos.x, pos.y, pos.z)).normalize();
                ZombiePlague3.netServer().sendToDimensionRadius(new ZPBulletHitPacket(blockPos.x, blockPos.y, blockPos.z, motion.x, motion.y, motion.z, pos.x, pos.y, pos.z, virtualBulletHitResult.bulletHitType().getFlag()), serverLevel.dimension(), new Vec3(pos), ZPNetworkConfig.BULLET_HIT_PACKET_RANGE.getVar());
                ZombiePlague3.netServer().sendToPlayer(new ZPBulletTracePacket(pos.x, pos.y, pos.z, isRightHand), (ServerPlayer) player);
                if (ZPNetworkConfig.SEND_PACKET_ABOUT_BULLET_ENTITY_HIT.getVar() && virtualBulletHitResult.bulletHitType().equals(VirtualBullet.VirtualBulletHitType.ENTITY)) {
                    if (virtualBulletHitResult.damagedEntity() instanceof LivingEntity && virtualBulletHitResult.damagedEntity().isAlive()) {
                        if (!(virtualBulletHitResult.damagedEntity() instanceof ArmorStand)) {
                            ZombiePlague3.netServer().sendToDimensionRadius(new ZPBulletBloodFXPacket(
                                    virtualBulletHitResult.hitPoint().x, virtualBulletHitResult.hitPoint().y, virtualBulletHitResult.hitPoint().z,
                                    -motion.x, -motion.y, -motion.z, virtualBulletHitResult.wasHeadshot()), serverLevel.dimension(), new Vec3(pos), 64.0f);
                        }
                    }
                }
            }
            if (!player.isCreative()) {
                item.setCurrentAmmo(player, itemStack, currentAmmo - 1);
            }
            itemStack.hurtAndBreak(1, player, e -> {
                e.broadcastBreakEvent(isRightHand ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
            });
            final float durability = (float) itemStack.getDamageValue() / itemStack.getMaxDamage();
            final float jamChance = (float) Math.pow(durability, Math.E * 4.0f);
            if (ZPRandom.getRandom().nextFloat() <= jamChance) {
                item.setJammed(player, itemStack, true);
            }
            item.setCurrentShootCooldown(player, itemStack, Math.max(shootCooldownNominal - 1, 0));
            return true;
        }

        return false;
    }
    public static boolean SERVER_DEFAULT_SHUTTER_ANIMATED_GUN_SHOT(@NotNull IGunLogicProcessor gunLogicProcessor, @NotNull Level level, @NotNull Player player, @NotNull ZPBaseGun item, @NotNull ItemStack itemStack, boolean isRightHand, int bullets) {
        final int shootCooldownNominal = item.getGunProperties().getShootCooldown();
        final int currentAmmo = item.getCurrentAmmo(player, itemStack);
        if (ZPEntityUtil.isUsingShield(player)) {
            return false;
        }
        if (!item.isUnloadingOrReloading(player, itemStack) && item.getCurrentShootCooldown(player, itemStack) <= 0 && !item.isJammed(player, itemStack)) {
            final ZPEventDef.Cancellable cancellable = new ZPEventBus_Guns.GunShotEvent(player, item, itemStack, isRightHand);
            ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
            if (cancellable.isCancelled()) {
                return false;
            }
            Vector3f startPos = new Vector3f(player.position().toVector3f().add(0.0f, player.getEyeHeight(), 0.0f));
            for (int i = 0; i < bullets; i++) {
                VirtualBullet virtualBullet = new VirtualBullet(player, startPos, ZPDefaultGunLogicFunctions.inaccuracyReduction(player) * item.getGunProperties().getInaccuracy(), item.getGunProperties().getDamage(), bullets > 1 ? 64.0f : 256.0f);
                virtualBullet.simulate();
                VirtualBullet.VirtualBulletHitResult virtualBulletHitResult = virtualBullet.getVirtualBulletHitResult();
                if (virtualBulletHitResult != null) {
                    Vector3f pos = virtualBulletHitResult.hitPoint();
                    Vector3i blockPos = virtualBulletHitResult.blockPos() == null ? new Vector3i(0) : new Vector3i(virtualBulletHitResult.blockPos().x, virtualBulletHitResult.blockPos().y, virtualBulletHitResult.blockPos().z);
                    ServerLevel serverLevel = (ServerLevel) player.level();
                    final Vector3f motion = new Vector3f(startPos.x, startPos.y, startPos.z).sub(new Vector3f(pos.x, pos.y, pos.z)).normalize();
                    ZombiePlague3.netServer().sendToDimensionRadius(new ZPBulletHitPacket(blockPos.x, blockPos.y, blockPos.z, motion.x, motion.y, motion.z, pos.x, pos.y, pos.z, virtualBulletHitResult.bulletHitType().getFlag()), serverLevel.dimension(), new Vec3(pos), ZPNetworkConfig.BULLET_HIT_PACKET_RANGE.getVar());
                    ZombiePlague3.netServer().sendToPlayer(new ZPBulletTracePacket(pos.x, pos.y, pos.z, isRightHand), (ServerPlayer) player);
                    if (ZPNetworkConfig.SEND_PACKET_ABOUT_BULLET_ENTITY_HIT.getVar() && virtualBulletHitResult.bulletHitType().equals(VirtualBullet.VirtualBulletHitType.ENTITY)) {
                        if (virtualBulletHitResult.damagedEntity() instanceof LivingEntity && virtualBulletHitResult.damagedEntity().isAlive()) {
                            if (!(virtualBulletHitResult.damagedEntity() instanceof ArmorStand)) {
                                ZombiePlague3.netServer().sendToDimensionRadius(new ZPBulletBloodFXPacket(
                                        virtualBulletHitResult.hitPoint().x, virtualBulletHitResult.hitPoint().y, virtualBulletHitResult.hitPoint().z,
                                        -motion.x, -motion.y, -motion.z, virtualBulletHitResult.wasHeadshot()), serverLevel.dimension(), new Vec3(pos), 64.0f);
                            }
                        }
                    }
                }
            }
            if (!player.isCreative()) {
                item.setCurrentAmmo(player, itemStack, currentAmmo - 1);
            }
            itemStack.hurtAndBreak(1, player, e -> {
                e.broadcastBreakEvent(isRightHand ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
            });
            final float durability = (float) itemStack.getDamageValue() / itemStack.getMaxDamage();
            final float jamChance = (float) Math.pow(durability, Math.E * 4.0f);
            if (ZPRandom.getRandom().nextFloat() <= jamChance) {
                item.setJammed(player, itemStack, true);
            }
            item.setCurrentShootCooldown(player, itemStack, Math.max(shootCooldownNominal - 1, 0));
            return true;
        }

        return false;
    }

    public static boolean SERVER_DEFAULT_RELOAD(@NotNull IGunLogicProcessor gunLogicProcessor, @NotNull Level level, @NotNull Player player, @NotNull ZPBaseGun item, @NotNull ItemStack itemStack, boolean unload, boolean isRightHand) {
        final int reloadTimeNominal = item.getGunProperties().getReloadTime();

        if (!ZPDefaultGunLogicFunctions.isAnythingReloading(player)) {
            final ZPEventDef.Cancellable cancellable = new ZPEventBus_Guns.GunReloadStartEvent(player, item, itemStack, new GunActionData_Reload(isRightHand));
            ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
            if (cancellable.isCancelled()) {
                return false;
            }
            final int currentAmmo = item.getCurrentAmmo(player, itemStack);
            if (!item.isJammed(player, itemStack)) {
                if (unload) {
                    if (currentAmmo <= 0) {
                        return false;
                    }
                } else {
                    if (currentAmmo >= item.getGunProperties().getMaxAmmo() || (item.getGunProperties().getAmmo() != null && player.getInventory().countItem(item.getGunProperties().getAmmo()) <= 0)) {
                        return false;
                    }
                }
            } else if (unload) {
                return false;
            }

            item.setCurrentReloadCooldown(player, itemStack, reloadTimeNominal);
            if (unload) {
                item.setUnloading(player, itemStack, true);
            } else {
                item.setReloading(player, itemStack, true);
            }
            return true;
        }

        return false;
    }
    public static boolean SERVER_DEFAULT_SHUTTER_ANIMATED_GUN_RELOAD(@NotNull IGunLogicProcessor gunLogicProcessor, @NotNull Level level, @NotNull Player player, @NotNull ZPBaseGun item, @NotNull ItemStack itemStack, boolean unload, boolean isRightHand) {
        final int reloadTimeNominal = ZPDefaultGunLogicFunctions.reloadTimeNominalShutterAnimatedGun(item, player, itemStack, unload);
        final int currentAmmo = item.getCurrentAmmo(player, itemStack);
        final int ammoBeforeLoad = item.getAmmoBeforeReload(player, itemStack);

        if (!ZPDefaultGunLogicFunctions.isAnythingReloading(player)) {
            final ZPEventDef.Cancellable cancellable = new ZPEventBus_Guns.GunReloadStartEvent(player, item, itemStack, new GunActionData_Reload(isRightHand));
            ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
            if (cancellable.isCancelled()) {
                return false;
            }
            if (!item.isJammed(player, itemStack)) {
                if (unload) {
                    if (currentAmmo <= 0) {
                        return false;
                    }
                } else {
                    if (currentAmmo >= item.getGunProperties().getMaxAmmo() || (item.getGunProperties().getAmmo() != null && player.getInventory().countItem(item.getGunProperties().getAmmo()) <= 0)) {
                        return false;
                    }
                }
            } else if (unload) {
                return false;
            }
            item.setCurrentReloadCooldown(player, itemStack, reloadTimeNominal);
            if (unload) {
                item.setUnloading(player, itemStack, true);
            } else {
                item.setReloading(player, itemStack, true);
            }
            return true;
        } else if (currentAmmo != ammoBeforeLoad) {
            item.setUnloading(player, itemStack, false);
            item.setReloading(player, itemStack, false);
            item.setCurrentReloadCooldown(player, itemStack, 0);
        }

        return false;
    }

    public static void SERVER_DEFAULT_TICK(@NotNull IGunLogicProcessor gunLogicProcessor, @NotNull ItemStack pStack, @NotNull Level pLevel, @NotNull ZPBaseGun item, @NotNull Entity pEntity, int pSlotId, boolean pIsSelected, boolean offHand) {
        if (item.getCurrentShootCooldown(pEntity, pStack) > 0) {
            item.setCurrentShootCooldown(pEntity, pStack, item.getCurrentShootCooldown(pEntity, pStack) - 1);
        }

        if (item.getCurrentReloadCooldown(pEntity, pStack) > 0) {
            item.setCurrentReloadCooldown(pEntity, pStack, item.getCurrentReloadCooldown(pEntity, pStack) - 1);
            if (item.getCurrentReloadCooldown(pEntity, pStack) == 0) {
                if (!item.isJammed(pEntity, pStack)) {
                    ZPDefaultGunLogicFunctions.reloadActionDefault(pStack, pLevel, item, pEntity);
                }
                item.setReloading(pEntity, pStack, false);
                item.setUnloading(pEntity, pStack, false);
                item.setJammed(pEntity, pStack, false);
            }
        }

        if (!pIsSelected && !offHand) {
            item.setCurrentReloadCooldown(pEntity, pStack, 0);
            item.setReloading(pEntity, pStack, false);
            item.setUnloading(pEntity, pStack, false);
        }
    }
    public static void SERVER_DEFAULT_SHUTTER_ANIMATED_GUN_TICK(@NotNull IGunLogicProcessor gunLogicProcessor, @NotNull ItemStack pStack, @NotNull Level pLevel, @NotNull ZPBaseGun item, @NotNull Entity pEntity, int pSlotId, boolean pIsSelected, boolean offHand) {
        if (item.getCurrentShootCooldown(pEntity, pStack) > 0) {
            item.setCurrentShootCooldown(pEntity, pStack, item.getCurrentShootCooldown(pEntity, pStack) - 1);
        }

        boolean isUnloading = item.isUnloading(pEntity, pStack);
        final int reloadTimeNominal = ZPDefaultGunLogicFunctions.reloadTimeNominalShutterAnimatedGun(item, pEntity, pStack, isUnloading);
        final int currentReloadCooldown = item.getCurrentReloadCooldown(pEntity, pStack);
        if (currentReloadCooldown > 0) {
            item.setCurrentReloadCooldown(pEntity, pStack, item.getCurrentReloadCooldown(pEntity, pStack) - 1);
            if (!item.isJammed(pEntity, pStack)) {
                if (currentReloadCooldown <= (reloadTimeNominal - item.getGunProperties().getReloadTime()) && currentReloadCooldown % item.getGunProperties().getReloadTime() == 0) {
                    if (!ZPDefaultGunLogicFunctions.reloadActionDefaultShutterAnimatedGun(pStack, pLevel, item, pEntity)) {
                        item.setCurrentReloadCooldown(pEntity, pStack, 0);
                    } else {
                        if (pEntity instanceof Player player) {
                            pLevel.playSound(player, player.getOnPos(), ZPSounds.shell_insert.get(), SoundSource.AMBIENT, 1.0f, 1.0f);
                        }
                    }
                }
            }

            if (item.getCurrentReloadCooldown(pEntity, pStack) == 0) {
                item.setReloading(pEntity, pStack, false);
                item.setUnloading(pEntity, pStack, false);
                item.setJammed(pEntity, pStack, false);
            }
        }

        if (!pIsSelected && !offHand) {
            item.setCurrentReloadCooldown(pEntity, pStack, 0);
            item.setReloading(pEntity, pStack, false);
            item.setUnloading(pEntity, pStack, false);
        }
    }







    private static int reloadTimeNominalShutterAnimatedGun(@NotNull ZPBaseGun item, @NotNull Entity player, @NotNull ItemStack itemStack, boolean unLoad) {
        int multiplier = unLoad ? item.getCurrentAmmo(player, itemStack) : (item.getGunProperties().getMaxAmmo() - item.getCurrentAmmo(player, itemStack));
        return (item.getGunProperties().getReloadTime()) * multiplier + item.getGunProperties().getReloadTime();
    }

    private static boolean reloadActionDefaultShutterAnimatedGun(@NotNull ItemStack pStack, @NotNull Level pLevel, @NotNull ZPBaseGun item, @NotNull Entity pEntity) {
        final int ammoCurrent = item.getCurrentAmmo(pEntity, pStack);
        if (pEntity instanceof Player player) {
            final int maxAmmo = item.getGunProperties().getMaxAmmo();
            final Item ammoItem = item.getGunProperties().getAmmo();
            if (item.isReloading(pEntity, pStack)) {
                if (ammoCurrent >= maxAmmo || (ammoItem != null && player.getInventory().countItem(ammoItem) <= 0)) {
                    return false;
                }
                final ZPEventDef.Cancellable cancellable = new ZPEventBus_Guns.GunInsertAmmoEvent(player, item, pStack);
                ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
                if (!cancellable.isCancelled()) {
                    item.setCurrentAmmo(pEntity, pStack, ammoItem == null || player.isCreative() ? maxAmmo : (ammoCurrent + ZPEntityUtil.consumeItemFromInventory(player.getInventory(), ammoItem, 1)));
                    return true;
                }
                return false;
            } else if (item.isUnloading(pEntity, pStack)) {
                if (ammoCurrent <= 0) {
                    return false;
                }
                final ZPEventDef.Cancellable cancellable = new ZPEventBus_Guns.GunExtractAmmoEvent(player, item, pStack);
                ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
                if (!cancellable.isCancelled()) {
                    if (ammoItem != null) {
                        final ItemStack stack = new ItemStack(ammoItem, 1);
                        if (!player.getInventory().add(stack)) {
                            player.drop(stack, true);
                        }
                    }
                    item.setCurrentAmmo(pEntity, pStack, ammoCurrent - 1);
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    private static void reloadActionDefault(@NotNull ItemStack pStack, @NotNull Level pLevel, @NotNull ZPBaseGun item, @NotNull Entity pEntity) {
        if (pEntity instanceof Player player) {
            Item item1 = item.getGunProperties().getAmmo();
            if (item.isReloading(pEntity, pStack)) {
                if (item1 == null || player.isCreative()) {
                    item.setCurrentAmmo(pEntity, pStack, item.getGunProperties().getMaxAmmo());
                    return;
                }
                final ZPEventDef.Cancellable cancellable = new ZPEventBus_Guns.GunInsertAmmoEvent(player, item, pStack);
                ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
                if (!cancellable.isCancelled()) {
                    final int currentAmmo = item.getCurrentAmmo(pEntity, pStack);
                    final int ammoToInc = ZPEntityUtil.consumeItemFromInventory(player.getInventory(), item1, item.getGunProperties().getMaxAmmo() - currentAmmo);
                    item.setCurrentAmmo(pEntity, pStack, currentAmmo + ammoToInc);
                }
            } else if (item.isUnloading(pEntity, pStack)) {
                final int ammoCurrent = item.getCurrentAmmo(pEntity, pStack);
                final ZPEventDef.Cancellable cancellable = new ZPEventBus_Guns.GunExtractAmmoEvent(player, item, pStack);
                ZP_EventsManager.pushEvent((ZPEventDef.IEvent) cancellable);
                if (!cancellable.isCancelled()) {
                    if (item1 != null) {
                        final ItemStack stack = new ItemStack(item1, ammoCurrent);
                        if (!player.getInventory().add(stack)) {
                            player.drop(stack, true);
                        }
                    }
                    item.setCurrentAmmo(pEntity, pStack, 0);
                }
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    private static void localSound(SoundEvent soundEvent, @NotNull ZPBaseGun item) {
        SimpleSoundInstance sound = SimpleSoundInstance.forLocalAmbience(soundEvent, 0.95F + ZPRandom.instance.randomFloat(0.075f), 1.0f);
        ZPUtility.sounds().play(sound);
    }

    @OnlyIn(Dist.CLIENT)
    private static void globalSound(SoundEvent soundEvent, @NotNull ZPBaseGun item, @NotNull Entity entity) {
        globalSound(soundEvent, item, entity, false);
    }

    @OnlyIn(Dist.CLIENT)
    private static void globalSound(SoundEvent soundEvent, @NotNull ZPBaseGun item, @NotNull Entity entity, boolean isReload) {
        entity.level().playLocalSound(entity.getOnPos(), soundEvent, SoundSource.MASTER, isReload ? 2.0f : (float) Math.min(18.0f + (double) item.getGunProperties().getDamage() * 2.0f, 36.0f), 0.95F + ZPRandom.instance.randomFloat(0.075f), false);
    }
}