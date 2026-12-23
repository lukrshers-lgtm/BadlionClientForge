/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06531_ai;

class C06532_aj {
    static final /* synthetic */ int[] aND;
    static final /* synthetic */ int[] bKl;

    static {
        bKl = new int[C06531_ai.N08019_a.values().length];
        try {
            C06532_aj.bKl[C06531_ai.N08019_a.UP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06532_aj.bKl[C06531_ai.N08019_a.DOWN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06532_aj.bKl[C06531_ai.N08019_a.LEFT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06532_aj.bKl[C06531_ai.N08019_a.RIGHT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aND = new int[RenderDirection.values().length];
        try {
            C06532_aj.aND[RenderDirection.NORTH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06532_aj.aND[RenderDirection.EAST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06532_aj.aND[RenderDirection.SOUTH.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06532_aj.aND[RenderDirection.WEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

