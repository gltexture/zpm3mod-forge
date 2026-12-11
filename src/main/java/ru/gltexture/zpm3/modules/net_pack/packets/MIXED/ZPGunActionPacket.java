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

package ru.gltexture.zpm3.modules.net_pack.packets.MIXED;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

import ru.gltexture.zpm3.engine.core.config.builtin.ZPNetworkConfig;
import ru.gltexture.zpm3.engine.network.handler.ZPNetworkHandler;
import ru.gltexture.zpm3.engine.network.handler.ZPNetworkHandlerServer;
import ru.gltexture.zpm3.modules.guns.item.ZPBaseGun;
import ru.gltexture.zpm3.engine.core.ZombiePlague3;
import ru.gltexture.zpm3.engine.network.ZPNetwork;
import ru.gltexture.zpm3.engine.service.ZPUtility;
import ru.gltexture.zpm3.modules.guns.processing.logic.ZPDefaultGunLogicFunctions;

import java.util.Objects;

public class ZPGunActionPacket implements ZPNetwork.ZPPacket {
    public final static int SHOT = 0x01;
    public final static int RELOAD = 0x02;
    public final static int UNLOAD = 0x03;
    public final static int RELOAD_STOP = 0x04;

    private final int entityId;
    private final int action;
    private final boolean isRightHand;

    public ZPGunActionPacket(int entityId, int action, boolean isRightHand) {
        this.entityId = entityId;
        this.action = action;
        this.isRightHand = isRightHand;
    }

    public ZPGunActionPacket(FriendlyByteBuf buf) {
        this.entityId = buf.readVarInt();
        this.action = buf.readVarInt();
        this.isRightHand = buf.readBoolean();
    }

    public static Encoder<ZPGunActionPacket> encoder() {
        return (packet, buf) -> {
            buf.writeVarInt(packet.entityId);
            buf.writeVarInt(packet.action);
            buf.writeBoolean(packet.isRightHand);
        };
    }

    public static Decoder<ZPGunActionPacket> decoder() {
        return ZPGunActionPacket::new;
    }

    @Override
    public void onServer(@NotNull Player sender, @NotNull ServerLevel serverLevel) {
        Entity entityGot = serverLevel.getEntity(this.entityId);
        if (entityGot != null) {
            if (entityGot.equals(sender)) {
                ItemStack stack = sender.getItemInHand(this.isRightHand ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND);
                if (stack.getItem() instanceof ZPBaseGun baseGun) {
                    switch (this.action) {
                        case ZPGunActionPacket.SHOT -> {
                            if (baseGun.getCurrentAmmo(sender, stack) <= 0) {
                                ZPDefaultGunLogicFunctions.PLAY_EMPTY_SHOT_ON_SEVER(serverLevel, sender, baseGun, stack, this.isRightHand);
                            } else {
                                if (baseGun.getServerGunLogic().tryToShoot(serverLevel, sender, baseGun, stack, this.isRightHand)) {
                                    this.sendPacketFromServer(sender, serverLevel);
                                }
                            }
                        }
                        case ZPGunActionPacket.RELOAD, ZPGunActionPacket.RELOAD_STOP -> {
                            if (baseGun.getServerGunLogic().tryToReload(serverLevel, sender, baseGun, stack, false, this.isRightHand)) {
                                this.sendPacketFromServer(sender, serverLevel);
                            }
                        }
                        case ZPGunActionPacket.UNLOAD -> {
                            if (baseGun.getServerGunLogic().tryToReload(serverLevel, sender, baseGun, stack, true, this.isRightHand)) {
                                this.sendPacketFromServer(sender, serverLevel);
                            }
                        }
                    }
                }
            }
        }
    }

    private void sendPacketFromServer(@NotNull Player sender, @NotNull ServerLevel serverLevel) {
        ZombiePlague3.netServer().sendToDimensionRadius(new ZPGunActionPacket(sender.getId(), this.action, this.isRightHand), serverLevel.dimension(), sender.position(), ZPNetworkConfig.GUN_ACTION_PACKET_RANGE.getVar());
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void onClient(@NotNull Player localPlayer) {
        ZPUtility.sides().onlyClient(() -> {
            ClientLevel clientLevel = Objects.requireNonNull(Minecraft.getInstance().level);
            Entity entity = clientLevel.getEntity(this.entityId);
            if ((entity instanceof Player player) && !entity.equals(localPlayer)) {
                ItemStack stack = player.getItemInHand(this.isRightHand ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND);
                if (stack.getItem() instanceof ZPBaseGun baseGun) {
                    switch (this.action) {
                        case ZPGunActionPacket.SHOT -> {
                            baseGun.getClientGunLogic().tryToShoot(clientLevel, player, baseGun, stack, this.isRightHand);
                        }
                        case ZPGunActionPacket.RELOAD -> {
                            baseGun.getClientGunLogic().tryToReload(clientLevel, player, baseGun, stack, false, this.isRightHand);
                        }
                        case ZPGunActionPacket.UNLOAD -> {
                            baseGun.getClientGunLogic().tryToReload(clientLevel, player, baseGun, stack, true, this.isRightHand);
                        }
                    }
                }
            }
        });
    }
}