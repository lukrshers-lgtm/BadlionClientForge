/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01730_II;
import net.badlion.a.C01796_JV;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C04966_azb;
import net.badlion.a.C04967_azc;
import net.badlion.a.C04968_azd;
import net.badlion.a.C04970_azf;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06219_yI;
import net.badlion.a.C06222_yL;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06257_yu;
import net.badlion.a.C06260_yx;
import net.badlion.a.C06262_yz;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.util.C07031_cf;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C06215_yE
extends C06257_yu {
    private static final Logger LOGGER = LogManager.getLogger(C06215_yE.class);
    private static final C07031_cf TB = new C07031_cf(3L, TimeUnit.SECONDS);
    private String KH;

    public C06215_yE(C06223_yM c06223_yM, @NotNull C04968_azd c04968_azd) {
        this(c06223_yM, null, c04968_azd);
    }

    public C06215_yE(C06223_yM c06223_yM, String string2, @NotNull C04968_azd c04968_azd) {
        this.b(c06223_yM);
        this.KH = string2;
        int n = 658;
        int n2 = 555;
        int n3 = 45;
        int n4 = 68;
        int n5 = 442;
        C01523_EN c01523_EN = (C01523_EN)((C01523_EN)((C01523_EN)((C01523_EN)new C01523_EN(C01883_LC.b("Search...", new Object[0]), string -> {
            this.KH = string;
            this.b(c04968_azd);
        }, true).bT("voice-rounded-element-dark-style")).p(270.0f, 33.0f)).P(12.0f)).oc();
        c01523_EN.Eg().a(this.KH, true, false).cb(this.KH != null);
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("voice-main-container")).a(new C01796_JV(C06312_zw.N07716_b.COLUMN, C06312_zw.N07717_c.SPACE_BETWEEN))).s(658.0f, 555.0f)).nx()).d(new C06310_zu[]{((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("voice-header-style")).p(658.0f, 45.0f)).y((C06310_zu<?>)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.SPACE_BETWEEN))).s(658.0f, 45.0f)).W(1.0f)).d(new C06310_zu[]{((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_START, C06312_zw.N07718_d.VISIBLE, C06312_zw.N07718_d.VISIBLE))).s(0.0f, 45.0f)).Z(4.0f)).d((C06310_zu)((C01331_Ah)((C01331_Ah)new C01331_Ah(c04968_azd.bnI().aLM()).bT("voice-text-title-style")).R(12.0f)).O(10.0f), (C06310_zu)((C01331_Ah)((C01331_Ah)new C01331_Ah(c04968_azd.bnJ().size() + " " + C01883_LC.b("users", new Object[0])).bT("voice-text-content-dim-style")).R(12.0f)).O(10.0f)), ((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_END, C06312_zw.N07718_d.VISIBLE, C06312_zw.N07718_d.VISIBLE))).s(0.0f, 45.0f)).d(c01523_EN, (C06310_zu)((C01300_AC)((C01300_AC)((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vq).bT("voice-rounded-element-style")).f(() -> this.close(false))).R(4.0f)).P(8.0f)).O(8.0f)).nx())})), (C06310_zu)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.CENTER, C06312_zw.N07718_d.HIDDEN, C06312_zw.N07718_d.SCROLL))).h(658.0f, 442.0f, 658.0f, 442.0f)).W(15.0f)).Z(110.0f)).l(this.a(c04968_azd))).a(C06260_yx.Tq)).D(0.0f)).B(4.0f)).E(4.0f)).ak(6)).L(true)).K(false), ((C01325_Ab)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("voice-footer-style")).a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_START, C06312_zw.N07718_d.HIDDEN, C06312_zw.N07718_d.HIDDEN))).h(658.0f, 68.0f, 658.0f, 68.0f)).d(new C06310_zu[]{((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_START, C06312_zw.N07718_d.FORCE, C06312_zw.N07718_d.FORCE))).h(329.0f, 68.0f, 329.0f, 68.0f)).Z(4.0f)).Y(2.0f)).y((C06310_zu<?>)C06260_yx.a(C05272_gP.wm, false, 26, 26, this::zk).y(new C01730_II(C01883_LC.b("Disconnect", new Object[0]), new String[0])))).d(C06260_yx.f(() -> this.b(c04968_azd))), ((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_END))).h(329.0f, 68.0f, 329.0f, 68.0f)).X(4.0f)).Y(2.0f)).d(!c04968_azd.bnK() ? null : C06260_yx.a(C05272_gP.wv, true, 24, 24, () -> C05125_db.getInstance().fI().a((C06223_yM)new C06219_yI(C04966_azb.bnz()::lm), true)).y(new C01730_II(C01883_LC.b("Invite Player to Room", new Object[0]), new String[0])), !c04968_azd.bnK() ? null : C06260_yx.a(C05272_gP.wl, true, 24, 24, () -> C05125_db.getInstance().fI().a((C06223_yM)new C06222_yL(), true)).y(new C01730_II(C01883_LC.b("Pin Management", new Object[0]), new String[0])))})});
        this.aM(true);
        this.p(c01325_Ab);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private void zk() {
        if (TB.aHa()) {
            C04966_azb.bnz().bom();
        } else {
            C04966_azb.bnB().a(C03056_aHI.N04018_a.WARNING, C01883_LC.b("Please wait a bit before doing this again!", new Object[0]));
        }
    }

    private List<C06262_yz> a(C04968_azd c04968_azd) {
        ArrayList<C06262_yz> arrayList = new ArrayList<C06262_yz>();
        ArrayList<C04967_azc> arrayList2 = new ArrayList<C04967_azc>(c04968_azd.bnJ());
        arrayList2.sort(Comparator.comparing(c04967_azc -> c04967_azc.bnF().map(C04970_azf::getUsername).orElse("")));
        for (C04967_azc c04967_azc2 : arrayList2) {
            String string;
            Optional<C04970_azf> optional = c04967_azc2.bnF();
            if (!optional.isPresent()) {
                LOGGER.warn("No peer data for {}", (Object)c04967_azc2.bnE());
                continue;
            }
            if (this.KH != null && !(string = this.KH.trim().toLowerCase(Locale.ROOT)).isEmpty() && !optional.get().getUsername().toLowerCase(Locale.ROOT).contains(string)) continue;
            arrayList.add(new C06262_yz(c04967_azc2, c04968_azd.bnK() && !c04967_azc2.bnH()));
        }
        return arrayList;
    }

    public void b(@NotNull C04968_azd c04968_azd) {
        C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
        c06227_yQ.o(C06215_yE.class);
        C06215_yE c06215_yE = new C06215_yE(this.zH(), this.KH, c04968_azd);
        c06227_yQ.a((C06223_yM)c06215_yE, true);
    }
}

