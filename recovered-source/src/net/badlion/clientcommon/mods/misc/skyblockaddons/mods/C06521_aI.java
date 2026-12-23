/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06520_aH;

class C06521_aI {
    static final /* synthetic */ int[] bLZ;

    static {
        bLZ = new int[C06520_aH.N08004_a.values().length];
        try {
            C06521_aI.bLZ[C06520_aH.N08004_a.FULL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06521_aI.bLZ[C06520_aH.N08004_a.REDUCED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06521_aI.bLZ[C06520_aH.N08004_a.TINY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

