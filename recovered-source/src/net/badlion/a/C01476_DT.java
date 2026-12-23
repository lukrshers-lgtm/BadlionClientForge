/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01307_AJ;
import net.badlion.a.C01343_At;
import net.badlion.a.C01472_DP;
import net.badlion.a.C01477_DU;
import net.badlion.a.C01478_DV;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03022_aGb;
import net.badlion.a.C03026_aGf;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05401_im;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07045_ct;

public class C01476_DT
extends C01472_DP {
    private final C05401_im adf;
    private final C03022_aGb adi;
    private int adj = 0;

    public C01476_DT(C05401_im c05401_im, C03022_aGb c03022_aGb) {
        this("", c05401_im, c03022_aGb);
    }

    public C01476_DT(String string, C05401_im c05401_im, C03022_aGb c03022_aGb) {
        super(string, c03022_aGb.getUsername(), c03022_aGb.Fm(), C01476_DT.l(c03022_aGb), c03022_aGb.bxp().getIconColor(), c03022_aGb.bxp().getTextColor(), c03022_aGb.bxs());
        this.adf = c05401_im;
        this.adi = c03022_aGb;
        this.adb.y((C06310_zu<?>)((C01307_AJ)new C01307_AJ(C05272_gP.vy, C05272_gP.vx, c03022_aGb.isFavorite(), (C01343_At.N02094_a)new C01477_DU(this)).bT("friends-menu-friends-container-entry-favorite")).bx(true));
        this.adc.d(new C06310_zu[]{new C01300_AC("friends-menu-friends-container-entry", C05272_gP.yC).f(new C01478_DV(this, c05401_im, c03022_aGb))});
        this.c(C01856_Kc.TICK);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.H(n, n2) && n3 == 1) {
            this.adf.a(this.adi, n, n2);
            return true;
        }
        return super.m(n, n2, n3);
    }

    @Override
    public void tick() {
        String string;
        super.tick();
        if (++this.adj == 100 && !(string = C01476_DT.l(this.adi)).equals(this.add.getText())) {
            this.add.ca(string);
            this.adj = 0;
        }
    }

    private void DG() {
        C05125_db.getInstance().eZ().n(this.adi);
    }

    public static String l(C03022_aGb c03022_aGb) {
        String string;
        if (c03022_aGb.getServer() != null && !c03022_aGb.getServer().isEmpty()) {
            return C01883_LC.b("Playing {0}", c03022_aGb.getServer());
        }
        if (!(c03022_aGb.bxp() != C03026_aGf.OFFLINE && c03022_aGb.bxp() != C03026_aGf.INVISIBLE || c03022_aGb.bxr() <= 0L || (string = C07045_ct.aO(System.currentTimeMillis() - c03022_aGb.bxr())) == null || string.isEmpty())) {
            return C01883_LC.b("Offline for {0}", string);
        }
        return c03022_aGb.bxp().toString();
    }

    static /* synthetic */ void a(C01476_DT c01476_DT) {
        c01476_DT.DG();
    }
}

