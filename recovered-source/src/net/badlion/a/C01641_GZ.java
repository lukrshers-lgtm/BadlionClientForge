/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01636_GU;
import net.badlion.a.C01695_Ha;
import net.badlion.a.C03786_adN;
import net.badlion.a.C05125_db;

class C01641_GZ
implements C03786_adN<Void> {
    final /* synthetic */ String aiK;
    final /* synthetic */ C01636_GU aiJ;

    C01641_GZ(C01636_GU c01636_GU, String string) {
        this.aiJ = c01636_GU;
        this.aiK = string;
    }

    public void b(Void void_) {
        C05125_db.jl.d(C01636_GU.d(this.aiJ), this.aiK, true);
        if (C05125_db.jl.md(C01636_GU.d(this.aiJ))) {
            C01636_GU.e(this.aiJ).fb(C01636_GU.d(this.aiJ));
            C01636_GU.f(this.aiJ).cb(C01636_GU.d(this.aiJ));
            return;
        }
        C01636_GU.a(this.aiJ, C01636_GU.Fq().submit(new C01695_Ha(this)));
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.b((Void)object);
    }
}

