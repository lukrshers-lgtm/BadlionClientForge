/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04548_arh;

class C04549_ari {
    static final /* synthetic */ int[] bSr;

    static {
        bSr = new int[C04548_arh.N05765_b.values().length];
        try {
            C04549_ari.bSr[C04548_arh.N05765_b.BAZAAR_INSTA_SELL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04549_ari.bSr[C04548_arh.N05765_b.BAZAAR_SELL_OFFER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C04549_ari.bSr[C04548_arh.N05765_b.NPC_SELL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

