/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.BetterFramesConfig;

class C07021_cA {
    static final /* synthetic */ int[] cJB;

    static {
        cJB = new int[BetterFramesConfig.N06442_h.values().length];
        try {
            C07021_cA.cJB[BetterFramesConfig.N06442_h.ABOVE_INVENTORY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C07021_cA.cJB[BetterFramesConfig.N06442_h.UNDER_INVENTORY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C07021_cA.cJB[BetterFramesConfig.N06442_h.BOTTOM_RIGHT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

