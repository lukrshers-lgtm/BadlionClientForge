/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01495_Dm;
import net.badlion.a.C01500_Dr;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;

class C01499_Dq
implements C01343_At.N02094_a {
    final /* synthetic */ C01739_IR Si;
    final /* synthetic */ C01495_Dm acE;

    C01499_Dq(C01495_Dm c01495_Dm, C01739_IR c01739_IR) {
        this.acE = c01495_Dm;
        this.Si = c01739_IR;
    }

    @Override
    public void onClick() {
        C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Reset Style", new Object[0]), C01883_LC.b("Are you sure you want to reset {0} to defaults?", this.Si.getName()), C01883_LC.b("Reset", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.CONFIRM, new C01500_Dr(this));
        C05125_db.getInstance().fI().d(c05823_qk);
    }
}

