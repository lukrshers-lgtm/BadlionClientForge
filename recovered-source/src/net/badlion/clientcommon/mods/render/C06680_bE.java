/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C05284_gb;
import net.badlion.clientcommon.mods.render.C06678_bC;

class C06680_bE {
    static final /* synthetic */ int[] ccJ;
    static final /* synthetic */ int[] bEP;

    static {
        bEP = new int[C05284_gb.values().length];
        try {
            C06680_bE.bEP[C05284_gb.TEXT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06680_bE.bEP[C05284_gb.GRAPHICS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        ccJ = new int[C06678_bC.N08204_a.values().length];
        try {
            C06680_bE.ccJ[C06678_bC.N08204_a.NOT_ON_TARGET.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06680_bE.ccJ[C06678_bC.N08204_a.HAS_NOT_ATTACKED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06680_bE.ccJ[C06678_bC.N08204_a.ATTACKING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

