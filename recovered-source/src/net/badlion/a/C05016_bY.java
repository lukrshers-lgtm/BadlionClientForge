/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;

public class C05016_bY {
    private C05016_bY() {
    }

    public static <T extends Comparable<T>> IProperty<T> a(IBlockState iBlockState, String string) {
        for (IProperty iProperty : iBlockState.getPropertyNames()) {
            if (!iProperty.getName().equals(string)) continue;
            return iProperty;
        }
        return null;
    }

    public static <T> T b(IBlockState iBlockState, String string) {
        IProperty<T> iProperty = C05016_bY.a(iBlockState, string);
        if (iProperty == null) {
            throw new IllegalArgumentException(string + " does not exist in " + iBlockState);
        }
        return iBlockState.getValue(iProperty);
    }

    public static boolean a(IBlockState iBlockState, IBlockState iBlockState2) {
        Block block;
        if (iBlockState == iBlockState2) {
            return true;
        }
        Block block2 = iBlockState.getBlock();
        return block2 == (block = iBlockState2.getBlock()) && block2.getMetaFromState(iBlockState) == block.getMetaFromState(iBlockState2);
    }
}

