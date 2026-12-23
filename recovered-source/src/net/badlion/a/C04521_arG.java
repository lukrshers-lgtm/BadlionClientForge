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
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C04521_arG
extends C04380_aoY {
    public C04521_arG() {
        super("RevenantSlayerTracker", C04377_aoV.REVENANT, C05125_db.jd.n("skyblockaddons", "slayers/revenant.png"));
        this.h(new C04991_b(C05521_l.MIDDLE_CENTER, 0.5f, 0.5f, 251.0f, 200.0f, 1920, 1080));
        this.defaultBox.setPosition(C05521_l.MIDDLE_RIGHT, 0.4125f, 0.1723f);
        this.bC(185, 13);
    }

    @Override
    public String apw() {
        return "Revenant Slayer Tracker";
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && (this.hideWhenOOB.isFalse() || C04617_asx.getCurrentLocation() == C04617_asx.GRAVEYARD || C04617_asx.getCurrentLocation() == C04617_asx.COAL_MINE || C04083_ait.bhG.aGK() == C04377_aoV.REVENANT);
    }

    @Override
    public void a(C02585_YP c02585_YP, float f2, boolean bl) {
        String string = C01883_LC.b("Show Only When in the Crypts/Doing Revenant Quest", new Object[0]);
        c02585_YP.a(C02580_YK.GENERAL).b(string, (C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f2 - 20.0f, 30.0f, f2 - 20.0f, 300.0f)).d(new C06310_zu[]{(C06310_zu)((C01331_Ah)new C01331_Ah(string).bT("mod-list-options-option-sub-option-label")).aa(f2 - 100.0f), new C01346_Aw(this.hideWhenOOB).bT("mod-list-options-option-sub-option-toggle")}));
        super.a(c02585_YP, f2, bl);
    }
}

