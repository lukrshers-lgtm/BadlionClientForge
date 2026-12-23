/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C04843_axK;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04890_ayE;
import net.badlion.a.C04926_ayo;
import net.badlion.a.C05125_db;
import net.badlion.a.C05657_nd;
import net.badlion.a.C05794_qH;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.Pair;

public class C04888_ayC
extends C05794_qH {
    private final C04890_ayE cnP;
    private String cnQ = C04926_ayo.bmM()[0].getA();
    private String[] cnR = (String[])Arrays.stream(C04926_ayo.bmM()).map(pair -> (String)pair.getA()).toArray(String[]::new);

    public C04888_ayC(List<C04852_axT> list) {
        super(false);
        C04843_axK c04843_axK = C05125_db.getInstance().getActiveModProfile().getWaypoints();
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().c("popup-menu-header", "lite-popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Export Waypoints", new Object[0])).c("popup-menu-header-title", "lite-popup-menu-header-title"), new C01299_AB("lite-popup-menu").f(() -> this.close(true))});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = (C06310_zu)new C02654_Zf<String>(C01883_LC.b("Export format", new Object[0]), this.cnQ, this.cnR, string -> {
            this.cnQ = string;
        }).a(c04843_axK, 600 + (C05125_db.getInstance().fu().hl() == C05657_nd.CENTER ? 16 : 12)).getValue();
        this.cnP = new C04890_ayE(600.0f, list, false);
        c06310_zuArray2[1] = this.cnP;
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().c("popup-menu-anchor", "lite-popup-menu-anchor", "export-waypoints-popup-container")).d(c06310_zuArray2);
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().c("popup-menu-footer", "lite-popup-menu-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Close", new Object[0])).f(() -> this.close(true))).c("popup-menu-btn", "lite-popup-menu-btn"), ((C01312_AO)new C01312_AO(C01883_LC.b("Export to Clipboard", new Object[0])).f(() -> {
            this.export();
            this.close(true);
        })).c("popup-menu-btn", "lite-popup-menu-btn", "waypoints-export-export-button")});
        Object t = ((C01325_Ab)new C01325_Ab().c("popup-menu", "lite-popup-menu")).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.bQ("waypoints-edit-waypoint-visual-menu");
        this.init();
        this.aG(false);
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private void export() {
        try {
            C04926_ayo c04926_ayo = null;
            for (Pair<String, Class<C04926_ayo>> pair : C04926_ayo.bmM()) {
                if (!pair.getA().equals(this.cnQ)) continue;
                c04926_ayo = pair.getB().getConstructor(Collection.class).newInstance(this.cnP.blI());
            }
            String string = c04926_ayo.bmN();
            C05125_db.jG.eH(string);
        }
        catch (Exception exception) {
            C05125_db.jp.b(() -> C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("An error occured", new Object[0]), C01883_LC.b("Failed to export your waypoints!", new Object[0]), C01883_LC.b("OK", new Object[0]), null, null), true), 50L);
        }
    }
}

