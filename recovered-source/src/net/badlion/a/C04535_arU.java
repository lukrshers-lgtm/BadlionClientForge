/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04207_alK;
import net.badlion.a.RenderDirection;

class C04535_arU {
    static final /* synthetic */ int[] btI;
    static final /* synthetic */ int[] aND;

    static {
        aND = new int[RenderDirection.values().length];
        try {
            C04535_arU.aND[RenderDirection.NORTH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04535_arU.aND[RenderDirection.SOUTH.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04535_arU.aND[RenderDirection.WEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04535_arU.aND[RenderDirection.EAST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        btI = new int[C04207_alK.values().length];
        try {
            C04535_arU.btI[C04207_alK.NORTH_WEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04535_arU.btI[C04207_alK.NORTH_EAST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04535_arU.btI[C04207_alK.SOUTH_WEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04535_arU.btI[C04207_alK.SOUTH_EAST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

