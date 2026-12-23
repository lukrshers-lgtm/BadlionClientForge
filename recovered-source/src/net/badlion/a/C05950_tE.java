/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C03964_agg;
import net.badlion.a.C05125_db;
import net.badlion.a.C05951_tF;
import net.badlion.a.C05952_tG;
import net.badlion.a.C05953_tH;
import net.badlion.a.C05954_tI;
import net.badlion.a.C05959_tN;
import net.badlion.a.C05995_tx;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07040_co;

public class C05950_tE
extends C05959_tN {
    private final C05995_tx Ol;

    public C05950_tE(C05995_tx c05995_tx) {
        this.Ol = c05995_tx;
        this.p(this.wH());
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    protected C06310_zu<?> wH() {
        C01325_Ab c01325_Ab = (C01325_Ab)new C01325_Ab().bT("replay-effects-menu-center-container");
        List<C07040_co<C02613_Yr>> list = C03964_agg.bdD.get((Object)this.Ol);
        for (C07040_co<C02613_Yr> c07040_co : list) {
            C02613_Yr c02613_Yr = c07040_co.get();
            if (c02613_Yr == null) continue;
            C01348_Ay c01348_Ay = (C01348_Ay)((C01348_Ay)((C06310_zu)new C01348_Ay().f(new C05951_tF(this, c02613_Yr))).bT("button default-outline default-rounding")).bT("replay-effects-row-mods-container-mod");
            C06966_az c06966_az = new C06966_az(c02613_Yr.isEnabled());
            c01348_Ay.d(new C06310_zu[]{((C01328_Ae)new C01328_Ae(c02613_Yr.getIconTextureKey()).bT("smm-row-mods-container-mod-icon")).bx(true), new C01331_Ah(c02613_Yr.getDisplayName()).bT("replay-effects-mods-container-mod-text"), new C01346_Aw(c06966_az, new C05952_tG(this, c02613_Yr)).bT("smm-row-mods-container-mod-toggle")});
            c01325_Ab.d(new C06310_zu[]{c01348_Ay});
        }
        return ((C06309_zt)new C06309_zt().bT("replay-effects-menu-container")).d(new C06310_zu[]{new C01324_Aa(this.Ol.toString(), new C06310_zu[0]).d(new C05953_tH(this)), c01325_Ab});
    }

    private void q(C02613_Yr c02613_Yr) {
        C05954_tI c05954_tI = new C05954_tI(c02613_Yr);
        C05125_db.getInstance().fI().c(c05954_tI, false);
        this.close();
    }

    static /* synthetic */ void a(C05950_tE c05950_tE, C02613_Yr c02613_Yr) {
        c05950_tE.q(c02613_Yr);
    }
}

