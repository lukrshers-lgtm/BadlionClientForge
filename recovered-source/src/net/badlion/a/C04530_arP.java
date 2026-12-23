/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04207_alK;
import net.badlion.a.C04529_arO;
import net.badlion.a.RenderDirection;

class C04530_arP {
    static final /* synthetic */ int[] btI;
    static final /* synthetic */ int[] aND;
    static final /* synthetic */ int[] bUy;

    static {
        bUy = new int[C04529_arO.N05738_a.values().length];
        try {
            C04530_arP.bUy[C04529_arO.N05738_a.UP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04530_arP.bUy[C04529_arO.N05738_a.DOWN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04530_arP.bUy[C04529_arO.N05738_a.LEFT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04530_arP.bUy[C04529_arO.N05738_a.RIGHT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aND = new int[RenderDirection.values().length];
        try {
            C04530_arP.aND[RenderDirection.NORTH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04530_arP.aND[RenderDirection.SOUTH.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04530_arP.aND[RenderDirection.EAST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04530_arP.aND[RenderDirection.WEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        btI = new int[C04207_alK.values().length];
        try {
            C04530_arP.btI[C04207_alK.NORTH_WEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04530_arP.btI[C04207_alK.NORTH_EAST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04530_arP.btI[C04207_alK.SOUTH_WEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04530_arP.btI[C04207_alK.SOUTH_EAST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

