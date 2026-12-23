/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02500_Wk;
import net.badlion.a.C02520_XD;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C03246_aKn;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04739_avM;
import net.badlion.a.C04754_avb;
import net.badlion.a.C04991_b;
import net.badlion.a.C05112_dO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05164_eN;
import net.badlion.a.C05169_eS;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05245_fp;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06812_b;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06814_d;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06815_e;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06816_f;
import net.badlion.clientcommon.mods.render.keystrokes.animations.KeystrokesAnimationConfig;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06950_aj;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07042_cq;
import net.badlion.clientcommon.util.C07056_h;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04768_avp
extends C06681_bF
implements C03080_aHg {
    private static final C02500_Wk ciB = new C02500_Wk().c(false, false, false, false);
    private static final C02500_Wk ciC = new C02500_Wk().dQ(true).dl(519);
    @C02746_aBQ
    private int keyBindCode;
    @C02746_aBQ
    private int id;
    @C02746_aBQ
    private N06064_a keyType;
    @C02746_aBQ
    private C04754_avb.N06048_a cpsMode;
    @C02746_aBQ
    private C06966_az showDecimal = new C06966_az(false);
    @C02746_aBQ
    private String keyName;
    @C02746_aBQ
    protected C05112_dO localKeyGraphicModeSettings = new C05112_dO();
    @C02746_aBQ
    private MutableBoolean overrideTextScale = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean ignoreCancelledClicks = new MutableBoolean(true);
    private transient long ciD = -1L;
    private transient List<Long> cgJ = new ArrayList<Long>();
    private transient double cgK = 0.0;
    private transient Queue<Double> cgL = new LinkedList<Double>();
    private transient double cgM = 0.0;
    private transient C04708_aui aUG;
    private transient boolean subMenuOpen = false;
    private transient boolean confirmingDeletion = false;
    private transient int ciE;
    private transient MutableInt renderStringId = new MutableInt(-1);
    private transient MutableInt ciF = new MutableInt(-1);
    private transient MutableInt ciG = new MutableInt(-1);
    private transient MutableInt ciH = new MutableInt(-1);
    private final transient List<C06814_d> Wh = new LinkedList<C06814_d>();
    private transient C06815_e ciI;
    private transient C04739_avM ciJ;
    private final transient C03246_aKn ciK = new C03246_aKn();

    public C04768_avp() {
        this(-10000, N06064_a.REGULAR);
    }

    public C04768_avp(int n, N06064_a n06064_a) {
        super(C01883_LC.cW("KeystrokeKey"), C01883_LC.cW("Display your key presses on screen"), false, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.aUG = new C04708_aui(this);
        if (n != -10000) {
            this.keyBindCode = this.hr(n);
            this.ciE = n;
            this.keyName = C04768_avp.getKeyName(n);
            this.keyType = n06064_a;
            this.cpsMode = this.bjk().biZ();
            this.id = C05125_db.getInstance().getWrapper().getActiveModProfile().getKeyStroke().childCounter++;
        }
    }

    @Override
    public void init() {
        this.name = "KeystrokeKey-" + this.keyName + "-" + this.id;
        if (this.bjk().bjc()) {
            this.keyBindCode = C02520_XD.dR(this.keyBindCode);
        }
        this.ciE = this.hq(this.keyBindCode);
        this.registerEvent(C06391_a.CLICK_MOUSE);
        this.registerEvent(C06391_a.CANCELLED_CLICK_MOUSE);
        this.registerEvent(C06391_a.KEY_PRESS);
        super.init();
        this.graphicModeSettings = this.bjk().graphicModeSettings;
        this.ccZ = this.keyType != N06064_a.SPACEBAR;
    }

    @Override
    public String getName() {
        return "KeystrokeKey-" + this.keyName + "-" + this.id;
    }

    @Override
    public void reset() {
        super.reset();
        this.graphicModeSettings = this.bjk().graphicModeSettings;
        this.localKeyGraphicModeSettings = new C05112_dO();
        this.overrideTextScale.setValue(false);
        this.ignoreCancelledClicks.setValue(true);
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled()) {
            C05169_eS c05169_eS;
            int n;
            Object object;
            if (event instanceof C05206_fC) {
                this.render();
            }
            if (event instanceof C05246_fq) {
                long l = System.currentTimeMillis();
                object = this.cgJ.listIterator();
                while (object.hasNext()) {
                    long l2 = object.next();
                    if (l - l2 <= 1000L) continue;
                    object.remove();
                }
                if (this.showDecimal.booleanValue() && this.cgJ.isEmpty() && this.cgK > 0.0) {
                    this.bhG();
                    double d2 = this.cgM - this.cgK;
                    this.cgK = Math.max(0.0, this.cgK - d2 / 4.0 - 0.1);
                }
            }
            if (event instanceof C05245_fp) {
                C05245_fp c05245_fp = (C05245_fp)event;
                n = c05245_fp.kO();
                object = this.bjk().bjd();
                if (((KeystrokesAnimationConfig)object).animate.getValue().booleanValue() && n == this.hq(this.keyBindCode)) {
                    if (((KeystrokesAnimationConfig)object).animationType == C06812_b.SYNCED) {
                        if (this.ciJ == null || this.ciJ.isDone()) {
                            this.ciJ = new C04739_avM(((KeystrokesAnimationConfig)object).duration.getValue());
                            this.ciI = ((KeystrokesAnimationConfig)object).animation.create();
                        }
                        if (c05245_fp.isPressed()) {
                            this.ciJ.bjv();
                        } else {
                            this.ciJ.bjw();
                        }
                    } else if (c05245_fp.isPressed()) {
                        C06816_f c06816_f = ((KeystrokesAnimationConfig)object).timerType.create(((KeystrokesAnimationConfig)object).duration.getValue());
                        this.Wh.add(new C06814_d(c06816_f, ((KeystrokesAnimationConfig)object).animation.create(), ((KeystrokesAnimationConfig)object).timingFunction));
                    }
                }
            }
            if (event instanceof C05169_eS && this.keyType == N06064_a.MOUSE && (this.ignoreCancelledClicks.isFalse() || !(event instanceof C05164_eN)) && (c05169_eS = (C05169_eS)event).kI() == this.keyBindCode + 100) {
                this.cgJ.add(System.currentTimeMillis());
                if (this.showDecimal.booleanValue()) {
                    n = this.cgJ.size();
                    if (n > 1) {
                        long l = this.cgJ.get(n - 1) - this.cgJ.get(0);
                        if (l < 1L) {
                            l = 1L;
                        }
                        double d3 = 1000.0 / (double)l * (double)n - 1.0;
                        this.cgL.add(d3);
                    } else if (n == 1) {
                        this.cgK = 1.0;
                    }
                    if (this.cgL.size() > 3) {
                        this.cgL.poll();
                    }
                    double d4 = 0.0;
                    Iterator iterator = this.cgL.iterator();
                    while (iterator.hasNext()) {
                        double d5 = (Double)iterator.next();
                        d4 += d5;
                    }
                    this.cgK += ((d4 /= (double)this.cgL.size()) - this.cgK) * 0.25;
                    if (Double.isNaN(this.cgK) || Double.isInfinite(this.cgK)) {
                        this.cgK = 0.0;
                    }
                    this.cgM = this.cgK;
                }
            }
        }
        super.onEvent(event);
    }

    @Override
    public boolean apI() {
        return !(this.box instanceof C05362_i);
    }

    private void bhG() {
        this.cgL.clear();
        for (int i = 0; i < 3; ++i) {
            this.cgL.add(1.0);
        }
    }

    public double bhH() {
        if (C05125_db.getInstance().fD().isOpen()) {
            return 99.0;
        }
        if (this.showDecimal.booleanValue()) {
            return Math.floor(this.cgK * 10.0) / 10.0;
        }
        return this.cgJ.size();
    }

    public String bjf() {
        double d2 = this.bhH();
        return this.showDecimal.booleanValue() ? String.valueOf(d2) : String.valueOf((int)d2);
    }

    public void render() {
        C02797_aCO c02797_aCO;
        if (this.mz() == null) {
            return;
        }
        if (C05125_db.getInstance().fD().isOpen() && this.ciJ != null) {
            this.ciJ.bjw();
        }
        KeystrokesAnimationConfig keystrokesAnimationConfig = this.bjk().bjd();
        this.bjg();
        long l = System.currentTimeMillis();
        if (C05125_db.minecraft.isKeyDown(this.ciE) && C05125_db.minecraft.UT() == null) {
            this.ciD = l;
        }
        C02797_aCO c02797_aCO2 = null;
        double d2 = this.bjk().biT().doubleValue();
        C02797_aCO c02797_aCO3 = this.bjk().biU();
        C02797_aCO c02797_aCO4 = this.bjk().biV();
        if (this.ciD != -1L && (double)(l - this.ciD) <= d2 && !keystrokesAnimationConfig.animate.getValue().booleanValue()) {
            if (d2 != 0.0) {
                double d3 = (double)(l - this.ciD) / d2;
                c02797_aCO = this.bjk().biX().bqV() == C02797_aCO.N03726_a.STATIC ? new C02797_aCO(C06910_W.a(this.bjk().biW().Ay(), this.bjk().biX().Ay(), d3)) : this.bjk().biX();
                if (c02797_aCO4.isEnabled() && (c02797_aCO2 = new C02797_aCO(C06910_W.c(C06910_W.a(c02797_aCO3.Ay(), c02797_aCO4.Ay(), d3)))).brd() - c02797_aCO3.brd() != 0) {
                    c02797_aCO2.d(c02797_aCO4.bqV());
                }
            } else {
                c02797_aCO = this.bjk().biX();
                c02797_aCO2 = c02797_aCO4.isEnabled() ? c02797_aCO4 : null;
            }
        } else {
            c02797_aCO = this.bjk().biW();
            c02797_aCO2 = c02797_aCO3.isEnabled() ? c02797_aCO3 : null;
        }
        boolean bl = !C05125_db.jn.Mm() || this.bjk().graphicModeSettings.iG().getValue() != false || this.bjl() && this.bjk().biY() == C04754_avb.N06049_b.ARROW_KEYS || this.keyType == N06064_a.SPACEBAR;
        this.fd(bl);
        int n = 0;
        int n2 = this.ayh();
        int n3 = 0;
        int n4 = this.ayg();
        int n5 = n + n2 / 2;
        int n6 = n3 + n4 / 2;
        if (c02797_aCO2 != null && !this.bjk().graphicModeSettings.jj().isEnabled()) {
            this.aUG.c(n, n3, n2, n4, c02797_aCO2);
        }
        C06950_aj c06950_aj = this.ccU == C05284_gb.TEXT ? this.textModeSettings.jQ() : this.graphicModeSettings.jj();
        String string = this.keyName;
        float f2 = this.overrideTextScale.isTrue() ? this.localKeyGraphicModeSettings.js().getValue().floatValue() : this.graphicModeSettings.js().getValue().floatValue();
        float f3 = this.graphicModeSettings.js().getValue().floatValue();
        this.graphicModeSettings.js().setValue(Float.valueOf(f2));
        if (this.keyType == N06064_a.SPACEBAR) {
            int n7 = 42;
            int n8 = this.bjk().bja().intValue();
            if (this.bjk().graphicModeSettings.jj().isEnabled()) {
                C06920_aF.glPushMatrix();
                C06920_aF.glTranslatef(0.0f, -3.0f, 0.0f);
                C06920_aF.glPushMatrix();
                C06920_aF.glScalef(1.0f / f2, 1.0f / f2, 1.0f);
                this.a(this.ciG, (float)(n7 += 10) / 2.0f - 10.0f, 1.0f, "[", (C02797_aCO)c06950_aj);
                this.a(this.ciH, (float)(n7 - 7), 1.0f, "]", (C02797_aCO)c06950_aj);
                C06920_aF.glPopMatrix();
                if (this.graphicModeSettings.jp().isTrue()) {
                    C06920_aF.glTranslatef(1.0f, 0.0f, 0.0f);
                }
            }
            if (this.graphicModeSettings.jp().isTrue()) {
                C05125_db.iY.a(n5 - n7 / 2 + n8, n6 - n8 / 2 + n8, n5 + n7 / 2 + n8, n6 - n8 / 2 + n8 * 2, c02797_aCO);
                C05125_db.iY.a(n5 - n7 / 2 + n8, n6 - n8 / 2 + n8, n5 + n7 / 2 + n8, n6 - n8 / 2 + n8 * 2, new C02797_aCO(-1157627904));
            }
            C05125_db.iY.a(n5 - n7 / 2, n6 - n8 / 2, n5 + n7 / 2, n6 - n8 / 2 + n8, c02797_aCO);
            if (this.bjk().graphicModeSettings.jj().isEnabled()) {
                C06920_aF.glPopMatrix();
            }
        } else if (this.keyType == N06064_a.REGULAR) {
            if (this.graphicModeSettings.jj().isEnabled()) {
                int n9 = C05125_db.minecraft.getGameSettings().agH().getKeyCode();
                C06920_aF.glPushMatrix();
                C06920_aF.glScaled(1.5, 1.5, 1.0);
                C06920_aF.glTranslatef(-7.0f, -5.0f, 0.0f);
                if (this.ciE == n9) {
                    C06920_aF.glTranslatef(0.0f, 5.0f, 0.0f);
                }
            }
            if (this.bjl() && this.bjk().biY() == C04754_avb.N06049_b.ARROW_KEYS) {
                this.a(c02797_aCO, n, n3, f2);
            } else {
                this.a(this.renderStringId, C06942_ab.mp(string), c02797_aCO);
            }
            if (this.graphicModeSettings.jj().isEnabled()) {
                C06920_aF.glPopMatrix();
            }
        } else if (this.keyType == N06064_a.MOUSE) {
            if (this.bjk().graphicModeSettings.jj().isEnabled()) {
                C06920_aF.glPushMatrix();
                C06920_aF.glScaled(1.2, 1.2, 1.0);
                C06920_aF.glTranslatef(-5.0f, 0.0f, 0.0f);
            }
            this.b(this.ccO, c02797_aCO);
            if (this.bjk().graphicModeSettings.jj().isEnabled()) {
                C06920_aF.glPopMatrix();
            }
        } else {
            this.a(this.renderStringId, C06942_ab.mp(string), c02797_aCO);
        }
        this.graphicModeSettings.js().setValue(Float.valueOf(f3));
        this.fe(bl);
    }

    private void bjg() {
        float f2;
        KeystrokesAnimationConfig keystrokesAnimationConfig = this.bjk().bjd();
        C02500_Wk.aLK.setup();
        C06920_aF.glPushMatrix();
        this.fd(true);
        C06920_aF.glScalef((float)(1.0 / this.getScaleX()), (float)(1.0 / this.getScaleY()), 1.0f);
        if (this.graphicModeSettings.jo().getValue().booleanValue()) {
            ciB.setup();
            C06920_aF.glPushMatrix();
            C06920_aF.glTranslatef(0.0f, 0.0f, 1.0f);
            C05265_gI.a(0.0f, 0.0f, this.box.getWidth(), this.box.getHeight(), C02797_aCO.afV);
            C06920_aF.glPopMatrix();
            ciC.setup();
            float f3 = Math.min(8.0f, Math.min(this.box.getWidth(), this.box.getHeight()) * 0.4f);
            if (C05125_db.getInstance().fr().is1_17AndUp()) {
                f3 *= 1.4f;
            }
            C05265_gI.b(0.0f, 0.0f, this.box.getWidth(), this.box.getHeight(), f3, C02797_aCO.afV);
            ciC.clear();
            ciB.clear();
        }
        Iterator<C06814_d> iterator = this.Wh.iterator();
        while (iterator.hasNext()) {
            C06814_d c06814_d = iterator.next();
            if (c06814_d.bjs().isDone()) {
                iterator.remove();
                continue;
            }
            c06814_d.a(this, this.dy(c06814_d.bjs().bju()));
        }
        if (keystrokesAnimationConfig.animationType == C06812_b.SYNCED && this.ciJ != null && this.ciI != null && (f2 = C02524_XH.v(this.ciJ.bjt(), 0.0f, 1.0f)) != 0.0f) {
            this.ciI.a(this, f2, this.dy(this.ciJ.bju()));
        }
        this.fe(true);
        C06920_aF.glPopMatrix();
        C02500_Wk.aLK.clear();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void a(String string, int n, int n2, C02797_aCO c02797_aCO, double d2, int n3) {
        double d3 = this.ayg();
        double d4 = this.ayh();
        double d5 = 0.8;
        n = (int)((double)n / d2);
        n2 = (int)((double)n2 / d2);
        if (this.bjk().graphicModeSettings.iG().getValue().booleanValue()) {
            double d6 = C05125_db.badlionFontRenderer.a(string, 12.0f, C07056_h.N08647_a.TITLE, true);
            double d7 = Math.min(1.0, 1.0 * d4 * d5 / d6);
            float f2 = (float)(d3 / d2 - 12.0 * d7) / 2.0f;
            float f3 = (float)(d4 / d2 - d6 * d7) / 2.0f;
            C05125_db.iW.aet();
            C05125_db.iW.y(d2, d2, d2);
            C05125_db.iW.s(f3, f2, 0.0f);
            C05125_db.iW.y(d7, d7, 1.0);
            C05125_db.badlionFontRenderer.a((float)((int)((double)n / d7)), (float)((int)((double)n2 / d7)), string, 12.0f, C07056_h.N08647_a.TITLE, c02797_aCO);
            C05125_db.iW.aeu();
        } else {
            boolean bl = this.bjk().graphicModeSettings.jp().getValue();
            double d8 = C05125_db.minecraft.UP().cq(string);
            d8 -= d8 / (double)string.length() * 0.23;
            float f4 = (float)Math.min(1.0, 1.0 * d4 * d5 / d8);
            float f5 = (float)(d3 / d2 - d3 / 2.0 * (double)f4) / 2.0f;
            float f6 = (float)(d4 / d2 - d8 * (double)f4) / 2.0f;
            boolean bl2 = C05125_db.jn.Mm();
            C06920_aF.glPushMatrix(!bl2);
            C06920_aF.glScaled(d2, d2, d2, !bl2);
            C06920_aF.glTranslatef(f6, f5, 0.0f, !bl2);
            C06920_aF.glScaled(f4, f4, 1.0, !bl2);
            if (bl2) {
                String string2 = this.keyName + "_" + n3;
                MutableInt mutableInt = this.bjk().bjb().get(string2);
                if (mutableInt == null) {
                    mutableInt = new MutableInt(-1);
                    this.bjk().bjb().put(string2, mutableInt);
                }
                C05125_db.jn.a(mutableInt, string, (int)((float)n / f4), (int)((float)n2 / f4), c02797_aCO, bl);
            } else {
                C05125_db.minecraft.UP().a(string, (int)((float)n / f4), (int)((float)n2 / f4), c02797_aCO, bl, false);
            }
            C06920_aF.glPopMatrix(!bl2);
        }
    }

    private void b(boolean bl, C02797_aCO c02797_aCO) {
        String string = this.keyName;
        String string2 = this.bjf() + " CPS";
        if (this.cpsMode == C04754_avb.N06048_a.SMALL) {
            this.a(2, new C07042_cq(this.renderStringId, C06942_ab.mp(string), 1.0f, c02797_aCO), new C07042_cq(this.ciF, C06942_ab.mp(string2), 0.625f, c02797_aCO));
        } else {
            string = this.cpsMode == C04754_avb.N06048_a.LARGE && this.bji() ? string2 : string;
            this.a(this.renderStringId, C06942_ab.mp(string), c02797_aCO);
        }
    }

    private void a(C02797_aCO c02797_aCO, int n, int n2, float f2) {
        int n3 = C05125_db.minecraft.getGameSettings().agH().getKeyCode();
        int n4 = C05125_db.minecraft.getGameSettings().agI().getKeyCode();
        int n5 = C05125_db.minecraft.getGameSettings().agJ().getKeyCode();
        int n6 = C05125_db.minecraft.getGameSettings().agK().getKeyCode();
        int n7 = c02797_aCO.brd();
        int n8 = (int)(8.0f * f2);
        int n9 = (int)((float)(this.ayh() - n8) / 2.0f);
        C05125_db.iW.color((float)C06910_W.getRed(n7) / 255.0f, (float)C06910_W.getGreen(n7) / 255.0f, (float)C06910_W.getBlue(n7) / 255.0f, (float)C06910_W.getAlpha(n7) / 255.0f);
        C05125_db.iW.aeo();
        C05125_db.ja.a(4, C02496_Wg.N03373_a.POSITION);
        if (this.ciE == n3) {
            C05125_db.ja.A(n + n9, n2 + n9 + n8, 0.0).endVertex();
            C05125_db.ja.A(n + n9 + n8, n2 + n9 + n8, 0.0).endVertex();
            C05125_db.ja.A(n + (int)((float)this.ayh() / 2.0f), n2 + n9, 0.0).endVertex();
        } else if (this.ciE == n4) {
            C05125_db.ja.A(n + n9, n2 + (int)((float)this.ayh() / 2.0f), 0.0).endVertex();
            C05125_db.ja.A(n + n9 + n8, n2 + n9 + n8, 0.0).endVertex();
            C05125_db.ja.A(n + n9 + n8, n2 + n9, 0.0).endVertex();
        } else if (this.ciE == n5) {
            C05125_db.ja.A(n + n9, n2 + n9, 0.0).endVertex();
            C05125_db.ja.A(n + (int)((float)this.ayh() / 2.0f), n2 + n9 + n8, 0.0).endVertex();
            C05125_db.ja.A(n + n9 + n8, n2 + n9, 0.0).endVertex();
        } else if (this.ciE == n6) {
            C05125_db.ja.A(n + n9, n2 + n9, 0.0).endVertex();
            C05125_db.ja.A(n + n9, n2 + n9 + n8, 0.0).endVertex();
            C05125_db.ja.A(n + n9 + n8, n2 + (int)((float)this.ayh() / 2.0f), 0.0).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.iW.aen();
    }

    public void bjh() {
        C02608_Ym c02608_Ym = this.getActiveModProfile();
        c02608_Ym.forceRemove(this);
        c02608_Ym.unregisterBox(this.box);
        c02608_Ym.removeBox(this.box);
    }

    private boolean bji() {
        return this.showDecimal.booleanValue() ? this.cgK > 0.0 : this.cgJ.size() > 0;
    }

    private double bjj() {
        if (this.keyType == N06064_a.MOUSE) {
            return this.cpsMode == C04754_avb.N06048_a.SMALL ? 0.85 : (this.cpsMode == C04754_avb.N06048_a.LARGE && this.bji() ? 0.65 : 1.0);
        }
        return 1.0;
    }

    public static String getKeyName(int n) {
        String string;
        int n2 = 70;
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            n2 = C02520_XD.dR(n2);
        }
        if (n == C05125_db.minecraft.getGameSettings().agM().getKeyCode()) {
            string = "SNEAK";
        } else if (n == 283) {
            string = "PRT SC";
        } else if (n == n2) {
            string = "SCR LK";
        } else if (n < 0) {
            switch (n) {
                case -100: {
                    string = "LMB";
                    break;
                }
                case -99: {
                    string = "RMB";
                    break;
                }
                case -98: {
                    string = "MMB";
                    break;
                }
                default: {
                    string = "MB" + (n - -101);
                    break;
                }
            }
        } else {
            string = C05125_db.minecraft.getKeyName(n).toUpperCase(Locale.ROOT);
        }
        return string;
    }

    private C04754_avb bjk() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getKeyStroke();
    }

    @Override
    public String getDisplayName() {
        return this.keyName;
    }

    @Override
    public void setName(String string) {
        this.keyName = string;
        this.bfE();
    }

    @Override
    public boolean aqK() {
        return this.subMenuOpen;
    }

    @Override
    public void eH(boolean bl) {
        this.subMenuOpen = bl;
    }

    @Override
    public boolean aqL() {
        return this.confirmingDeletion;
    }

    @Override
    public void eI(boolean bl) {
        this.confirmingDeletion = bl;
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && C05125_db.getInstance().getWrapper().getActiveModProfile().getKeyStroke().isEnabled();
    }

    @Override
    public String apw() {
        return this.keyName;
    }

    @Override
    public String aqJ() {
        return this.keyName;
    }

    private boolean bjl() {
        int n = C05125_db.minecraft.getGameSettings().agH().getKeyCode();
        int n2 = C05125_db.minecraft.getGameSettings().agI().getKeyCode();
        int n3 = C05125_db.minecraft.getGameSettings().agJ().getKeyCode();
        int n4 = C05125_db.minecraft.getGameSettings().agK().getKeyCode();
        return (this.hp(this.ciE) || this.ciE == n || this.ciE == n2 || this.ciE == n3 || this.ciE == n4) && this.keyType == N06064_a.REGULAR;
    }

    private boolean hp(int n) {
        return n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_UP) || n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_LEFT) || n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_DOWN) || n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_RIGHT);
    }

    public int bjm() {
        return this.keyBindCode;
    }

    public N06064_a bjn() {
        return this.keyType;
    }

    public void a(N06064_a n06064_a) {
        this.keyType = n06064_a;
    }

    public C04754_avb.N06048_a bjo() {
        return this.cpsMode;
    }

    public void b(C04754_avb.N06048_a n06048_a) {
        this.cpsMode = n06048_a;
    }

    public C06966_az bgc() {
        return this.showDecimal;
    }

    public MutableBoolean bjp() {
        return this.overrideTextScale;
    }

    public MutableBoolean bjq() {
        return this.ignoreCancelledClicks;
    }

    @Override
    public C05203_f aDT() {
        if (this.keyType == null) {
            this.keyType = C04754_avb.ho(this.bjm());
        }
        return this.keyType.defaultBox;
    }

    public int bjr() {
        return this.ciE;
    }

    public int hq(int n) {
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            return n;
        }
        return C02520_XD.dS(n);
    }

    public int hr(int n) {
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            return n;
        }
        return C02520_XD.dR(n);
    }

    @Override
    public C02615_Yt getParentMod() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getKeyStroke();
    }

    private C02797_aCO dy(float f2) {
        KeystrokesAnimationConfig keystrokesAnimationConfig = this.bjk().bjd();
        if (keystrokesAnimationConfig.animateColor.getValue().booleanValue()) {
            if (f2 < 1.0f) {
                return this.ciK.a(keystrokesAnimationConfig.startColor, keystrokesAnimationConfig.centerColor, C02524_XH.v(f2, 0.0f, 1.0f));
            }
            return this.ciK.a(keystrokesAnimationConfig.centerColor, keystrokesAnimationConfig.endColor, C02524_XH.v(f2 - 1.0f, 0.0f, 1.0f));
        }
        return keystrokesAnimationConfig.color;
    }

    public static enum N06064_a {
        REGULAR(40, 40),
        MOUSE(62, 40),
        SPACEBAR(130, 30),
        SHIFT(130, 30),
        CTRL(130, 30),
        THREE(60, 40),
        FOUR(70, 40),
        FIVE(80, 40),
        SIX(90, 40),
        SPECIAL(130, 30);

        public C05203_f defaultBox;
        public int sizeX;
        public int sizeY;

        private N06064_a(int n2, int n3) {
            this.defaultBox = new C04991_b(C05521_l.MIDDLE_CENTER, 0.5f, 0.5f, n2, n3, 1920, 1080);
            this.sizeX = n2;
            this.sizeY = n3;
        }
    }
}

