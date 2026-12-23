/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04377_aoV;
import net.badlion.a.C04380_aoY;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C04525_arK
extends C04380_aoY {
    public C04525_arK() {
        super("TarantulaSlayerTracker", C04377_aoV.TARANTULA, C05125_db.jd.n("skyblockaddons", "slayers/tarantula.png"));
        this.defaultBox.setPosition(C05521_l.MIDDLE_RIGHT, 0.4125f, 0.5f);
        this.bC(210, 9);
    }

    @Override
    public String apw() {
        return "Tarantula Slayer Tracker";
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && (!this.hideWhenOOB.isTrue() || C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isInSpidersDen() || C04083_ait.bhG.aGK() == C04377_aoV.TARANTULA);
    }

    @Override
    public void a(C02585_YP c02585_YP, float f2, boolean bl) {
        String string = C01883_LC.b("Show Only When in the Spider's Den/Doing Tarantula Quest", new Object[0]);
        c02585_YP.a(C02580_YK.GENERAL).b(string, (C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f2 - 20.0f, 30.0f, f2 - 20.0f, 300.0f)).d(new C06310_zu[]{(C06310_zu)((C01331_Ah)new C01331_Ah(string).bT("mod-list-options-option-sub-option-label")).aa(f2 - 100.0f), new C01346_Aw(this.hideWhenOOB).bT("mod-list-options-option-sub-option-toggle")}));
        super.a(c02585_YP, f2, bl);
    }
}

