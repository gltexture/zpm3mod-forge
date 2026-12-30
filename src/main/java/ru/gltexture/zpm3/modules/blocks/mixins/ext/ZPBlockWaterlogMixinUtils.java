package ru.gltexture.zpm3.modules.blocks.mixins.ext;

import net.minecraft.world.level.block.Block;

public final class ZPBlockWaterlogMixinUtils {
    private ZPBlockWaterlogMixinUtils() {}

    public static boolean isVanillaBlock(Block block) {
        return block.getClass().getPackageName().startsWith("net.minecraft.");
    }
}