/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01796_JV;
import net.badlion.a.C01872_Ks;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C04942_azD;
import net.badlion.a.C04966_azb;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06221_yK;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06257_yu;
import net.badlion.a.C06259_yw;
import net.badlion.a.C06260_yx;
import net.badlion.a.C06261_yy;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.util.C07031_cf;
import org.jetbrains.annotations.NotNull;

public class C06213_yC
extends C06257_yu {
    public static final C07031_cf TA = new C07031_cf(2L, TimeUnit.SECONDS);
    private String KH;

    public C06213_yC(C06223_yM c06223_yM, @NotNull Set<C04942_azD> set) {
        this(c06223_yM, "", set);
    }

    public C06213_yC(C06223_yM c06223_yM, String string2, @NotNull Set<C04942_azD> set) {
        this.b(c06223_yM);
        this.KH = string2;
        int n = 658;
        int n2 = 555;
        int n3 = 45;
        int n4 = 68;
        int n5 = 637;
        int n6 = 49;
        int n7 = 442;
        Optional<C04942_azD> optional = set.stream().filter(C04942_azD::bnK).findFirst();
        C01523_EN c01523_EN = (C01523_EN)((C01523_EN)new C01523_EN(C01883_LC.b("Search...", new Object[0]), string -> {
            this.KH = string;
            this.b(set);
        }, true).p(637.0f, 33.0f)).bT("voice-rounded-element-style");
        c01523_EN.Eg().a(this.KH, true, false).cb(this.KH != null);
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("voice-main-container")).a(new C01796_JV(C06312_zw.N07716_b.COLUMN, C06312_zw.N07717_c.FLEX_START))).s(658.0f, 555.0f)).nx()).d(new C06310_zu[]{((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("voice-header-style")).p(658.0f, 45.0f)).y((C06310_zu<?>)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_START))).s(658.0f, 45.0f)).W(1.0f)).d(new C06310_zu[]{((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_START))).s(329.0f, 45.0f)).Z(4.0f)).y((C06310_zu)((C01331_Ah)((C01331_Ah)new C01331_Ah(C01883_LC.b("Voice Lobby", new Object[0])).bT("voice-text-title-style")).R(12.0f)).O(10.0f)), ((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_END))).s(329.0f, 45.0f)).y((C06310_zu)((C01300_AC)((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vq).bT("voice-rounded-element-style")).f(this::close)).P(8.0f)).O(8.0f)).nx())})), (C06310_zu)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.COLUMN, C06312_zw.N07717_c.FLEX_START, C06312_zw.N07718_d.HIDDEN, C06312_zw.N07718_d.SCROLL))).h(658.0f, 442.0f, 658.0f, 442.0f)).W(10.0f)).Z(11.0f)).d(!set.isEmpty() ? c01523_EN : (C06310_zu)((C01331_Ah)((C01331_Ah)new C01331_Ah(C01883_LC.b("No rooms available", new Object[0])).bT("voice-text-content-dim-style")).a(C01872_Ks.N02669_a.CENTER)).od())).l(this.a(637, 49, set))).a(C06260_yx.Tq)).D(0.0f)).B(4.0f)).E(4.0f)).ak(6)).L(true)).K(false), ((C01325_Ab)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("voice-footer-style")).a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_START, C06312_zw.N07718_d.HIDDEN, C06312_zw.N07718_d.HIDDEN))).s(658.0f, 68.0f)).d(new C06310_zu[]{((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_START, C06312_zw.N07718_d.FORCE, C06312_zw.N07718_d.FORCE))).h(329.0f, 68.0f, 329.0f, 68.0f)).Z(4.0f)).Y(2.0f)).d(C06260_yx.f(() -> this.b(set))), ((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_END))).s(329.0f, 68.0f)).X(4.0f)).Y(2.0f)).d((C06310_zu)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)new C01312_AO(optional.isPresent() ? C01883_LC.b("Join Own Room", new Object[0]) : C01883_LC.b("Create Room", new Object[0])).bT("voice-rounded-element-style")).f(() -> this.a(optional))).p(149.0f, 33.0f)).P(12.0f)).oc()).b(C06260_yx.Tm)).a(C06260_yx.Tl)).nx())})});
        this.aM(true);
        this.p(c01325_Ab);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private void a(Optional<C04942_azD> optional) {
        if (TA.aHa()) {
            if (!optional.isPresent()) {
                C05125_db.getInstance().fI().a((C06223_yM)new C06221_yK(), true);
                return;
            }
            new C06259_yw(optional.get()).zg();
            this.close(false);
        } else {
            C04966_azb.bnB().a(C03056_aHI.N04018_a.WARNING, C01883_LC.b("Please wait a bit before doing this again!", new Object[0]));
        }
    }

    private List<C06310_zu<?>> a(int n, int n2, Set<C04942_azD> set) {
        ArrayList arrayList = new ArrayList();
        for (C04942_azD c04942_azD : set) {
            String string;
            if (this.KH != null && !(string = this.KH.trim().toLowerCase(Locale.ROOT)).isEmpty() && !c04942_azD.aLM().toLowerCase(Locale.ROOT).contains(string)) continue;
            arrayList.add(new C06261_yy(n, n2, c04942_azD));
        }
        return arrayList;
    }

    public void b(@NotNull Set<C04942_azD> set) {
        C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
        c06227_yQ.o(C06213_yC.class);
        C06213_yC c06213_yC = new C06213_yC(this.zH(), this.KH, set);
        c06227_yQ.a((C06223_yM)c06213_yC, true);
    }
}

