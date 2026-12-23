/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02617_Yv;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03079_aHf;
import net.badlion.a.C03660_aau;
import net.badlion.a.C03661_aav;
import net.badlion.a.C03662_aaw;
import net.badlion.a.C03664_aay;
import net.badlion.a.C03665_aaz;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C03659_aat
extends C02615_Yt {
    private static final List<String> aTc = new ArrayList<String>();
    private static final List<N04737_b> aTd = new ArrayList<N04737_b>();
    private static boolean aTe = false;
    private static boolean aTf = false;
    @C02746_aBQ
    private final MutableBoolean showMessages = new MutableBoolean(true);
    @C02746_aBQ
    private final List<N04736_a> blockList = new ArrayList<N04736_a>();

    public C03659_aat() {
        super(C01883_LC.cW("Auto Friend"), C01883_LC.cW("Automatically accept friend requests on Hypixel"), false, C02618_Yw.HYPIXEL);
        this.iconDimension = new C06935_aU(80, 78);
        this.addModCredits(new C02617_Yv(C01883_LC.cW("Created by 2pi")).a(C02617_Yv.N03516_a.YOUTUBE, "https://www.youtube.com/channel/UC5s1lD3r5ofBnypQUonjcRg").a(C02617_Yv.N03516_a.TWITTER, "https://twitter.com/2_P_I"));
        this.names.add("Hypixel");
        this.setSection(C04906_ayU.cos);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        super.init();
    }

    @Override
    public void reset() {
        this.showMessages.setValue(true);
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Show Messages", new Object[0]), this.showMessages)});
        String string = C01883_LC.b("Add Blocklisted User", new Object[0]);
        c02585_YP.a(C02580_YK.GENERAL).b(string, (C06310_zu<?>)((C01312_AO)new C01312_AO(string).bT("mod-option-button")).f(new C03660_aau(this)));
        if (!this.blockList.isEmpty()) {
            c02585_YP.fg(C01883_LC.b("Edit Users", new Object[0])).b("", new C01565_FC(this, f2, this.blockList, new C03661_aav(this), new C03662_aaw(this)));
        }
        String string2 = C01883_LC.b("See Recently Added Users", new Object[0]);
        c02585_YP.a(C02580_YK.GENERAL).b(string2, (C06310_zu<?>)((C01312_AO)new C01312_AO(string2).bT("mod-option-button")).f(new C03664_aay(this)));
        c02585_YP.a(C02580_YK.GENERAL).b("", new C01565_FC(this, f2, aTd, new C03665_aaz(this), null));
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && event instanceof C05165_eO && C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atB() && this.u(((C05165_eO)event).kE())) {
            event.setCancelled(true);
        }
        super.onEvent(event);
    }

    private boolean u(C02555_Xm c02555_Xm) {
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02555_Xm.ajp());
        if (string != null) {
            for (C02555_Xm c02555_Xm2 : c02555_Xm.ajs()) {
                String string2;
                if (c02555_Xm2.ajx() == null || c02555_Xm2.ajx().ajN() == null || !c02555_Xm2.ajx().ajN().ZJ() || !(string2 = c02555_Xm2.ajx().ajN().getValue()).contains("/f accept")) continue;
                String string3 = string2.replace("/f accept ", "");
                boolean bl = false;
                for (N04736_a n04736_a : this.blockList) {
                    if (!n04736_a.isEnabled() || !n04736_a.value.equalsIgnoreCase(string3)) continue;
                    bl = true;
                    break;
                }
                if (!bl) {
                    C05125_db.minecraft.UQ().dP("/friend accept " + string3);
                    aTc.add(string3);
                }
                if (this.showMessages.isTrue()) continue;
                return true;
            }
            if (!this.showMessages.isTrue()) {
                String string4 = c02555_Xm.ajr();
                return string.contains(" removed you from their friends list!") || string.startsWith("You are now friends with ") || string4.startsWith("\u00a79\u00a7m-----------------------------------------------------");
            }
        }
        return false;
    }

    static /* synthetic */ List a(C03659_aat c03659_aat) {
        return c03659_aat.blockList;
    }

    static /* synthetic */ boolean eC(boolean bl) {
        aTf = bl;
        return aTf;
    }

    static /* synthetic */ boolean aps() {
        return aTf;
    }

    static /* synthetic */ List apt() {
        return aTd;
    }

    static /* synthetic */ List apu() {
        return aTc;
    }

    static /* synthetic */ boolean eD(boolean bl) {
        aTe = bl;
        return aTe;
    }

    static /* synthetic */ boolean apv() {
        return aTe;
    }

    private static class N04737_b
    extends C03079_aHf {
        private N04737_b(String string) {
            super(string, true);
        }

        @Override
        public boolean isEnabled() {
            return true;
        }

        @Override
        public String apw() {
            return super.getName();
        }

        /* synthetic */ N04737_b(String string, C03660_aau c03660_aau) {
            this(string);
        }
    }

    private static class N04736_a
    extends C03079_aHf {
        @C02746_aBQ
        private String value;

        private N04736_a(String string, String string2) {
            super(string, true);
            this.value = string2;
        }

        @Override
        public String apw() {
            return super.getName();
        }

        @Override
        public String getName() {
            return this.value;
        }

        /* synthetic */ N04736_a(String string, String string2, C03660_aau c03660_aau) {
            this(string, string2);
        }

        static /* synthetic */ String a(N04736_a n04736_a, String string) {
            n04736_a.value = string;
            return n04736_a.value;
        }
    }
}

