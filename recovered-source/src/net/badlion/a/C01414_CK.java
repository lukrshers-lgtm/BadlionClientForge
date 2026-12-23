/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01413_CJ;
import net.badlion.a.C02961_aFT;
import net.badlion.a.C03786_adN;
import net.badlion.a.C05125_db;

class C01414_CK
implements C03786_adN<Void> {
    final /* synthetic */ String abs;
    final /* synthetic */ C02961_aFT Dl;
    final /* synthetic */ C01413_CJ abt;

    C01414_CK(C01413_CJ c01413_CJ, String string, C02961_aFT c02961_aFT) {
        this.abt = c01413_CJ;
        this.abs = string;
        this.Dl = c02961_aFT;
    }

    public void b(Void void_) {
        C05125_db.jl.d(C01413_CJ.a(this.abt), this.abs, true);
        this.Dl.bxk().put(this.abs, C01413_CJ.a(this.abt));
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.b((Void)object);
    }
}

