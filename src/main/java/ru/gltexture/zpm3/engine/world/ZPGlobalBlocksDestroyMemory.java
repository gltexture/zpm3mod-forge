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

package ru.gltexture.zpm3.engine.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import ru.gltexture.zpm3.engine.core.ZP_EventsManager;
import ru.gltexture.zpm3.engine.core.api.events.ZPEventDef;
import ru.gltexture.zpm3.engine.core.api.events.common.ZPEventBus_World;
import ru.gltexture.zpm3.engine.core.config.builtin.ZPWorldConfig;
import ru.gltexture.zpm3.engine.core.config.builtin.ZPZombieConfig;
import ru.gltexture.zpm3.engine.core.random.ZPRandom;

import java.util.*;

public class ZPGlobalBlocksDestroyMemory {
    private final Map<Vector3i, BlockMemory> memory;
    private static List<String> blockBlackListToBreak;

    public ZPGlobalBlocksDestroyMemory() {
        this.memory = new HashMap<>();
    }

    public static void spawnBlockCrackParticles(@NotNull ServerLevel serverLevel, @NotNull BlockPos origin) {
        BlockState blockState = serverLevel.getBlockState(origin);

        for (Direction dir : Direction.values()) {
            int particlesPerFace = 3 + ZPRandom.getRandom().nextInt(3);
            for (int i = 0; i < particlesPerFace; i++) {
                double x = origin.getX() + (dir == Direction.WEST ? -0.2 : dir == Direction.EAST ? 1.2 : ZPRandom.getRandom().nextDouble());
                double y = origin.getY() + (dir == Direction.DOWN ? -0.2 : dir == Direction.UP ? 1.2 : ZPRandom.getRandom().nextDouble());
                double z = origin.getZ() + (dir == Direction.NORTH ? -0.2 : dir == Direction.SOUTH ? 1.2 : ZPRandom.getRandom().nextDouble());

                BlockPos checkPos = new BlockPos((int) Math.floor(x), (int) Math.floor(y), (int) Math.floor(z));
                BlockState checkState = serverLevel.getBlockState(checkPos);

                if (checkState.isSolid()) {
                    continue;
                }

                double vx = (ZPRandom.getRandom().nextDouble() - 0.5) * 0.05;
                double vy = (ZPRandom.getRandom().nextDouble() - 0.5) * 0.05;
                double vz = (ZPRandom.getRandom().nextDouble() - 0.5) * 0.05;

                serverLevel.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, blockState), x, y, z, 3, vx, vy, vz, 0.0D);
            }
        }
    }

    public void addNewEntryShortMem(@Nullable Entity reason, @NotNull Level level, @NotNull BlockPos blockPos, float progressInc) {
        final ZPEventBus_World.ZombieMiningShortMemAddEntryEvent cancellable = new ZPEventBus_World.ZombieMiningShortMemAddEntryEvent(reason, level, blockPos, progressInc);
        ZP_EventsManager.pushEvent(cancellable);
        if (cancellable.isCancelled()) {
            return;
        }
        this.addNewEntry(level, blockPos, cancellable.getProgressInc(), ZPZombieConfig.TIME_TO_CLEAR_SHARED_ZOMBIE_MINING_SHORT_MEM.getVar());
    }

    public void addNewEntryLongMem(@Nullable Entity reason, @NotNull Level level, @NotNull BlockPos blockPos, float progressInc) {
        final ZPEventBus_World.ZombieMiningLongMemAddEntryEvent cancellable = new ZPEventBus_World.ZombieMiningLongMemAddEntryEvent(reason, level, blockPos, progressInc);
        ZP_EventsManager.pushEvent(cancellable);
        if (cancellable.isCancelled()) {
            return;
        }
        this.addNewEntry(level, blockPos, cancellable.getProgressInc(), ZPZombieConfig.TIME_TO_CLEAR_SHARED_ZOMBIE_MINING_LONG_MEM.getVar());
    }

    private void addNewEntry(@NotNull Level level, @NotNull BlockPos blockPos, float progressInc, int memTicks) {
        Vector3i pos = new Vector3i(blockPos.getX(), blockPos.getY(), blockPos.getZ());
        BlockMemory blockMemory = this.memory.get(new Vector3i(blockPos.getX(), blockPos.getY(), blockPos.getZ()));
        final BlockState blockState = level.getBlockState(blockPos);
        {
            if (ZPGlobalBlocksDestroyMemory.blockBlackListToBreak == null) {
                ZPGlobalBlocksDestroyMemory.blockBlackListToBreak = Arrays.stream(ZPWorldConfig.GLOBAL_BLOCK_DAMAGE_MEMORY_BLACKLIST.getVar().split(";")).toList();
            }
            ResourceLocation id = ForgeRegistries.BLOCKS.getKey(blockState.getBlock());
            if (id == null || ZPGlobalBlocksDestroyMemory.blockBlackListToBreak.stream().anyMatch(e -> e.equals(id.toString()))) {
                return;
            }
        }
        if (blockState.getDestroySpeed(level, blockPos) < 0) {
            return;
        }
        if (blockMemory == null) {
            level.destroyBlockProgress(this.getFakeId(pos), blockPos, this.getVisualProgress(progressInc, this.getBlockHardness(level, blockState, blockPos)));
            blockMemory = new BlockMemory(level.getBlockState(blockPos), pos, level.getGameTime(), 0.0f, memTicks);
            this.memory.put(pos, blockMemory);
        }
        blockMemory.timeStamp = level.getGameTime();
        blockMemory.progress += progressInc;
    }

    private int getBlockHardness(@NotNull Level level, @NotNull BlockState blockState, @NotNull BlockPos blockPos) {
        float coefficient = ZPZombieConfig.ZOMBIE_MINING_BLOCK_HARDNESS_GROWTH_RATE.getVar();
        if (level.getDifficulty() == Difficulty.HARD) {
            coefficient -= 0.001f;
        } else if (level.getDifficulty() == Difficulty.EASY) {
            coefficient += 0.001f;
        }
        final float maxHardness = ZPZombieConfig.ZOMBIE_MINING_MAX_BLOCK_HARDNESS.getVar();
        final double hardness = Math.min(blockState.getDestroySpeed(level, blockPos), ZPZombieConfig.ZOMBIE_MINING_BLOCK_HARDNESS_LIMIT.getVar());
        if (coefficient <= 0.0f) {
            return (int) (maxHardness * hardness / ZPZombieConfig.ZOMBIE_MINING_BLOCK_HARDNESS_LIMIT.getVar());
        }
        return (int) (maxHardness * ((1.0 - Math.exp(-coefficient * hardness)) / (1.0 - Math.exp(-coefficient * ZPZombieConfig.ZOMBIE_MINING_BLOCK_HARDNESS_LIMIT.getVar()))));
    }

    public void resetTicks(@NotNull Level level, @NotNull Vector3i pos) {
        if (this.memory.containsKey(pos)) {
            BlockMemory memory1 = this.memory.get(pos);
            memory1.timeStamp = level.getGameTime();
        }
    }

    public float getBlockProgressFromMemOrNegative(@NotNull Vector3i pos) {
        if (this.memory.containsKey(pos)) {
            return this.memory.get(pos).progress;
        }
        return -1.0f;
    }

    protected int getFakeId(@NotNull Vector3i vector3i) {
        return -vector3i.hashCode();
    }

    private int getVisualProgress(float timeSpent, float totalTime) {
        float ratio = timeSpent / totalTime;
        return Mth.clamp((int) (ratio * 10.0f), 0, 9);
    }

    public void refreshMemory(@NotNull Level level) {
        Iterator<Map.Entry<Vector3i, BlockMemory>> iterator = this.memory.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<Vector3i, BlockMemory> entry = iterator.next();
            final BlockPos blockPos = new BlockPos(entry.getValue().blockPos.x, entry.getValue().blockPos.y, entry.getValue().blockPos.z);
            if ((level.getGameTime() - entry.getValue().timeStamp) > entry.getValue().getMemTicks()) {
                level.destroyBlockProgress(this.getFakeId(entry.getKey()), blockPos, -1);
                iterator.remove();
                continue;
            }
            final BlockState blockState = level.getBlockState(blockPos);
            final float blockHardness = this.getBlockHardness(level, blockState, blockPos); //* ZPZombieConfig.ZOMBIE_MINING_BLOCK_HARDNESS_MULTIPLIER.getVar();
            final int visualProgress = this.getVisualProgress(entry.getValue().progress, blockHardness);
            {
                if (level.getGameTime() % 60 == 0 || entry.getValue().getPrevVisualProgress() != visualProgress) {
                    level.destroyBlockProgress(this.getFakeId(entry.getKey()), blockPos, visualProgress);
                }
                entry.getValue().setPrevVisualProgress(visualProgress);
            }
            if (entry.getValue().blockState.getBlock() != blockState.getBlock()) {
                level.destroyBlockProgress(this.getFakeId(entry.getKey()), blockPos, -1);
                iterator.remove();
                continue;
            }
            if (entry.getValue().progress >= blockHardness) {
                level.destroyBlockProgress(this.getFakeId(entry.getKey()), blockPos, -1);
                level.destroyBlock(blockPos, false);
                iterator.remove();
            }
        }
    }

    public static class BlockMemory {
        private final @NotNull BlockState blockState;
        private final @NotNull Vector3i blockPos;
        private long timeStamp;
        private float progress;
        private final int memTicks;
        private int prevVisualProgress;

        public BlockMemory(@NotNull BlockState blockState, @NotNull Vector3i blockPos, long timeStamp, float progress, int memTicks) {
            this.blockState = blockState;
            this.blockPos = blockPos;
            this.timeStamp = timeStamp;
            this.progress = progress;
            this.memTicks = memTicks;
            this.prevVisualProgress = 0;
        }

        public int getPrevVisualProgress() {
            return this.prevVisualProgress;
        }

        public BlockMemory setPrevVisualProgress(int prevVisualProgress) {
            this.prevVisualProgress = prevVisualProgress;
            return this;
        }

        public @NotNull BlockState getBlockState() {
            return this.blockState;
        }

        public @NotNull Vector3i getBlockPos() {
            return this.blockPos;
        }

        public long getTimeStamp() {
            return this.timeStamp;
        }

        public float getProgress() {
            return this.progress;
        }

        public int getMemTicks() {
            return this.memTicks;
        }
    }
}
