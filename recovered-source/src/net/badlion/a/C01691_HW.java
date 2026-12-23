/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01688_HT;
import net.badlion.a.C01690_HV;
import net.badlion.a.C01692_HX;
import net.badlion.a.C02712_aAj;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;

class C01691_HW
implements C07049_cx<Boolean> {
    final /* synthetic */ C01690_HV ajY;

    C01691_HW(C01690_HV c01690_HV) {
        this.ajY = c01690_HV;
    }

    public void f(Boolean bl) {
        if (!bl.booleanValue()) {
            return;
        }
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        C02712_aAj c02712_aAj = C01688_HT.c(this.ajY.ajX);
        C02804_aCV c02804_aCV = new C02804_aCV(c02712_aAj.getId(), C03374_aNI.HD_SKIN, null);
        c02807_aCY.a(c02804_aCV, new C01692_HX(this, c02807_aCY), true);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

