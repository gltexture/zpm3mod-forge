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

package ru.gltexture.zpm3.engine.core.config.builtin;

import ru.gltexture.zpm3.engine.core.config.ZPConfigConstantsClass;
import ru.gltexture.zpm3.engine.core.config.vars.*;

public class ZPZombieConfig implements ZPConfigConstantsClass {
    @ZPVarDefinition(description = "Black list of blocks, that cannot be mined by zombie. Example: \"minecraft\\:grass;minecraft\\:stone\".")
    public static final ZPConfig_STRING ZOMBIE_BLOCK_MINING_BLACKLIST =
            new ZPConfig_STRING("");

    @ZPVarDefinition(description = "Allows zombie to spawn on day time, via the chance random.")
    public static final ZPConfig_FLOAT ZOMBIE_SPAWN_ON_DAY_TIME_CHANCE =
            new ZPConfig_FLOAT(0.02f);

    @ZPVarDefinition(description = "Reduces brightness sensitivity for zombie's spawn calculation.")
    public static final ZPConfig_INT ZOMBIE_BRIGHTNESS_SPAWN_SENSITIVITY_REDUCE =
            new ZPConfig_INT(1);

    @ZPVarDefinition(description = "Defines swap threshold percentage when end zombies targeting player is reached.")
    public static final ZPConfig_FLOAT CLOSEST_ZOMBIE_SWAP_TARGET_PERCENTAGE =
            new ZPConfig_FLOAT(0.05f);

    @ZPVarDefinition(description = "Maximum radius within which a zombie can call other zombies for assistance.")
    public static final ZPConfig_FLOAT MAX_RADIUS_ZOMBIE_CAN_CALL_FOR_HELP =
            new ZPConfig_FLOAT(16.0f);

    @ZPVarDefinition(description = "Maximum number of zombies targeting a single player.")
    public static final ZPConfig_INT MAX_ZOMBIES_TARGETED_ON_PLAYER =
            new ZPConfig_INT(64);

    @ZPVarDefinition(description = "Maximum number of zombies a zombie can call for help.")
    public static final ZPConfig_INT MAX_ENTITIES_ZOMBIE_CAN_CALL_TO_HELP =
            new ZPConfig_INT(3);

    @ZPVarDefinition(description = "Increases interval between zombie path updates.")
    public static final ZPConfig_FLOAT ZOMBIE_PATH_UPDATE_COOLDOWN_PUNISHMENT_GRADE =
            new ZPConfig_FLOAT(1.5f);

    @ZPVarDefinition(description = "Infection duration in ticks applied by zombie attack.")
    public static final ZPConfig_INT ZOMBIE_PLAGUE_VIRUS_EFFECT_TIME_TICKS =
            new ZPConfig_INT(20 * (20 * 60));

    @ZPVarDefinition(description = "Multiplier for firearm bullet damage on zombies.")
    public static final ZPConfig_FLOAT ZOMBIE_BULLET_DAMAGE_MULTIPLIER =
            new ZPConfig_FLOAT(2.25f);

    @ZPVarDefinition(description = "Global zombie melee attack reach multiplier.")
    public static final ZPConfig_FLOAT ZOMBIE_ATTACK_RANGE_MULTIPLIER =
            new ZPConfig_FLOAT(1.0f);

    @ZPVarDefinition(description = "Dog zombie melee attack reach multiplier.")
    public static final ZPConfig_FLOAT ZOMBIE_DOG_ATTACK_RANGE_MULTIPLIER =
            new ZPConfig_FLOAT(0.5f);

    @ZPVarDefinition(description = "Chance multiplier for negative effects applied by zombies.")
    public static final ZPConfig_FLOAT ZOMBIE_APPLY_NEGATIVE_EFFECT_ON_ENTITY_CHANCE_MULTIPLIER =
            new ZPConfig_FLOAT(1.0f);

    @ZPVarDefinition(description = "Global zombie block mining speed multiplier.")
    public static final ZPConfig_FLOAT ZOMBIE_MINING_SPEED_MULTIPLIER =
            new ZPConfig_FLOAT(1.0f);

    @ZPVarDefinition(description = "Chance multiplier for zombie throwing objects.")
    public static final ZPConfig_FLOAT ZOMBIE_THROW_A_GIFT_CHANCE_MULTIPLIER =
            new ZPConfig_FLOAT(1.0f);

    @ZPVarDefinition(description = "Global zombie end health multiplier.")
    public static final ZPConfig_FLOAT ZOMBIE_MAX_HEALTH_MULTIPLIER =
            new ZPConfig_FLOAT(1.0f);

    @ZPVarDefinition(description = "Global zombie movement speed multiplier.")
    public static final ZPConfig_FLOAT ZOMBIE_MOVEMENT_SPEED_MULTIPLIER =
            new ZPConfig_FLOAT(1.0f);

    @ZPVarDefinition(description = "Global zombie attack damage multiplier.")
    public static final ZPConfig_FLOAT ZOMBIE_ATTACK_DAMAGE_MULTIPLIER =
            new ZPConfig_FLOAT(1.0f);

    @ZPVarDefinition(description = "Chance multiplier for plague effect on hit.")
    public static final ZPConfig_FLOAT ZOMBIE_PLAGUE_EFFECT_CHANCE_MULTIPLIER =
            new ZPConfig_FLOAT(1.0f);

    @ZPVarDefinition(description = "Max follow range of zombies.")
    public static final ZPConfig_FLOAT ZOMBIE_FOLLOW_RANGE =
            new ZPConfig_FLOAT(48.0f);

