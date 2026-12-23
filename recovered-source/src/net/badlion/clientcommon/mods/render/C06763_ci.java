/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.base.Function;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02464_WA;
import net.badlion.a.C02465_WB;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02513_Wx;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03919_afo;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06764_cj;
import net.badlion.clientcommon.mods.render.C06765_ck;
import net.badlion.clientcommon.mods.render.C06766_cl;
import net.badlion.clientcommon.mods.render.C06767_cm;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C06988_bU;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07027_cb;
import net.badlion.clientcommon.util.C07056_h;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06763_ci
extends C06681_bF {
    private static final Pattern cdx = Pattern.compile("[0-2][0-9]/[0-3][0-9]/[0-9][0-9]\\ +(L|l|m|M)[0-9\u00a7!]+[a-zA-Z]+\\ ?");
    private static final Pattern cdy = Pattern.compile("\u00a7[a-zA-Z]");
    @C02746_aBQ
    private C06966_az showNumbers = new C06966_az(true);
    @C02746_aBQ
    private C06966_az removeNumberOffset = new C06966_az(false);
    @C02746_aBQ
    protected MutableBoolean defaultRendering = new MutableBoolean(true);
    @C02746_aBQ
    private C02797_aCO topBackground = new C02797_aCO(0x60000000);
    @C02746_aBQ
    @C02754_aBY(bpX="3.11")
    private C05295_gm toggleKeybind = new C05295_gm();
    @C02746_aBQ
    private boolean resetComplete = false;
    private final transient Deque<C02513_Wx> cdz = new ArrayDeque<C02513_Wx>();
    private final transient MutableInt stringRenderId = new MutableInt(-1);
    private final transient C06988_bU cdA = new C06988_bU(40);
    protected transient C04708_aui cdB = new C04708_aui(this);
    protected transient C04708_aui cdC = new C04708_aui(this);
    private transient C02515_Wz cdD;
    private transient C02514_Wy cdE;
    private transient boolean Sb = false;

    public C06763_ci() {
        super(C01883_LC.cW("Scoreboard"), C01883_LC.cW("Display scoreboard (sidebar)"), true, C02618_Yw.POPULAR);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991159-Scoreboard-Mod");
        this.iconDimension = new C06935_aU(84, 60);
        this.names.add("Sidebar");
        this.h(new C04991_b(C05521_l.MIDDLE_RIGHT, 1.0f, 0.5f, 200.0f, 200.0f, 1920, 1080));
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.GUI_CLICK_MOUSE);
        if (this.defaultRendering.getValue().booleanValue()) {
            this.bfs();
        }
        this.getGraphicModeSettings().jg().P(new C02797_aCO(0x50000000));
        C02555_Xm c02555_Xm = C06942_ab.a("SAMPLE", C02489_WZ.GREEN);
        C02515_Wz c02515_Wz = C05125_db.jd.abR();
        C02514_Wy c02514_Wy = c02515_Wz.a(c02555_Xm, C05125_db.jd.abS().agf(), c02555_Xm, C02465_WB.INTEGER);
        c02515_Wz.a(1, c02514_Wy);
        C02464_WA c02464_WA = c02515_Wz.er("Example");
        c02464_WA.m(C06942_ab.bBb().e(C02489_WZ.YELLOW));
        C02555_Xm c02555_Xm2 = C06942_ab.mp("Example score   ");
        c02515_Wz.a(c02555_Xm2, c02464_WA);
        c02515_Wz.b(c02555_Xm2, c02514_Wy).setValue(5);
        C06763_ci.a(c02515_Wz, c02464_WA, c02514_Wy, C02489_WZ.AQUA, 1);
        C06763_ci.a(c02515_Wz, c02464_WA, c02514_Wy, C02489_WZ.BLACK, 2);
        C06763_ci.a(c02515_Wz, c02464_WA, c02514_Wy, C02489_WZ.BOLD, 3);
        C06763_ci.a(c02515_Wz, c02464_WA, c02514_Wy, C02489_WZ.DARK_BLUE, 4);
        C06763_ci.a(c02515_Wz, c02464_WA, c02514_Wy, C02489_WZ.BLUE, 6);
        C06763_ci.a(c02515_Wz, c02464_WA, c02514_Wy, C02489_WZ.DARK_GRAY, 7);
        C06763_ci.a(c02515_Wz, c02464_WA, c02514_Wy, C02489_WZ.DARK_BLUE, 8);
        C06763_ci.a(c02515_Wz, c02464_WA, c02514_Wy, C02489_WZ.DARK_GREEN, 9);
        C06763_ci.a(c02515_Wz, c02464_WA, c02514_Wy, C02489_WZ.DARK_PURPLE, 10);
        this.cdD = c02515_Wz;
        this.cdE = c02514_Wy;
        super.init();
    }

    protected static void a(C02515_Wz c02515_Wz, C02464_WA c02464_WA, C02514_Wy c02514_Wy, C02489_WZ c02489_WZ, int n) {
        C02555_Xm c02555_Xm = C06942_ab.mp(c02489_WZ.getFriendlyName()).e(c02489_WZ);
        c02515_Wz.a(c02555_Xm, c02464_WA);
        c02515_Wz.b(c02555_Xm, c02514_Wy).setValue(n);
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Default Position", new Object[0]), this.defaultRendering, mutableBoolean -> {
            C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
            if (this.box == null) {
                this.box = this.defaultBox.clone();
                this.box.setIdentifier(this.getBoxId());
            }
            if (mutableBoolean.isFalse()) {
                c02608_Ym.registerBox(this.box);
            } else {
                c02608_Ym.unregisterBox(this.box);
                c02608_Ym.removeBox(this.box);
            }
        }), new C02657_Zi(C01883_LC.b("Show Numbers", new Object[0]), this.showNumbers), new C02657_Zi(C01883_LC.b("Remove Number Width", new Object[0]), C01883_LC.b("Remove the extra length on the scoreboard, whenever \"Show Numbers\" is disabled.", new Object[0]), this.removeNumberOffset), new C02657_Zi(C01883_LC.b("Text Shadow", new Object[0]), this.graphicModeSettings.jl(), new C06764_cj(this)), new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.jm(), new C06765_ck(this)), new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.graphicModeSettings.jn(), new C06766_cl(this)), new C02661_Zm(C01883_LC.b("Border Width", new Object[0]), new C06767_cm(this), this.graphicModeSettings.jt(), 1.0f, 10.0f, 1.0f), new C02665_Zq(C01883_LC.b("Toggle Scoreboard", new Object[0]), this.toggleKeybind), new C02657_Zi(C01883_LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo()));
        c02585_YP.a(C02580_YK.COLOR).a(new C02668_Zt(C01883_LC.b("Background", new Object[0]), this.graphicModeSettings.jg()).aoM(), new C02668_Zt(C01883_LC.b("Header", new Object[0]), this.topBackground).aoM(), new C02668_Zt(C01883_LC.b("Border", new Object[0]), this.bfB()).aoM());
        this.topBackground.init();
        return c02585_YP.r(this);
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Scoreboard", new Object[0]), C01883_LC.b("Toggle Scoreboard", new Object[0]), this.toggleKeybind, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue() && C05125_db.minecraft.UT() == null) {
                this.toggle();
                return true;
            }
            return false;
        }), false));
    }

    @Override
    public void reset() {
        this.showNumbers.setValue(true);
        this.getGraphicModeSettings().iG().setValue(false);
        this.defaultRendering.setValue(true);
        this.bfs();
        this.offsetX = 0;
        this.offsetY = 0;
        this.getGraphicModeSettings().jg().bBg();
        this.topBackground.setColor(0x60000000);
        this.topBackground.setEnabled(true);
        this.topBackground.d(C02797_aCO.N03726_a.STATIC);
        this.toggleKeybind.reset();
        this.removeNumberOffset.setValue(false);
        super.reset();
        this.getGraphicModeSettings().jg().setColor(0x50000000);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            this.getGraphicModeSettings().jg().awr();
            this.topBackground.awr();
            if (C05125_db.getInstance().fI().Aa()) {
                try {
                    this.Sb = true;
                    this.bfR();
                }
                finally {
                    this.Sb = false;
                }
            }
        }
        if (!this.resetComplete) {
            this.reset();
            this.resetComplete = true;
            C05125_db.getInstance().getModProfileManager().aof();
        }
        super.onEvent(event);
    }

    @Override
    public boolean apI() {
        return !this.defaultRendering.booleanValue();
    }

    public boolean bfP() {
        boolean bl = this.bfR();
        C05125_db.jn.b(C07004_bk.N08588_b.SCOREBOARD);
        return bl;
    }

    public boolean bfQ() {
        C02555_Xm c02555_Xm;
        int n;
        int n2;
        if (!this.isEnabled() || !this.Sb && C05125_db.getInstance().fI().Aa()) {
            return false;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return false;
        }
        boolean bl = C05125_db.jn.Mm();
        boolean bl2 = C05125_db.getInstance().fD().isOpen();
        C07056_h.cCy = bl &= !bl2;
        C02514_Wy c02514_Wy = null;
        C02515_Wz c02515_Wz = c02374_UQ.Zc();
        C02464_WA c02464_WA = c02515_Wz.eq(c02374_UQ.getName());
        if (c02464_WA != null && (n2 = c02464_WA.getColor().getColorIndex()) >= 0) {
            c02514_Wy = c02515_Wz.dr(3 + n2);
        }
        if (c02514_Wy == null) {
            c02514_Wy = c02515_Wz.dr(1);
        }
        if (c02514_Wy == null && bl2) {
            c02515_Wz = this.cdD;
            c02514_Wy = this.cdE;
        }
        if (c02514_Wy == null) {
            return false;
        }
        List<C02513_Wx> list = c02515_Wz.a(c02514_Wy);
        if (list.isEmpty()) {
            return false;
        }
        Optional<String> optional = C04054_aiQ.getSkyblockAddons().skyblockScoreboard.aUI();
        boolean bl3 = optional.isPresent();
        Deque<C02513_Wx> deque = this.cdz;
        deque.clear();
        for (C02513_Wx c02513_Wx : list) {
            if (c02513_Wx.getPlayerName().startsWith("#")) continue;
            deque.add(c02513_Wx);
        }
        int n3 = deque.size();
        int n4 = n = bl3 ? 16 : 15;
        if (n3 > n) {
            int n5 = n3 - n;
            while (n5-- != 0) {
                deque.removeFirst();
            }
        }
        if ((c02555_Xm = c02514_Wy.agj()).ajH()) {
            return true;
        }
        for (C02513_Wx c02513_Wx : deque) {
            String string = c02513_Wx.getPlayerName();
            C02464_WA c02464_WA2 = c02515_Wz.eq(string);
            C02555_Xm c02555_Xm2 = C06942_ab.mp(c02513_Wx.agi());
            if (c02464_WA2 != null) {
                c02555_Xm2 = c02464_WA2.l(c02555_Xm2);
            }
            if (!c02555_Xm2.ajH()) continue;
            return true;
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private boolean bfR() {
        if (!this.isEnabled() || !this.Sb && C05125_db.getInstance().fI().Aa()) {
            return false;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return false;
        }
        boolean bl = C07056_h.cCy;
        boolean bl2 = C05125_db.jn.Mm();
        boolean bl3 = C05125_db.getInstance().fD().isOpen();
        C07056_h.cCy = bl2 &= !bl3;
        try {
            int n;
            int n2;
            int n3;
            int n4;
            C02514_Wy c02514_Wy = null;
            C02515_Wz c02515_Wz = c02374_UQ.Zc();
            C02464_WA c02464_WA = c02515_Wz.eq(c02374_UQ.getName());
            if (c02464_WA != null && (n4 = c02464_WA.getColor().getColorIndex()) >= 0) {
                c02514_Wy = c02515_Wz.dr(3 + n4);
            }
            if (c02514_Wy == null) {
                c02514_Wy = c02515_Wz.dr(1);
            }
            if (c02514_Wy == null && bl3) {
                c02515_Wz = this.cdD;
                c02514_Wy = this.cdE;
            }
            if (c02514_Wy == null) {
                n4 = 0;
                return n4 != 0;
            }
            List<C02513_Wx> list = c02515_Wz.a(c02514_Wy);
            if (list.isEmpty()) {
                boolean bl4 = false;
                return bl4;
            }
            Optional<String> optional = C04054_aiQ.getSkyblockAddons().skyblockScoreboard.aUI();
            boolean bl5 = optional.isPresent();
            Deque<C02513_Wx> deque = this.cdz;
            deque.clear();
            int n5 = list.size();
            for (n3 = 0; n3 < n5; ++n3) {
                C02513_Wx c02513_Wx = list.get(n3);
                if (c02513_Wx.getPlayerName().startsWith("#")) continue;
                deque.add(c02513_Wx);
            }
            n3 = deque.size();
            int n6 = n5 = bl5 ? 16 : 15;
            if (n3 > n5) {
                int n7 = n3 - n5;
                while (n7-- != 0) {
                    deque.removeFirst();
                }
                n3 = deque.size();
            }
            n3 += bl5 ? 1 : 0;
            C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
            C02555_Xm c02555_Xm = c02514_Wy.agj();
            if (c02555_Xm.ajH()) {
                boolean bl6 = true;
                return bl6;
            }
            int n8 = n2 = this.g(c02555_Xm);
            for (C02513_Wx c02513_Wx : deque) {
                String string = c02513_Wx.getPlayerName();
                C02464_WA c02464_WA2 = c02515_Wz.eq(string);
                C02555_Xm c02555_Xm2 = C06942_ab.mp(c02513_Wx.agi());
                if (c02464_WA2 != null) {
                    c02555_Xm2 = c02464_WA2.l(c02555_Xm2);
                }
                if (c02555_Xm2.ajH()) {
                    boolean bl7 = true;
                    return bl7;
                }
                C02555_Xm c02555_Xm3 = C06942_ab.a(c02555_Xm2, C06942_ab.mp(" "), C06942_ab.a(Integer.toString(c02513_Wx.getValue()), C02489_WZ.RED));
                n8 = Math.max(n8, this.g(c02555_Xm3));
            }
            double d2 = this.getScaleX();
            double d3 = this.getScaleY();
            int n9 = 0;
            int n10 = n8 + 4;
            int n11 = c02457_Vu.h(' ');
            if (this.bfT()) {
                n10 -= n11;
            }
            n2 += n11 >> 1;
            int n12 = 0;
            int n13 = (n3 + 1) * c02457_Vu.abV();
            int n14 = n12 + n13;
            int n15 = (int)((double)C07027_cb.bCV() * d2 - (double)(n10 + 1) * d2);
            int n16 = (int)((double)C07027_cb.bCX() * d2 / 2.0 + (double)(n3 * c02457_Vu.abV() - 1) * d3 / 3.0 - ((double)n14 * d3 + 2.0));
            if (this.defaultRendering.getValue().booleanValue()) {
                C06920_aF.glPushMatrix();
                C06920_aF.glTranslated((double)n15 / d2, (double)n16 / d3, 0.0);
            } else {
                this.bn(n10 * 2, n13 * 2);
                C06920_aF.glScaled(2.0, 2.0, 1.0);
            }
            if (this.bfB().isEnabled()) {
                n = this.getGraphicModeSettings().jt();
                C05125_db.iY.e(n9 - 1, n12 - 1, n10 + 1, (float)n14 + 2.0f, (float)n / 10.0f, this.bfB());
            }
            if (this.Ic().isEnabled()) {
                if (this.graphicModeSettings.jo().getValue().booleanValue()) {
                    C05265_gI.c(n9, n12 + c02457_Vu.abV(), n10, c02457_Vu.abV() * n3 + 1, 0.0f, 2.0f, 0.0f, 2.0f, this.Ic());
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                } else {
                    C05125_db.iY.a(n9, n12 + c02457_Vu.abV(), n10, n12 + c02457_Vu.abV() * (n3 + 1) + 1, this.Ic());
                }
            }
            n = n14;
            int n17 = 0;
            int n18 = 0;
            boolean bl8 = this.bfS();
            C03919_afo c03919_afo = C05125_db.getInstance().getActiveModProfile().getNickHider();
            boolean bl9 = c03919_afo.isEnabled() && c03919_afo.hideLobbyID.isTrue();
            for (C02513_Wx c02513_Wx : deque) {
                ++n18;
                String string = c02513_Wx.getPlayerName();
                C02464_WA c02464_WA3 = c02515_Wz.eq(string);
                C02555_Xm c02555_Xm4 = C06942_ab.mp(c02513_Wx.agi());
                if (c02464_WA3 != null) {
                    c02555_Xm4 = c02464_WA3.l(c02555_Xm4);
                }
                if (bl9) {
                    c02555_Xm4 = this.D(c02555_Xm4);
                }
                if (c03919_afo.isEnabled() && c03919_afo.hideOwnName.isTrue()) {
                    c02555_Xm4 = C03919_afo.nickManager.apply(c02555_Xm4);
                }
                C02555_Xm c02555_Xm5 = null;
                if (bl8) {
                    c02555_Xm5 = C06942_ab.a(Integer.toString(c02513_Wx.getValue()), C02489_WZ.RED);
                }
                this.a(n10, n9, n -= c02457_Vu.abV(), c02555_Xm4, c02555_Xm5, n17++);
                if (this.showNumbers.isTrue()) {
                    ++n17;
                }
                if (bl5 && C02489_WZ.getTextWithoutFormattingCodes(c02555_Xm4.ajp()).startsWith("Bits: ")) {
                    ++n18;
                    this.a(n10, n9, n -= c02457_Vu.abV(), C06942_ab.mp(C04054_aiQ.getSkyblockAddons().skyblockScoreboard.aUI().get()), c02555_Xm5, n17++);
                    ++n17;
                }
                if (n18 != n3) continue;
                if (this.bfV().isEnabled()) {
                    if (this.graphicModeSettings.jo().getValue().booleanValue()) {
                        C05265_gI.c(n9, n12, n10, c02457_Vu.abV() - n12, 2.0f, 0.0f, 2.0f, 0.0f, this.bfV());
                        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    } else {
                        C05125_db.iY.a(n9, n12, n10, c02457_Vu.abV(), this.bfV());
                    }
                }
                if (this.bfO()) {
                    this.a((float)(n9 + 2) + (float)n10 / 2.0f - this.C(c02555_Xm) / 2.0f, (float)(n12 - 2), c02555_Xm);
                    continue;
                }
                if (bl2) {
                    this.a(this.stringRenderId, c02555_Xm, n9 + 2 + n10 / 2 - n2 / 2, n12 + 1, -1);
                    continue;
                }
                this.b(c02555_Xm, n9 + 2 + n10 / 2 - n2 / 2, n12 + 1, -1);
            }
            this.aEa();
        }
        finally {
            C07056_h.cCy = bl;
        }
        return false;
    }

    private void a(int n, int n2, int n3, C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, int n4) {
        boolean bl;
        boolean bl2 = this.bfS();
        boolean bl3 = bl = C05125_db.jn.Mm() && !C05125_db.getInstance().fD().isOpen();
        if (this.bfO()) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.a((float)(n2 + 2), (float)(n3 - 2), c02555_Xm);
            if (bl2) {
                this.a((float)n - this.C(c02555_Xm2) - 2.0f, (float)(n3 - 2), c02555_Xm2);
            }
        } else if (bl) {
            MutableInt mutableInt;
            MutableInt mutableInt2 = this.ha(n4);
            if (mutableInt2 != null) {
                this.a(mutableInt2, c02555_Xm, n2 + 2, n3 + 1, -1);
            }
            if (bl2 && (mutableInt = this.ha(n4 + 1)) != null) {
                this.a(mutableInt, c02555_Xm2, n - this.g(c02555_Xm2), n3 + 1, -1);
            }
        } else {
            this.b(c02555_Xm, n2 + 2, n3 + 1, -1);
            if (bl2) {
                this.b(c02555_Xm2, n - this.g(c02555_Xm2), n3 + 1, -1);
            }
        }
    }

    public boolean bfS() {
        return this.showNumbers.booleanValue();
    }

    public boolean bfT() {
        return this.showNumbers.isFalse() && this.removeNumberOffset.isTrue();
    }

    public boolean awI() {
        return this.graphicModeSettings.jl().booleanValue();
    }

    public boolean bfO() {
        return this.graphicModeSettings.jm().booleanValue();
    }

    public boolean bfU() {
        return this.graphicModeSettings.jq().booleanValue();
    }

    protected void a(float f2, float f3, C02555_Xm c02555_Xm) {
        float f4 = 2.0f * (float)this.getScaleY();
        C06920_aF.glPushMatrix();
        C06920_aF.glScalef(1.0f / f4, 1.0f / f4, 1.0f);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_REGULAR, f2 * f4, f3 * f4, 9.0f * f4, c02555_Xm, this.awI());
        C06920_aF.glPopMatrix();
    }

    protected float kB(String string) {
        float f2 = 2.0f * (float)this.getScaleY();
        return C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_REGULAR, 9.0f * f2, string) / f2;
    }

    protected float C(C02555_Xm c02555_Xm) {
        float f2 = 2.0f * (float)this.getScaleY();
        return C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_REGULAR, 9.0f * f2, c02555_Xm) / f2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void a(MutableInt mutableInt, C02555_Xm c02555_Xm, int n, int n2, int n3) {
        boolean bl = C05125_db.minecraft.UP().acf();
        try {
            C05125_db.minecraft.UP().dF(this.bfU() && !c02555_Xm.ajF() && !c02555_Xm.ajH());
            C05125_db.jn.a(C07004_bk.N08588_b.SCOREBOARD, mutableInt, c02555_Xm, n, n2, n3, this.awI());
        }
        finally {
            C05125_db.minecraft.UP().dF(bl);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void b(C02555_Xm c02555_Xm, int n, int n2, int n3) {
        boolean bl = C05125_db.minecraft.UP().acf();
        C06920_aF.glPushMatrix();
        C06920_aF.glTranslatef(0.0f, 0.0f, C05125_db.minecraft.Vb().adO());
        try {
            C05125_db.minecraft.UP().dF(this.bfU() && !c02555_Xm.ajF() && !c02555_Xm.ajH());
            C05125_db.minecraft.UP().a(c02555_Xm, n, n2, n3, this.awI());
        }
        finally {
            C05125_db.minecraft.UP().dF(bl);
            C06920_aF.glPopMatrix();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private int g(C02555_Xm c02555_Xm) {
        boolean bl = C05125_db.minecraft.UP().acf();
        try {
            C05125_db.minecraft.UP().dF(this.bfU() && !c02555_Xm.ajF() && !c02555_Xm.ajH());
            int n = C05125_db.minecraft.UP().g(c02555_Xm);
            return n;
        }
        finally {
            C05125_db.minecraft.UP().dF(bl);
        }
    }

    public C02797_aCO bfV() {
        return this.topBackground;
    }

    @Override
    public C02797_aCO Ic() {
        return this.getGraphicModeSettings().jg();
    }

    public MutableInt bfW() {
        return this.stringRenderId;
    }

    protected C02555_Xm D(C02555_Xm c02555_Xm) {
        String string = c02555_Xm.ajr();
        if (cdx.matcher(cdy.matcher(C04083_ait.bgQ.matcher(C02489_WZ.getTextWithoutFormattingCodes(string)).replaceAll("")).replaceAll("")).matches() && c02555_Xm.ajs() != null && !c02555_Xm.ajs().isEmpty()) {
            C02555_Xm c02555_Xm2 = c02555_Xm.ajs().get(0);
            if (C05125_db.getInstance().fr().is1_14AndUp() && c02555_Xm2.ajs() != null && !c02555_Xm2.ajs().isEmpty()) {
                return c02555_Xm2.ajs().get(0);
            }
            return c02555_Xm2;
        }
        return c02555_Xm;
    }

    protected String kC(String string) {
        if (cdx.matcher(cdy.matcher(C04083_ait.bgQ.matcher(C02489_WZ.getTextWithoutFormattingCodes(string)).replaceAll("")).replaceAll("")).matches()) {
            return string.split(" ")[0];
        }
        return string;
    }

    @Override
    public double getScaleX() {
        if (this.defaultRendering.getValue().booleanValue()) {
            return new C07027_cb().getScaleFactor();
        }
        return super.getScaleX();
    }

    @Override
    public double getScaleY() {
        return this.getScaleX();
    }

    protected MutableInt ha(int n) {
        return this.cdA.iC(n);
    }

    private static class N08297_a {
        private N08297_a() {
        }
    }
}

