/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01437_Ch;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03378_aNM;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05455_jn;
import net.badlion.clientcommon.util.C06908_U;

class C05460_js
extends C01437_Ch {
    final /* synthetic */ C03379_aNN BT;
    final /* synthetic */ C05455_jn BR;

    C05460_js(C05455_jn c05455_jn, C03379_aNN c03379_aNN) {
        this.BR = c05455_jn;
        this.BT = c03379_aNN;
    }

    @Override
    public C05270_gN getTexture() {
        return C05272_gP.vL;
    }

    public void d(C02804_aCV c02804_aCV) {
        c02804_aCV.getModColor().d(C02797_aCO.N03726_a.STATIC);
        C03378_aNM c03378_aNM = this.BT.bHM();
        int n = (int)(c03378_aNM.bra() * 255.0f);
        int n2 = (int)(c03378_aNM.brb() * 255.0f);
        int n3 = (int)(c03378_aNM.brc() * 255.0f);
        int n4 = (int)(c03378_aNM.getAlpha() * 255.0f);
        c02804_aCV.getModColor().b(new C06908_U(n, n2, n3, n4));
        c02804_aCV.awr();
        C05125_db.getInstance().eY().P(c02804_aCV);
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.d((C02804_aCV)object);
    }
}