    @ZPVarDefinition(description = "Angry persistence time in ticks.")
    public static final ZPConfig_INT ZOMBIE_MAX_ANGRY_PERSISTENCE_TICKS =
            new ZPConfig_INT(2400);

    @ZPVarDefinition(description = "Stop despawn if zombie has loot.")
    public static final ZPConfig_BOOL ZOMBIE_STOP_DESPAWNING_IF_HAS_IMPORTANT_LOOT =
            new ZPConfig_BOOL(true);

    @ZPVarDefinition(description = "X-ray look distance multiplier.")
    public static final ZPConfig_FLOAT ZOMBIE_XRAY_VISION_DIST_MULTIPLIER =
            new ZPConfig_FLOAT(1.0f);

    @ZPVarDefinition(description = "Enable zombie X-ray target tracing.")
    public static final ZPConfig_BOOL ZOMBIE_XRAY_VISION =
            new ZPConfig_BOOL(true);

    @ZPVarDefinition(description = "Allow zombies to pick up loot.")
    public static final ZPConfig_BOOL ZOMBIE_CAN_PICK_UP_LOOT =
            new ZPConfig_BOOL(true);

    @ZPVarDefinition(description = "Zombie eating time in ticks.")
    public static final ZPConfig_INT ZOMBIE_EATING_TIME =
            new ZPConfig_INT(360);

    @ZPVarDefinition(description = "Throw cooldown multiplier.")
    public static final ZPConfig_FLOAT ZOMBIE_THROW_A_GIFT_TRY_COOLDOWN_MULTIPLIER =
            new ZPConfig_FLOAT(1.0f);

    @ZPVarDefinition(description = "Maximum mining height.")
    public static final ZPConfig_FLOAT ZOMBIE_MAX_MINING_HEIGHT =
            new ZPConfig_FLOAT(256.0f);

    @ZPVarDefinition(description = "Minimum mining height.")
    public static final ZPConfig_FLOAT ZOMBIE_MIN_MINING_HEIGHT =
            new ZPConfig_FLOAT(-256.0f);

    @ZPVarDefinition(description = "Max zombies per chunk.")
    public static final ZPConfig_INT MAX_ZOMBIES_SPAWN_IN_CHUNK =
            new ZPConfig_INT(136);

    @ZPVarDefinition(description = "Maximum effective block hardness for zombie mining. Defines A in the formula H(x) = A * (1 - exp(-k * x)) / (1 - exp(-k * L)). Blocks with original hardness equal to or greater than L reach this maximum.")
    public static final ZPConfig_FLOAT ZOMBIE_MINING_MAX_BLOCK_HARDNESS =
            new ZPConfig_FLOAT(25200.0f);

    @ZPVarDefinition(description = "Base block hardness growth rate for zombie mining. Defines k in the formula H(x) = A * (1 - exp(-k * x)) / (1 - exp(-k * L)). Higher values increase effective hardness for intermediate blocks. Reduced by 0.001 on Hard difficulty and increased by 0.001 on Easy. If the adjusted value is zero or negative, linear scaling is used: H(x) = A * x / L.")
    public static final ZPConfig_FLOAT ZOMBIE_MINING_BLOCK_HARDNESS_GROWTH_RATE =
            new ZPConfig_FLOAT(0.004f);

    @ZPVarDefinition(description = "Original block hardness limit for zombie mining. Defines L in the hardness formula. The original block hardness x is capped at this value before scaling. Blocks at or above this limit have the same maximum effective hardness. Must be greater than zero.")
    public static final ZPConfig_FLOAT ZOMBIE_MINING_BLOCK_HARDNESS_LIMIT =
            new ZPConfig_FLOAT(256.0f);

    @ZPVarDefinition(description = "Use shared zombie mining memory.")
    public static final ZPConfig_BOOL USE_ZOMBIE_MINING_SHARED_GLOBAL_MEM =
            new ZPConfig_BOOL(true);

    @ZPVarDefinition(description = "Short memory clear time.")
    public static final ZPConfig_INT TIME_TO_CLEAR_SHARED_ZOMBIE_MINING_SHORT_MEM =
            new ZPConfig_INT(12000);

    @ZPVarDefinition(description = "Long memory clear time.")
    public static final ZPConfig_INT TIME_TO_CLEAR_SHARED_ZOMBIE_MINING_LONG_MEM =
            new ZPConfig_INT(24000);

    @ZPVarDefinition(description = "Zombie hand mining reach.")
    public static final ZPConfig_FLOAT ZOMBIE_HANDS_LENGTH_FOR_MINING =
            new ZPConfig_FLOAT(2.0f);

    @ZPVarDefinition(description = "Common zombie textures count.")
    public static final ZPConfig_INT TOTAL_COMMON_ZOMBIE_TEXTURES =
            new ZPConfig_INT(353);

    @ZPVarDefinition(description = "Dog zombie textures count.")
    public static final ZPConfig_INT TOTAL_DOG_ZOMBIE_TEXTURES =
            new ZPConfig_INT(4);

    @ZPVarDefinition(description = "Miner zombie textures count.")
    public static final ZPConfig_INT TOTAL_MINER_ZOMBIE_TEXTURES =
            new ZPConfig_INT(6);

    @ZPVarDefinition(description = "Path update algorithm (0 = Vanilla, 1 = Rewritten).")
    public static final ZPConfig_INT ZP_PATH_UPDATER_ALG =
            new ZPConfig_INT(1, 0, 1);
}