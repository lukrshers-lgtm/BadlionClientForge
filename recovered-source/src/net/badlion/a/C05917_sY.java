/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03964_agg;
import net.badlion.a.C04071_aih;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C05893_sA;
import net.badlion.a.C06223_yM;

class C05917_sY
implements C01343_At.N02094_a {
    final /* synthetic */ C03964_agg NJ;
    final /* synthetic */ C05893_sA NK;

    C05917_sY(C05893_sA c05893_sA, C03964_agg c03964_agg) {
        this.NK = c05893_sA;
        this.NJ = c03964_agg;
    }

    @Override
    public void onClick() {
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().azm();
        if (c03935_agD.aAp().aAY().size() < 2 && c03935_agD.aAo().aAY().size() < 2) {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Replay Mod", new Object[0]), C01883_LC.b("At least 2 Position and Time keyframes required on current timeline", new Object[0]), C01883_LC.b("Ok", new Object[0]), null, null);
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
            return;
        }
        if (C05125_db.getInstance().fC().ayu().ayW() == C04071_aih.PLAY) {
            C05125_db.getInstance().fC().ayo();
        }
        this.NJ.x(C05893_sA.a(this.NK).getLongValue());
    }
}

