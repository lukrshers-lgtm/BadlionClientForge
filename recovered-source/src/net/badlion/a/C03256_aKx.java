/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02043_OD;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C03847_aeV;
import net.badlion.a.C05125_db;

class C03256_aKx
implements Runnable {
    final /* synthetic */ C03847_aeV cKR;
    final /* synthetic */ C03255_aKw cKS;

    C03256_aKx(C03255_aKw c03255_aKw, C03847_aeV c03847_aeV) {
        this.cKS = c03255_aKw;
        this.cKR = c03847_aeV;
    }

    @Override
    public void run() {
        String string = (String)this.cKR.get();
        if (string == null) {
            return;
        }
        String string2 = this.cKS.a(C03255_aKw.a(this.cKS)) + "|" + string;
        C02043_OD c02043_OD = C05125_db.getInstance().fl().Ry();
        c02043_OD.dm(string2);
    }
}

