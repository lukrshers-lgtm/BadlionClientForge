/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.Collections;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01341_Ar;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01489_Dg;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C05112_dO;
import net.badlion.a.C05184_eh;
import net.badlion.a.C05285_gc;
import net.badlion.a.C05843_rD;
import net.badlion.a.C05845_rF;
import net.badlion.a.C05846_rG;
import net.badlion.a.C05847_rH;
import net.badlion.a.C05848_rI;
import net.badlion.a.C05849_rJ;
import net.badlion.a.C05850_rK;
import net.badlion.a.C05851_rL;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05844_rE
extends C05843_rD {
    @C02752_aBW
    public static final String Mt = C01883_LC.b("Profile Settings", new Object[0]);
    private final C02608_Ym Mu;

    public C05844_rE(C02608_Ym c02608_Ym) {
        this.Mu = c02608_Ym;
        this.bp(Mt);
    }

    @Override
    public Collection<C06310_zu<?>> vR() {
        C05184_eh c05184_eh = this.Mu.getTextModeSettings();
        C05112_dO c05112_dO = this.Mu.getGraphicModeSettings();
        return Collections.singleton(((C06309_zt)new C06309_zt().bT("profile-menu-settings-container")).d(new C06310_zu[]{((C01325_Ab)((C01325_Ab)new C01325_Ab().c("profile-menu-settings-sub-container", "profile-center-menu-sub-container")).bT("profile-menu-settings-sub-container-first")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("profile-menu-settings-sub-container-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Text Mode", new Object[0])).c("profile-menu-text", "profile-center-menu-label")}), ((C06309_zt)new C06309_zt().bT("profile-menu-settings-sub-container-main")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("lite-profile-menu-settings-line")).d(new C06310_zu[]{new C01346_Aw(c05184_eh.jp(), new C05845_rF(this)).bT("lite-profile-menu-toggle"), new C01331_Ah(C01883_LC.b("Text Shadow", new Object[0])).bT("lite-profile-menu-text")}), ((C06309_zt)new C06309_zt().bT("lite-profile-menu-settings-line")).d(new C06310_zu[]{new C01346_Aw(c05184_eh.iG()).bT("lite-profile-menu-toggle"), new C01331_Ah(C01883_LC.b("Badlion Font", new Object[0])).bT("lite-profile-menu-text")}), ((C06309_zt)new C06309_zt().bT("lite-profile-menu-settings-line")).d(new C06310_zu[]{new C01322_AY(c05184_eh.jK(), true, true, false).bT("lite-profile-menu-color-picker"), new C01331_Ah(C01883_LC.b("Value", new Object[0])).bT("lite-profile-menu-text")}), ((C06309_zt)new C06309_zt().bT("lite-profile-menu-settings-line")).d(new C06310_zu[]{new C01322_AY(c05184_eh.jJ(), true, true, false).bT("lite-profile-menu-color-picker"), new C01331_Ah(C01883_LC.b("Prefix", new Object[0])).bT("lite-profile-menu-text")}), ((C06309_zt)new C06309_zt().bT("lite-profile-menu-settings-line")).d(new C06310_zu[]{new C01341_Ar(new C05846_rG(this, c05184_eh), c05184_eh.jQ().isEnabled()).bT("lite-profile-menu-checkbox"), new C01322_AY(c05184_eh.jQ(), true, true, false).bT("lite-profile-menu-color-picker"), new C01331_Ah(C01883_LC.b("Brackets", new Object[0])).bT("lite-profile-menu-text")}), ((C06309_zt)new C06309_zt().bT("lite-profile-menu-settings-line")).d(new C06310_zu[]{new C01341_Ar(new C05847_rH(this, c05184_eh), c05184_eh.jj().isEnabled()).bT("lite-profile-menu-checkbox"), new C01322_AY(c05184_eh.jj(), true, true, false).bT("lite-profile-menu-color-picker"), new C01331_Ah(C01883_LC.b("Prefix Brackets", new Object[0])).bT("lite-profile-menu-text")}), ((C06309_zt)new C06309_zt().bT("lite-profile-menu-settings-line")).d(new C06310_zu[]{new C01489_Dg<C05285_gc>(c05184_eh.jO().getValue(), C05285_gc.values(), new C05848_rI(this, c05184_eh), new C05849_rJ(this)).bT("lite-profile-menu-dropdown"), new C01331_Ah(C01883_LC.b("Bracket Format", new Object[0])).bT("lite-profile-menu-text")})})}), ((C01325_Ab)new C01325_Ab().c("profile-menu-settings-sub-container", "profile-center-menu-sub-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("profile-menu-settings-sub-container-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Graphics", new Object[0])).c("profile-menu-text", "profile-center-menu-label")}), ((C06309_zt)new C06309_zt().bT("profile-menu-settings-sub-container-main")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("lite-profile-menu-settings-line")).d(new C06310_zu[]{new C01346_Aw(c05112_dO.jp(), new C05850_rK(this)).bT("lite-profile-menu-toggle"), new C01331_Ah(C01883_LC.b("Text Shadow", new Object[0])).bT("lite-profile-menu-text")}), ((C06309_zt)new C06309_zt().bT("lite-profile-menu-settings-line")).d(new C06310_zu[]{new C01346_Aw(c05112_dO.iG()).bT("lite-profile-menu-toggle"), new C01331_Ah(C01883_LC.b("Badlion Font", new Object[0])).bT("lite-profile-menu-text")}), ((C06309_zt)new C06309_zt().bT("lite-profile-menu-settings-line")).d(new C06310_zu[]{new C01322_AY(c05112_dO.jg(), true, true, true).bT("lite-profile-menu-color-picker"), new C01331_Ah(C01883_LC.b("Background", new Object[0])).bT("lite-profile-menu-text")}), ((C06309_zt)new C06309_zt().bT("lite-profile-menu-settings-line")).d(new C06310_zu[]{new C01322_AY(c05112_dO.ji(), true, true, false).bT("lite-profile-menu-color-picker"), new C01331_Ah(C01883_LC.b("Text", new Object[0])).bT("lite-profile-menu-text")}), ((C06309_zt)new C06309_zt().bT("lite-profile-menu-settings-line")).d(new C06310_zu[]{new C01341_Ar(new C05851_rL(this, c05112_dO), c05112_dO.jj().isEnabled()).bT("lite-profile-menu-checkbox"), new C01322_AY(c05112_dO.jj(), true, true, false).bT("lite-profile-menu-color-picker"), new C01331_Ah(C01883_LC.b("Brackets", new Object[0])).bT("lite-profile-menu-text")}), ((C06309_zt)new C06309_zt().bT("lite-profile-menu-settings-line")).d(new C06310_zu[]{new C01346_Aw(c05112_dO.jo()).bT("lite-profile-menu-toggle"), new C01331_Ah(C01883_LC.b("Rounded Corners", new Object[0])).bT("lite-profile-menu-text")})})})}));
    }
}

