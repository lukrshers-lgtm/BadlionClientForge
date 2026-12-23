/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06647_aY;
import net.badlion.clientcommon.mods.render.C06802_dq;

class C06698_bW {
    static final /* synthetic */ int[] VR;
    static final /* synthetic */ int[] VS;

    static {
        VS = new int[C06802_dq.values().length];
        try {
            C06698_bW.VS[C06802_dq.TOP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06698_bW.VS[C06802_dq.MIDDLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06698_bW.VS[C06802_dq.BOTTOM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        VR = new int[C06647_aY.values().length];
        try {
            C06698_bW.VR[C06647_aY.LEFT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06698_bW.VR[C06647_aY.CENTER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06698_bW.VR[C06647_aY.RIGHT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

