/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01558_Ew;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06223_yM;

class C01559_Ex
implements C01343_At.N02094_a {
    final /* synthetic */ C03084_aHk adH;
    final /* synthetic */ C01558_Ew adK;

    C01559_Ex(C01558_Ew c01558_Ew, C03084_aHk c03084_aHk) {
        this.adK = c01558_Ew;
        this.adH = c03084_aHk;
    }

    @Override
    public void onClick() {
        C01558_Ew.a(this.adK).close();
        Class<? extends C06223_yM> clazz = this.adH.getMenuSupplier().get();
        if (C05656_nc.class.isAssignableFrom(clazz)) {
            C05656_nc.Gl = null;
        }
        C06223_yM c06223_yM = C05125_db.getInstance().fI().k(clazz).aY(true);
        c06223_yM.b(C01558_Ew.b(this.adK).zH());
    }
}

