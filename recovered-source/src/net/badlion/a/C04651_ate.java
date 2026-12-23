/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C03840_aeO;
import net.badlion.a.C04593_asZ;
import net.badlion.a.C04647_ata$N05913_a;
import net.badlion.a.C04652_atf;
import net.badlion.a.C05125_db;
import net.badlion.a.C05828_qp;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06273_zJ;

class C04651_ate
implements C06273_zJ.N07669_a {
    final /* synthetic */ C04593_asZ bYt;
    final /* synthetic */ C06273_zJ bYu;
    final /* synthetic */ C03840_aeO bYv;
    final /* synthetic */ C04647_ata.N05913_a bYw;

    C04651_ate(C04647_ata.N05913_a n05913_a, C04593_asZ c04593_asZ, C06273_zJ c06273_zJ, C03840_aeO c03840_aeO) {
        this.bYw = n05913_a;
        this.bYt = c04593_asZ;
        this.bYu = c06273_zJ;
        this.bYv = c03840_aeO;
    }

    @Override
    public boolean q(int n, int n2, int n3) {
        if (n3 == 0) {
            if (this.bYt.bbW()) {
                this.bYu.bT("survival-stack-active");
            } else {
                this.bYu.bU("survival-stack-active");
            }
            this.bYu.nx();
            return true;
        }
        if (n3 == 1) {
            C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
            if (c06227_yQ.q(C05828_qp.class)) {
                c06227_yQ.o(C05828_qp.class);
            }
            c06227_yQ.f(new C05828_qp(Integer.toString(this.bYt.aSl()), C01883_LC.b("{0} Durability", this.bYv.BB().getDisplayName()), C01883_LC.b("Minimum Durability: ", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C01883_LC.b("Confirm", new Object[0]), null, new C04652_atf(this)));
            return true;
        }
        return false;
    }
}

