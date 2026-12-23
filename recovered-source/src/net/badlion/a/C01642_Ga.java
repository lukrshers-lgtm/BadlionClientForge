/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01316_AS;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C06272_zI;
import net.badlion.a.C06310_zu;

public class C01642_Ga
extends C01325_Ab<C01642_Ga> {
    private final C04364_aoI Hw;
    private boolean Hx;
    private C01316_AS Hy;

    public C01642_Ga(C04364_aoI c04364_aoI, boolean bl) {
        this.Hw = c04364_aoI;
        this.bT("sba-col-menu-item");
        if (bl) {
            this.bT("sba-col-menu-item-unlocked");
        }
        this.y((C06310_zu<?>)((C06272_zI)new C06272_zI(this.Hw.BB()).bT("sba-col-menu-item-item")).bq(true));
        this.a(C01856_Kc.MOUSE_HOVER, C01856_Kc.MOUSE_CLICK, C01856_Kc.CURSOR_TYPE);
    }

    @Override
    protected void nR() {
        this.Hx = false;
        this.sU();
        super.nR();
    }

    @Override
    public void an(boolean bl) {
        this.Hx = false;
        this.sU();
        super.an(bl);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.H(n, n2) && this.Hw.aSe() != null) {
            C05125_db.minecraft.dI(this.Hw.aSe());
            return true;
        }
        return false;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.H(n, n2) && this.Hw.aSe() != null) {
            return C05263_gG.N06624_a.HAND;
        }
        return null;
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (bl) {
            this.Hx = false;
            this.sU();
            return false;
        }
        this.Hx = this.H(n, n2);
        this.sU();
        return this.Hx;
    }

    private void sU() {
        if (this.Hx) {
            if (this.Hy == null) {
                this.Hy = (C01316_AS)new C01316_AS().a(new C01807_Jg(new C02797_aCO(Integer.MIN_VALUE | this.Hw.getItemRarity().getColorCode().getColor())));
                List<String> list = this.Hw.BB().dB(false);
                for (String string : list) {
                    this.Hy.y((C06310_zu<?>)new C01331_Ah(string).bT("sba-col-menu-item-lore"));
                }
                if (this.Hy.getLayer() == 0) {
                    this.Hy.aH(5);
                }
                this.Hv.p(this.Hy);
                this.Hy.k(this.Hv);
                this.Hy.Bl();
            }
            return;
        }
        if (this.Hy != null) {
            this.Hy.rE();
            this.Hv.getElements().remove(this.Hy);
            this.Hy = null;
        }
    }
}

