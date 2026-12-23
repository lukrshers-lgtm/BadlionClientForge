/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01656_Go;
import net.badlion.a.C05125_db;
import net.badlion.a.C05777_pr;
import net.badlion.a.C05784_py;
import net.badlion.a.C06223_yM;

class C05738_pE
implements C01343_At.N02094_a {
    final /* synthetic */ C01656_Go Kr;
    final /* synthetic */ C05784_py Kq;

    C05738_pE(C05784_py c05784_py, C01656_Go c01656_Go) {
        this.Kq = c05784_py;
        this.Kr = c01656_Go;
    }

    @Override
    public void onClick() {
        this.Kq.close();
        C06223_yM c06223_yM = C05125_db.getInstance().fI().d(new C05777_pr(this.Kr.EX(), true));
        c06223_yM.b(this.Kq);
    }
}

