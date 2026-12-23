/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01796_JV;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04966_azb;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06220_yJ;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06258_yv;
import net.badlion.a.C06260_yx;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;

public class C06222_yL
extends C06258_yv {
    public C06222_yL() {
        int n = 355;
        int n2 = 157;
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("voice-main-container")).a(new C01796_JV(C06312_zw.N07716_b.COLUMN, C06312_zw.N07717_c.FLEX_START))).h(355.0f, 157.0f, 355.0f, 157.0f)).nx()).d(new C06310_zu[]{((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_END))).s(355.0f, 0.0f)).v(8.0f, 8.0f)).Q(20.0f)).d((C06310_zu)((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vq).bT("voice-rounded-element-dark-style")).f(() -> this.close(false))).oc()).nx()), ((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.SPACE_BETWEEN))).s(355.0f, 0.0f)).Z(21.0f)).X(21.0f)).d((C06310_zu)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Change Pin", new Object[0])).bT("voice-rounded-element-style")).f(() -> C05125_db.getInstance().fI().a((C06223_yM)new C06220_yJ(C01883_LC.b("OK", new Object[0]), string -> {
            C04966_azb.bnz().ll((String)string);
            this.close();
        }), true))).p(149.0f, 33.0f)).b(C06260_yx.Tm)).a(C06260_yx.Tl)).nx(), (C06310_zu)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Remove Pin", new Object[0])).bT("voice-rounded-element-style")).f(() -> {
            C04966_azb.bnz().ll(null);
            this.close();
        })).p(149.0f, 33.0f)).b(C06260_yx.Tm)).a(C06260_yx.Tl)).nx())});
        this.p(c01325_Ab);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}

