/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01568_FF;
import net.badlion.a.C01570_FH;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05125_db;
import net.badlion.a.C05955_tJ;
import net.badlion.a.C05959_tN;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05954_tI
extends C05959_tN {
    private final C02613_Yr GR;

    public C05954_tI(C02613_Yr c02613_Yr) {
        this.GR = c02613_Yr;
        this.p(this.wH());
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    protected C06310_zu<?> wH() {
        C01325_Ab c01325_Ab = (C01325_Ab)new C01325_Ab().bT("replay-effects-menu-center-mod-settings");
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-effects-mod-options")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("smm-mod-options-header")).d(new C06310_zu[]{new C01331_Ah(this.GR.getDisplayName()).bT("smm-mod-options-header-title")})});
        this.j(c06309_zt);
        c01325_Ab.d(new C06310_zu[]{c06309_zt});
        return ((C06309_zt)new C06309_zt().bT("replay-effects-menu-container")).d(new C06310_zu[]{new C01324_Aa(this.GR.getDisplayName(), new C06310_zu[0]).d(new C05955_tJ(this)), c01325_Ab});
    }

    private void j(C06310_zu<?> c06310_zu) {
        Map<String, Map<C06310_zu<?>, String>> map = this.GR.getSettings(this.TW, 600.0f);
        for (Map.Entry<String, Map<C06310_zu<?>, String>> entry : map.entrySet()) {
            for (Map.Entry<C06310_zu<?>, String> entry2 : entry.getValue().entrySet()) {
                if (entry2.getKey() instanceof C01568_FF || entry2.getKey() instanceof C01570_FH && ((C01570_FH)entry2.getKey()).EG()) continue;
                c06310_zu.d(entry2.getKey());
            }
        }
    }
}

