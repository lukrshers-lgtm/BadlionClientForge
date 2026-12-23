/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01343_At;
import net.badlion.a.C01576_FN;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04843_axK;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;

public class C05623_mw
extends C06223_yM {
    private final C01325_Ab<?> FI;

    public C05623_mw() {
        C04843_axK c04843_axK = C05125_db.getInstance().getActiveModProfile().getWaypoints();
        String string = c04843_axK.isEnabled() ? C01883_LC.b("Enabled", new Object[0]) : C01883_LC.b("Disabled", new Object[0]);
        String string2 = c04843_axK.isEnabled() ? "cmm-mod-options-footer-enable-btn" : "cmm-mod-options-footer-disable-btn";
        C01312_AO c01312_AO = new C01312_AO(string);
        C01343_At.N02094_a n02094_a = () -> {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Reset Mod", new Object[0]), C01883_LC.b("Are you sure you want to reset {0}", c04843_axK.getDisplayName()), C01883_LC.b("Reset", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.DELETE, bl -> {
                if (bl.booleanValue()) {
                    c04843_axK.reset();
                    C05125_db.getInstance().fI().m(C05623_mw.class);
                }
            });
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
        };
        C01343_At.N02094_a n02094_a2 = () -> {
            if (!c04843_axK.isForceDisabled() && !c04843_axK.isForceEnabled()) {
                c04843_axK.setEnabled(!c04843_axK.isEnabled());
                String string = c04843_axK.isEnabled() ? C01883_LC.b("Enabled", new Object[0]) : C01883_LC.b("Disabled", new Object[0]);
                String string2 = c04843_axK.isEnabled() ? "cmm-mod-options-footer-enable-btn" : "cmm-mod-options-footer-disable-btn";
                String string3 = !c04843_axK.isEnabled() ? "cmm-mod-options-footer-enable-btn" : "cmm-mod-options-footer-disable-btn";
                c01312_AO.setLabel(string);
                c01312_AO.bU(string3);
                c01312_AO.bT(string2);
                c01312_AO.Bl();
            }
        };
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = new C01324_Aa(C01883_LC.b("Waypoints", new Object[0]), new C06310_zu[0]);
        this.FI = (C01325_Ab)new C01325_Ab().bT("waypoints-menu-container");
        c06310_zuArray[1] = this.FI;
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("waypoints-menu-footer")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("waypoints-menu-footer-content")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Reset Mod", new Object[0])).bT("cmm-mod-options-footer-reset-btn")).f(n02094_a), ((C01312_AO)c01312_AO.bT(string2)).f(n02094_a2)})});
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("waypoints-menu-root")).d(c06310_zuArray);
        this.p(c01325_Ab);
        this.init();
        this.rI();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private void rI() {
        for (C06310_zu<?> object2 : this.FI.getChildren()) {
            object2.rE();
        }
        this.FI.Bi();
        C04843_axK c04843_axK = C05125_db.getInstance().getActiveModProfile().getWaypoints();
        Map<String, Map<C06310_zu<?>, String>> map = c04843_axK.a(this.TW, 984.0f, this::rI);
        for (Map.Entry<String, Map<C06310_zu<?>, String>> entry : map.entrySet()) {
            C01576_FN c01576_FN = new C01576_FN(c04843_axK, null, entry.getKey(), 1000.0f);
            for (Map.Entry<C06310_zu<?>, String> entry2 : entry.getValue().entrySet()) {
                c01576_FN.a(entry2.getValue(), entry2.getKey());
            }
            this.FI.y(c01576_FN);
            c01576_FN.k(this);
        }
        this.FI.Bl();
    }
}

