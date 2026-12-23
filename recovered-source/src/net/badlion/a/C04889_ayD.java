/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04890_ayE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C04889_ayD
extends C05794_qH {
    private final C04890_ayE cnP;

    public C04889_ayD(Collection<C04852_axT> collection, Consumer<List<C04852_axT>> consumer) {
        super(false);
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().c("popup-menu-header", "lite-popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Import Waypoints", new Object[0])).c("popup-menu-header-title", "lite-popup-menu-header-title"), new C01299_AB("lite-popup-menu").f(() -> this.close(true))});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        this.cnP = new C04890_ayE(600.0f, collection, true);
        c06310_zuArray2[0] = this.cnP;
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().c("popup-menu-anchor", "lite-popup-menu-anchor", "export-waypoints-popup-container")).d(c06310_zuArray2);
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().c("popup-menu-footer", "lite-popup-menu-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Close", new Object[0])).f(() -> this.close(true))).c("popup-menu-btn", "lite-popup-menu-btn"), ((C01312_AO)new C01312_AO(C01883_LC.b("Import", new Object[0])).f(() -> {
            consumer.accept(this.cnP.blI());
            this.close(true);
        })).c("popup-menu-btn", "lite-popup-menu-btn")});
        Object t = ((C01325_Ab)new C01325_Ab().c("popup-menu", "lite-popup-menu")).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.bQ("waypoints-edit-waypoint-visual-menu");
        this.init();
        this.aG(false);
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}

