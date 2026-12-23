/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C04942_azD;
import net.badlion.a.C04966_azb;
import net.badlion.a.C05125_db;
import net.badlion.a.C06220_yJ;
import net.badlion.a.C06223_yM;

public class C06259_yw {
    private final C04942_azD Tc;

    public C06259_yw(C04942_azD c04942_azD) {
        this.Tc = c04942_azD;
    }

    public void zg() {
        this.aD(false);
    }

    public void aD(boolean bl) {
        if (this.Tc.boD() && !bl) {
            C05125_db.getInstance().fI().a((C06223_yM)new C06220_yJ(C01883_LC.b("Join", new Object[0]), string -> {
                C04966_azb.bnz().a(this.Tc, (String)string);
                this.zh();
            }), true);
        } else {
            C04966_azb.bnz().a(this.Tc, (String)null);
            this.zh();
        }
    }

    private void zh() {
        C04966_azb.bnB().a(C03056_aHI.N04018_a.INFO, C01883_LC.b("Joining {0}, please wait...", this.Tc.aLM()));
    }
}

