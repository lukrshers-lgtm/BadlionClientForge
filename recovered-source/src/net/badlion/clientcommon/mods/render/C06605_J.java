/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06604_I;

class C06605_J {
    static final /* synthetic */ int[] cau;

    static {
        cau = new int[C06604_I.N08120_b.values().length];
        try {
            C06605_J.cau[C06604_I.N08120_b.UNLOADED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06605_J.cau[C06604_I.N08120_b.LOADING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06605_J.cau[C06604_I.N08120_b.ERROR.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06605_J.cau[C06604_I.N08120_b.LOADED.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

