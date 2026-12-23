/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.concurrent.TimeUnit;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01796_JV;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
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
import net.badlion.clientcommon.util.C07031_cf;
import org.jetbrains.annotations.Nullable;

public class C06221_yK
extends C06258_yv {
    public static final C07031_cf TE = new C07031_cf(5L, TimeUnit.SECONDS);

    public C06221_yK() {
        int n = 400;
        int n2 = 200;
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("voice-main-container")).a(new C01796_JV(C06312_zw.N07716_b.COLUMN, C06312_zw.N07717_c.FLEX_START))).s(400.0f, 200.0f)).nx()).d(new C06310_zu[]{((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_END))).s(400.0f, 0.0f)).v(8.0f, 8.0f)).Y(0.0f)).Q(4.0f)).d((C06310_zu)((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vq).bT("voice-rounded-element-dark-style")).f(() -> this.close(false))).oc()).nx()), ((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.CENTER))).s(400.0f, 0.0f)).Q(10.0f)).y((C06310_zu)((C01331_Ah)((C01331_Ah)new C01331_Ah(C01883_LC.b("Do you want to protect your room with a pin?{0}Setting a security pin for your room is{0}strongly recommended for enhanced{0}security & privacy.", "\n")).bT("voice-text-content-style")).N(true)).a(C01331_Ah.N02081_a.HALF, C01331_Ah.N02081_a.ZERO)), ((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.CENTER))).s(400.0f, 0.0f)).Z(21.0f)).X(21.0f)).d((C06310_zu)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("No Thanks", new Object[0])).bT("voice-rounded-element-style")).f(() -> this.bO(null))).p(149.0f, 33.0f)).b(C06260_yx.Tm)).a(C06260_yx.Tl)).P(12.0f)).nx(), (C06310_zu)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Set Pin", new Object[0])).bT("voice-rounded-element-style")).f(() -> {
            this.close(false);
            C05125_db.getInstance().fI().a((C06223_yM)new C06220_yJ(C01883_LC.b("OK", new Object[0]), this::bO), true);
        })).p(149.0f, 33.0f)).b(C06260_yx.Tm)).a(C06260_yx.Tl)).nx())});
        this.p(c01325_Ab);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private void bO(@Nullable String string) {
        if (!TE.aHa()) {
            C04966_azb.bnB().a(C03056_aHI.N04018_a.WARNING, C01883_LC.b("Please wait a bit before doing this again!", new Object[0]));
            return;
        }
        if (string != null && (string = string.trim()).isEmpty()) {
            string = null;
        }
        this.close();
        C04966_azb.bnz().lk(string);
        C04966_azb.bnB().a(C03056_aHI.N04018_a.INFO, C01883_LC.b("Creating room, please wait...", new Object[0]));
    }
}

