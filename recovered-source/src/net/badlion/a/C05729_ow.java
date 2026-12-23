/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01326_Ac;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03890_afL;
import net.badlion.a.C03891_afM;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05681_oA;
import net.badlion.a.C05730_ox;
import net.badlion.a.C05731_oy;
import net.badlion.a.C05732_oz;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05729_ow
extends C06223_yM {
    public C05729_ow() {
        this.g(C05681_oA.class);
        this.aM(true);
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("quickplay-anchor")).d(new C06310_zu[]{new C01326_Ac(C01883_LC.b("Quickplay", new Object[0])).BV(), ((C06309_zt)new C06309_zt().bT("quickplay-game-title")).d(new C06310_zu[]{new C01328_Ae(C05272_gP.xr).bT("quickplay-game-title-icon"), new C01331_Ah(C01883_LC.b("Party Mode Games Configuration", new Object[0])).bT("quickplay-game-title-text")}), ((C06309_zt)new C06309_zt().bT("quickplay-game-party-config-buttons")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.cW("Launch")).bT("quickplay-game-party-buttons")).f(new C05730_ox(this)), ((C01312_AO)new C01312_AO(C01883_LC.cW("Toggle All On")).bT("quickplay-game-party-buttons")).f(new C05731_oy(this)), ((C01312_AO)new C01312_AO(C01883_LC.cW("Toggle All Off")).bT("quickplay-game-party-buttons")).f(new C05732_oz(this))}), ((C06309_zt)new C06309_zt().bT("quickplay-game-party-config-options")).l(this.ts())});
        this.p(c06309_zt);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private void ap(boolean bl) {
        for (C03890_afL c03890_afL : C05125_db.getInstance().getActiveModProfile().getQuickPlay().axN()) {
            for (C03891_afM c03891_afM : c03890_afL.axZ().values()) {
                c03891_afM.ayc().setValue(bl);
            }
        }
    }

    private Collection<C06310_zu<?>> ts() {
        ArrayList arrayList = new ArrayList();
        for (C03890_afL c03890_afL : C05125_db.getInstance().getActiveModProfile().getQuickPlay().axN()) {
            if (c03890_afL.getName().equalsIgnoreCase(C01883_LC.cW("Main Lobby")) || c03890_afL.getName().equalsIgnoreCase(C01883_LC.cW("Housing")) || c03890_afL.getName().equalsIgnoreCase(C01883_LC.cW("Skyblock"))) continue;
            for (Map.Entry<String, C03891_afM> entry : c03890_afL.axZ().entrySet()) {
                if (entry.getValue().getName().toLowerCase(Locale.ROOT).contains(C01883_LC.cW("go to lobby"))) continue;
                arrayList.add((C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("quickplay-game-party-config-options-option")).d(new C06310_zu[]{new C01331_Ah(c03890_afL.getName() + " - " + entry.getKey()).bT("quickplay-game-party-config-options-option-txt"), new C01346_Aw(entry.getValue().ayc()).bT("quickplay-game-party-config-options-option-toggle")}));
            }
        }
        return arrayList;
    }

    @Override
    public void close(boolean bl) {
        C05125_db.getInstance().getModProfileManager().aof();
        super.close(bl);
    }

    static /* synthetic */ void a(C05729_ow c05729_ow, boolean bl) {
        c05729_ow.ap(bl);
    }
}

