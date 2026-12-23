/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.util.Objects;
import net.badlion.a.C01310_AM;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01653_Gl;
import net.badlion.a.C01655_Gn;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02421_VK;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05740_pG;
import net.badlion.a.C05743_pJ;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01656_Go<T extends C01656_Go<?>>
extends C01310_AM<T> {
    private final C01328_Ae<?> CF;
    private final C01331_Ah<?> ahP;
    private final C01655_Gn ahQ;
    private final C01331_Ah<?> ahR;
    private final C01328_Ae<?> ahS;
    private final C01331_Ah<?> ahD;
    private final C01653_Gl ahA;
    private C05740_pG ahF;
    private boolean selected;
    private C02421_VK Kl;
    private BufferedImage ahG;

    public C01656_Go(C02421_VK c02421_VK) {
        this.Kl = c02421_VK;
        String string = "";
        String string2 = "";
        String string3 = "";
        C02555_Xm c02555_Xm = null;
        BufferedImage bufferedImage = null;
        int n = 0;
        long l = -2L;
        if (this.Kl != null) {
            if (this.Kl.getServerName() != null) {
                string = this.Kl.getServerName();
            }
            if (this.Kl.adh() != null) {
                string2 = this.Kl.adh();
            }
            if (this.Kl.add() != null) {
                string3 = this.Kl.add();
                c02555_Xm = this.Kl.ade();
            }
            bufferedImage = this.Kl.adg();
            n = this.Kl.adm();
            l = this.Kl.adj() ? -2L : this.Kl.adk();
            this.ahG = bufferedImage;
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.CF = (C01328_Ae)((C01328_Ae)new C01328_Ae(bufferedImage).bT("multiplayer-menu-server-listing-server-icon")).aH(1);
        c06310_zuArray[0] = this.CF;
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[3];
        this.ahP = (C01331_Ah)new C01331_Ah(string).bT("multiplayer-menu-server-listing-server-title");
        c06310_zuArray3[0] = this.ahP;
        this.ahQ = (C01655_Gn)new C01655_Gn(string2, this.Kl == null ? null : this.Kl.adi()).bT("multiplayer-menu-server-listing-server-player-count");
        c06310_zuArray3[1] = this.ahQ;
        this.ahA = (C01653_Gl)((C01653_Gl)new C01653_Gl(l).bT("multiplayer-menu-server-listing-server-ping")).aH(1);
        c06310_zuArray3[2] = this.ahA;
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("multiplayer-menu-server-listing-server-line-1")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        this.ahD = (C01331_Ah)new C01331_Ah(string3, c02555_Xm).bT("multiplayer-menu-server-listing-server-description");
        c06310_zuArray4[0] = this.ahD;
        C06310_zu[] c06310_zuArray5 = new C06310_zu[2];
        this.ahR = (C01331_Ah)((C01331_Ah)new C01331_Ah(String.valueOf(n)).bT("multiplayer-menu-server-listing-server-bac-count")).bj(c02421_VK == null || !c02421_VK.adl());
        c06310_zuArray5[0] = this.ahR;
        this.ahS = (C01328_Ae)((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.wQ).bT("multiplayer-menu-server-listing-server-bac-icon")).bj(c02421_VK == null || !c02421_VK.adl())).d(new C06310_zu[]{new C01730_II("Badlion Anti-Cheat", new String[0]).a(C01731_IJ.N02504_a.DOWN)});
        c06310_zuArray5[1] = this.ahS;
        c06310_zuArray4[1] = ((C06309_zt)new C06309_zt().bT("multiplayer-menu-server-listing-server-bac-info")).d(c06310_zuArray5);
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("multiplayer-menu-server-listing-server-line-2")).d(c06310_zuArray4);
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("multiplayer-menu-server-listing-server-lines")).d(c06310_zuArray2);
        ((C01656_Go)this.bT("multiplayer-menu-server-listing-server-container")).d(c06310_zuArray);
        if (bufferedImage == null) {
            this.CF.a(C05272_gP.ze);
        }
        this.a(C01856_Kc.MOUSE_DOUBLE_CLICK, C01856_Kc.MOUSE_CLICK);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.H(n, n2)) {
            if (n3 == 0 && this.Hv instanceof C05743_pJ) {
                ((C05743_pJ)this.Hv).a(this);
                return true;
            }
            if (this.ahF != null && n3 == 1) {
                this.ahF.a(this, false, n, n2);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean n(int n, int n2, int n3) {
        if (this.H(n, n2) && n3 == 0) {
            if (!C05125_db.minecraft.VD()) {
                this.Hv.close();
                this.Kl.connect();
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean isSelected() {
        return this.selected;
    }

    public C01656_Go<?> b(C05740_pG c05740_pG) {
        this.ahF = c05740_pG;
        return this;
    }

    public C02421_VK EX() {
        return this.Kl;
    }

    public C01656_Go<?> b(C02421_VK c02421_VK) {
        this.Kl = c02421_VK;
        return this;
    }

    public C01656_Go<?> cn(boolean bl) {
        this.selected = bl;
        return this;
    }

    public C01656_Go<?> e(BufferedImage bufferedImage) {
        if (!Objects.equals(this.ahG, bufferedImage)) {
            this.CF.d(bufferedImage);
            this.ahG = bufferedImage;
        }
        return this;
    }

    public C01656_Go<?> co(boolean bl) {
        this.CF.bz(bl);
        return this;
    }

    public C01656_Go<?> b(C05270_gN c05270_gN) {
        this.CF.a(c05270_gN);
        return this;
    }

    public C01656_Go<?> cs(String string) {
        this.CF.cb(string);
        return this;
    }

    public C01656_Go<?> ct(String string) {
        this.ahP.ca(string);
        return this;
    }

    public C01656_Go<?> cu(String string) {
        String string2 = string = string != null ? string : "";
        if (!this.ahQ.BL().startsWith(string)) {
            this.ahQ.bw(string.length() > this.ahQ.BM());
            this.ahQ.bX(string);
            this.ahQ.BK();
        }
        return this;
    }

    public C01656_Go<?> cv(String string) {
        string = string != null ? string : "";
        this.ahQ.cr(string);
        return this;
    }

    public C01656_Go<?> b(long l, int n) {
        this.ahA.a(l, n);
        return this;
    }

    public C01656_Go<?> a(String string, C02555_Xm c02555_Xm) {
        String string2 = string = string != null ? string : "";
        if (!this.ahD.getText().equals(string)) {
            this.ahD.ca(string);
            this.ahD.d(c02555_Xm);
        }
        return this;
    }

    public C01656_Go<?> d(boolean bl, int n) {
        this.ahS.f(!bl, false);
        this.ahR.bj(!bl);
        this.ahR.ca(String.valueOf(n));
        return this;
    }
}

