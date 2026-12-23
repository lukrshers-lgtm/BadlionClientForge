/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02101_PI;
import net.badlion.a.C02102_PJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06794_di;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06930_aP;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07056_h;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C06793_dh
extends C06681_bF {
    private final transient C02474_WK cfa = C05125_db.jd.dY("blc/textures/slideout/mods/teamspeak/user_default_icon.png");
    private final transient C02474_WK cfb = C05125_db.jd.dY("blc/textures/slideout/mods/teamspeak/user_talking_icon.png");
    private final transient C02474_WK cfc = C05125_db.jd.dY("blc/textures/slideout/mods/teamspeak/user_sound_muted.png");
    private final transient C02474_WK cfd = C05125_db.jd.dY("blc/textures/slideout/mods/teamspeak/user_mic_muted.png");
    private final transient List<C02102_PJ> cfe;
    private final transient List<String> cff;
    @C02746_aBQ
    private C02565_Xw.N03455_a menuKeybind = C02565_Xw.N03455_a.KEY_J;
    @C02746_aBQ
    private boolean migratedKeys = false;
    @C02746_aBQ
    private C05295_gm menuKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_J, false, false, false);
    @C02746_aBQ
    private N08332_a serverHistory;
    @C02746_aBQ
    private MutableDouble slideoutOpacity = new MutableDouble(0.5);

    public C06793_dh() {
        super(C01883_LC.cW("TeamSpeak"), C01883_LC.cW("Integration for using TeamSpeak from within your game"), false, new C02618_Yw[0]);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013976299-Teamspeak-Overlay-Mod");
        this.iconDimension = new C06935_aU(80, 80);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.259f, 0.119f, 177.0f, 138.0f, 1920, 1080));
        this.cfe = new ArrayList<C02102_PJ>(5);
        this.cfe.add(new C02102_PJ(1, C01883_LC.cW("Username"), true, false, true, true, false, false, 0));
        this.cfe.add(new C02102_PJ(2, C01883_LC.cW("Username"), true, true, false, false, false, false, 0));
        this.cfe.add(new C02102_PJ(3, C01883_LC.cW("Username"), true, false, true, false, false, false, 0));
        this.cfe.add(new C02102_PJ(4, C01883_LC.cW("Username"), true, false, false, false, false, true, 0));
        this.cfe.add(new C02102_PJ(5, C01883_LC.cW("Username"), true, false, false, false, false, false, 0));
        this.cff = new ArrayList<String>(2);
        this.cff.add(C01883_LC.cW("\u00a77Spooderman has left the chat"));
        this.cff.add(C01883_LC.cW("Ironmon has entered the chat"));
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.menuKeybinding.b(this.menuKeybind);
            this.migratedKeys = true;
        }
        this.menuKeybinding.c(C02565_Xw.N03455_a.KEY_J);
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("TeamSpeak", new Object[0]), C01883_LC.b("Open Menu", new Object[0]), this.menuKeybinding, new C06794_di(this)));
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02665_Zq(C01883_LC.b("Menu Key", new Object[0]), this.menuKeybinding), new C02661_Zm(C01883_LC.b("Slideout Opacity", new Object[0]), this.slideoutOpacity, 0.0f, 1.0f, 0.1f));
        return c02585_YP.r(this);
    }

    @Override
    public void reset() {
        super.reset();
        this.slideoutOpacity.setValue(0.5);
        this.menuKeybinding.reset();
        this.refreshSettingsPage();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onEvent(Event event) {
        if (event instanceof C05246_fq) {
            if (!this.isEnabled() && C05125_db.jJ.SZ()) {
                C05125_db.jJ.SY();
            } else if (this.isEnabled() && !C05125_db.jJ.SZ()) {
                C05125_db.jJ.SX();
            }
        }
        if (event instanceof C05206_fC && this.isEnabled()) {
            List<C02102_PJ> list;
            int n;
            boolean bl = ((C05206_fC)event).lw();
            boolean bl2 = C05125_db.getInstance().fD().isOpen();
            int n2 = 5;
            if (bl) {
                n = 0;
                list = this.cfe;
            } else {
                Pair<C02101_PI, List<C02102_PJ>> pair = C05125_db.jJ.Tc();
                if (pair.getA() == null) {
                    n = 0;
                    list = Collections.emptyList();
                } else {
                    n = pair.getA().aGq;
                    list = pair.getB();
                }
                if (list.isEmpty() && bl2) {
                    n = 0;
                    list = this.cfe;
                }
            }
            if (!list.isEmpty()) {
                this.aDZ();
                C06920_aF.glScaled(2.1625, 2.1625, 1.0);
                int n3 = 8;
                int n4 = Math.max(n2 + n3 * list.size() + 19, 64);
                C06930_aP.a(0.0f, 0.0f, 82.0f, n4, 2.0f, -2145575651);
                for (C02102_PJ object : list) {
                    void var11_13;
                    int n5;
                    int n6;
                    int n7 = -1;
                    int n8 = 0;
                    int n9 = -2;
                    int n10 = 10;
                    C05125_db.iW.aea();
                    if (object.soundMuted) {
                        C02474_WK c02474_WK = this.cfc;
                        n6 = 5;
                        n5 = 5;
                        n9 = -3;
                        n8 = -1;
                        C06910_W.v(-1, true);
                        C05125_db.jl.a(this.cfd);
                        C05125_db.iY.b(9, n2 + 1, 0.0f, 0.0f, 5, 5, 5.0f, 5.0f);
                        n10 += 5;
                    } else if (object.micMuted || object.userTalkPower < n && !object.aGu) {
                        C02474_WK c02474_WK = this.cfd;
                        n6 = 5;
                        n5 = 5;
                        n9 = -3;
                        n8 = -1;
                    } else if (object.whispering) {
                        C02474_WK c02474_WK = this.cfb;
                        n7 = -5564660;
                        n6 = 4;
                        n5 = 2;
                        n9 = -1;
                    } else if (object.talking) {
                        C02474_WK c02474_WK = this.cfb;
                        n6 = 4;
                        n5 = 2;
                        n9 = -1;
                        if (object.commander) {
                            n7 = -1844192;
                        }
                    } else {
                        C02474_WK c02474_WK = this.cfa;
                        n6 = 3;
                        n5 = 3;
                        if (object.commander) {
                            n7 = -673520;
                        }
                    }
                    C06910_W.v(n7, true);
                    C05125_db.jl.a((C02474_WK)var11_13);
                    C05125_db.iY.b(4 + n8, n2 + 4 + n9, 0.0f, 0.0f, n6, n5, n6, n5);
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    C05125_db.badlionFontRenderer.a((float)n10, n2, object.name, 6.0f, C07056_h.N08647_a.TEXT);
                    n2 += n3;
                    C06910_W.aer();
                }
                C05125_db.iY.f(5, n4 - 18, 78, n4 - 17, -10525842);
                List<String> list2 = bl ? C01883_LC.u(this.cff) : C05125_db.jJ.Tb();
                n2 = n4 - 16;
                if (list2.size() == 1) {
                    n2 += 6;
                }
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                for (String string : list2) {
                    C05125_db.badlionFontRenderer.a(5.0f, n2, string, 6.0f, C07056_h.N08647_a.TEXT);
                    n2 += 6;
                }
                this.aEa();
            }
        }
        super.onEvent(event);
    }

    public N08332_a bgw() {
        return this.serverHistory;
    }

    public void a(N08332_a n08332_a) {
        this.serverHistory = n08332_a;
    }

    public MutableDouble jF() {
        return this.slideoutOpacity;
    }

    public static class N08332_a {
        @C02746_aBQ
        private final String address;
        @C02746_aBQ
        private final String password;
        @C02746_aBQ
        private final String nickname;

        public N08332_a(String string, String string2, String string3) {
            this.address = string;
            this.password = string2;
            this.nickname = string3;
        }

        public String getAddress() {
            return this.address;
        }

        public String getPassword() {
            return this.password;
        }

        public String bgx() {
            return this.nickname;
        }
    }
}

