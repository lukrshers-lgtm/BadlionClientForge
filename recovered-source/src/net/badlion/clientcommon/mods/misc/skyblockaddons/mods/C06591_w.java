/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06590_v;

class C06591_w {
    static final /* synthetic */ int[] bGX;

    static {
        bGX = new int[C06590_v.N08099_a.values().length];
        try {
            C06591_w.bGX[C06590_v.N08099_a.LOWEST_BIN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06591_w.bGX[C06590_v.N08099_a.AVERAGE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

