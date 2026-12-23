/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C02797_aCO;

public class C01553_Er
extends C01325_Ab<C01553_Er> {
    public C01553_Er(String string, String string2, String string3) {
        this(string, string2, string3, null);
    }

    public C01553_Er(String string, String string2, String string3, C02797_aCO c02797_aCO) {
        C01328_Ae c01328_Ae = (C01328_Ae)((C01328_Ae)((C01328_Ae)new C01328_Ae(string2).bT("hover-tooltip-icon")).bT(string + "-icon")).y(((C01730_II)((C01730_II)((C01731_IJ)((C01731_IJ)new C01730_II(string3, new String[0]).bT("hover-tooltip-text")).bT(string + "-text")).a(C01731_IJ.N02504_a.DOWN)).cF(true)).cB(true));
        this.y(c01328_Ae);
        if (c02797_aCO != null) {
            c01328_Ae.a(c02797_aCO);
        }
    }
}

