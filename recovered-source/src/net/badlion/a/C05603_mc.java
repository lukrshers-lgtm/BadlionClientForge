/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.net.URISyntaxException;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.stream.Collectors;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01534_EY;
import net.badlion.a.C01535_EZ;
import net.badlion.a.C01787_JM;
import net.badlion.a.C01803_Jc;
import net.badlion.a.C01804_Jd;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05425_jJ;
import net.badlion.a.C05795_qI;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06264_zA;
import net.badlion.a.C06267_zD;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.main.Launch;
import org.jetbrains.annotations.NotNull;

public class C05603_mc
extends C06223_yM {
    private final boolean EM;
    private boolean cx = false;
    private final C01348_Ay<?> EN;
    private C01534_EY EO;
    private final List<C02804_aCV> EP;

    public C05603_mc(C06223_yM c06223_yM, List<C02804_aCV> list) {
        this.aO(false);
        this.g(c06223_yM.getClass());
        this.aV(true);
        this.aW(true);
        this.EP = list;
        this.EM = C05125_db.getInstance().getWrapper().getPermissions().contains("premiumplus");
        String string = this.EM ? C01883_LC.b("CLAIM", new Object[0]) : C01883_LC.b("BUY NOW", new Object[0]);
        this.EN = (C01348_Ay)new C01312_AO(string).bT("insider-emote-menu-text-button");
        if (this.EM) {
            this.EN.bj(true);
        }
        List list2 = list.stream().map(c02804_aCV -> (C01534_EY)new C01534_EY((C02804_aCV)c02804_aCV).bT("premium-cloak-selection-element")).map(c01534_EY -> (C01534_EY)c01534_EY.f(() -> this.a((C01534_EY)c01534_EY))).collect(Collectors.toList());
        String string2 = Calendar.getInstance(TimeZone.getTimeZone("UTC")).getDisplayName(2, 2, Locale.ENGLISH);
        String string3 = (Object)((Object)C02489_WZ.GOLD) + Launch.BADLION_USERNAME + (Object)((Object)C02489_WZ.RESET);
        String string4 = "$7.99";
        String string5 = this.EM ? C01883_LC.b("Hey {0}! Thanks for being awesome and continuing your Premium+ subscription. It means a lot to our team that you are enjoying the product.", string3) : C01883_LC.b("Hey {0}! This cloak is awarded to Premium+ members for subscribing during the month of {1}.", string3, string2);
        String string6 = this.EM ? C01883_LC.b("You can access this new cloak now directly in the cosmetics menu either on the main menu, or in game.", new Object[0]) + "\n" + C01883_LC.b("Have an awesome day!", new Object[0]) : C01883_LC.b("Purchase our Premium+ membership for as little as {0}, to unlock this cloak and much more!", string4);
        C02797_aCO c02797_aCO = new C02797_aCO(-16777216);
        C02797_aCO c02797_aCO2 = new C02797_aCO(0);
        Object t = ((C01325_Ab)((C01325_Ab)new C01325_Ab().a(c02797_aCO)).bT("full-screen-menu-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().a(C01787_JM.anm).bT("insider-full-screen-menu-container")).d(new C06310_zu[]{((C06264_zA)new C01535_EZ(C05272_gP.zL, c02797_aCO, c02797_aCO2, c02797_aCO, c02797_aCO2).bT("insider-emote-menu-main-container-text-content")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("insider-emote-menu-main-container-text-content-icon")).d(new C06310_zu[]{new C01331_Ah(string2).bT("insider-emote-menu-title-container-month"), new C06267_zD(C05272_gP.zM.nz()).bT("insider-emote-menu-title-container-subtitle"), ((C06309_zt)new C06309_zt().bT("insider-emote-menu-text-container")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(string5).N(true)).bT("insider-emote-menu-text-content")}), ((C06309_zt)new C06309_zt().bT("insider-emote-menu-text-container")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(string6).N(true)).bT("insider-emote-menu-text-content")}), ((C06309_zt)new C06309_zt().bT("insider-emote-menu-text-container")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("{0}This cosmetic will only be usable if you have an active Premium+ rank.", C02489_WZ.GOLD.toString() + (Object)((Object)C02489_WZ.BOLD))).N(true)).bT("insider-emote-menu-text-content")}), ((C06309_zt)new C06309_zt().bT("insider-emote-menu-text-container")).d(new C06310_zu[]{((C01348_Ay)this.EN.a(new C01803_Jc().a(C01804_Jd.INFINITE))).f(() -> {
            if (this.EM) {
                if (this.EO != null) {
                    this.b(this.EO);
                }
            } else {
                try {
                    C05125_db.minecraft.dI(C02535_XS.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", "monthly-cloak-upsell"));
                }
                catch (URISyntaxException uRISyntaxException) {
                    C05125_db.minecraft.dI("https://store.badlion.net/category/premium");
                }
            }
        })})})}), ((C06309_zt)new C06309_zt().bT("premium-cloak-menu-right-side")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("premium-cloak-menu-top-buttons")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("insider-emote-menu-exit-btn-container")).d(new C06310_zu[]{((C01300_AC)new C01300_AC("premium-menu-pause-play", C05272_gP.xh).f(() -> {
            this.cx = !this.cx;
            C01787_JM.anm.cT(this.cx);
        })).i(() -> !this.cx ? C05272_gP.xh : C05272_gP.xg), new C01299_AB("premium-menu-search").f(() -> this.close(true))})}), ((C06309_zt)((C06309_zt)new C06309_zt().bT("insider-cloak-menu-player-preview-container")).d(new C06310_zu[]{!this.EM ? new C01331_Ah(C01883_LC.b("{0}PURCHASE{1} PREMIUM AND GET ONE OF THESE CLOAKS", new Object[]{C02489_WZ.GOLD, C02489_WZ.RESET})).bT("premium-cloak-menu-upsell-text") : null})).l(list2)})})});
        this.p((C06310_zu<?>)t);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private void a(@NotNull C01534_EY c01534_EY) {
        if (this.EO != null) {
            this.EO.Es();
        }
        if (!c01534_EY.equals(this.EO)) {
            c01534_EY.Er();
            this.EO = c01534_EY;
            this.EN.bj(false);
        } else {
            this.b(c01534_EY);
        }
    }

    private void b(@NotNull C01534_EY c01534_EY) {
        C02804_aCV c02804_aCV = c01534_EY.Eq();
        if (this.EM) {
            C05125_db.getInstance().fI().a((C06223_yM)new C05795_qI(c02804_aCV, c02804_aCV.getName(), C01883_LC.b("Are you sure? You can only claim 1 of the 3 cloaks.", new Object[0]), C01883_LC.b("No, not sure", new Object[0]), C01883_LC.b("Yes, claim cloak", new Object[0]), () -> {
                this.EO.Es();
                this.EO = null;
                this.EN.bj(true);
            }, () -> {
                C05125_db.getInstance().fh().aw(c02804_aCV);
                List list = this.EP.stream().filter(c02804_aCV2 -> !Objects.equals(c02804_aCV2, c02804_aCV)).map(c02804_aCV -> c02804_aCV.getName()).collect(Collectors.toList());
                this.close(true);
            }), true);
        }
    }

    @Override
    public void close(boolean bl) {
        C01787_JM.anm.cT(false);
        super.close(bl);
    }

    private /* synthetic */ void rm() {
        this.close(false);
        C05125_db.getInstance().fI().d(new C05425_jJ(this.zI()));
    }

    private /* synthetic */ void rn() {
        this.close(true);
    }
}

