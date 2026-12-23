/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.C01307_AJ;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01652_Gk;
import net.badlion.a.C01653_Gl;
import net.badlion.a.C01655_Gn;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02421_VK;
import net.badlion.a.C02743_aBN;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05740_pG;
import net.badlion.a.C05743_pJ;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01651_Gj
extends C01348_Ay<C01651_Gj> {
    protected final C05743_pJ ahy;
    protected C02743_aBN ahz;
    protected final C02421_VK Kl;
    protected final C01653_Gl ahA;
    protected C01328_Ae<?> ahB;
    protected C01655_Gn ahC;
    protected C01331_Ah<?> ahD;
    protected C01307_AJ ahE;
    private C05740_pG ahF;
    private boolean selected;
    protected BufferedImage ahG;
    protected boolean ahH = false;
    protected boolean ahI = false;
    protected C06309_zt ahJ;

    public C01651_Gj(C05743_pJ c05743_pJ, C02743_aBN c02743_aBN, C02421_VK c02421_VK) {
        this.ahy = c05743_pJ;
        this.Kl = c02421_VK;
        this.ahz = c02743_aBN;
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[4];
        this.ahE = (C01307_AJ)((C01307_AJ)new C01307_AJ(C05272_gP.vy, C05272_gP.vx, this.isFavorite(), this.ES()).bT("multiplayer-menu-server-listing-bac-server-favicon")).bx(true);
        c06310_zuArray2[0] = this.ahE;
        c06310_zuArray2[1] = new C01331_Ah(this.ahz.getName()).bT("multiplayer-menu-server-listing-bac-server-name");
        this.ahA = (C01653_Gl)((C01653_Gl)new C01653_Gl(c02421_VK.adj() ? -2L : c02421_VK.adk()).bT("multiplayer-menu-server-listing-bac-server-ping")).aH(2);
        c06310_zuArray2[2] = this.ahA;
        c06310_zuArray2[3] = ((C01312_AO)new C01312_AO(C01883_LC.b("Connect", new Object[0])).bT("multiplayer-menu-server-listing-bac-server-connect tab-active")).f(new C01652_Gk(this));
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("multiplayer-menu-server-listing-bac-server-header")).d(c06310_zuArray2);
        c06310_zuArray[1] = new C01427_CX().bT("multiplayer-menu-server-listing-bac-server-divider");
        ((C01651_Gj)this.bT("multiplayer-menu-server-listing-bac-server-container")).d(c06310_zuArray);
        this.a(C01856_Kc.TICK, C01856_Kc.MOUSE_DOUBLE_CLICK, C01856_Kc.MOUSE_CLICK);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.H(n, n2)) {
            if (n3 == 0) {
                this.ahy.a(this);
                return true;
            }
            if (this.ahF != null && n3 == 1) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean n(int n, int n2, int n3) {
        if (this.H(n, n2) && n3 == 0) {
            if (!C05125_db.minecraft.VD()) {
                this.ahy.close();
                this.Kl.connect();
            }
            return true;
        }
        return false;
    }

    public void EU() {
        this.ahA.a(-2L, C05125_db.minecraft.getProtocolVersion());
        this.ahC.ca("");
        this.ahD.ca("");
        this.ahH = false;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public C01651_Gj a(C05740_pG c05740_pG) {
        this.ahF = c05740_pG;
        return this;
    }

    public C01651_Gj cl(boolean bl) {
        this.selected = bl;
        return this;
    }

    protected boolean isFavorite() {
        return false;
    }

    protected C01343_At.N02094_a ES() {
        return () -> {};
    }

    public boolean EV() {
        this.tick();
        return this.ahI;
    }

    public void cm(boolean bl) {
        this.ahI = bl;
    }

    public C02743_aBN EW() {
        return this.ahz;
    }
}

