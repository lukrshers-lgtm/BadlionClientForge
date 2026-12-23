/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01657_Gp;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05116_dS;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06305_zp;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05405_iq
extends C06223_yM {
    private final C06309_zt Bc;
    private final C06309_zt Bd;
    private final List<C01657_Gp> Be = new ArrayList<C01657_Gp>();
    private C06305_zp Bf;
    private boolean Bg;
    private boolean Bh;
    private C05116_dS Bi;

    public C05405_iq() {
        this.aI(false);
        this.aG(false);
        this.aH(false);
        this.aP(true);
        this.Bi = C05125_db.getInstance().fu().hF();
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.Bd = (C06309_zt)((C06309_zt)new C06309_zt().bT("notification-menu-column")).l(this.Be);
        c06310_zuArray[0] = this.Bd;
        this.Bc = (C06309_zt)((C06309_zt)new C06309_zt().bT("notification-menu")).d(c06310_zuArray);
        this.p(this.Bc);
        if (this.Bi == C05116_dS.BOTTOM_LEFT || this.Bi == C05116_dS.BOTTOM_RIGHT) {
            this.Bd.bT("notification-menu-bottom");
        }
        if (this.Bi == C05116_dS.TOP_RIGHT || this.Bi == C05116_dS.BOTTOM_RIGHT) {
            this.Bd.bT("notification-menu-right");
        }
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void I(int n, int n2) {
        super.I(n, n2);
        if (this.Bf != null) {
            this.Bf.ao(C05125_db.minecraft.UI() - 100);
        }
    }

    @Override
    public void tick() {
        C05102_dE c05102_dE = C05125_db.getInstance().fu();
        boolean bl = false;
        boolean bl2 = c05102_dE.hH().booleanValue();
        boolean bl3 = c05102_dE.hG().booleanValue();
        C05116_dS c05116_dS = c05102_dE.hF();
        if (bl3 != this.Bh || bl2 != this.Bg) {
            for (C06310_zu c06310_zu : this.Be) {
                c06310_zu.bU("notification-element-rounded");
                c06310_zu.bU("notification-element-outline");
                c06310_zu.bU("notification-element-outline-squared");
                if (bl3) {
                    c06310_zu.bT("notification-element-rounded");
                }
                if (bl2) {
                    if (bl3) {
                        c06310_zu.bT("notification-element-outline");
                    } else {
                        c06310_zu.bT("notification-element-outline-squared");
                    }
                }
                c06310_zu.nx();
            }
            this.Bh = bl3;
            this.Bg = bl2;
            bl = true;
        }
        if (c05116_dS != this.Bi) {
            if (c05116_dS == C05116_dS.BOTTOM_LEFT || c05116_dS == C05116_dS.BOTTOM_RIGHT) {
                if (!this.Bd.getClasses().contains("notification-menu-bottom")) {
                    this.Bd.bT("notification-menu-bottom");
                }
            } else {
                this.Bd.bU("notification-menu-bottom");
            }
            if (c05116_dS == C05116_dS.TOP_RIGHT || c05116_dS == C05116_dS.BOTTOM_RIGHT) {
                if (!this.Bd.getClasses().contains("notification-menu-right")) {
                    this.Bd.bT("notification-menu-right");
                }
            } else {
                this.Bd.bU("notification-menu-right");
            }
            this.Bi = c05116_dS;
            bl = true;
        }
        if (bl) {
            this.Bc.Bl();
        }
        super.tick();
    }

    public void a(C03056_aHI c03056_aHI) {
        C01657_Gp c01657_Gp = this.b(c03056_aHI);
        if (this.Bh) {
            c01657_Gp.bT("notification-element-rounded");
        }
        if (this.Bg) {
            if (this.Bh) {
                c01657_Gp.bT("notification-element-outline");
            } else {
                c01657_Gp.bT("notification-element-outline-squared");
            }
        }
        this.Be.add(c01657_Gp);
        this.Bd.y(c01657_Gp);
        c01657_Gp.k(this);
        this.Bd.Bl();
    }

    public void a(C01657_Gp c01657_Gp) {
        this.Bd.x(c01657_Gp);
        c01657_Gp.rE();
        this.Be.remove(c01657_Gp);
        this.Bd.Bl();
    }

    protected C01657_Gp b(C03056_aHI c03056_aHI) {
        if (C05125_db.eX()) {
            return new C01657_Gp("lite", c03056_aHI);
        }
        return new C01657_Gp(c03056_aHI);
    }
}

