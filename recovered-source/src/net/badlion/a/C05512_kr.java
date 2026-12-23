/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01440_Ck;
import net.badlion.a.C01593_Fe;
import net.badlion.a.C01600_Fl;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05113_dP;
import net.badlion.a.C05125_db;
import net.badlion.a.C05513_ks;
import net.badlion.a.C05514_kt;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public abstract class C05512_kr
extends C06223_yM {
    private final C01440_Ck CI;
    private final C05113_dP Cy;
    protected final C01348_Ay<?> CL;
    protected final C01348_Ay<?> CM;

    public C05512_kr(boolean bl, C03374_aNI c03374_aNI) {
        String string;
        this.aM(true);
        this.zy().bf(false);
        switch (c03374_aNI) {
            case EMOTE: {
                string = C01883_LC.b("Emote", new Object[0]);
                this.Cy = C05125_db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
                break;
            }
            case SPRAY: {
                string = C01883_LC.b("Spray", new Object[0]);
                this.Cy = C05125_db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
                break;
            }
            default: {
                throw new IllegalArgumentException("Invalid CosmeticMenuType");
            }
        }
        this.Cy.validate();
        this.CI = (C01440_Ck)new C01440_Ck(bl, this.Cy, 0, new C05513_ks(this)).bT("abstract-cosmetic-wheel-wheel");
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("abstract-cosmetic-wheel-logo-container")).d(new C06310_zu[]{new C01600_Fl("abstract-cosmetic-wheel").bT("abstract-cosmetic-wheel-logo")});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.CM = (C01348_Ay)((C01348_Ay)new C01348_Ay().bT("abstract-cosmetic-wheel-menu-button")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Menu", new Object[0])).bT("abstract-cosmetic-wheel-menu-text"), new C01593_Fe(this.Cy.iR(), string).bT("abstract-cosmetic-wheel-menu-keybind")});
        c06310_zuArray2[0] = this.CM;
        this.CL = (C01348_Ay)((C01348_Ay)new C01348_Ay().bT("abstract-cosmetic-wheel-menu-button")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Wheel", new Object[0])).bT("abstract-cosmetic-wheel-menu-text"), new C01593_Fe(this.Cy.iQ(), string).bT("abstract-cosmetic-wheel-menu-keybind")});
        c06310_zuArray2[1] = this.CL;
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("abstract-cosmetic-wheel-keybinds-container")).d(c06310_zuArray2);
        c06310_zuArray[2] = this.CI.CO().bT("abstract-cosmetic-wheel-navigation");
        ((C06310_zu)this.CI.CQ().bT("abstract-cosmetic-wheel-center")).d(c06310_zuArray);
        this.CI.m(new C05514_kt(this));
        this.p(this.CI);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.qA();
        this.qB();
        this.a(new C06234_yX(C06292_zc.CENTER, 100L));
    }

    @Override
    protected void open() {
        super.open();
        if (this.Cy != null) {
            this.Cy.validate();
        }
    }

    @Override
    public boolean a(char c2, int n, boolean bl, boolean bl2) {
        boolean bl3 = super.a(c2, n, bl, bl2);
        if (!bl3 && bl) {
            for (int i = 0; i < 6; ++i) {
                if (!this.Cy.R(i).aa(n)) continue;
                this.am(this.CI.aN(i));
                C05125_db.getInstance().fI().zW();
                bl3 = true;
                break;
            }
        }
        return bl3;
    }

    protected abstract void qA();

    protected abstract void qB();

    public abstract String aH(String var1);

    public abstract void am(int var1);
}

