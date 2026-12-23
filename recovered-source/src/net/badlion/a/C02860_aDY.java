/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.BetterFramesConfig;

class C02860_aDY {
    static final /* synthetic */ int[] cvU;

    static {
        cvU = new int[BetterFramesConfig.N06437_c.values().length];
        try {
            C02860_aDY.cvU[BetterFramesConfig.N06437_c.RECTANGLE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02860_aDY.cvU[BetterFramesConfig.N06437_c.CURVED_RECTANGLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02860_aDY.cvU[BetterFramesConfig.N06437_c.DYNAMIC_CURVE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

