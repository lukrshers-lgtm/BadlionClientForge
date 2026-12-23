/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Executor;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02421_VK;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04706_aug;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05212_fI;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06739_cK;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06976_bI;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06738_cJ
extends C06681_bF {
    public static final C02474_WK ceq = C05125_db.jd.dY("blc/textures/slideout/mods/white_ping.png");
    private static Executor Qz;
    @C02746_aBQ
    private C02797_aCO foregroundColor = new C02797_aCO(-16711903);
    @C02746_aBQ
    private N08270_a mode = N08270_a.TEXT;
    @C02746_aBQ
    private MutableBoolean pingSpikeDetector = new MutableBoolean(false);
    @C02746_aBQ
    private C02797_aCO mediumColor = new C02797_aCO(-28416);
    @C02746_aBQ
    private C02797_aCO largeColor = new C02797_aCO(-65536);
    @C02746_aBQ
    private MutableDouble mediumThreshold = new MutableDouble(20.0);
    @C02746_aBQ
    private MutableDouble largeThreshold = new MutableDouble(50.0);
    @C02746_aBQ
    private MutableDouble rollingAvgSize = new MutableDouble(20.0);
    @C02746_aBQ
    private final MutableBoolean showPrefix = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean useServerPing = new MutableBoolean(true);
    @C02746_aBQ
    private boolean useNewSize = false;
    private transient C04708_aui aUG = new C04708_aui(this);
    private final transient C05298_gp bYY = new C05298_gp("Ping");
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private transient double cer;
    private transient Deque<Integer> ces = new ConcurrentLinkedDeque<Integer>();
    private transient C06976_bI cet;
    private transient int cbp;
    private transient C02421_VK ceu;
    private transient long cev = 0L;

    public C06738_cJ() {
        super(C01883_LC.cW("Ping"), C01883_LC.cW("Display your ping to a server"), false, C02618_Yw.POPULAR, C02618_Yw.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931040-Ping-Mod");
        this.iconDimension = new C06935_aU(83, 74);
        this.names.add("Lag");
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.9953125f, 0.76944447f, N08270_a.ICON.x, N08270_a.ICON.y, 1920, 1080));
        this.bC(110, 1);
        this.ccZ = true;
        this.cda = true;
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        boolean bl;
        this.cet = new C06976_bI(this.useServerPing.getValue());
        this.registerEvent(C06391_a.SERVER_DISCONNECT);
        this.customModText.b(this);
        C04706_aug.registerCallback(this, C04706_aug.PING, new C06739_cK(this));
        this.a(this.mode, false);
        boolean bl2 = bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
        if (bl) {
            this.useNewSize = true;
        }
        if (this.useNewSize) {
            N08270_a.TEXT.defaultBox.setSize(130.0f, 30.0f);
            N08270_a.TEXT.x = 130;
            N08270_a.TEXT.y = 30;
            this.defaultBox.setSize(130.0f, 30.0f);
        } else {
            N08270_a.TEXT.defaultBox.setSize(128.0f, 24.0f);
            N08270_a.TEXT.x = 128;
            N08270_a.TEXT.y = 24;
            this.defaultBox.setSize(128.0f, 24.0f);
        }
        super.init();
    }

    @Override
    public void reset() {
        this.foregroundColor = new C02797_aCO(-16711903);
        this.a(N08270_a.ICON, true);
        this.pingSpikeDetector = new MutableBoolean(false);
        this.mediumColor = new C02797_aCO(-28416);
        this.largeColor = new C02797_aCO(-65536);
        this.mediumThreshold = new MutableDouble(20.0);
        this.largeThreshold = new MutableDouble(50.0);
        this.rollingAvgSize = new MutableDouble(20.0);
        this.customModText.bhV();
        this.showPrefix.setValue(false);
        this.useServerPing.setValue(true);
        this.defaultBox.setSize(N08270_a.ICON.x, N08270_a.ICON.y);
        this.useNewSize = true;
        N08270_a.TEXT.defaultBox.setSize(130.0f, 30.0f);
        N08270_a.TEXT.x = 130;
        N08270_a.TEXT.y = 30;
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        this.a(c02585_YP);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        C02587_YR c02587_YR2 = c02585_YP.a(C02580_YK.COLOR);
        this.ccY = true;
        if (this.ccU == C05284_gb.GRAPHICS) {
            c02587_YR.a(new C02584_YO[]{new C02654_Zf<N08270_a>(C01883_LC.b("Mode", new Object[0]), this.mode, N08270_a.values(), n08270_a -> {
                if (!n08270_a.equals((Object)this.mode)) {
                    this.a((N08270_a)((Object)n08270_a), true);
                    this.refreshSettingsPage();
                }
            })});
        }
        C02587_YR c02587_YR3 = c02585_YP.a(C02580_YK.ADVANCED);
        if (!C05125_db.eX()) {
            c02587_YR3.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.ccU == C05284_gb.GRAPHICS ? this.graphicModeSettings.iG() : this.textModeSettings.iG(), mutableBoolean -> C05125_db.jn.clearCache()));
            c02587_YR3.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.ccU == C05284_gb.GRAPHICS ? this.graphicModeSettings.jq() : this.textModeSettings.jq(), mutableBoolean -> C05125_db.jn.clearCache()));
        }
        if (C05125_db.getInstance().fr() != C02749_aBT.v1_7) {
            c02587_YR3.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Use Server Ping", new Object[0]), C01883_LC.b("Display the ping as the server reports it, as opposed to calculating the ping. {0}This option is recommended for most servers, however, if you find the ping to be inaccurate, turn it off.", "\n"), this.useServerPing, mutableBoolean -> {
                this.useServerPing.setValue(mutableBoolean.getValue());
                this.cet.hC(mutableBoolean.getValue());
                this.cet.reset();
                this.ces.clear();
            })});
        }
        if (this.ccU == C05284_gb.GRAPHICS) {
            if (this.mode == N08270_a.TEXT) {
                c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Prefix", new Object[0]), this.showPrefix));
            }
            c02587_YR2.a((C02584_YO<?, ?>)new C02659_Zk(C01883_LC.b("Icon", new Object[0]), this.foregroundColor).aoL());
            c02587_YR3.a(new C02657_Zi(C01883_LC.b("Ping Spike Detection", new Object[0]), this.pingSpikeDetector), new C02659_Zk(C01883_LC.b("Medium Spike Color", new Object[0]), this.mediumColor).aoL(), new C02659_Zk(C01883_LC.b("Large Spike Color", new Object[0]), this.largeColor).aoL(), new C02661_Zm(C01883_LC.b("Medium Threshold (Percent)", new Object[0]), this.mediumThreshold, 0.0f, 200.0f, 5.0f), new C02661_Zm(C01883_LC.b("Large Threshold (Percent)", new Object[0]), this.largeThreshold, 0.0f, 200.0f, 5.0f));
        }
        c02587_YR3.a(new C02584_YO[]{new C02661_Zm(C01883_LC.b("Average This Many Seconds", new Object[0]), this.rollingAvgSize, 10.0f, 120.0f, 5.0f)});
        super.a(c02585_YP, f2);
        return c02585_YP.r(this);
    }

    @Override
    public void aSy() {
        this.a(this.mode, true);
    }

    private void a(N08270_a n08270_a, boolean bl) {
        this.mode = n08270_a;
        if (bl) {
            C05203_f c05203_f = this.ccU == C05284_gb.TEXT || this.mode == N08270_a.TEXT ? this.ccW : this.defaultBox;
            float f2 = c05203_f.getHeight();
            float f3 = c05203_f.getWidth();
            this.aDT().setSize(f3, f2);
            C05203_f c05203_f2 = this.mz();
            if (c05203_f2 == null) {
                return;
            }
            if (c05203_f2 instanceof C05362_i) {
                C05307_gy.a((C05362_i)c05203_f2);
                c05203_f2 = this.mz();
            }
            c05203_f2.setSize(f3, f2);
        }
        if (n08270_a == N08270_a.ICON) {
            if (this.customModText.bid() != null) {
                this.customModText.bid().clear();
            }
            this.customModText.bhN().a(C04706_aug.PING, this.graphicModeSettings.ji().bBf()).d(" ms", this.graphicModeSettings.ji().bBf());
            this.customModText.hf(16);
        } else {
            if (this.customModText.bid() != null) {
                this.customModText.bid().clear();
            }
            this.customModText.bhN().d("Ping: ", this.graphicModeSettings.ji().bBf()).a(C04706_aug.PING, this.graphicModeSettings.ji().bBf()).d(" ms", this.graphicModeSettings.ji().bBf());
            this.customModText.hf(0);
        }
        if (bl) {
            this.customModText.aE(null);
        }
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.foregroundColor.awr();
            this.mediumColor.awr();
            this.largeColor.awr();
            this.customModText.bhR();
        }
        if (event instanceof C05212_fI) {
            this.cet.a(null);
            this.cet.setCurrentConnection(null);
            this.cet.reset();
            this.ces.clear();
            this.ceu = null;
        }
        if (event instanceof C05246_fq && !C05125_db.minecraft.kA().isClient()) {
            Object object;
            if (this.ceu == null && !C05125_db.minecraft.Vu() && C05125_db.minecraft.Vz() != null) {
                object = null;
                for (C02421_VK c02421_VK : C05125_db.jf.adr()) {
                    if (!c02421_VK.Vz().equals(C05125_db.minecraft.Vz())) continue;
                    object = c02421_VK;
                    break;
                }
                if (object == null) {
                    object = C05125_db.jf.o("Server", C05125_db.minecraft.Vz());
                }
                this.ceu = object;
            }
            if (C05125_db.getInstance().getWrapper().getCurrentConnection() == null) {
                this.cet.a(null);
                this.cet.setCurrentConnection(null);
            }
            if (this.cet != null && this.cet.getCurrentConnection() == null && (this.cet.bCF() == null && C05125_db.getInstance().getWrapper().getCurrentConnection() != null || this.cet.bCF() != null && C05125_db.getInstance().getWrapper().getCurrentConnection() != null && !this.cet.bCF().bCH().toString().contains(C05125_db.getInstance().getWrapper().getCurrentConnection()))) {
                this.cet.setCurrentConnection(C05125_db.getInstance().getWrapper().getCurrentConnection());
            }
            if (this.cbp % 100 == 0) {
                C06738_cJ.getExecutor().execute(this.cet);
            }
            if (this.cet != null) {
                int n;
                this.ces = this.cet.bCG();
                this.cer = 0.0;
                object = this.ces.iterator();
                int n2 = this.rollingAvgSize.intValue() / 5;
                int n3 = 0;
                while (object.hasNext() && n2 > 0) {
                    n = (Integer)object.next();
                    this.cer += (double)n;
                    --n2;
                    n3 += n == 0 ? 1 : 0;
                }
                n = this.rollingAvgSize.intValue() / 5 - n3;
                this.cer /= (double)(n == 0 ? 1 : n);
            }
            ++this.cbp;
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        switch (this.ccU) {
            case TEXT: {
                String string = String.valueOf(this.bgj());
                this.bYY.setValue(string);
                this.a(bl, this.bYY);
                break;
            }
            case GRAPHICS: {
                if (this.customModText.bib()) {
                    this.customModText.bhS();
                    this.bn(this.customModText.bhU(), this.customModText.bhT());
                    this.customModText.a(this.aUG, bl);
                    this.aEa();
                    if (this.mode != N08270_a.ICON) break;
                    int n = 20;
                    this.aDZ();
                    this.am(-n, 3, 4);
                    this.aEa();
                    break;
                }
                this.aDZ();
                switch (this.mode) {
                    case ICON: {
                        boolean bl2 = false;
                        boolean bl3 = false;
                        int n = this.ayh();
                        int n2 = this.ayg();
                        this.aUG.c((float)bl2, (float)bl3, n, n2, this.graphicModeSettings.jg());
                        this.am(14, 3, 3);
                        int n3 = this.bgj();
                        if (n3 < 0) {
                            this.a(12, C01883_LC.b("Unknown", new Object[0]), this.graphicModeSettings.ji(), 0.5f);
                            break;
                        }
                        this.a(12, n3 + " ms", this.graphicModeSettings.ji(), 0.6f);
                        break;
                    }
                    case TEXT: {
                        int n = this.bgj();
                        String string = n < 0 ? C01883_LC.b("Unknown", new Object[0]) : (this.showPrefix.isTrue() ? (this.graphicModeSettings.jk().isTrue() ? C01883_LC.b("Ping", new Object[0]) + ": " + n + " ms" : C01883_LC.b("Ping", new Object[0]) + " " + n + " ms") : n + " ms");
                        boolean bl4 = false;
                        boolean bl5 = false;
                        int n4 = this.ayh();
                        int n5 = this.ayg();
                        this.aUG.c((float)bl4, (float)bl5, n4, n5, this.graphicModeSettings.jg());
                        this.c(string, this.graphicModeSettings.ji());
                    }
                }
                this.aEa();
            }
        }
    }

    private void c(String string, C02797_aCO c02797_aCO) {
        this.a(0, string, c02797_aCO, 1.0f);
    }

    private void a(int n, String string, C02797_aCO c02797_aCO, float f2) {
        this.a(0, n, new C07042_cq(this.renderStringId, string, f2, c02797_aCO));
    }

    private int bgj() {
        return this.gt(false);
    }

    private int gt(boolean bl) {
        if (!bl && C05125_db.getInstance().fD().isOpen()) {
            return this.bfF() ? 99 : 999;
        }
        if (C05125_db.minecraft.Vu()) {
            return 0;
        }
        if (this.useServerPing.isTrue() && this.ceu != null) {
            return (int)this.ceu.adk();
        }
        return this.bgn();
    }

    public void bgk() {
        this.cev = System.currentTimeMillis() + 10000L;
    }

    private void am(int n, int n2, int n3) {
        C05125_db.iW.aer();
        C05125_db.iW.adU();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.minecraft.UN().q(ceq);
        int n4 = this.bgj();
        int n5 = n4 < 0 ? 5 : (n4 < 150 ? 0 : (n4 < 300 ? 1 : (n4 < 600 ? 2 : (n4 < 1000 ? 3 : 4))));
        if (this.bgm().brk()) {
            float f2 = this.bgm().bre();
            float f3 = 10 * n3;
            float f4 = 40 * n3;
            int n6 = 10 * n3;
            int n7 = 8 * n3;
            int n8 = n5 * 8 * n3;
            float f5 = 1.0f / f3;
            float f6 = 1.0f / f4;
            int n9 = C06910_W.getChromaColor(f2, n, n2);
            int n10 = C06910_W.getChromaColor(f2, n + n6, n2);
            int n11 = C06910_W.getChromaColor(f2, n + n6, n2 + n7);
            int n12 = C06910_W.getChromaColor(f2, n, n2 + n7);
            float f7 = (float)(n9 >> 24 & 0xFF) / 255.0f;
            float f8 = (float)(n9 >> 16 & 0xFF) / 255.0f;
            float f9 = (float)(n9 >> 8 & 0xFF) / 255.0f;
            float f10 = (float)(n9 & 0xFF) / 255.0f;
            float f11 = (float)(n10 >> 24 & 0xFF) / 255.0f;
            float f12 = (float)(n10 >> 16 & 0xFF) / 255.0f;
            float f13 = (float)(n10 >> 8 & 0xFF) / 255.0f;
            float f14 = (float)(n10 & 0xFF) / 255.0f;
            float f15 = (float)(n11 >> 24 & 0xFF) / 255.0f;
            float f16 = (float)(n11 >> 16 & 0xFF) / 255.0f;
            float f17 = (float)(n11 >> 8 & 0xFF) / 255.0f;
            float f18 = (float)(n11 & 0xFF) / 255.0f;
            float f19 = (float)(n12 >> 24 & 0xFF) / 255.0f;
            float f20 = (float)(n12 >> 16 & 0xFF) / 255.0f;
            float f21 = (float)(n12 >> 8 & 0xFF) / 255.0f;
            float f22 = (float)(n12 & 0xFF) / 255.0f;
            C05125_db.iW.dg(7425);
            C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
            C05125_db.ja.A(n, n2 + n7, 0.0).b(0.0, (float)(n8 + n7) * f6).B(f12, f13, f14, f11).endVertex();
            C05125_db.ja.A(n + n6, n2 + n7, 0.0).b((float)n6 * f5, (float)(n8 + n7) * f6).B(f8, f9, f10, f7).endVertex();
            C05125_db.ja.A(n + n6, n2, 0.0).b((float)n6 * f5, (float)n8 * f6).B(f20, f21, f22, f19).endVertex();
            C05125_db.ja.A(n, n2, 0.0).b(0.0, (float)n8 * f6).B(f16, f17, f18, f15).endVertex();
            C05125_db.ja.RI();
            C05125_db.iW.dg(7424);
        } else {
            C06910_W.a(this.bgl());
            C05125_db.iY.b(n, n2, 0.0f, n5 * 8 * n3, 10 * n3, 8 * n3, 10 * n3, 40 * n3);
            C06910_W.aer();
        }
    }

    @Override
    public C05203_f aDT() {
        if (this.ccU == C05284_gb.TEXT) {
            return super.aDT();
        }
        return this.mode.defaultBox;
    }

    public void e(Event event) {
        if (System.currentTimeMillis() < this.cev) {
            this.onEvent(event);
        } else if (!this.isEnabled()) {
            this.cet.a(null);
            this.cet.setCurrentConnection(null);
            this.cet.reset();
            this.ces.clear();
            this.ceu = null;
        }
    }

    private C06908_U bgl() {
        return this.bgm().Ay();
    }

    private C02797_aCO bgm() {
        int n = this.bgj();
        if (n <= 0 || this.cer == 0.0) {
            return this.foregroundColor;
        }
        if (this.pingSpikeDetector.isFalse()) {
            return this.foregroundColor;
        }
        if ((double)n > this.cer * (1.0 + this.largeThreshold.getValue() / 100.0)) {
            return this.largeColor;
        }
        if ((double)n > this.cer * (1.0 + this.mediumThreshold.getValue() / 100.0)) {
            return this.mediumColor;
        }
        return this.foregroundColor;
    }

    private int bgn() {
        try {
            return this.ces.getFirst();
        }
        catch (Exception exception) {
            return -1;
        }
    }

    public C02421_VK bgo() {
        return this.ceu;
    }

    public void d(C02421_VK c02421_VK) {
        this.ceu = c02421_VK;
    }

    public static Executor getExecutor() {
        if (Qz == null) {
            Qz = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Ping Thread").build());
        }
        return Qz;
    }

    public static int bgp() {
        C06738_cJ c06738_cJ = C05125_db.getInstance().getActiveModProfile().getShowPing();
        c06738_cJ.bgk();
        return c06738_cJ.gt(true);
    }

    static /* synthetic */ int a(C06738_cJ c06738_cJ) {
        return c06738_cJ.bgj();
    }

    private static enum N08270_a {
        ICON(130, 30),
        TEXT(128, 24);

        final transient C05203_f defaultBox;
        transient int x;
        transient int y;

        private N08270_a(int n2, int n3) {
            this.defaultBox = new C04991_b(C05521_l.MIDDLE_CENTER, 0.0f, 0.0f, n2, n3, 1920, 1080);
            this.x = n2;
            this.y = n3;
        }
    }
}

