/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.Comparator;
import net.badlion.a.C01307_AJ;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01418_CO;
import net.badlion.a.C01422_CS;
import net.badlion.a.C01423_CT;
import net.badlion.a.C01424_CU;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02361_UD;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03370_aNE;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05491_kW;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01421_CR
extends C06310_zu<C01421_CR> {
    public static final Comparator<C02361_UD> COMPARATOR = new C01422_CS();
    private final C02361_UD abz;
    private final C01307_AJ<?> abH;
    private final C06309_zt abI;
    private final C03370_aNE Yv = new C03370_aNE(0.0f, 10.0f);
    private boolean Yl = false;
    private boolean sz = false;

    public C01421_CR(C02361_UD c02361_UD, C01813_Jm c01813_Jm) {
        this.abz = c02361_UD;
        this.bT("data-pack-file-tree-folder");
        C01423_CT c01423_CT = new C01423_CT(this, c01813_Jm);
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.abH = (C01307_AJ)((C01307_AJ)((C01307_AJ)new C01307_AJ(C05272_gP.vd, C05272_gP.ve, c02361_UD.BY(), (C01343_At.N02094_a)new C01424_CU(this)).bT("data-pack-file-tree-folder-icon")).d(c01423_CT)).p(c01813_Jm.Ji(), c01813_Jm.Ji());
        c06310_zuArray[0] = this.abH;
        c06310_zuArray[1] = (C06310_zu)((C01331_Ah)new C01331_Ah(c02361_UD.getName()).bT("data-pack-file-tree-folder-name")).e(c01423_CT).a(c01813_Jm);
        this.d(c06310_zuArray);
        this.abI = (C06309_zt)new C06309_zt().bT("data-pack-file-tree-folder-childs");
        if (c02361_UD.getChildren().size() > 0) {
            Collections.sort(c02361_UD.getChildren(), COMPARATOR);
            for (C02361_UD c02361_UD2 : c02361_UD.getChildren()) {
                if (c02361_UD2.Wq() == C02361_UD.N03224_a.DIRECTORY) {
                    this.abI.y(new C01421_CR(c02361_UD2, c01813_Jm));
                    continue;
                }
                this.abI.y(new C01418_CO(c02361_UD2, c01813_Jm));
            }
        }
        if (c02361_UD.BY()) {
            this.y(this.abI);
            this.sz = true;
        }
        this.a(C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_HOVER, C01856_Kc.CURSOR_TYPE, C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        this.Yv.update();
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.H(n, n2) && !this.abI.H(n, n2)) {
            if (n3 == 0) {
                this.bI(false);
                return true;
            }
            if (n3 == 1) {
                ((C05491_kW)this.Hv).a(this.abz, n, n2);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        this.Yl = bl ? this.abH.H(n, n2) : this.H(n, n2) && !this.abI.H(n, n2);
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
        C02797_aCO c02797_aCO2 = c05269_gM.oh() != null ? c02797_aCO.c(c05269_gM.oh(), this.Yv.bHp().floatValue()) : c02797_aCO;
        return c02797_aCO2;
    }

    private void bI(boolean bl) {
        this.sz ^= true;
        if (this.sz && this.abI.getChildren().size() > 0) {
            this.y(this.abI);
            this.abI.k(this.Hv);
        } else {
            this.x(this.abI);
            this.abI.rE();
        }
        this.abz.bC(this.sz);
        ((C05491_kW)this.Hv).qK();
        if (!bl) {
            this.abH.bH(this.sz);
        }
    }

    static /* synthetic */ C02797_aCO a(C01421_CR c01421_CR, C01813_Jm c01813_Jm) {
        return c01421_CR.e(c01813_Jm);
    }

    static /* synthetic */ void a(C01421_CR c01421_CR, boolean bl) {
        c01421_CR.bI(bl);
    }
}

