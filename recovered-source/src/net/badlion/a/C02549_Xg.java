/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.RenderDirection;
import net.badlion.a.RenderDirection$N03431_c;

class C02549_Xg {
    static final /* synthetic */ int[] aND;
    static final /* synthetic */ int[] aNE;

    static {
        aNE = new int[RenderDirection$N03431_c.values().length];
        try {
            C02549_Xg.aNE[RenderDirection$N03431_c.HORIZONTAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02549_Xg.aNE[RenderDirection$N03431_c.VERTICAL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aND = new int[RenderDirection.values().length];
        try {
            C02549_Xg.aND[RenderDirection.NORTH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02549_Xg.aND[RenderDirection.EAST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02549_Xg.aND[RenderDirection.SOUTH.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C02549_Xg.aND[RenderDirection.WEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

