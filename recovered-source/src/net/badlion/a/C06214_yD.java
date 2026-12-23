/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package net.badlion.a;

import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01482_DZ;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01796_JV;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04966_azb;
import net.badlion.a.C04973_azi;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06257_yu;
import net.badlion.a.C06260_yx;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;
import org.apache.commons.lang3.StringUtils;

public class C06214_yD
extends C06257_yu {
    private String KH;

    public C06214_yD(C06223_yM c06223_yM, String string2, Set<C04973_azi> set) {
        this.b(c06223_yM);
        this.KH = string2;
        int n = 658;
        int n2 = 555;
        int n3 = 45;
        int n4 = 510;
        C01523_EN c01523_EN = (C01523_EN)((C01523_EN)((C01523_EN)((C01523_EN)new C01523_EN(C01883_LC.b("Search...", new Object[0]), string -> {
            this.KH = string;
            this.b(set);
        }, true).bT("voice-rounded-element-dark-style")).p(270.0f, 33.0f)).P(12.0f)).oc();
        c01523_EN.Eg().a(this.KH, true, false).cb(this.KH != null);
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("voice-main-container")).a(new C01796_JV(C06312_zw.N07716_b.COLUMN, C06312_zw.N07717_c.FLEX_START))).s(658.0f, 555.0f)).nx()).d(new C06310_zu[]{((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("voice-header-style")).p(658.0f, 45.0f)).y((C06310_zu<?>)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.SPACE_BETWEEN))).s(658.0f, 45.0f)).W(1.0f)).d(new C06310_zu[]{((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_START, C06312_zw.N07718_d.VISIBLE, C06312_zw.N07718_d.VISIBLE))).s(0.0f, 45.0f)).Z(4.0f)).d((C06310_zu)((C01331_Ah)((C01331_Ah)new C01331_Ah(C01883_LC.b("Manage Bans", new Object[0])).bT("voice-text-title-style")).R(12.0f)).O(10.0f)), ((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_END, C06312_zw.N07718_d.VISIBLE, C06312_zw.N07718_d.VISIBLE))).s(0.0f, 45.0f)).d(c01523_EN, (C06310_zu)((C01300_AC)((C01300_AC)((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vq).bT("voice-rounded-element-style")).f(() -> this.close(true))).R(4.0f)).P(8.0f)).O(8.0f)).nx())})), (C06310_zu)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.COLUMN, C06312_zw.N07717_c.FLEX_START, C06312_zw.N07718_d.HIDDEN, C06312_zw.N07718_d.SCROLL))).v(4.0f, 4.0f)).h(658.0f, 510.0f, 658.0f, 510.0f)).l(set.stream().filter(c04973_azi -> this.KH.isEmpty() || StringUtils.containsIgnoreCase((CharSequence)c04973_azi.getUsername(), (CharSequence)this.KH)).map(this::a).collect(Collectors.toList()))).a(C06260_yx.Tq)).D(0.0f)).B(4.0f)).E(4.0f)).ak(6)).L(true)).K(false)});
        this.aM(true);
        this.p(c01325_Ab);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private C06310_zu<?> a(C04973_azi c04973_azi) {
        AtomicReference atomicReference = new AtomicReference();
        C01348_Ay<?> c01348_Ay = C06260_yx.a(C01883_LC.b("Unban", new Object[0]), 80, () -> {
            C04966_azb.bnz().c(c04973_azi);
            ((C01348_Ay)atomicReference.get()).bj(true);
        });
        atomicReference.set(c01348_Ay);
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01807_Jg(5.0f))).a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.SPACE_BETWEEN))).h(618.0f, 80.0f, 618.0f, 80.0f)).t(5.0f, 10.0f)).d(new C06310_zu[]{((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_START, C06312_zw.N07718_d.VISIBLE, C06312_zw.N07718_d.VISIBLE))).s(0.0f, 80.0f)).Z(4.0f)).d(new C06310_zu[]{(C06310_zu)((C01482_DZ)((C01482_DZ)((C01482_DZ)new C01482_DZ(c04973_azi.getUuid(), C02797_aCO.csr).a(new C01809_Ji(4.0f))).a(new C01807_Jg(2.0f, C06260_yx.Tp))).oc()).p(54.0f, 54.0f), ((C01331_Ah)((C01331_Ah)new C01331_Ah(c04973_azi.getUsername()).oc()).R(13.0f)).bT("voice-text-content-style")}), ((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_END))).s(0.0f, 80.0f)).d(new C06310_zu[]{((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().N(40.0f)).M(90.0f)).oc()).d(c01348_Ay)})});
        c06309_zt.nx();
        return c06309_zt;
    }

    public void b(Set<C04973_azi> set) {
        C05125_db.getInstance().fI().o(C06214_yD.class);
        C06214_yD c06214_yD = new C06214_yD(this.zH(), this.KH, set);
        C05125_db.getInstance().fI().d(c06214_yD);
    }
}

