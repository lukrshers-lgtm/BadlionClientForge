/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01521_EL;
import net.badlion.a.C01796_JV;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C04966_azb;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06258_yv;
import net.badlion.a.C06260_yx;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.util.C07049_cx;

public class C06220_yJ
extends C06258_yv {
    public C06220_yJ(String string2, C07049_cx<String> c07049_cx) {
        int n = 355;
        int n2 = 157;
        C07049_cx<String> c07049_cx2 = string -> {
            if (string == null) {
                return;
            }
            if ((string = string.trim()).trim().length() < 6) {
                C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Room security pin must be at least 6 characters long!", new Object[0]));
                return;
            }
            if (string.trim().length() > 16) {
                C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Room security pin must be under 16 characters long!", new Object[0]));
                return;
            }
            c07049_cx.update((String)string);
            this.close();
        };
        C01521_EL c01521_EL = (C01521_EL)((C01521_EL)new C01521_EL((C07049_cx<String>)null, c07049_cx2).p(217.0f, 33.0f)).nx();
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("voice-main-container")).a(new C01796_JV(C06312_zw.N07716_b.COLUMN, C06312_zw.N07717_c.FLEX_START))).h(355.0f, 157.0f, 355.0f, 157.0f)).nx()).d(new C06310_zu[]{((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_END))).s(355.0f, 0.0f)).v(8.0f, 8.0f)).Q(12.0f)).d((C06310_zu)((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vq).bT("voice-rounded-element-dark-style")).f(() -> this.close(false))).oc()).nx()), ((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.SPACE_BETWEEN))).s(355.0f, 0.0f)).Z(21.0f)).X(21.0f)).Q(16.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Enter Pin", new Object[0])).bT("voice-text-content-style"), c01521_EL}), ((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.CENTER))).s(355.0f, 0.0f)).Z(21.0f)).X(21.0f)).d((C06310_zu)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)new C01312_AO(string2).bT("voice-rounded-element-style")).f(() -> c07049_cx2.update(c01521_EL.Ej().DU()))).p(149.0f, 33.0f)).b(C06260_yx.Tm)).a(C06260_yx.Tl)).nx())});
        this.p(c01325_Ab);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}

