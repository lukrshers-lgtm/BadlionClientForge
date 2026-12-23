/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01730_II;
import net.badlion.a.C01796_JV;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C04942_azD;
import net.badlion.a.C04966_azb;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06213_yC;
import net.badlion.a.C06259_yw;
import net.badlion.a.C06260_yx;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;

public class C06261_yy
extends C01348_Ay<C06261_yy> {
    private final C04942_azD roomData;

    public C06261_yy(int n, int n2, C04942_azD c04942_azD) {
        this.roomData = c04942_azD;
        this.a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_START));
        this.s(n, n2);
        this.O(10.0f);
        this.bT("voice-rounded-element-style");
        this.a(new C01856_Kc[]{C01856_Kc.MOUSE_DOUBLE_CLICK});
        this.y((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_START))).s((float)n / 2.0f, n2)).d((C06310_zu)((C01331_Ah)((C01331_Ah)new C01331_Ah(c04942_azD.aLM()).bT("voice-text-content-style")).R(16.0f)).O(12.0f), this.a(c04942_azD)));
        this.y((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_END))).s((float)n / 2.0f, n2)).d(!c04942_azD.boD() ? null : (C06310_zu)((C01328_Ae)((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.wl).a(C06260_yx.Tn)).p(18.0f, 21.0f)).P(8.0f)).O(12.0f), (C06310_zu)((C01331_Ah)((C01331_Ah)((C01331_Ah)new C01331_Ah(c04942_azD.boE() + "/" + c04942_azD.boF()).bT("voice-text-content-dim-style")).P(2.0f)).O(12.0f)).Q(0.0f), (C06310_zu)((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.yR).p(22.0f, 25.0f)).P(16.0f)).O(12.0f)));
        this.y(new C01730_II(C01883_LC.b("Double Click to Join", new Object[0]), new String[0]));
        this.nx();
    }

    private C06310_zu<?> a(C04942_azD c04942_azD) {
        if (c04942_azD.boH()) {
            return (C06310_zu)((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.zG).p(21.0f, 21.0f)).R(8.0f)).O(14.0f);
        }
        if (c04942_azD.boG()) {
            return (C06310_zu)((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.zF).p(21.0f, 21.0f)).R(8.0f)).O(15.0f);
        }
        return null;
    }

    @Override
    public boolean n(int n, int n2, int n3) {
        if (C06213_yC.TA.aHa()) {
            new C06259_yw(this.roomData).zg();
        } else {
            C04966_azb.bnB().a(C03056_aHI.N04018_a.WARNING, C01883_LC.b("Please wait a bit before doing this again!", new Object[0]));
        }
        return true;
    }
}

