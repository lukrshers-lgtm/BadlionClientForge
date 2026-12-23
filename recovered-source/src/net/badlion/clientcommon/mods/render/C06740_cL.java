/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C05284_gb;
import net.badlion.clientcommon.mods.render.C06738_cJ;

class C06740_cL {
    static final /* synthetic */ int[] cex;
    static final /* synthetic */ int[] bEP;

    static {
        bEP = new int[C05284_gb.values().length];
        try {
            C06740_cL.bEP[C05284_gb.TEXT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06740_cL.bEP[C05284_gb.GRAPHICS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cex = new int[C06738_cJ.N08270_a.values().length];
        try {
            C06740_cL.cex[C06738_cJ.N08270_a.ICON.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06740_cL.cex[C06738_cJ.N08270_a.TEXT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

