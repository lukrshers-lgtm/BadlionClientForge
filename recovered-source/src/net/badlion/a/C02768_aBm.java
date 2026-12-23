/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.RenderDirection;

class C02768_aBm {
    static final /* synthetic */ int[] aND;

    static {
        aND = new int[RenderDirection.values().length];
        try {
            C02768_aBm.aND[RenderDirection.WEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02768_aBm.aND[RenderDirection.NORTH.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02768_aBm.aND[RenderDirection.EAST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02768_aBm.aND[RenderDirection.UP.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02768_aBm.aND[RenderDirection.DOWN.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

