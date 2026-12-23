/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05828_qp;
import net.badlion.a.C06076_vY;
import net.badlion.a.C06133_wc;
import net.badlion.a.C06223_yM;

class C06132_wb
implements C01343_At.N02094_a {
    final /* synthetic */ C06076_vY QJ;

    C06132_wb(C06076_vY c06076_vY) {
        this.QJ = c06076_vY;
    }

    @Override
    public void onClick() {
        C05828_qp c05828_qp = new C05828_qp(C06076_vY.a(this.QJ), C01883_LC.b("Enter File Name", new Object[0]), "", C01883_LC.b("Cancel", new Object[0]), C01883_LC.b("Confirm", new Object[0]), null, new C06133_wc(this));
        C05125_db.getInstance().fI().a((C06223_yM)c05828_qp, true);
    }
}

