/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01310_AM;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05925_sg;
import net.badlion.a.C06267_zD;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01704_Hj<T extends C01704_Hj<T>>
extends C01310_AM<T> {
    private final C05925_sg.N07312_a aiV;

    public C01704_Hj(C05925_sg.N07312_a n07312_a) {
        String string;
        String string2;
        this.aiV = n07312_a;
        this.c(C01856_Kc.MOUSE_DOUBLE_CLICK);
        if (n07312_a.Ne) {
            string2 = C01883_LC.b("Invalid or corrupt!", new Object[0]);
            string = "replay-loading-menu-replay-font-alert";
        } else if (n07312_a.Nf) {
            string2 = C01883_LC.b("Incompatible version", new Object[0]);
            string = "replay-loading-menu-replay-font-alert";
        } else {
            string2 = n07312_a.Na.getServerName();
            string = "replay-loading-menu-replay-font";
        }
        C06310_zu c06310_zu = new C01328_Ae(n07312_a.Ne ? C05272_gP.vG : C05272_gP.xb);
        if (this.aiV.MY != null) {
            c06310_zu = new C06267_zD(this.aiV.MY);
            this.aiV.MY = null;
        }
        ((C06310_zu)c06310_zu.aH(this.getLayer() + 1)).bT("replay-loading-menu-replay-icon");
        ((C01704_Hj)((C01704_Hj)this.Bc()).bT("replay-loading-menu-replay")).d(new C06310_zu[]{c06310_zu, (C06310_zu)((C01331_Ah)new C01331_Ah(n07312_a.Nb).bT("replay-loading-menu-replay-font")).oc(), ((C06309_zt)new C06309_zt().bT("replay-loading-menu-replay-inner")).d(new C06310_zu[]{new C01331_Ah(n07312_a.name).bT("replay-loading-menu-replay-font"), new C01331_Ah(string2).bT(string), new C01331_Ah(n07312_a.Nc).bT("replay-loading-menu-replay-font")}), this.aiV.Nf ? new C01730_II(C01883_LC.b("Incompatible version {0}", n07312_a.Na.aCp()), new String[0]).a(C01731_IJ.N02504_a.UP) : null});
        if (n07312_a.Nf) {
            this.a(new C01807_Jg(new C02797_aCO(-57312)));
        }
    }

    @Override
    public boolean n(int n, int n2, int n3) {
        super.n(n, n2, n3);
        if (!this.aiV.Ne) {
            ((C05925_sg)this.Hv).wi();
        }
        return true;
    }

    public C05925_sg.N07312_a FL() {
        return this.aiV;
    }
}

