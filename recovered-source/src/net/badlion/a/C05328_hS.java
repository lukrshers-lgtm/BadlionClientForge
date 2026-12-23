/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C01600_Fl;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05329_hT;
import net.badlion.a.C05330_hU;
import net.badlion.a.C05331_hV;
import net.badlion.a.C05332_hW;
import net.badlion.a.C05959_tN;
import net.badlion.a.C05969_tX;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05328_hS
extends C06223_yM {
    public C05328_hS() {
        this.aM(true);
        this.c(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("full-screen-anchor-center-top")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("esc-menu-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("esc-menu-header")).d(new C01600_Fl("esc-menu")), ((C06309_zt)new C06309_zt().bT("esc-menu-buttons-container")).d(new C06310_zu[]{new C01312_AO("esc-menu-large-button", C05125_db.jg.cM()).f(new C05329_hT(this)), new C01312_AO("esc-menu-button", C05125_db.jg.getOptions()).f(new C05330_hU(this)), new C01312_AO("esc-menu-button", C01883_LC.b("Replay Options", new Object[0])).f(new C05331_hV(this)), new C01312_AO("esc-menu-large-button", C01883_LC.b("Exit Replay", new Object[0])).f(new C05332_hW(this))})})})});
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    protected void open() {
        for (C06223_yM c06223_yM : C05125_db.getInstance().fI().zZ()) {
            if (c06223_yM instanceof C05969_tX) {
                C05969_tX c05969_tX = (C05969_tX)c06223_yM;
                c05969_tX.az(true);
                c05969_tX.close();
            }
            if (!(c06223_yM instanceof C05959_tN)) continue;
            c06223_yM.close();
        }
        super.open();
    }
}

