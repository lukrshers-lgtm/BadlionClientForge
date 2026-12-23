/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.mousestrokes;

import net.badlion.clientcommon.mods.render.mousestrokes.MouseStrokes;

class C06821_b {
    static final /* synthetic */ int[] ckM;

    static {
        ckM = new int[MouseStrokes.DotType.values().length];
        try {
            C06821_b.ckM[MouseStrokes.DotType.DOT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06821_b.ckM[MouseStrokes.DotType.SNAKE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

