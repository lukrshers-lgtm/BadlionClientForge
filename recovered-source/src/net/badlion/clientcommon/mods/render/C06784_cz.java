/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02748_aBS;
import net.badlion.a.C03842_aeQ;
import net.badlion.a.C03844_aeS;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04843_axK;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06729_cA;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06784_cz
extends C06681_bF {
    private static final C02474_WK cdV = C05125_db.jd.dY("blc/textures/gui/compass_with_background.png");
    private static final C02474_WK cdW = C05125_db.jd.dY("blc/textures/gui/compass_with_background.png");
    private static final C02474_WK cdX = C05125_db.jd.dY("blc/textures/gui/compass_triangle.png");
    private static final C02474_WK cdY = C05125_db.jd.dY("blc/textures/gui/fancycompass-compass.png");
    private static final C02474_WK cdZ = C05125_db.jd.dY("blc/textures/gui/mc-compass.png");
    private static final C02474_WK cea = C05125_db.jd.dY("blc/textures/gui/round-compass.png");
    private static final C02474_WK ceb = C05125_db.jd.dY("blc/textures/gui/round-compass-pointer.png");
    private transient C02474_WK cec = C05125_db.jd.dY("blc/textures/map/dot.png");
    private transient C02474_WK ced = C05125_db.jd.dY("blc/textures/mod/icon/waypoints.png");
    private transient MutableInt renderStringId = new MutableInt(-1);
    private transient C04708_aui aUG;
    private transient C05298_gp bYY = new C05298_gp("Direction");
    private transient C04991_b cee = new C04991_b(C05521_l.MIDDLE_CENTER, 0.0f, 0.0f, 1.0f, 1.0f, 1, 1);
    @C02746_aBQ
    private N08321_b directionType = N08321_b.FANCY_COMPASS;
    @C02746_aBQ
    private boolean drawBackground = false;

    public C06784_cz() {
        super(C01883_LC.cW("Direction"), C01883_LC.cW("Display your direction"), false, C02618_Yw.POPULAR);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931720-DirectionHUD-Mod");
        this.iconDimension = new C06935_aU(77, 77);
        this.names.addAll(Arrays.asList("Compass", "North", "East", "South", "West"));
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.h(new C04991_b(C05521_l.TOP_CENTER, 0.5f, 0.0f, 415.0f, 56.0f, 1920, 1080));
        this.bC(200, 1);
        this.aUG = new C04708_aui(this);
        this.ccX = true;
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.offsetX = 1;
        super.init();
        this.ccZ = this.directionType == N08321_b.SIMPLE;
    }

    @Override
    public void reset() {
        this.directionType = N08321_b.FANCY_COMPASS;
        this.ccZ = false;
        super.reset();
    }

    @Override
    public C05203_f aDT() {
        if (this.ccU == C05284_gb.TEXT) {
            return super.aDT();
        }
        int n = 0;
        switch (this.directionType) {
            case COMPASS: {
                n = 300;
                break;
            }
            case SIMPLE: {
                n = 48;
                break;
            }
            case CLASSIC: {
                n = 242;
                break;
            }
            case FANCY_COMPASS: {
                n = 326;
                break;
            }
            case REAL_COMPASS: {
                n = 150;
            }
        }
        int n2 = 0;
        switch (this.directionType) {
            case COMPASS: {
                n2 = 37;
                break;
            }
            case SIMPLE: {
                n2 = 37;
                break;
            }
            case CLASSIC: {
                n2 = 40;
                break;
            }
            case FANCY_COMPASS: {
                n2 = 44;
                break;
            }
            case REAL_COMPASS: {
                n2 = 150;
            }
        }
        this.cee.setSize(n, n2);
        return this.cee;
    }

    public N08321_b bgf() {
        return this.directionType;
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        if (this.ccU == C05284_gb.GRAPHICS) {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02654_Zf<N08321_b>(C01883_LC.b("Display Mode", new Object[0]), this.directionType, N08321_b.values(), new C06729_cA(this))});
        }
        super.a(c02585_YP, f2);
        return c02585_YP.r(this);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        switch (this.ccU) {
            case TEXT: {
                N08320_a n08320_a = N08320_a.VALUES[C02524_XH.w((double)(C05125_db.minecraft.UQ().WK() * 4.0f / 180.0f) + 0.5) & 7];
                String string = "";
                switch (n08320_a) {
                    case NW: 
                    case N: {
                        string = "Z-";
                        break;
                    }
                    case NE: 
                    case E: {
                        string = "X+";
                        break;
                    }
                    case SE: 
                    case S: {
                        string = "Z+";
                        break;
                    }
                    case SW: 
                    case W: {
                        string = "X-";
                    }
                }
                this.bYY.setValue(n08320_a.name() + " [" + string + "]");
                this.a(bl, this.bYY);
                break;
            }
            case GRAPHICS: {
                boolean bl2 = false;
                boolean bl3 = false;
                this.aDZ();
                if (this.directionType.equals((Object)N08321_b.SIMPLE)) {
                    String string = N08320_a.VALUES[C02524_XH.w((double)(C05125_db.minecraft.UQ().WK() * 4.0f / 180.0f) + 0.5) & 7].name();
                    this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), this.graphicModeSettings.jg());
                    this.a(this.renderStringId, C06942_ab.mp(string));
                } else if (!this.directionType.equals((Object)N08321_b.REAL_COMPASS)) {
                    C03844_aeS c03844_aeS;
                    int n;
                    C05125_db.iW.aea();
                    int n2 = (int)((double)bl2 / this.getScaleX());
                    int n3 = (int)((double)bl3 / this.getScaleY());
                    int n4 = this.ayh();
                    int n5 = this.ayg();
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    if (this.directionType.equals((Object)N08321_b.COMPASS)) {
                        if (this.drawBackground) {
                            C05125_db.jl.a(cdW);
                        } else {
                            C05125_db.jl.a(cdV);
                        }
                    } else if (this.directionType.equals((Object)N08321_b.FANCY_COMPASS)) {
                        C05125_db.jl.a(cdY);
                    } else if (this.directionType.equals((Object)N08321_b.CLASSIC)) {
                        C05125_db.jl.a(cdZ);
                    }
                    float f2 = C05125_db.minecraft.UQ().WK() + 180.0f;
                    C05125_db.iY.b(n2, n3, f2 * 2.0f - (float)n4 / 2.0f, n5, n4, n5, 720.0f, n5);
                    if (this.directionType.equals((Object)N08321_b.CLASSIC)) {
                        n = (n5 / 2 - 2) / 3;
                        int n6 = 0;
                        for (int i = 0; i < 3; ++i) {
                            C05125_db.iY.f(n2 + n4 / 2, n6 + n, n2 + n4 / 2 + 1, n6, -52480);
                            n6 += n + 1;
                        }
                    } else {
                        n = 14;
                        C05125_db.jl.a(cdX);
                        C05125_db.iY.b(n2 + n4 / 2 - n / 2, n3 - 5, n, 12.0f, n, 12, 14.0f, 12.0f);
                    }
                    ArrayList<N08322_c> arrayList = new ArrayList<N08322_c>();
                    double d2 = C05125_db.minecraft.UQ().lO();
                    double d3 = C05125_db.minecraft.UQ().lQ();
                    C04843_axK c04843_axK = C05125_db.getInstance().getWrapper().getActiveModProfile().getWaypoints();
                    if (c04843_axK.isEnabled() && !c04843_axK.isForceDisabled()) {
                        c04843_axK.blF().forEach(c04852_axT -> {
                            if (!c04852_axT.isEnabled()) {
                                return;
                            }
                            for (C04851_axS c04851_axS : c04852_axT.bmv()) {
                                if (!c04851_axS.h((C04852_axT)c04852_axT) || c04851_axS.g((C04852_axT)c04852_axT).bmf().isFalse()) continue;
                                double d4 = Math.abs(Math.atan2(c04851_axS.getX() - d2, c04851_axS.lg() - d3) / Math.PI * 180.0 - 180.0);
                                d4 = this.at(d4);
                                arrayList.add(new N08322_c(d4, c04851_axS.g((C04852_axT)c04852_axT).bmg().Ay(), c04851_axS.g((C04852_axT)c04852_axT).bmh()));
                            }
                        });
                    }
                    if ((c03844_aeS = C05125_db.getInstance().getWrapper().getActiveModProfile().getTacticalMarkers()).isEnabled() && c03844_aeS.aww().isTrue()) {
                        List<C03842_aeQ> list = C03844_aeS.baM;
                        synchronized (list) {
                            for (C03842_aeQ c03842_aeQ : C03844_aeS.baM) {
                                double d4 = Math.abs(Math.atan2(c03842_aeQ.getX() - d2, c03842_aeQ.lg() - d3) / Math.PI * 180.0 - 180.0);
                                d4 = this.at(d4);
                                arrayList.add(new N08322_c(d4, c03842_aeQ.Ay(), c03844_aeS.awx()));
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        double d5 = (C05125_db.minecraft.UQ().WK() + 180.0f) % 360.0f;
                        double d6 = 360.0 * ((double)n4 / 720.0);
                        double d7 = d5 - d6 / 2.0;
                        double d8 = d7 + d6;
                        d7 = this.at(d7);
                        d8 = this.at(d8);
                        for (N08322_c n08322_c : arrayList) {
                            boolean bl4 = false;
                            if (n08322_c.cej > d7 && n08322_c.cej < d8) {
                                bl4 = true;
                            } else if (d7 < 0.0) {
                                if (n08322_c.cej > 360.0 + d7 && n08322_c.cej <= 360.0) {
                                    bl4 = true;
                                }
                            } else if (d8 < d7) {
                                if (n08322_c.cej > d7) {
                                    bl4 = true;
                                } else if (n08322_c.cej < d8) {
                                    bl4 = true;
                                }
                            }
                            if (!bl4) continue;
                            double d9 = n08322_c.cej - d7;
                            if (d9 < 0.0) {
                                d9 += 360.0;
                            } else if (d9 > 360.0) {
                                d9 -= 360.0;
                            }
                            double d10 = (double)n2 + d9 / d6 * (double)n4;
                            C06910_W.a(n08322_c.color);
                            switch (n08322_c.cek) {
                                case DOT: {
                                    C05125_db.minecraft.UN().q(this.cec);
                                    C05125_db.iY.drawScaledCustomSizeModalRect(d10 - 2.0, n3 + 4, 0.0f, 0.0f, 52.0, 52.0, 4.0, 4.0, 52.0f, 52.0f);
                                    break;
                                }
                                case SMALL_DOT: {
                                    C05125_db.minecraft.UN().q(this.cec);
                                    C05125_db.iY.drawScaledCustomSizeModalRect(d10 - 1.0, n3 + 5, 0.0f, 0.0f, 52.0, 52.0, 2.0, 2.0, 52.0f, 52.0f);
                                    break;
                                }
                                case ICON: {
                                    C05125_db.minecraft.UN().q(this.ced);
                                    C05125_db.iY.drawScaledCustomSizeModalRect(d10 - 3.0, n3 + 3, 0.0f, 0.0f, 100.0, 131.0, 5.0, 7.0, 100.0f, 131.0f);
                                }
                            }
                        }
                    }
                    C05125_db.iW.aeb();
                } else {
                    int n = this.ayh();
                    int n7 = this.ayg();
                    C05125_db.iW.aea();
                    C05125_db.jl.a(cea);
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    C05125_db.iY.c(0, 0, 0.0f, 0.0f, 1255, 1255, n, n7, 1255.0f, 1255.0f);
                    float f3 = C05125_db.minecraft.UQ().WK();
                    C05125_db.jl.a(ceb);
                    C05125_db.iW.s((float)n / 2.0f, (float)n7 / 2.0f, 0.0f);
                    C05125_db.iW.A(f3, 0.0f, 0.0f, 1.0f);
                    C05125_db.iW.s((float)(-n) / 2.0f, (float)(-n7) / 2.0f, 0.0f);
                    C05125_db.iY.c(0, 0, 0.0f, 0.0f, 1255, 1255, n, n7, 1255.0f, 1255.0f);
                    C05125_db.iW.aeb();
                }
                this.aEa();
                break;
            }
        }
    }

    private double at(double d2) {
        if (d2 < 0.0) {
            d2 += 360.0;
        } else if (d2 > 360.0) {
            d2 -= 360.0;
        }
        return d2;
    }

    static /* synthetic */ N08321_b a(C06784_cz c06784_cz, N08321_b n08321_b) {
        c06784_cz.directionType = n08321_b;
        return c06784_cz.directionType;
    }

    private static class N08322_c {
        private final double cej;
        private final C06908_U color;
        private final C02748_aBS cek;

        public N08322_c(double d2, C06908_U c06908_U, C02748_aBS c02748_aBS) {
            this.cej = d2;
            this.color = c06908_U;
            this.cek = c02748_aBS;
        }
    }

    public static enum N08320_a {
        S("", "++"),
        SW("-", "+"),
        W("--", ""),
        NW("-", "-"),
        N("", "--"),
        NE("+", "-"),
        E("++", ""),
        SE("+", "+");

        static final N08320_a[] VALUES;
        public String first;
        public String second;

        private N08320_a(String string2, String string3) {
            this.first = string2;
            this.second = string3;
        }

        static {
            VALUES = N08320_a.values();
        }
    }

    public static enum N08321_b {
        COMPASS(C01883_LC.cW("Compass")),
        SIMPLE(C01883_LC.cW("Simple")),
        CLASSIC(C01883_LC.cW("Classic")),
        FANCY_COMPASS(C01883_LC.cW("Fancy Compass")),
        REAL_COMPASS(C01883_LC.cW("Real Compass"));

        private String niceString;

        private N08321_b(String string2) {
            this.niceString = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.niceString, new Object[0]);
        }
    }
}

