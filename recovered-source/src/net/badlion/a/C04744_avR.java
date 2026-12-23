/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Sets
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02379_UV;
import net.badlion.a.C02471_WH;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02484_WU;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02537_XU;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02748_aBS;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03842_aeQ;
import net.badlion.a.C03844_aeS;
import net.badlion.a.C04745_avS;
import net.badlion.a.C04746_avT;
import net.badlion.a.C04747_avU;
import net.badlion.a.C04748_avV;
import net.badlion.a.C04749_avW;
import net.badlion.a.C04750_avX;
import net.badlion.a.C04751_avY;
import net.badlion.a.C04807_awb;
import net.badlion.a.C04808_awc;
import net.badlion.a.C04809_awd;
import net.badlion.a.C04810_awe;
import net.badlion.a.C04812_awg;
import net.badlion.a.C04817_awl;
import net.badlion.a.C04843_axK;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.a.C05616_mp;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06784_cz;
import net.badlion.clientcommon.util.C06885_A;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.C06967_b;
import net.badlion.clientcommon.util.C07028_cc;
import net.badlion.clientcommon.util.C07042_cq;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class C04744_avR
extends C06681_bF {
    private static final C02474_WK ciV = C05125_db.jd.dY("blc/textures/map/background.png");
    private static final C02474_WK ciW = C05125_db.jd.dY("blc/textures/map/background2.png");
    private static final C02474_WK ciX = C05125_db.jd.dY("blc/textures/map/flat2.png");
    private static final C02474_WK ciY = C05125_db.jd.dY("blc/textures/map/flat.png");
    public static final C02474_WK ciZ = C05125_db.jd.dY("blc/textures/map/dot.png");
    private static final C02474_WK bdx = C05125_db.jd.dY("blc/textures/mod/icon/waypoints.png");
    private static final int cja = 768;
    private static C02471_WH cjb;
    private static int[] cjc;
    private static C02474_WK cjd;
    private transient C04810_awe cje;
    private transient C04817_awl Fw;
    private static Set<String> cjf;
    private transient double cjg;
    private transient double cjh;
    private transient boolean azE = false;
    private transient boolean cji = false;
    private transient boolean cjj = false;
    private final transient Set<C02484_WU> cjk = Sets.newSetFromMap(new ConcurrentHashMap());
    private final transient C06784_cz.N08320_a[] cjl = new C06784_cz.N08320_a[]{C06784_cz.N08320_a.N, C06784_cz.N08320_a.E, C06784_cz.N08320_a.S, C06784_cz.N08320_a.W};
    private final transient MutableInt[] bFZ = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
    private final transient MutableInt cjm = new MutableInt(-1);
    private final transient MutableInt cjn = new MutableInt(-1);
    private final transient MutableInt cjo = new MutableInt(-1);
    private transient int cjp = -1;
    private transient long cjq = 0L;
    @C02746_aBQ
    private C02797_aCO borderColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO directionColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO cursorColor = new C02797_aCO(-65536);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    private C02797_aCO coordsColor = new C02797_aCO(-1);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    private C02797_aCO biomeColor = new C02797_aCO(-1);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    private C02797_aCO dayTimeColor = new C02797_aCO(-1);
    @C02746_aBQ
    @Deprecated
    private final MutableBoolean directions = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    private final MutableBoolean customBiomeColor = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean lockRotation = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableDouble cursorScale = new MutableDouble(1.0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    private final MutableDouble zoomScale = new MutableDouble(0.1);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    private final MutableBoolean format24Hour = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.10")
    private final MutableBoolean useOldMinimap = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.10")
    private final MutableDouble waterOpacity = new MutableDouble((double)0.6f);
    @C02746_aBQ
    @C02754_aBY(bpX="3.10")
    private final MutableDouble waterDepth = new MutableDouble(20.0);
    @C02746_aBQ
    @Deprecated
    private final N06037_c selected = N06037_c.FLAT;
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    private C04807_awb cursorType = C04807_awb.ARROW;
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    private N06035_a displayType = N06035_a.ROUND;
    @C02746_aBQ
    private final C05295_gm fullMapKeybind = new C05295_gm();
    @C02746_aBQ
    private final C04808_awc fullMapSettings = new C04808_awc();
    private transient boolean cjr;
    private final transient C07049_cx<Boolean> cjs = bl -> this.aqY();

    public C04744_avR() {
        super(C01883_LC.cW("Minimap"), C01883_LC.cW("Display a minimap of the world around you"), false, C02618_Yw.POPULAR);
        this.iconDimension = new C06935_aU(88, 76);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931160-Minimap-Mod");
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 1.0f, 0.0f, 306.0f, 414.0f, 1920, 1080));
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        super.init();
        this.aqY();
        if (cjb == null) {
            cjb = C05125_db.minecraft.UN().aS(768, 768);
            cjc = cjb.aip();
            Arrays.fill(cjc, 0);
            cjb.aiq();
            cjd = C05125_db.minecraft.UN().a("blc_minimap", cjb);
        }
        this.registerEvent(C06391_a.WORLD_SWITCH);
        this.registerEvent(C06391_a.PLAYER_DEATH);
        this.bjA();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), C01883_LC.b("Toggles Badlion font.", new Object[0]), this.graphicModeSettings.iG()), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), C01883_LC.b("Toggles Vanilla font.", new Object[0]), this.graphicModeSettings.jq(), new C04745_avS(this)), new C02657_Zi(C01883_LC.b("Custom Biome Color", new Object[0]), C01883_LC.b("Toggles current biome display using the biome's color or the custom color picked by the user.", new Object[0]), this.customBiomeColor), new C02657_Zi(C01883_LC.b("Lock Rotation", new Object[0]), C01883_LC.b("Locks the minimap rotation, rotating your cursor instead.", new Object[0]), this.lockRotation), new C02657_Zi(C01883_LC.b("24 Hour Format", new Object[0]), this.format24Hour));
        c02585_YP.a(C02580_YK.GENERAL).a(new C02654_Zf<N06035_a>(C01883_LC.b("Display Mode", new Object[0]), this.displayType, N06035_a.values(), new C04746_avT(this)), new C02654_Zf<C04807_awb>(C01883_LC.b("Cursor Type", new Object[0]), this.cursorType, C04807_awb.values(), new C04747_avU(this)), new C02661_Zm(C01883_LC.b("Map Zoom", new Object[0]), this.zoomScale, -0.12f, 1.0f, 0.01f));
        if (this.cursorType != C04807_awb.CROSS) {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02661_Zm(C01883_LC.b("Cursor Size", new Object[0]), this.cursorScale, 0.5f, 5.0f, 0.1f)});
        }
        c02585_YP.a(C02580_YK.COLOR).a(new C02668_Zt(C01883_LC.b("Background", new Object[0]), this.graphicModeSettings.jg()).aoL(), new C02668_Zt(C01883_LC.b("Border", new Object[0]), this.borderColor).aoL(), new C02668_Zt(C01883_LC.b("Directions", new Object[0]), this.directionColor).aoL(), new C02668_Zt(C01883_LC.b("Cursor", new Object[0]), this.cursorColor).aoL(), new C02668_Zt(C01883_LC.b("Coordinates", new Object[0]), this.coordsColor, this.cjs).aoL(), new C02668_Zt(C01883_LC.b("Biome", new Object[0]), this.biomeColor, this.cjs).aoL(), new C02668_Zt(C01883_LC.b("Day and Time", new Object[0]), this.dayTimeColor, this.cjs).aoL());
        if (this.cjr) {
            c02585_YP.fg(C01883_LC.b("Full Map", new Object[0])).a(new C02665_Zq(C01883_LC.b("Open Keybind", new Object[0]), this.fullMapKeybind), new C02661_Zm(C01883_LC.b("Cursor Scale", new Object[0]), this.fullMapSettings.bjK(), 0.5f, 5.0f, 0.1f), new C02659_Zk(C01883_LC.b("Cursor Color", new Object[0]), this.fullMapSettings.bjJ()).aoL(), new C02659_Zk(C01883_LC.b("Grid Color", new Object[0]), this.fullMapSettings.bjL()).aoL(), new C02661_Zm(C01883_LC.b("Grid Width", new Object[0]), this.fullMapSettings.bjM(), 1.0f, 5.0f, 1.0f), new C02654_Zf<C04807_awb>(C01883_LC.b("Cursor Type", new Object[0]), this.fullMapSettings.bjN(), C04807_awb.values(), new C04748_avV(this)));
        }
        c02585_YP.a(C02580_YK.ADVANCED).a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Use Old Minimap", new Object[0]), this.useOldMinimap, new C04749_avW(this)));
        if (!this.useOldMinimap.isTrue()) {
            c02585_YP.a(C02580_YK.ADVANCED).a(new C02661_Zm(C01883_LC.b("Water Opacity", new Object[0]), new C04750_avX(this), this.waterOpacity.floatValue(), 0.1f, 1.0f, 0.01f), new C02661_Zm(C01883_LC.b("Water Max Depth", new Object[0]), new C04751_avY(this), this.waterDepth.floatValue(), 1.0f, 100.0f, 1.0f));
        }
        return c02585_YP.r(this);
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Show Full Map", new Object[0]), C01883_LC.b("Open the Full Map", new Object[0]), this.fullMapKeybind, (Function<Boolean, Boolean>)((Function)bl -> {
            if (!this.cjr || !this.isEnabled()) {
                return false;
            }
            if (bl.booleanValue() && C05125_db.minecraft.UT() == null) {
                this.Fw.reset();
                C05125_db.getInstance().fI().a((C06223_yM)new C05616_mp(this.Fw), true);
                return true;
            }
            return false;
        })));
    }

    @Override
    public void reset() {
        this.offsetX = 0;
        this.offsetY = 0;
        this.borderColor = new C02797_aCO(-13289665);
        this.directionColor = new C02797_aCO(-1);
        this.cursorColor = new C02797_aCO(-65536);
        this.coordsColor = new C02797_aCO(-1);
        this.biomeColor = new C02797_aCO(-1);
        this.dayTimeColor = new C02797_aCO(-1);
        this.cursorScale.setValue(1.0);
        this.zoomScale.setValue(0.1);
        this.displayType = N06035_a.ROUND;
        this.cursorType = C04807_awb.ARROW;
        this.customBiomeColor.setValue(true);
        this.lockRotation.setValue(false);
        this.format24Hour.setValue(false);
        this.useOldMinimap.setValue(false);
        this.waterOpacity.setValue((double)0.6f);
        this.waterDepth.setValue(20.0);
        this.fullMapKeybind.reset();
        this.fullMapKeybind.reset();
        this.fullMapSettings.bjK().setValue(1.0);
        this.fullMapSettings.bjJ().setColor(-65536);
        this.fullMapSettings.bjL().setColor(-16777216);
        this.fullMapSettings.bjM().setValue(1.0);
        this.fullMapSettings.b(C04807_awb.ARROW);
        super.reset();
        this.aqY();
    }

    public void e(int[] nArray, int n, int n2) {
        if (this.isEnabled() && this.cje != null) {
            for (int i = 0; i < nArray.length; ++i) {
                nArray[i] = C06910_W.in(nArray[i]);
            }
            this.cje.a(C05125_db.minecraft.kA().anj(), n, n2, nArray);
            this.Fw.bjZ().bF(n, n2);
            this.cji = true;
        }
    }

    public void bjA() {
        C04812_awg c04812_awg;
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return;
        }
        if (C05125_db.minecraft.Vu()) {
            c04812_awg = new C04812_awg(C05125_db.minecraft.VL());
            this.cjr = true;
        } else {
            c04812_awg = new C04812_awg("$ServerMapWorld$");
            this.cjr = false;
        }
        this.cje = new C04810_awe(c04812_awg);
        this.Fw = new C04817_awl(this);
        this.Fw.d(c02599_Yd.anj());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            super.onEvent(event);
            return;
        }
        if (event instanceof C05206_fC) {
            this.borderColor.awr();
            this.directionColor.awr();
            this.cursorColor.awr();
            this.coordsColor.awr();
            this.biomeColor.awr();
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return;
        }
        if (event instanceof C05246_fq) {
            boolean bl;
            if (this.cje != null && cjc != null && c02374_UQ != null && (bl = c02374_UQ.kA().m(C05125_db.minecraft.Vs().T((int)c02374_UQ.lO(), 0, (int)c02374_UQ.lQ())).isLoaded())) {
                long l;
                int n;
                int n2 = (int)this.cjg >> 4;
                int n3 = (int)this.cjh >> 4;
                this.cjg = c02374_UQ.lO();
                this.cjh = c02374_UQ.lQ();
                int n4 = 768;
                int n5 = (int)this.cjg >> 4;
                int n6 = (int)this.cjh >> 4;
                if (this.r(c02374_UQ)) {
                    int n7 = (int)c02374_UQ.lP();
                    if (this.cjp == -1) {
                        this.cjp = n7;
                    } else {
                        n = this.cjp - n7;
                        if (n < 0) {
                            n *= -1;
                        }
                        if (n >= 16 || n7 >= 128 && this.cjp < 128) {
                            this.cjp = n7;
                            this.cjj = true;
                        }
                    }
                }
                if (this.cjj && (l = System.currentTimeMillis()) - this.cjq > 3000L) {
                    this.azE = true;
                    this.cjj = false;
                    this.cjq = l;
                }
                if (this.azE) {
                    this.cjk.clear();
                    this.cje.bjP();
                } else {
                    while (!this.cjk.isEmpty()) {
                        C02484_WU c02484_WU = this.cjk.iterator().next();
                        this.cjk.remove(c02484_WU);
                        c02599_Yd.be(c02484_WU.aNr, c02484_WU.aNs);
                    }
                }
                if (this.azE || this.cji || n2 != n5 || n3 != n6) {
                    Arrays.fill(cjc, 0);
                    C02537_XU c02537_XU = c02599_Yd.anj();
                    for (n = 0; n < 15; ++n) {
                        for (int i = 0; i < 15; ++i) {
                            int n8 = ((int)this.cjg >> 4) - 8 + n;
                            int n9 = ((int)this.cjh >> 4) - 8 + i;
                            Optional<C04809_awd> optional = this.cje.a(c02537_XU, n8, n9);
                            if (!this.azE && optional.isPresent()) {
                                this.a(optional.get(), n * 48, i * 48 * n4);
                                continue;
                            }
                            c02599_Yd.be(n8, n9);
                            optional = this.cje.a(c02537_XU, n8, n9);
                            if (!optional.isPresent()) continue;
                            this.a(optional.get(), n * 48, i * 48 * n4);
                        }
                    }
                    cjb.aiq();
                    this.azE = false;
                    this.cji = false;
                }
            }
        } else if (event instanceof C05206_fC) {
            C03844_aeS c03844_aeS;
            this.aDZ();
            int n = 0;
            int n10 = 0;
            float f2 = (float)(this.cjg - (double)(((int)this.cjg >> 4) - 8 << 4));
            float f3 = (float)(this.cjh - (double)(((int)this.cjh >> 4) - 8 << 4));
            int n11 = 144;
            float f4 = 0.00390625f;
            float f5 = 0.00390625f;
            int n12 = 9;
            C05125_db.iW.aet();
            C05125_db.iW.adU();
            C05125_db.iW.aea();
            C06910_W.a(this.graphicModeSettings.jg().Ay());
            C05125_db.minecraft.UN().q(this.displayType == N06035_a.ROUND ? ciV : ciW);
            C05125_db.iY.b(n, n10, 0.0f, 0.0f, n11 * 2 + n12 * 2, n11 * 2 + n12 * 2, n11 * 2 + n12 * 2, n11 * 2 + n12 * 2);
            C06910_W.aer();
            C05125_db.iW.s(n + n11 + n12, n10 + n11 + n12, 0.0f);
            if (this.lockRotation.isFalse()) {
                C05125_db.iW.A(180.0f - c02374_UQ.WK(), 0.0f, 0.0f, 1.0f);
            }
            C05125_db.iW.s(-f2, -f3, 0.0f);
            this.b(f2, f3, f4, f5, n11);
            C05125_db.iW.aeu();
            ArrayList<N06036_b> arrayList = new ArrayList<N06036_b>();
            C04843_axK c04843_axK = C05125_db.getInstance().getWrapper().getActiveModProfile().getWaypoints();
            if (c04843_axK.isEnabled() && !c04843_axK.isForceDisabled()) {
                c04843_axK.blF().forEach(c04852_axT -> {
                    if (!c04852_axT.isEnabled()) {
                        return;
                    }
                    for (C04851_axS c04851_axS : c04852_axT.bmv()) {
                        if (!c04851_axS.g((C04852_axT)c04852_axT).bmi().isTrue() || !c04851_axS.h((C04852_axT)c04852_axT)) continue;
                        arrayList.add(new N06036_b(c04851_axS.getX(), c04851_axS.lg(), c04851_axS.g((C04852_axT)c04852_axT).bmj().Ay(), c04851_axS.g((C04852_axT)c04852_axT).bmk()));
                    }
                });
            }
            if ((c03844_aeS = C05125_db.getInstance().getWrapper().getActiveModProfile().getTacticalMarkers()).isEnabled() && c03844_aeS.awy().isTrue()) {
                List<C03842_aeQ> list = C03844_aeS.baM;
                synchronized (list) {
                    for (C03842_aeQ object : C03844_aeS.baM) {
                        arrayList.add(new N06036_b(object.getX(), object.lg(), object.Ay(), c03844_aeS.awz()));
                    }
                }
            }
            if (arrayList.size() > 0) {
                C05125_db.iW.aet();
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                C05125_db.iW.adU();
                C05125_db.iW.aea();
                C05125_db.iW.s(n + n11 + n12, n10 + n11 + n12, 0.0f);
                if (this.lockRotation.isFalse()) {
                    C05125_db.iW.A(180.0f - c02374_UQ.WK(), 0.0f, 0.0f, 1.0f);
                }
                C05125_db.iW.s(-f2, -f3, 0.0f);
                float f6 = 1.0f - this.zoomScale.floatValue();
                switch (this.displayType) {
                    case ROUND: {
                        f6 *= 0.62f;
                        break;
                    }
                    case SQUARE: {
                        f6 *= 0.43f;
                    }
                }
                for (N06036_b n06036_b : arrayList) {
                    float f7 = (float)(n06036_b.x - this.cjg) * (1.0f / f6) + f2;
                    float f8 = (float)(n06036_b.z - this.cjh) * (1.0f / f6) + f3;
                    double d2 = Math.sqrt(Math.pow(Math.abs(f7 - f2), 2.0) + Math.pow(Math.abs(f8 - f3), 2.0));
                    if (d2 > (double)n11) continue;
                    C06910_W.a(n06036_b.color);
                    switch (n06036_b.cek) {
                        case DOT: {
                            C05125_db.minecraft.UN().q(ciZ);
                            C05125_db.iY.b((int)f7 - 2, (int)f8 - 2, 0.0f, 0.0f, 52, 52, 4, 4, 52.0f, 52.0f);
                            break;
                        }
                        case SMALL_DOT: {
                            C05125_db.minecraft.UN().q(ciZ);
                            C05125_db.iY.b((int)f7 - 1, (int)f8 - 1, 0.0f, 0.0f, 52, 52, 2, 2, 52.0f, 52.0f);
                            break;
                        }
                        case ICON: {
                            C05125_db.minecraft.UN().q(bdx);
                            C05125_db.iY.b((int)f7 - 2, (int)f8 - 8, 0.0f, 0.0f, 100, 131, 5, 7, 100.0f, 131.0f);
                        }
                    }
                }
                C05125_db.iW.aeu();
            }
            if (this.cursorColor.isEnabled()) {
                switch (this.cursorType) {
                    case CROSS: {
                        int n13 = Math.max((int)Math.round(this.cursorScale.doubleValue()), 1);
                        Object object = new float[]{n + n12 + n11, n10 + n12, n + n12 + n11, n10 + n12 + n11 * 2, n + n12, n10 + n12 + n11, n + n12 + n11 * 2, n10 + n12 + n11};
                        if (this.cursorColor.brk()) {
                            C06956_ap.a((float[])object, n13, this.cursorColor);
                            break;
                        }
                        C06956_ap.a((float[])object, (float)n13, this.cursorColor.Ay(), true, false, false);
                        break;
                    }
                    case DOT: {
                        C06910_W.a(this.cursorColor.Ay());
                        int d4 = (int)(2.0 * this.cursorScale.doubleValue() / 2.0 * 2.0 * 3.0);
                        C05125_db.minecraft.UN().q(ciZ);
                        C05125_db.iY.b(n + n12 + n11 - d4 / 2, n10 + n12 + n11 - d4 / 2, 0.0f, 0.0f, 52, 52, d4, d4, 52.0f, 52.0f);
                    }
                }
            }
            if (this.borderColor.isEnabled()) {
                C05125_db.iW.aet();
                C05125_db.iW.adU();
                C05125_db.iW.aea();
                C06910_W.a(this.borderColor.Ay());
                C05125_db.minecraft.UN().q(this.displayType == N06035_a.ROUND ? ciY : ciX);
                C05125_db.iY.b(n, n10, 0.0f, 0.0f, n11 * 2 + n12 * 2, n11 * 2 + n12 * 2, n11 * 2 + n12 * 2, n11 * 2 + n12 * 2);
                C06910_W.aer();
                C05125_db.iW.aeu();
            }
            if (this.directionColor.isEnabled()) {
                float f9 = this.lockRotation.isFalse() ? 180.0f - c02374_UQ.WK() - 90.0f : -90.0f;
                int n15 = 0;
                n11 -= 15;
                for (C06784_cz.N08320_a n08320_a : this.cjl) {
                    float f10 = (float)(C02524_XH.cos(Math.toRadians(f9)) * (double)n11) + 15.0f;
                    float f11 = (float)(C02524_XH.sin(Math.toRadians(f9)) * (double)n11) + 15.0f;
                    if (!this.graphicModeSettings.iG().isTrue()) {
                        boolean bl = C05125_db.jn.Mm();
                        C06920_aF.glPushMatrix(!bl);
                        C06920_aF.glTranslatef((float)(n + n11) + f10, (float)(n10 + n11) + f11, 0.0f, !bl);
                        C06920_aF.glScalef(3.0f, 3.0f, 1.0f);
                        if (bl) {
                            C05125_db.jn.a(this.bFZ[n15++], n08320_a.name(), 0, 0, this.directionColor, true);
                        } else {
                            C05125_db.minecraft.UP().c(n08320_a.name(), 0.0f, 0.0f, this.directionColor.brd(), true);
                        }
                        C06920_aF.glScalef(0.33333334f, 0.33333334f, 1.0f);
                        C06920_aF.glPopMatrix(!bl);
                    } else {
                        C05125_db.iW.aet();
                        C05125_db.iW.s((float)(n + n11) + f10, (float)(n10 + n11) + f11 - 9.0f, 0.0f);
                        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 33.0f, n08320_a.name(), this.directionColor, true);
                        C05125_db.iW.aeu();
                    }
                    f9 += 90.0f;
                }
                n11 += 15;
            }
            if ((this.cursorType == C04807_awb.ARROW || this.cursorType == C04807_awb.HEAD) && this.cursorColor.isEnabled()) {
                C05125_db.iW.aer();
                C05125_db.iW.aet();
                double d3 = this.cursorScale.getValue();
                if (this.cursorType == C04807_awb.HEAD) {
                    d3 = Math.min(d3, 4.0);
                }
                double d4 = (d3 + 0.5) * 3.0;
                C05125_db.iW.s(n + n11 + n12, n10 + n11 + n12, 0.0f);
                C05125_db.iW.y(d4, d4, 0.0);
                if (this.lockRotation.isTrue()) {
                    C05125_db.iW.A(180.0f + c02374_UQ.WK(), 0.0f, 0.0f, 1.0f);
                }
                C05125_db.iW.s(-f2, -f3, 0.0f);
                C05125_db.iW.aeo();
                if (this.cursorType == C04807_awb.ARROW) {
                    this.i(f2, f3);
                } else if (this.cursorType == C04807_awb.HEAD) {
                    this.b(c02374_UQ, (float)((double)f2 - d4 / 2.0), (float)((double)f3 - d4 / 2.0), (float)d4);
                }
                C05125_db.iW.aen();
                C05125_db.iW.aeu();
            }
            if (this.biomeColor.isEnabled() || this.coordsColor.isEnabled() || this.dayTimeColor.isEnabled()) {
                this.an(n, n10, n11);
            }
            this.aEa();
        }
        super.onEvent(event);
    }

    public void b(C02374_UQ c02374_UQ, float f2, float f3, float f4) {
        C05125_db.iW.aen();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        float f5 = 64.0f;
        float f6 = C05125_db.getInstance().fr().equals((Object)C02749_aBT.v1_7) ? 32.0f : 64.0f;
        UUID uUID = c02374_UQ.WM();
        C02474_WK c02474_WK = C05125_db.getInstance().fo().Q(uUID);
        if (c02474_WK == null) {
            c02474_WK = C06967_b.cCf;
        }
        C05125_db.minecraft.UN().q(c02474_WK);
        float f7 = 8.0f / f5;
        float f8 = 8.0f / f6;
        float f9 = 16.0f / f5;
        float f10 = 16.0f / f6;
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        C05125_db.ja.A(f2, f3 + f4, 0.0).b(f7, f10).endVertex();
        C05125_db.ja.A(f2 + f4, f3 + f4, 0.0).b(f9, f10).endVertex();
        C05125_db.ja.A(f2 + f4, f3, 0.0).b(f9, f8).endVertex();
        C05125_db.ja.A(f2, f3, 0.0).b(f7, f8).endVertex();
        if (C05125_db.minecraft.getGameSettings().ahF().contains((Object)C02379_UV.HAT)) {
            f7 = 40.0f / f5;
            f8 = 8.0f / f6;
            f9 = 48.0f / f5;
            f10 = 16.0f / f6;
            C05125_db.ja.A(f2, f3 + f4, 0.0).b(f7, f10).endVertex();
            C05125_db.ja.A(f2 + f4, f3 + f4, 0.0).b(f9, f10).endVertex();
            C05125_db.ja.A(f2 + f4, f3, 0.0).b(f9, f8).endVertex();
            C05125_db.ja.A(f2, f3, 0.0).b(f7, f8).endVertex();
        }
        C05125_db.ja.RI();
    }

    private void a(@NotNull C04809_awd c04809_awd, int n, int n2) {
        int n3 = n + n2;
        int[] nArray = c04809_awd.bjO();
        for (int i = 0; i < nArray.length; ++i) {
            if (i != 0 && i % 48 == 0) {
                n3 += 720;
            }
            int n4 = nArray[i];
            n4 = C05125_db.getInstance().fr().ordinal() >= C02749_aBT.v1_21_2.ordinal() ? C06910_W.iq(n4) : (C05125_db.getInstance().fr().ordinal() >= C02749_aBT.v1_14.ordinal() ? C06910_W.io(n4) : C06910_W.iq(n4));
            C04744_avR.cjc[n3] = n4;
            ++n3;
        }
    }

    private void i(double d2, double d3) {
        C06908_U c06908_U = this.cursorColor.Ay();
        float f2 = (float)c06908_U.getRed() / 255.0f;
        float f3 = (float)c06908_U.getGreen() / 255.0f;
        float f4 = (float)c06908_U.getBlue() / 255.0f;
        float f5 = (float)c06908_U.getAlpha() / 255.0f;
        C05125_db.ja.a(4, C02496_Wg.N03373_a.POSITION_COLOR);
        for (int i = 1; i >= 0; --i) {
            float f6 = i == 0 ? f2 : f2 * 0.5f;
            float f7 = i == 0 ? f3 : f3 * 0.5f;
            float f8 = i == 0 ? f4 : f4 * 0.5f;
            float f9 = i == 0 ? f5 : f5 * 0.5f;
            C05125_db.ja.A(d2, d3 - 2.0 - (double)i, 0.0).B(f6, f7, f8, f9).endVertex();
            C05125_db.ja.A(d2 - 1.0 - (double)((float)i * 0.5f), d3 + 1.0 + (double)((float)i * 0.5f), 0.0).B(f6, f7, f8, f9).endVertex();
            C05125_db.ja.A(d2 + 1.0 + (double)((float)i * 0.5f), d3 + 1.0 + (double)((float)i * 0.5f), 0.0).B(f6, f7, f8, f9).endVertex();
        }
        C05125_db.ja.RI();
    }

    private void b(double d2, double d3, double d4, double d5, int n) {
        C05125_db.minecraft.UN().q(cjd);
        double d6 = 0.35 * (1.0 - this.zoomScale.doubleValue());
        switch (this.displayType) {
            case ROUND: {
                C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION_TEX);
                C05125_db.ja.A(d2, d3, 0.0).b(d4 * d2, d5 * d3).endVertex();
                for (int i = 360; i >= 0; i -= 10) {
                    float f2 = (float)(C02524_XH.dV(i) * d6 + d4 * d2);
                    float f3 = (float)(C02524_XH.dU(i) * d6 + d5 * d3);
                    C05125_db.ja.A((double)((float)(C02524_XH.dV(i) * (double)n)) + d2, (double)((float)(C02524_XH.dU(i) * (double)n)) + d3, 0.0).b(f2, f3).endVertex();
                }
                C05125_db.ja.RI();
                break;
            }
            case SQUARE: {
                int n2 = this.getX();
                int n3 = this.getY();
                int n4 = (int)(this.getScaleX() * (double)this.ayh());
                C07028_cc.V(n2, n3, n4, n4);
                n = (int)((double)n * 1.45);
                C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX);
                C05125_db.ja.A(d2 - (double)n, d3 - (double)n, 0.0).b(d4 * d2 - d6, d5 * d3 - d6).endVertex();
                C05125_db.ja.A(d2 - (double)n, d3 + (double)n, 0.0).b(d4 * d2 - d6, d5 * d3 + d6).endVertex();
                C05125_db.ja.A(d2 + (double)n, d3 + (double)n, 0.0).b(d4 * d2 + d6, d5 * d3 + d6).endVertex();
                C05125_db.ja.A(d2 + (double)n, d3 - (double)n, 0.0).b(d4 * d2 + d6, d5 * d3 - d6).endVertex();
                C05125_db.ja.RI();
                C07028_cc.bCZ();
                break;
            }
        }
    }

    private void an(int n, int n2, int n3) {
        String string;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        String string2 = String.valueOf((int)c02374_UQ.lO());
        String string3 = String.valueOf((int)c02374_UQ.getMinY());
        String string4 = String.valueOf((int)c02374_UQ.lQ());
        long l = C05125_db.minecraft.UQ().kA().and();
        int n4 = (int)(l / 24000L);
        int n5 = ((int)Math.floor((int)((l - (long)n4 * 24000L) / 1000L)) + 6) % 24;
        int n6 = (int)((double)(l % 1000L) / 1000.0 * 60.0);
        if (this.format24Hour.booleanValue()) {
            string = String.format("%02d", n5) + ":" + String.format("%02d", n6);
        } else {
            int n7 = n5 % 12;
            if (n7 == 0) {
                n7 = 12;
            }
            string = String.format("%02d", n7) + ":" + String.format("%02d", n6);
            string = n5 >= 12 ? string + " PM" : string + " AM";
        }
        String string5 = string2 + ", " + string3 + ", " + string4;
        String string6 = c02374_UQ.kA().R((int)c02374_UQ.lO(), (int)c02374_UQ.lP(), (int)c02374_UQ.lQ());
        String string7 = c02374_UQ.kA().S((int)c02374_UQ.lO(), (int)c02374_UQ.lP(), (int)c02374_UQ.lQ());
        String string8 = C01883_LC.b("Day {0}, {1}", n4, string);
        boolean bl = this.coordsColor.isEnabled();
        boolean bl2 = this.biomeColor.isEnabled();
        boolean bl3 = this.dayTimeColor.isEnabled();
        if (!this.graphicModeSettings.iG().isTrue()) {
            boolean bl4 = C05125_db.jn.Mm();
            C06920_aF.glPushMatrix(!bl4);
            int n8 = this.bjB();
            int n9 = n8 == 3 ? 5 : (n8 == 1 ? 23 : 14);
            C06920_aF.glScalef(1.5f, 1.5f, 0.0f);
            boolean bl5 = this.getGraphicModeSettings().jp().booleanValue();
            if (bl) {
                this.a(-26, n9, false, bl5, new C07042_cq(this.cjm, C06942_ab.mp(string5), this.coordsColor));
            }
            if (bl2) {
                if (bl) {
                    n9 += 10;
                }
                this.a(-26, n9, false, bl5, new C07042_cq(this.cjn, C06942_ab.mp(string6), this.kT(string7)));
            }
            if (bl3) {
                if (bl2 || bl) {
                    n9 += 10;
                }
                this.a(-26, n9, false, bl5, new C07042_cq(this.cjo, C06942_ab.mp(string8), this.dayTimeColor));
            }
            C06920_aF.glPopMatrix(!bl4);
        } else {
            float f2;
            float f3 = 33.0f;
            C05125_db.iW.aet();
            C05125_db.iW.s(n + n3 + 2, n2 + n3 + 165, 0.0f);
            if (bl) {
                f2 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 33.0f, string5);
                C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, -(f2 / 2.0f), 0.0f, 33.0f, string5, this.coordsColor, true);
            }
            C05125_db.iW.aeu();
            C05125_db.iW.aet();
            if (bl2) {
                C05125_db.iW.s(n + n3 + 2, n2 + n3 + 165 + (bl ? 33 : 0), 0.0f);
                f2 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 33.0f, string6);
                C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, -(f2 / 2.0f), 0.0f, 33.0f, string6, this.kT(string7), true);
            }
            C05125_db.iW.aeu();
            C05125_db.iW.aet();
            if (bl3) {
                int n10 = 165 + (bl2 ? 33 : 0) + (bl ? 33 : 0);
                C05125_db.iW.s(n + n3 + 2, n2 + n3 + n10, 0.0f);
                float f4 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 33.0f, string8);
                C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, -(f4 / 2.0f), 0.0f, 33.0f, string8, this.dayTimeColor, true);
            }
            C05125_db.iW.aeu();
        }
    }

    private int bjB() {
        int n = 0;
        n += this.coordsColor.isEnabled() ? 1 : 0;
        n += this.biomeColor.isEnabled() ? 1 : 0;
        return n += this.dayTimeColor.isEnabled() ? 1 : 0;
    }

    private void aqY() {
        int n = 306;
        int n2 = this.bjB();
        double d2 = this.getScaleX();
        this.aDT().setSize(306.0f, n += 36 * n2);
        C05203_f c05203_f = this.mz();
        if (c05203_f == null) {
            return;
        }
        if (c05203_f instanceof C05362_i) {
            C05307_gy.a((C05362_i)c05203_f);
            c05203_f = this.mz();
        }
        c05203_f.setSize((float)(306.0 * d2), (float)((double)n * d2));
    }

    public void bjC() {
        if (this.cje != null) {
            this.cje.bjP();
        }
    }

    private C02797_aCO kT(String string) {
        C02489_WZ c02489_WZ;
        C02797_aCO c02797_aCO = this.biomeColor;
        if (this.customBiomeColor.isTrue() && (c02489_WZ = C06885_A.mm(string)) != null) {
            c02797_aCO = c02489_WZ.getModColor();
        }
        c02797_aCO.dL(this.biomeColor.getAlpha());
        return c02797_aCO;
    }

    public static int a(List<Integer> list, float f2, int n) {
        if (list.isEmpty()) {
            return -1;
        }
        if (list.size() == 1) {
            return 0xFF000000 | list.get(0);
        }
        float f3 = (1.0f - f2) / (float)(list.size() - 1);
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        for (int n6 : list) {
            float f4 = n5 == n ? f2 : f3;
            n2 = (int)((float)n2 + (float)((n6 & 0xFF0000) >> 16 & 0xFF) * f4);
            n3 = (int)((float)n3 + (float)((n6 & 0xFF00) >> 8 & 0xFF) * f4);
            n4 = (int)((float)n4 + (float)(n6 & 0xFF) * f4);
            ++n5;
        }
        return 0xFF000000 | n2 << 16 | n3 << 8 | n4;
    }

    public static int m(int n, float f2) {
        int n2 = Math.min(255, (int)((float)((n & 0xFF0000) >> 16 & 0xFF) / f2));
        int n3 = Math.min(255, (int)((float)((n & 0xFF00) >> 8 & 0xFF) / f2));
        int n4 = Math.min(255, (int)((float)(n & 0xFF) / f2));
        return 0xFF000000 | n2 << 16 | n3 << 8 | n4;
    }

    public static int n(int n, float f2) {
        int n2 = (int)((float)((n & 0xFF0000) >> 16 & 0xFF) * f2);
        int n3 = (int)((float)((n & 0xFF00) >> 8 & 0xFF) * f2);
        int n4 = (int)((float)(n & 0xFF) * f2);
        return 0xFF000000 | n2 << 16 | n3 << 8 | n4;
    }

    public MutableBoolean bjD() {
        return this.useOldMinimap;
    }

    public void bE(int n, int n2) {
        this.cjk.add(new C02484_WU(n, n2));
    }

    public MutableDouble getWaterOpacity() {
        return this.waterOpacity;
    }

    public MutableDouble bjE() {
        return this.waterDepth;
    }

    public boolean r(C02374_UQ c02374_UQ) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return false;
        }
        String string = c02599_Yd.S((int)c02374_UQ.lO(), (int)c02374_UQ.lP(), (int)c02374_UQ.lQ()).toUpperCase(Locale.ROOT).replace(" ", "_");
        return C04744_avR.bjH().contains(string.toLowerCase(Locale.ROOT).replace(" ", "_"));
    }

    public C04808_awc bjF() {
        return this.fullMapSettings;
    }

    public C04810_awe bjG() {
        return this.cje;
    }

    private static Set<String> bjH() {
        if (cjf == null) {
            cjf = new HashSet<String>();
            cjf.add("hell");
            cjf.add("nether");
            cjf.add("nether_wastes");
            cjf.add("soul_sand_valley");
            cjf.add("crimson_forest");
            cjf.add("warped_forest");
            cjf.add("basalt_deltas");
        }
        return cjf;
    }

    static /* synthetic */ N06035_a a(C04744_avR c04744_avR, N06035_a n06035_a) {
        c04744_avR.displayType = n06035_a;
        return c04744_avR.displayType;
    }

    static /* synthetic */ C04807_awb a(C04744_avR c04744_avR, C04807_awb c04807_awb) {
        c04744_avR.cursorType = c04807_awb;
        return c04744_avR.cursorType;
    }

    static /* synthetic */ C04808_awc a(C04744_avR c04744_avR) {
        return c04744_avR.fullMapSettings;
    }

    static /* synthetic */ boolean a(C04744_avR c04744_avR, boolean bl) {
        c04744_avR.azE = bl;
        return c04744_avR.azE;
    }

    static /* synthetic */ MutableDouble b(C04744_avR c04744_avR) {
        return c04744_avR.waterOpacity;
    }

    static /* synthetic */ MutableDouble c(C04744_avR c04744_avR) {
        return c04744_avR.waterDepth;
    }

    private static class N06036_b {
        private final double x;
        private final double z;
        private final C06908_U color;
        private final C02748_aBS cek;

        public N06036_b(double d2, double d3, C06908_U c06908_U, C02748_aBS c02748_aBS) {
            this.x = d2;
            this.z = d3;
            this.color = c06908_U;
            this.cek = c02748_aBS;
        }
    }

    static enum N06035_a {
        ROUND,
        SQUARE;

    }

    static enum N06037_c {
        FLAT,
        FANCY,
        DOTS;


        public String toString() {
            return this.name().charAt(0) + this.name().substring(1).toLowerCase(Locale.ROOT);
        }
    }
}

