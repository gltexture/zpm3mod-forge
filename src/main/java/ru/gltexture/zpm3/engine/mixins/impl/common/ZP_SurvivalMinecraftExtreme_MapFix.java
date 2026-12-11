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

package ru.gltexture.zpm3.engine.mixins.impl.common;

import com.mojang.serialization.Dynamic;
import net.minecraft.util.datafix.fixes.BlockStateData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.gltexture.zpm3.engine.mixins.ext.ZPMapFixTable_SurvivalEX;

@Mixin(BlockStateData.class)
public abstract class ZP_SurvivalMinecraftExtreme_MapFix {
    @Accessor("MAP")
    static com.mojang.serialization.Dynamic<?>[] get() {
        throw new AssertionError();
    }

    @Inject(method = "getTag", at = @At("HEAD"), cancellable = true)
    private static void getTag(int pId, CallbackInfoReturnable<Dynamic<?>> cir) {
        if (ZPMapFixTable_SurvivalEX.TABLE.containsKey(pId)) {
            cir.setReturnValue(BlockStateData.parse(ZPMapFixTable_SurvivalEX.TABLE.get(pId)));
        }
    }
}