/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05270_gN;

public class C02176_Qe
extends C02117_PY {
    private final C05270_gN aHu;

    public C02176_Qe(C05270_gN c05270_gN, C02172_Qa c02172_Qa, C02108_PP.N02956_a n02956_a) {
        super(c02172_Qa, n02956_a.width, n02956_a.height);
        this.aHu = c05270_gN;
    }

    public void render(int n, int n2) {
        int n3 = this.getWidth();
        int n4 = this.getHeight();
        int n5 = this.Tv().aL(n3, n);
        int n6 = this.Tv().aM(n4, n2);
        C05125_db.iW.aea();
        C05265_gI.a(n5, n6, n3, n4, 0.0f, 0.0f, 0.0f, 0.0f, C02797_aCO.afV, true, false, null, this.aHu.nz(), 0.0f, 0.0f, 1.0f, 1.0f);
    }
}

