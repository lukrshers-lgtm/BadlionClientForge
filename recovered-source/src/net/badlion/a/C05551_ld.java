/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02565_Xw;
import net.badlion.a.C05105_dH;

class C05551_ld {
    static final /* synthetic */ int[] DA;
    static final /* synthetic */ int[] DB;

    static {
        DB = new int[C02565_Xw.N03455_a.values().length];
        try {
            C05551_ld.DB[C02565_Xw.N03455_a.KEY_UP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C05551_ld.DB[C02565_Xw.N03455_a.KEY_DOWN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C05551_ld.DB[C02565_Xw.N03455_a.KEY_LEFT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C05551_ld.DB[C02565_Xw.N03455_a.KEY_RIGHT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        DA = new int[C05105_dH.N06446_a.values().length];
        try {
            C05551_ld.DA[C05105_dH.N06446_a.TRANSPARENT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C05551_ld.DA[C05105_dH.N06446_a.DARK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C05551_ld.DA[C05105_dH.N06446_a.LIGHT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

