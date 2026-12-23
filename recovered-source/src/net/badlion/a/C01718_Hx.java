/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01716_Hv;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;

class C01718_Hx
implements C01343_At.N02094_a {
    final /* synthetic */ C01716_Hv ajp;

    C01718_Hx(C01716_Hv c01716_Hv) {
        this.ajp = c01716_Hv;
    }

    @Override
    public void onClick() {
        C05125_db.jL.cBB.add(C01716_Hv.a(this.ajp));
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("RP24", new Object[0])).lN(C01883_LC.b("Your download is starting", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
    }
}

