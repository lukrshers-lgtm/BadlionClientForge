/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06539_aq;

class C06540_ar {
    static final /* synthetic */ int[] bLa;
    static final /* synthetic */ int[] bLb;
    static final /* synthetic */ int[] aND;

    static {
        aND = new int[RenderDirection.values().length];
        try {
            C06540_ar.aND[RenderDirection.EAST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06540_ar.aND[RenderDirection.WEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06540_ar.aND[RenderDirection.DOWN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06540_ar.aND[RenderDirection.UP.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06540_ar.aND[RenderDirection.NORTH.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06540_ar.aND[RenderDirection.SOUTH.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bLb = new int[C06539_aq.N08030_b.values().length];
        try {
            C06540_ar.bLb[C06539_aq.N08030_b.RED_WOOL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06540_ar.bLb[C06539_aq.N08030_b.GREEN_WOOL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bLa = new int[C06539_aq.N08032_d.values().length];
        try {
            C06540_ar.bLa[C06539_aq.N08032_d.CORRECT_PANES.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06540_ar.bLa[C06539_aq.N08032_d.TIMING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

