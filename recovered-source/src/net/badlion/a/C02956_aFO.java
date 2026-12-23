/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.RenderDirection;

class C02956_aFO {
    static final /* synthetic */ int[] aND;
    static final /* synthetic */ int[] czd;

    static {
        czd = new int[RenderDirection.N03429_a.values().length];
        try {
            C02956_aFO.czd[RenderDirection.N03429_a.X.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02956_aFO.czd[RenderDirection.N03429_a.Y.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02956_aFO.czd[RenderDirection.N03429_a.Z.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aND = new int[RenderDirection.values().length];
        try {
            C02956_aFO.aND[RenderDirection.UP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02956_aFO.aND[RenderDirection.DOWN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02956_aFO.aND[RenderDirection.NORTH.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02956_aFO.aND[RenderDirection.EAST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02956_aFO.aND[RenderDirection.SOUTH.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02956_aFO.aND[RenderDirection.WEST.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

