/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01316_AS;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05650_nW;
import net.badlion.a.C05651_nX;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06272_zI;
import net.badlion.a.C06310_zu;

public class C05649_nV
extends C01325_Ab<C05649_nV> {
    private final C06223_yM Hv;
    private final C04364_aoI Hw;
    private boolean Hx;
    private C01316_AS Hy;

    public C05649_nV(C06223_yM c06223_yM, C04364_aoI c04364_aoI, int n) {
        C02444_Vh c02444_Vh;
        this.Hw = c04364_aoI;
        this.Hv = c06223_yM;
        this.bT("sim-menu-item");
        if (C04083_ait.bhy.f(c04364_aoI)) {
            this.bT("sim-menu-item-favorite");
        }
        if (n > 0 && !this.Hw.BB().isEmpty()) {
            c02444_Vh = this.Hw.BB().aaM();
            c02444_Vh.cQ(n);
        } else {
            c02444_Vh = this.Hw.BB();
        }
        this.y((C06310_zu<?>)((C06272_zI)((C06272_zI)((C06272_zI)((C06272_zI)new C06272_zI(c02444_Vh).bT("sim-menu-item-item")).a(c04364_aoI.getItemRarity())).bu(C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().itemsUiDisplayCosmetics.booleanValue())).bt(false)).bs(c06223_yM instanceof C05651_nX));
        this.a(C01856_Kc.MOUSE_HOVER, C01856_Kc.MOUSE_CLICK, C01856_Kc.CURSOR_TYPE, C01856_Kc.MOUSE_SCROLL);
    }

    public C05649_nV(C06223_yM c06223_yM, C04364_aoI c04364_aoI) {
        this(c06223_yM, c04364_aoI, 1);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.H(n, n2) && (this.Hv instanceof C05650_nW || this.Hv instanceof C05651_nX)) {
            if (n3 == 0 && this.Hw.aRV() != null) {
                this.sV();
                return true;
            }
            if (this.Hv instanceof C05650_nW && n3 == 1) {
                ((C05650_nW)this.Hv).a(this, this.Hw, n, n2);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean aj(int n) {
        if (this.Hy != null && this.Hy.Bj() != null && this.Hy.Bj().Bz().nM()) {
            this.Hy.Bj().Bz().a(false, true, n);
            return true;
        }
        return super.aj(n);
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.H(n, n2)) {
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

    private void sU() {
        if (this.Hv.tj() && this.Hx) {
            if (this.Hy == null) {
                BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
                if (betterFramesConfig.getScrollableTooltip().isTrue()) {
                    float f2 = C05125_db.minecraft.UJ();
                    if (betterFramesConfig.getScrollableSizeLimit().isTrue()) {
                        f2 = betterFramesConfig.getScrollableMaxHeight().floatValue() * 25.0f;
                    }
                    this.Hy = (C01316_AS)new C01316_AS(f2).a(new C01807_Jg(new C02797_aCO(Integer.MIN_VALUE | this.Hw.getItemRarity().getColorCode().getColor())));
                } else {
                    this.Hy = (C01316_AS)new C01316_AS().a(new C01807_Jg(new C02797_aCO(Integer.MIN_VALUE | this.Hw.getItemRarity().getColorCode().getColor())));
                }
                List<String> list = this.Hw.BB().dB(false);
                C04083_ait.bhn.a(true, this.Hw.BB(), list);
                for (String string : list) {
                    this.Hy.y(((C01331_Ah)new C01331_Ah(string).bT("sim-menu-item-lore")).c(this.Hw.BB()));
                }
                C04083_ait.bhn.aHg();
                if (this.Hy.getLayer() == 0) {
                    this.Hy.aH(5);
                }
                this.Hv.p(this.Hy);
                this.Hy.k(this.Hv);
                this.Hy.Bl();
                if (this.Hv instanceof C05650_nW && this.Hy != null && this.Hy.Bj() != null && this.Hy.Bj().Bz().nM()) {
                    ((C05650_nW)this.Hv).ao(true);
                }
            }
            return;
        }
        this.sY();
    }

    private void sV() {
        if (this.Hw == null || this.Hw.BB() == null) {
            return;
        }
        this.sY();
        C05651_nX c05651_nX = C05125_db.getInstance().fI().r(C05651_nX.class);
        if (c05651_nX != null) {
            if (c05651_nX.sW().getInternalName().equals(this.Hw.getInternalName())) {
                return;
            }
            C05125_db.getInstance().fI().b(new C05651_nX(this.Hw), true);
            return;
        }
        C05125_db.getInstance().fI().c(new C05651_nX(this.Hw), true);
    }

    public C04364_aoI sW() {
        return this.Hw;
    }

    public C01316_AS sX() {
        return this.Hy;
    }

    public void sY() {
        if (this.Hy != null) {
            this.Hy.rE();
            this.Hv.getElements().remove(this.Hy);
            this.Hy = null;
            if (this.Hv instanceof C05650_nW && this.Hy != null && this.Hy.Bj() != null && this.Hy.Bj().Bz().nM()) {
                ((C05650_nW)this.Hv).ao(false);
            }
        }
    }
}

