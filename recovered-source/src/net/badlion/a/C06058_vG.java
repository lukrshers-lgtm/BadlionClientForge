/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C04785_awF;
import net.badlion.a.C04803_awX;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06054_vC;
import net.badlion.a.C06223_yM;

class C06058_vG
implements C01343_At.N02094_a {
    final /* synthetic */ C06054_vC Qt;

    C06058_vG(C06054_vC c06054_vC) {
        this.Qt = c06054_vC;
    }

    @Override
    public void onClick() {
        if (C06054_vC.k(this.Qt).isEmpty()) {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Empty Name", new Object[0]), C01883_LC.b("Please provide a file name first!", new Object[0]), C01883_LC.b("Ok", new Object[0]), null, null);
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
            return;
        }
        String string = C06054_vC.k(this.Qt) + C04803_awX.getExtension(C06054_vC.h(this.Qt));
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd != null && C04785_awF.a(C05125_db.minecraft.UQ(), C06054_vC.Qf, string, C06054_vC.h(this.Qt), C05125_db.minecraft.kA(), C04785_awF.cla, C04785_awF.clb)) {
            C06054_vC.b(this.Qt, "");
            C06054_vC.l(this.Qt).ck("");
        }
        this.Qt.close();
    }
}

