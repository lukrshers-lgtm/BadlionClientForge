/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03071_aHX;
import net.badlion.a.C05125_db;
import net.badlion.a.C05745_pL;
import net.badlion.a.C05754_pU;

class C05753_pT
implements C01343_At.N02094_a {
    final /* synthetic */ C03071_aHX KN;
    final /* synthetic */ C05745_pL KM;

    C05753_pT(C05745_pL c05745_pL, C03071_aHX c03071_aHX) {
        this.KM = c05745_pL;
        this.KN = c03071_aHX;
    }

    @Override
    public void onClick() {
        C05125_db.jp.l(new C05754_pU(this));
    }
}

