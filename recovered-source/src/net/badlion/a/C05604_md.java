/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01535_EZ;
import net.badlion.a.C01591_Fc;
import net.badlion.a.C01787_JM;
import net.badlion.a.C01803_Jc;
import net.badlion.a.C01804_Jd;
import net.badlion.a.C01860_Kg;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05106_dI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05187_ek;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05295_gm;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06236_yZ;
import net.badlion.a.C06264_zA;
import net.badlion.a.C06267_zD;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.emotes.emotes.C06353_a;
import net.badlion.clientcommon.emotes.emotes.Emote;

public class C05604_md
extends C06223_yM {
    private final C01591_Fc EQ;
    private final List<C01348_Ay<?>> ER = new ArrayList();
    private C01348_Ay<?> ES;
    private boolean cx = false;

    public C05604_md(C06223_yM c06223_yM, List<Integer> list) {
        this.aO(false);
        this.g(c06223_yM.getClass());
        this.aV(true);
        boolean bl = C05125_db.getInstance().getWrapper().getPermissions().contains("insider");
        C05295_gm c05295_gm = C05125_db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().iR();
        String string = Calendar.getInstance(TimeZone.getTimeZone("UTC")).getDisplayName(2, 2, Locale.ENGLISH);
        String string2 = (Object)((Object)C02489_WZ.GOLD) + C05125_db.minecraft.lT().getUsername() + (Object)((Object)C02489_WZ.RESET);
        String string3 = bl ? C01883_LC.b("Hey {0}! You have unlocked a new set of emotes!", string2) : C01883_LC.b("Hey {0}! for {1} you can earn a set of 5 emotes every month!", string2, "$3.99");
        String string4 = bl ? C01883_LC.b("Use them in-game via the emote menu (press {0} in-game to open)", (Object)((Object)C02489_WZ.GOLD) + c05295_gm.getName() + (Object)((Object)C02489_WZ.RESET)) : C01883_LC.b("Purchase our Premium rank to earn these rewards and much more!", new Object[0]);
        String string5 = bl ? C01883_LC.b("CLAIM ALL", new Object[0]) : C01883_LC.b("BUY NOW", new Object[0]);
        Emote emote = C05125_db.getInstance().fk().Z(list.get(0));
        this.EQ = new C01591_Fc(emote);
        this.ER.addAll(this.i(list));
        C02797_aCO c02797_aCO = new C02797_aCO(-16777216);
        C02797_aCO c02797_aCO2 = new C02797_aCO(0);
        C01343_At.N02094_a n02094_a = () -> {
            if (bl) {
                this.close(true);
            } else {
                try {
                    C05125_db.minecraft.dI(C02535_XS.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", "monthly-emote-upsell"));
                }
                catch (URISyntaxException uRISyntaxException) {
                    C05125_db.minecraft.dI("https://store.badlion.net/category/premium");
                }
            }
        };
        Object t = ((C01325_Ab)((C01325_Ab)new C01325_Ab().a(c02797_aCO)).bT("full-screen-menu-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().a(C01787_JM.anm).bT("insider-full-screen-menu-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("insider-emote-menu-main-container")).d(new C06310_zu[]{((C06264_zA)new C01535_EZ(C05272_gP.zJ, c02797_aCO, c02797_aCO2, c02797_aCO, c02797_aCO2).bT("insider-emote-menu-main-container-text-content")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("insider-emote-menu-main-container-text-content-icon")).d(new C06310_zu[]{new C01331_Ah(string).bT("insider-emote-menu-title-container-month"), new C06267_zD(C05272_gP.zK.nz()).bT("insider-emote-menu-title-container-subtitle-prem"), ((C06309_zt)new C06309_zt().bT("insider-emote-menu-text-container")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(string3).N(true)).bT("insider-emote-menu-text-content")}), ((C06309_zt)new C06309_zt().bT("insider-emote-menu-text-container")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(string4).N(true)).bT("insider-emote-menu-text-content")}), ((C06309_zt)new C06309_zt().bT("insider-emote-menu-text-container")).d(new C06310_zu[]{((C01312_AO)((C01312_AO)new C01312_AO(string5).a(new C01803_Jc().a(C01804_Jd.INFINITE))).bT("insider-emote-menu-text-button")).f(n02094_a)})})}), (C06310_zu)this.EQ.o(0.33f, 1.0f), ((C01325_Ab)new C01325_Ab().bT("insider-emote-menu-bottom-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("insider-emote-menu-exit-btn-container")).d(new C06310_zu[]{((C01300_AC)new C01300_AC("premium-menu-pause-play", C05272_gP.xh).f(() -> {
            this.cx = !this.cx;
            C01787_JM.anm.cT(this.cx);
        })).i(() -> !this.cx ? C05272_gP.xh : C05272_gP.xg), new C01299_AB("premium-menu-search").f(() -> this.close(true))}), bl ? ((C06309_zt)new C06309_zt().c("insider-emote-menu-thank-you-container", "thank-you-padding-emote")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("THANK YOU!", new Object[0])).c(new C06236_yZ(1000L, 300L))).bT("insider-emote-menu-thank-you-text")}) : null})}), ((C01325_Ab)new C01325_Ab().bT("insider-emote-menu-stripes")).d((C06310_zu)((C01325_Ab)((C01325_Ab)new C01325_Ab().L(1.0f)).K(0.15f)).a(new C02797_aCO(-14826497)), (C06310_zu)((C01325_Ab)((C01325_Ab)new C01325_Ab().L(1.0f)).K(0.26f)).a(C02797_aCO.afV), (C06310_zu)((C01325_Ab)((C01325_Ab)new C01325_Ab().L(1.0f)).K(0.59f)).a(new C02797_aCO(-741078))), ((C01325_Ab)((C01325_Ab)new C01325_Ab().K(1.0f)).b(new C01860_Kg())).a(C01787_JM.ann).d(new C06310_zu[]{((C01325_Ab)((C01325_Ab)new C01325_Ab().a(new C02797_aCO(0x66000000))).bT("insider-emote-menu-emote-selection-container")).l(this.ER)})})});
        this.a(new C06234_yX(C06292_zc.CENTER, 400L));
        this.p((C06310_zu<?>)t);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    protected void open() {
        super.open();
        for (C01348_Ay<?> c01348_Ay : this.ER) {
            c01348_Ay.AY();
        }
    }

    private void a(Emote emote, C01348_Ay<?> c01348_Ay) {
        this.EQ.e(emote);
        if (this.ES != null) {
            this.ES.bU("insider-emote-menu-emote-selected");
        }
        this.ES = c01348_Ay;
        if (this.ES != null) {
            this.ES.bT("insider-emote-menu-emote-selected");
        }
    }

    private List<C01348_Ay<?>> i(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        C05187_ek c05187_ek = C05125_db.getInstance().fk();
        C05106_dI c05106_dI = C05125_db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
        long l = 250L;
        long l2 = 500L;
        Emote emote = c05187_ek.Z(list.get(0));
        for (int n : list) {
            Emote emote2 = c05187_ek.Z(n);
            if (emote2 == null) continue;
            C06353_a c06353_a = c05106_dI.U(emote2.getKey());
            C01348_Ay c01348_Ay = (C01348_Ay)((C01348_Ay)((C01348_Ay)((C06310_zu)new C01348_Ay().bE(true)).c(new C06236_yZ(l, l2))).bT("insider-emote-menu-icon-btn-container")).d(new C06310_zu[]{new C01328_Ae(c06353_a.kr()).bT("insider-emote-menu-icon-btn-icon"), new C01331_Ah(emote2.getTitle()).bT("insider-emote-menu-icon-btn-text")});
            c01348_Ay.f(() -> this.a(emote2, c01348_Ay));
            arrayList.add(c01348_Ay);
        }
        this.ES = arrayList.isEmpty() ? null : (C01348_Ay)arrayList.get(0);
        this.a(emote, this.ES);
        return arrayList;
    }

    @Override
    public void close(boolean bl) {
        C01787_JM.anm.cT(false);
        super.close(bl);
    }
}

