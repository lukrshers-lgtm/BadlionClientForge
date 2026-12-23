/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01419_CP;
import net.badlion.a.C01421_CR;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02361_UD;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03370_aNE;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05491_kW;
import net.badlion.a.C06310_zu;

public class C01418_CO
extends C06310_zu<C01421_CR> {
    private final C02361_UD abD;
    private final C03370_aNE Yv = new C03370_aNE(0.0f, 10.0f);
    private boolean Yl = false;

    public C01418_CO(C02361_UD c02361_UD, C01813_Jm c01813_Jm) {
        this.abD = c02361_UD;
        this.bT("data-pack-file-tree-file");
        C05270_gN c05270_gN = C05272_gP.yY;
        switch (c02361_UD.Wq()) {
            case MC_FUNCTION: {
                c05270_gN = C05272_gP.yZ;
                break;
            }
            case JSON: {
                c05270_gN = C05272_gP.zc;
                break;
            }
            case PNG: {
                c05270_gN = C05272_gP.za;
                break;
            }
            case MCMETA: {
                c05270_gN = C05272_gP.zb;
            }
        }
        C01419_CP c01419_CP = new C01419_CP(this, c01813_Jm);
        this.d((C06310_zu)((C05269_gM)((C01328_Ae)new C01328_Ae(c05270_gN).bT("data-pack-file-tree-file-icon")).d(c01419_CP)).p(c01813_Jm.Ji(), c01813_Jm.Ji()), (C06310_zu)((C01331_Ah)new C01331_Ah(c02361_UD.getName()).bT("data-pack-file-tree-file-name")).e(c01419_CP).a(c01813_Jm));
        this.a(C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_HOVER, C01856_Kc.CURSOR_TYPE, C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        this.Yv.update();
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.H(n, n2)) {
            if (n3 == 0 && this.abD.Wq().isAllowEdit()) {
                ((C05491_kW)this.Hv).a(this.abD);
                return true;
            }
            if (n3 == 1) {
                ((C05491_kW)this.Hv).a(this.abD, n, n2);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        this.Yl = bl ? false : this.H(n, n2);
        this.Yv.g(Float.valueOf(this.Yl ? 1.0f : 0.0f));
        return this.Yl;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.Yl) {
            return C05263_gG.N06624_a.HAND;
        }
        return null;
    }

    private C02797_aCO e(C01813_Jm c01813_Jm) {
        C05269_gM<?> c05269_gM = this.nv();
        C02797_aCO c02797_aCO = c01813_Jm.getTextColor();
        if (this.abD.equals(((C05491_kW)this.Hv).qL())) {
            c02797_aCO = c05269_gM.oh();
        } else if (this.abD.Wr()) {
            c02797_aCO = new C02797_aCO(-16725194);
        }
        C02797_aCO c02797_aCO2 = c05269_gM.oh() != null ? c02797_aCO.c(c05269_gM.oh(), this.Yv.bHp().floatValue()) : c02797_aCO;
        return c02797_aCO2;
    }

    static /* synthetic */ C02797_aCO a(C01418_CO c01418_CO, C01813_Jm c01813_Jm) {
        return c01418_CO.e(c01813_Jm);
    }
}

