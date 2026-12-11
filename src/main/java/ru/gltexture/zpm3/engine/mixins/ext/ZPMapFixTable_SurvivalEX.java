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

package ru.gltexture.zpm3.engine.mixins.ext;

import org.spongepowered.asm.mixin.Unique;
import ru.gltexture.zpm3.engine.service.Pair;
import ru.gltexture.zpm3.modules.blocks.init.ZPBlocks;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public abstract class ZPMapFixTable_SurvivalEX {
    public static final Map<Integer, String> TABLE = new HashMap<>();

    static {
        TABLE.put(688, "{Name:'minecraft:stone'}");

        TABLE.put(3440, "{Name:'zpm3:acid_block',Properties:{level:'0'}}");
        TABLE.put(3441, "{Name:'zpm3:acid_block',Properties:{level:'1'}}");
        TABLE.put(3442, "{Name:'zpm3:acid_block',Properties:{level:'2'}}");
        TABLE.put(3443, "{Name:'zpm3:acid_block',Properties:{level:'3'}}");
        TABLE.put(3444, "{Name:'zpm3:acid_block',Properties:{level:'4'}}");
        TABLE.put(3445, "{Name:'zpm3:acid_block',Properties:{level:'5'}}");
        TABLE.put(3446, "{Name:'zpm3:acid_block',Properties:{level:'6'}}");
        TABLE.put(3447, "{Name:'zpm3:acid_block',Properties:{level:'7'}}");
        TABLE.put(3448, "{Name:'zpm3:acid_block',Properties:{level:'8'}}");
        TABLE.put(3449, "{Name:'zpm3:acid_block',Properties:{level:'9'}}");
        TABLE.put(3450, "{Name:'zpm3:acid_block',Properties:{level:'10'}}");
        TABLE.put(3451, "{Name:'zpm3:acid_block',Properties:{level:'11'}}");
        TABLE.put(3452, "{Name:'zpm3:acid_block',Properties:{level:'12'}}");
        TABLE.put(3453, "{Name:'zpm3:acid_block',Properties:{level:'13'}}");
        TABLE.put(3454, "{Name:'zpm3:acid_block',Properties:{level:'14'}}");
        TABLE.put(3455, "{Name:'zpm3:acid_block',Properties:{level:'15'}}");

        TABLE.put(3456, "{Name:'zpm3:acid_block',Properties:{level:'0'}}");
        TABLE.put(3457, "{Name:'zpm3:acid_block',Properties:{level:'1'}}");
        TABLE.put(3458, "{Name:'zpm3:acid_block',Properties:{level:'2'}}");
        TABLE.put(3459, "{Name:'zpm3:acid_block',Properties:{level:'3'}}");
        TABLE.put(3460, "{Name:'zpm3:acid_block',Properties:{level:'4'}}");
        TABLE.put(3461, "{Name:'zpm3:acid_block',Properties:{level:'5'}}");
        TABLE.put(3462, "{Name:'zpm3:acid_block',Properties:{level:'6'}}");
        TABLE.put(3463, "{Name:'zpm3:acid_block',Properties:{level:'7'}}");
        TABLE.put(3464, "{Name:'zpm3:acid_block',Properties:{level:'8'}}");
        TABLE.put(3465, "{Name:'zpm3:acid_block',Properties:{level:'9'}}");
        TABLE.put(3466, "{Name:'zpm3:acid_block',Properties:{level:'10'}}");
        TABLE.put(3467, "{Name:'zpm3:acid_block',Properties:{level:'11'}}");
        TABLE.put(3468, "{Name:'zpm3:acid_block',Properties:{level:'12'}}");
        TABLE.put(3469, "{Name:'zpm3:acid_block',Properties:{level:'13'}}");
        TABLE.put(3470, "{Name:'zpm3:acid_block',Properties:{level:'14'}}");
        TABLE.put(3471, "{Name:'zpm3:acid_block',Properties:{level:'15'}}");

        TABLE.put(3472, "{Name:'zpm3:reactor_block'}");
        TABLE.put(3488, "{Name:'zpm3:lab_block'}");

        TABLE.put(3504, "{Name:'minecraft:air'}");
        TABLE.put(3520, "{Name:'minecraft:air'}");
        for (int blockId = 244; blockId <= 255; blockId++) {
            TABLE.put((blockId << 4), "{Name:'minecraft:air'}");
        }

        for (int meta = 0; meta < 16; meta++) {
            TABLE.put(3536 + meta, "{Name:'zpm3:scrap'}");
        }

        TABLE.put(3552, "{Name:'minecraft:lava',Properties:{level:'0'}}");
        TABLE.put(3553, "{Name:'minecraft:lava',Properties:{level:'1'}}");
        TABLE.put(3554, "{Name:'minecraft:lava',Properties:{level:'2'}}");
        TABLE.put(3555, "{Name:'minecraft:lava',Properties:{level:'3'}}");
        TABLE.put(3556, "{Name:'minecraft:lava',Properties:{level:'4'}}");
        TABLE.put(3557, "{Name:'minecraft:lava',Properties:{level:'5'}}");
        TABLE.put(3558, "{Name:'minecraft:lava',Properties:{level:'6'}}");
        TABLE.put(3559, "{Name:'minecraft:lava',Properties:{level:'7'}}");
        TABLE.put(3560, "{Name:'minecraft:lava',Properties:{level:'8'}}");
        TABLE.put(3561, "{Name:'minecraft:lava',Properties:{level:'9'}}");
        TABLE.put(3562, "{Name:'minecraft:lava',Properties:{level:'10'}}");
        TABLE.put(3563, "{Name:'minecraft:lava',Properties:{level:'11'}}");
        TABLE.put(3564, "{Name:'minecraft:lava',Properties:{level:'12'}}");
        TABLE.put(3565, "{Name:'minecraft:lava',Properties:{level:'13'}}");
        TABLE.put(3566, "{Name:'minecraft:lava',Properties:{level:'14'}}");
        TABLE.put(3567, "{Name:'minecraft:lava',Properties:{level:'15'}}");

        TABLE.put(3568, "{Name:'minecraft:lava',Properties:{level:'0'}}");
        TABLE.put(3569, "{Name:'minecraft:lava',Properties:{level:'1'}}");
        TABLE.put(3570, "{Name:'minecraft:lava',Properties:{level:'2'}}");
        TABLE.put(3571, "{Name:'minecraft:lava',Properties:{level:'3'}}");
        TABLE.put(3572, "{Name:'minecraft:lava',Properties:{level:'4'}}");
        TABLE.put(3573, "{Name:'minecraft:lava',Properties:{level:'5'}}");
        TABLE.put(3574, "{Name:'minecraft:lava',Properties:{level:'6'}}");
        TABLE.put(3575, "{Name:'minecraft:lava',Properties:{level:'7'}}");
        TABLE.put(3576, "{Name:'minecraft:lava',Properties:{level:'8'}}");
        TABLE.put(3577, "{Name:'minecraft:lava',Properties:{level:'9'}}");
        TABLE.put(3578, "{Name:'minecraft:lava',Properties:{level:'10'}}");
        TABLE.put(3579, "{Name:'minecraft:lava',Properties:{level:'11'}}");
        TABLE.put(3580, "{Name:'minecraft:lava',Properties:{level:'12'}}");
        TABLE.put(3581, "{Name:'minecraft:lava',Properties:{level:'13'}}");
        TABLE.put(3582, "{Name:'minecraft:lava',Properties:{level:'14'}}");
        TABLE.put(3583, "{Name:'minecraft:lava',Properties:{level:'15'}}");

        TABLE.put(3584, "{Name:'zpm3:inf_fire_cobblestone'}");
        TABLE.put(3600, "{Name:'zpm3:barbared_wire'}");
        TABLE.put(3616, "{Name:'zpm3:uranium'}");
        TABLE.put(3632, "{Name:'zpm3:block_lamp'}");
        TABLE.put(3648, "{Name:'zpm3:asphalt'}");
        TABLE.put(3664, "{Name:'zpm3:asphalt_slab'}");
        TABLE.put(3680, "{Name:'minecraft:air'}");
        TABLE.put(3696, "{Name:'minecraft:air'}");

        TABLE.put(3744, "{Name:'zpm3:torch2'}");
        TABLE.put(3745, "{Name:'zpm3:torch2_wall',Properties:{facing:'east'}}");
        TABLE.put(3746, "{Name:'zpm3:torch2_wall',Properties:{facing:'west'}}");
        TABLE.put(3747, "{Name:'zpm3:torch2_wall',Properties:{facing:'south'}}");
        TABLE.put(3748, "{Name:'zpm3:torch2_wall',Properties:{facing:'north'}}");
        TABLE.put(3749, "{Name:'zpm3:torch2'}");

        TABLE.put(3760, "{Name:'zpm3:torch3'}");
        TABLE.put(3761, "{Name:'zpm3:torch3_wall',Properties:{facing:'east'}}");
        TABLE.put(3762, "{Name:'zpm3:torch3_wall',Properties:{facing:'west'}}");
        TABLE.put(3763, "{Name:'zpm3:torch3_wall',Properties:{facing:'south'}}");
        TABLE.put(3764, "{Name:'zpm3:torch3_wall',Properties:{facing:'north'}}");
        TABLE.put(3765, "{Name:'zpm3:torch3'}");

        TABLE.put(3776, "{Name:'zpm3:torch4'}");
        TABLE.put(3777, "{Name:'zpm3:torch4_wall',Properties:{facing:'east'}}");
        TABLE.put(3778, "{Name:'zpm3:torch4_wall',Properties:{facing:'west'}}");
        TABLE.put(3779, "{Name:'zpm3:torch4_wall',Properties:{facing:'south'}}");
        TABLE.put(3780, "{Name:'zpm3:torch4_wall',Properties:{facing:'north'}}");
        TABLE.put(3781, "{Name:'zpm3:torch4'}");

        TABLE.put(3792, "{Name:'zpm3:torch5'}");
        TABLE.put(3793, "{Name:'zpm3:torch5_wall',Properties:{facing:'east'}}");
        TABLE.put(3794, "{Name:'zpm3:torch5_wall',Properties:{facing:'west'}}");
        TABLE.put(3795, "{Name:'zpm3:torch5_wall',Properties:{facing:'south'}}");
        TABLE.put(3796, "{Name:'zpm3:torch5_wall',Properties:{facing:'north'}}");
        TABLE.put(3797, "{Name:'zpm3:torch5'}");

        TABLE.put(3808, "{Name:'zpm3:wall_lamp'}");
        TABLE.put(3809, "{Name:'zpm3:wall_lamp_wall',Properties:{facing:'east'}}");
        TABLE.put(3810, "{Name:'zpm3:wall_lamp_wall',Properties:{facing:'west'}}");
        TABLE.put(3811, "{Name:'zpm3:wall_lamp_wall',Properties:{facing:'south'}}");
        TABLE.put(3812, "{Name:'zpm3:wall_lamp_wall',Properties:{facing:'north'}}");
        TABLE.put(3813, "{Name:'zpm3:wall_lamp'}");

        TABLE.put(3712, "{Name:'minecraft:stone_pressure_plate',Properties:{powered:'false'}}");
        TABLE.put(3713, "{Name:'minecraft:stone_pressure_plate',Properties:{powered:'true'}}");

        TABLE.put(3728, "{Name:'minecraft:oak_pressure_plate',Properties:{powered:'false'}}");
        TABLE.put(3729, "{Name:'minecraft:oak_pressure_plate',Properties:{powered:'true'}}");

        TABLE.put(3824, "{Name:'zpm3:concrete_fence',Properties:{facing:'up'}}");
        TABLE.put(3825, "{Name:'zpm3:concrete_fence',Properties:{facing:'up'}}");
        TABLE.put(3826, "{Name:'zpm3:concrete_fence',Properties:{facing:'north'}}");
        TABLE.put(3827, "{Name:'zpm3:concrete_fence',Properties:{facing:'south'}}");
        TABLE.put(3828, "{Name:'zpm3:concrete_fence',Properties:{facing:'west'}}");
        TABLE.put(3829, "{Name:'zpm3:concrete_fence',Properties:{facing:'east'}}");

        TABLE.put(3840, "{Name:'zpm3:concrete_fence',Properties:{facing:'up'}}");
        TABLE.put(3841, "{Name:'zpm3:concrete_fence',Properties:{facing:'up'}}");
        TABLE.put(3842, "{Name:'zpm3:concrete_fence',Properties:{facing:'north'}}");
        TABLE.put(3843, "{Name:'zpm3:concrete_fence',Properties:{facing:'south'}}");
        TABLE.put(3844, "{Name:'zpm3:concrete_fence',Properties:{facing:'west'}}");
        TABLE.put(3845, "{Name:'zpm3:concrete_fence',Properties:{facing:'east'}}");

        TABLE.put(3856, "{Name:'minecraft:light_gray_concrete'}");
        TABLE.put(3872, "{Name:'minecraft:light_gray_concrete'}");
        TABLE.put(3888, "{Name:'minecraft:light_gray_concrete'}");
    }
}
