/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C05284_gb;
import net.badlion.clientcommon.mods.render.C06709_bh;

class C06714_bm {
    static final /* synthetic */ int[] ccc;
    static final /* synthetic */ int[] bEP;

    static {
        bEP = new int[C05284_gb.values().length];
        try {
            C06714_bm.bEP[C05284_gb.TEXT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06714_bm.bEP[C05284_gb.GRAPHICS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        ccc = new int[C06709_bh.N08239_a.values().length];
        try {
            C06714_bm.ccc[C06709_bh.N08239_a.PERCENT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06714_bm.ccc[C06709_bh.N08239_a.TOTAL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

