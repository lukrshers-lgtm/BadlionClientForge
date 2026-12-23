/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02447_Vk;
import net.badlion.a.C02458_Vv;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02503_Wn;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02568_Xz;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04830_awy;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06676_bA;
import net.badlion.clientcommon.mods.render.C06677_bB;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06719_br;
import net.badlion.clientcommon.mods.render.C06721_bt;
import net.badlion.clientcommon.mods.render.C06722_bu;
import net.badlion.clientcommon.mods.render.C06723_bv;
import net.badlion.clientcommon.mods.render.C06724_bw;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06956_ap;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06720_bs
extends C06681_bF {
    protected static final C02474_WK ccp = C05125_db.jd.dY("textures/gui/container/inventory.png");
    protected static final C02474_WK ccq = C05125_db.jd.dY("textures/atlas/mob_effects.png");
    protected static final C02474_WK ccr = C05125_db.jd.dY("textures/atlas/gui.png");
    public static final Map<String, C02474_WK> ccs = new HashMap<String, C02474_WK>();
    private static final int cct = 999;
    @C02746_aBQ
    private N08251_a potionStatusType = N08251_a.VANILLA;
    @C02746_aBQ
    private final C02797_aCO timeTextColor = new C02797_aCO(-5592321);
    @C02746_aBQ
    private final C02797_aCO potionTextColor = new C02797_aCO(-1);
    @C02746_aBQ
    private final MutableBoolean vanillaPotions = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean reversedText = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean reversedOrder = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean blinkingEnabled = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableDouble startBlinkingAt = new MutableDouble(0.0);
    @C02746_aBQ
    private final MutableBoolean showIcon = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showTimer = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean upperCaseFormatting = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean formattedDuration = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean renderMinimalCircles = new MutableBoolean(true);
    @C02746_aBQ
    private final C02797_aCO circleRemainingOutline = new C02797_aCO(3949666).dL(1.0f);
    @C02746_aBQ
    private final C02797_aCO circleBackgroundColor = new C02797_aCO(0x70000000);
    @C02746_aBQ
    private final MutableDouble circleOutlineSize = new MutableDouble(4.0);
    @C02746_aBQ
    private List<C04830_awy> potionEffectSettingsList;
    private final transient C04708_aui aUG = new C04708_aui(this);
    private final transient Map<Integer, MutableInt[]> ccu = new HashMap<Integer, MutableInt[]>();
    private final transient List<C06719_br> ccv = new ArrayList<C06719_br>();
    private final transient Map<C04830_awy, C05298_gp> ccw = new HashMap<C04830_awy, C05298_gp>();
    private final transient List<C02568_Xz> ccx = new ArrayList<C02568_Xz>();
    private final transient List<C06719_br> ccy = new ArrayList<C06719_br>();
    private final transient Set<C06719_br> ccz = new HashSet<C06719_br>();

    public C06720_bs() {
        super(C01883_LC.cW("Potion Status"), C01883_LC.cW("Display potion effects on your GUI"), false, C02618_Yw.POPULAR, C02618_Yw.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991059-Potion-Status-Mod");
        this.iconDimension = new C06935_aU(58, 84);
        this.names.addAll(Arrays.asList("Buff", "Timer"));
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0046875f, 0.5388889f, N08251_a.VANILLA.x, N08251_a.VANILLA.y, 1920, 1080));
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        ccs.put("saturation", C05125_db.jd.dY("blc/potionstatus/saturation.png"));
        ccs.put("heal", C05125_db.jd.dY("blc/potionstatus/instant_health.png"));
        ccs.put("harm", C05125_db.jd.dY("blc/potionstatus/instant_damage.png"));
        this.forceAddMod = true;
    }

    @Override
    public void reset() {
        this.timeTextColor.setColor(-5592321);
        this.potionTextColor.setColor(-1);
        this.vanillaPotions.setValue(true);
        this.reversedText.setValue(false);
        this.getGraphicModeSettings().jp().setValue(true);
        this.getGraphicModeSettings().iG().setValue(false);
        this.blinkingEnabled.setValue(false);
        this.startBlinkingAt.setValue(0.0);
        this.showIcon.setValue(true);
        this.showTimer.setValue(true);
        this.upperCaseFormatting.setValue(false);
        this.formattedDuration.setValue(false);
        this.circleRemainingOutline.setColor(3949666);
        this.circleRemainingOutline.dL(1.0f);
        this.circleRemainingOutline.d(C02797_aCO.N03726_a.STATIC);
        this.renderMinimalCircles.setValue(true);
        this.circleOutlineSize.setValue(4.0);
        this.circleBackgroundColor.setColor(0x70000000);
        if (this.potionEffectSettingsList != null) {
            for (C04830_awy c04830_awy : this.potionEffectSettingsList) {
                c04830_awy.reset();
            }
        } else {
            this.bfi();
        }
        super.reset();
        this.potionStatusType = N08251_a.VANILLA;
        this.selectedRenderMode = C05284_gb.GRAPHICS;
        double d2 = this.getScaleX();
        double d3 = this.getScaleY();
        this.h(d2, d3);
        this.refreshSettingsPage();
    }

    @Override
    public void h(double d2, double d3) {
        if (this.ccU == C05284_gb.GRAPHICS) {
            int n = this.potionStatusType == N08251_a.CIRCLE ? 3 : 2;
            super.h(n, n);
            return;
        }
        super.h(d2, d3);
    }

    @Override
    protected boolean bcm() {
        return true;
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        if (this.ccU == C05284_gb.GRAPHICS) {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02654_Zf<N08251_a>(C01883_LC.b("Mode", new Object[0]), this.potionStatusType, N08251_a.values(), new C06721_bt(this)), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Text Shadow", new Object[0]), this.textModeSettings.jp(), new C06722_bu(this)));
        }
        c02585_YP.a(C02580_YK.COLOR).a(new C02584_YO[]{new C02659_Zk(C01883_LC.b("Time Text", new Object[0]), this.timeTextColor)});
        if (this.potionStatusType == N08251_a.VANILLA) {
            c02585_YP.a(C02580_YK.COLOR).a(new C02659_Zk(C01883_LC.b("Potion Name", new Object[0]), this.potionTextColor), new C02659_Zk(C01883_LC.b("Background Color", new Object[0]), this.graphicModeSettings.jg()).eA(true));
        }
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Formatted Duration", new Object[0]), this.formattedDuration), new C02657_Zi(C01883_LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo()));
        if (this.potionStatusType == N08251_a.CIRCLE) {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Render Minimal Circles", new Object[0]), this.renderMinimalCircles, new C06723_bv(this))});
            if (this.renderMinimalCircles.isTrue()) {
                c02585_YP.a(C02580_YK.COLOR).a(new C02659_Zk(C01883_LC.b("Circle Remaining Outline", new Object[0]), this.circleRemainingOutline).aoL(), new C02668_Zt(C01883_LC.b("Circle Background", new Object[0]), this.circleBackgroundColor).aoL(), new C02661_Zm(C01883_LC.b("Circle Outline Size", new Object[0]), this.circleOutlineSize, 1.0f, 7.0f, 1.0f));
            }
        } else {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Upper-Case Potion Names", new Object[0]), this.upperCaseFormatting)});
        }
        if (this.ccU == C05284_gb.TEXT) {
            super.a(c02585_YP, f2);
        }
        if (this.potionEffectSettingsList != null && !this.potionEffectSettingsList.isEmpty()) {
            c02585_YP.fg(C01883_LC.b("Potions", new Object[0])).b("", new C01565_FC(this, f2, this.potionEffectSettingsList, null, new C06724_bw(this)));
        }
        this.ccY = true;
        c02585_YP.a(C02580_YK.ADVANCED).a(new C02661_Zm(C01883_LC.b("Start Blinking At", new Object[0]), this.startBlinkingAt, 0.0f, 60.0f, 1.0f), new C02657_Zi(C01883_LC.b("Do Blinking", new Object[0]), this.blinkingEnabled), new C02657_Zi(C01883_LC.b("Timers in Inventory", new Object[0]), this.vanillaPotions));
        if (this.ccU == C05284_gb.GRAPHICS && this.potionStatusType == N08251_a.VANILLA) {
            c02585_YP.a(C02580_YK.ADVANCED).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Reversed Text", new Object[0]), this.reversedText)});
        }
        c02585_YP.a(C02580_YK.ADVANCED).a(new C02657_Zi(C01883_LC.b("Show Icon", new Object[0]), this.showIcon), new C02657_Zi(C01883_LC.b("Show Timer", new Object[0]), this.showTimer));
        if (!C05125_db.eX()) {
            c02585_YP.a(C02580_YK.ADVANCED).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.ccU == C05284_gb.TEXT ? this.textModeSettings.iG() : this.graphicModeSettings.iG(), new C06676_bA(this))});
            c02585_YP.a(C02580_YK.ADVANCED).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.ccU == C05284_gb.TEXT ? this.textModeSettings.jq() : this.graphicModeSettings.jq(), new C06677_bB(this))});
        }
        return c02585_YP.r(this);
    }

    @Override
    public void init() {
        this.timeTextColor.init();
        this.potionTextColor.init();
        this.circleRemainingOutline.init();
        this.circleBackgroundColor.init();
        this.bC(400, this.ccw.size());
        this.ccX = false;
        this.ccZ = true;
        this.cda = true;
        this.ccx.add(C05125_db.jd.K(1, 20, 1));
        this.ccx.add(C05125_db.jd.K(2, 40, 1));
        this.ccx.add(C05125_db.jd.K(3, 60, 1));
        this.ccx.add(C05125_db.jd.K(4, 80, 1));
        this.ccx.add(C05125_db.jd.K(5, 100, 1));
        this.ccx.add(C05125_db.jd.K(C05125_db.minecraft.Vf().acj().getID(), 120, 1));
        this.ccy.addAll(Arrays.asList(new C06719_br(C05125_db.jd.K(1, 200, 1), 200), new C06719_br(C05125_db.jd.K(2, 400, 1), 400), new C06719_br(C05125_db.jd.K(3, 600, 1), 600), new C06719_br(C05125_db.jd.K(4, 800, 1), 800), new C06719_br(C05125_db.jd.K(5, 1000, 1), 1000), new C06719_br(C05125_db.jd.K(C05125_db.minecraft.Vf().acj().getID(), 120, 1), 120)));
        super.init();
    }

    @Override
    public void bdr() {
        super.bdr();
        this.box.setSize(184.0f, 255.0f);
    }

    @Override
    public C05203_f aDT() {
        return this.potionStatusType.defaultBox;
    }

    private int u(Collection<C02568_Xz> collection) {
        int n = 25;
        if (collection.size() > 5) {
            n = 132 / (collection.size() - 1);
        }
        return Math.max(20, n);
    }

    private void a(C02503_Wn c02503_Wn, Collection<C02568_Xz> collection, boolean bl) {
        if (!collection.isEmpty()) {
            int n = this.u(collection);
            int n2 = 0;
            int n3 = 0;
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.adU();
            for (C02568_Xz c02568_Xz : this.v(collection)) {
                int n4 = 3;
                if (!this.blinkingEnabled.booleanValue() || (double)c02568_Xz.ke() / 20.0 > this.startBlinkingAt.doubleValue() || (double)c02568_Xz.ke() / 20.0 <= this.startBlinkingAt.doubleValue() && System.currentTimeMillis() % 2000L > 1000L) {
                    Object object;
                    C02447_Vk c02447_Vk = C05125_db.minecraft.Vf().cV(c02568_Xz.ajZ());
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    C04830_awy c04830_awy = this.gV(c02447_Vk.getID());
                    if (c04830_awy == null) {
                        c04830_awy = new C04830_awy(c02447_Vk);
                        this.potionEffectSettingsList.add(c04830_awy);
                    }
                    if (!c04830_awy.isEnabled()) continue;
                    MutableInt[] mutableIntArray = this.ccu.get(c02568_Xz.ajZ());
                    if (mutableIntArray == null) {
                        mutableIntArray = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
                        this.ccu.put(c02568_Xz.ajZ(), mutableIntArray);
                    }
                    if (C05125_db.getInstance().fr().ordinal() < C02749_aBT.v1_14.ordinal()) {
                        boolean bl2 = false;
                        if (!c02447_Vk.abq()) {
                            bl2 = true;
                            object = ccs.get(c02447_Vk.getName().split("\\.")[1]);
                            if (object == null) {
                                object = ccp;
                            }
                        } else {
                            object = ccp;
                        }
                        C05125_db.minecraft.UN().q((C02474_WK)object);
                        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                        if (this.showIcon.booleanValue()) {
                            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                            if (!bl2) {
                                int n5 = c02447_Vk.abr();
                                if (this.reversedText.isFalse()) {
                                    c02503_Wn.k(n2 + 6, n3 + 7, n5 % 8 * 18, 198 + n5 / 8 * 18, 18, 18);
                                } else {
                                    c02503_Wn.k(this.ayh() - 18 - (n2 + 6), n3 + 7, n5 % 8 * 18, 198 + n5 / 8 * 18, 18, 18);
                                }
                            } else if (this.reversedText.isFalse()) {
                                C05265_gI.b((float)n2, (float)n3, 0.0f, 0.0f, 30.0f, 30.0f);
                            } else {
                                C05265_gI.b((float)(this.ayh() - 18 - (n2 + 10)), (float)n3, 0.0f, 0.0f, 30.0f, 30.0f);
                            }
                            n4 += 25;
                        }
                    } else {
                        if (C05125_db.getInstance().fr().is1_21_6AndUp()) {
                            C05125_db.minecraft.UN().q(ccr);
                        } else {
                            C05125_db.minecraft.UN().q(ccq);
                        }
                        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                        if (c02447_Vk.abq() && this.showIcon.booleanValue()) {
                            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                            object = c02447_Vk.abs();
                            if (this.reversedText.isFalse()) {
                                c02503_Wn.a(n2 + 6, n2 + 24, n3 + 7, n3 + 25, 0, (float)object[0], (float)object[1], (float)object[2], (float)object[3]);
                            } else {
                                int n6 = this.ayh() - (n2 + 6);
                                c02503_Wn.a(n6 - 18, n6, n3 + 7, n3 + 25, 0, (float)object[0], (float)object[1], (float)object[2], (float)object[3]);
                            }
                            n4 += 25;
                        } else if (!c02447_Vk.abq() && this.showIcon.booleanValue()) {
                            n4 += 25;
                        }
                    }
                    object = this.a(c02568_Xz, c02447_Vk, c04830_awy);
                    if (this.upperCaseFormatting.isTrue()) {
                        object = ((String)object).toUpperCase(Locale.ROOT);
                    }
                    String string = this.b(c02568_Xz);
                    C06920_aF.glPushMatrix();
                    C06920_aF.glScalef(0.5f, 0.5f, 1.0f);
                    if (this.reversedText.isFalse()) {
                        this.a(mutableIntArray[1], (float)(n2 + n4), (float)(n3 + 6), (String)object, c04830_awy.bkG().isEnabled() ? c04830_awy.bkG() : this.potionTextColor);
                        if (this.showTimer.isTrue()) {
                            this.a(mutableIntArray[2], (float)(n2 + n4), (float)(n3 + 6 + 10), string, c04830_awy.bkI().isEnabled() ? c04830_awy.bkI() : this.timeTextColor);
                        }
                    } else {
                        float f2 = this.getGraphicModeSettings().iG().getValue() != false ? C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 44.0f, (String)object) / 4.0f - 2.0f : (float)C05125_db.minecraft.UP().cq((String)object);
                        this.a(mutableIntArray[1], this.defaultBox.getWidth() - f2 - (float)(n2 + 10 + 18), (float)(n3 + 6), (String)object, c04830_awy.bkG().isEnabled() ? c04830_awy.bkG() : this.potionTextColor);
                        if (this.showTimer.booleanValue()) {
                            f2 = C05125_db.minecraft.UP().cq(string);
                            this.a(mutableIntArray[2], this.defaultBox.getWidth() - f2 - (float)(n2 + 10 + 18), (float)(n3 + 6 + 10), string, c04830_awy.bkI().isEnabled() ? c04830_awy.bkI() : this.timeTextColor);
                        }
                    }
                    C06920_aF.glPopMatrix();
                }
                n3 += n;
            }
        }
    }

    private C04830_awy gV(int n) {
        for (C04830_awy c04830_awy : this.potionEffectSettingsList) {
            if (c04830_awy.ZY() != n) continue;
            return c04830_awy;
        }
        return null;
    }

    private void bfi() {
        if (this.potionEffectSettingsList == null) {
            this.potionEffectSettingsList = new ArrayList<C04830_awy>();
        }
        C02458_Vv c02458_Vv = C05125_db.minecraft.Vf();
        int n = c02458_Vv.ach();
        for (int i = 1; i <= n; ++i) {
            if (this.gV(i) != null) continue;
            C02447_Vk c02447_Vk = c02458_Vv.cV(i);
            if (c02447_Vk.abp() == null) break;
            C04830_awy c04830_awy = new C04830_awy(c02447_Vk);
            this.potionEffectSettingsList.add(c04830_awy);
            this.ccw.put(c04830_awy, new C05298_gp(c02447_Vk.getName()));
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            if (this.potionEffectSettingsList == null) {
                this.bfi();
            }
            C05206_fC c05206_fC = (C05206_fC)event;
            this.timeTextColor.awr();
            this.potionTextColor.awr();
            if (this.ccU == C05284_gb.GRAPHICS) {
                List<C06719_br> list;
                if (this.potionStatusType == N08251_a.VANILLA) {
                    boolean bl = C05125_db.getInstance().fD().isOpen() || c05206_fC.lw();
                    Collection<C02568_Xz> collection = bl ? this.ccx : C05125_db.minecraft.UQ().YR();
                    int n = this.u(collection);
                    int n2 = collection.size() * n;
                    if (!collection.isEmpty()) {
                        this.aUG.c(0.0f, 0.0f, this.ayh(), n2 + (30 - n), this.graphicModeSettings.jg());
                    }
                    C05125_db.iW.q(1.0f, 1.0f, 1.0f);
                    this.bn(this.ayh(), n2 + (30 - n));
                    if (bl) {
                        this.a(C05125_db.minecraft.UU(), this.ccx, c05206_fC.lw());
                    } else if (!collection.isEmpty()) {
                        this.a(C05125_db.minecraft.UU(), collection, c05206_fC.lw());
                    }
                    this.aEa();
                    super.onEvent(event);
                    return;
                }
                this.circleRemainingOutline.awr();
                if (this.circleBackgroundColor.isEnabled()) {
                    this.circleBackgroundColor.awr();
                }
                int n = 0;
                int n3 = 0;
                int n4 = 0;
                boolean bl = false;
                this.aDZ();
                if (C05125_db.getInstance().fD().isOpen() || c05206_fC.lw()) {
                    list = this.ccy;
                } else {
                    boolean bl2;
                    Collection<C02568_Xz> collection = this.gameInstance.UQ().YR();
                    if (collection.isEmpty() && !this.ccv.isEmpty()) {
                        this.ccv.clear();
                    }
                    for (C06719_br c06719_br : this.ccz) {
                        this.ccv.remove(c06719_br);
                    }
                    this.ccz.clear();
                    for (C02568_Xz c02568_Xz : collection) {
                        bl2 = false;
                        for (C06719_br c06719_br : this.ccv) {
                            if (c06719_br.bfh().ajZ() != c02568_Xz.ajZ()) continue;
                            bl2 = true;
                            c06719_br.gU(c02568_Xz.ke());
                            if (c06719_br.bfg() <= c06719_br.bff()) continue;
                            c06719_br.gT(c02568_Xz.ke());
                        }
                        if (bl2) continue;
                        this.ccv.add(new C06719_br(c02568_Xz, c02568_Xz.ke()));
                    }
                    Iterator<C06719_br> iterator = this.ccv.iterator();
                    while (iterator.hasNext()) {
                        C06719_br c06719_br = iterator.next();
                        bl2 = false;
                        for (C02568_Xz c02568_Xz : collection) {
                            if (c06719_br.bfh().ajZ() != c02568_Xz.ajZ()) continue;
                            bl2 = true;
                            break;
                        }
                        if (bl2) continue;
                        iterator.remove();
                    }
                    list = this.ccv;
                }
                if (n4 - 13 > C06956_ap.bBm()) {
                    n = 26;
                }
                for (C06719_br c06719_br : this.aB(list)) {
                    void var10_35;
                    C04830_awy c04830_awy = this.gV(c06719_br.bfh().ajZ());
                    if (c04830_awy == null) {
                        C04830_awy c04830_awy2 = new C04830_awy(C05125_db.minecraft.Vf().cV(c06719_br.bfh().ajZ()));
                        this.potionEffectSettingsList.add(c04830_awy2);
                    }
                    if (!var10_35.isEnabled()) continue;
                    if (!this.blinkingEnabled.booleanValue() || (double)c06719_br.bfg() / 20.0 > this.startBlinkingAt.doubleValue() || (double)c06719_br.bfg() / 20.0 <= this.startBlinkingAt.doubleValue() && System.currentTimeMillis() % 2000L > 1000L) {
                        c06719_br.go(this.showTimer.booleanValue());
                        c06719_br.gp(this.showIcon.booleanValue());
                        c06719_br.a(C05125_db.minecraft.UU(), (int)((double)n4 / this.getScaleX() + (double)n), (int)((double)bl / this.getScaleY() + (double)n3), var10_35.bkI(), this.getGraphicModeSettings().iG().isTrue());
                    }
                    if ((n3 += 26) <= 95) continue;
                    n3 = 0;
                    if (n4 - 13 > C06956_ap.bBm()) {
                        n -= 26;
                        continue;
                    }
                    n += 26;
                }
                this.aEa();
            } else {
                List<C02568_Xz> list;
                Collection<C02568_Xz> collection = list = C05125_db.getInstance().fD().isOpen() ? this.ccx : this.gameInstance.UQ().YR();
                if (list.isEmpty()) {
                    return;
                }
                LinkedList<void> linkedList = new LinkedList<void>();
                for (C02568_Xz c02568_Xz : this.v(list)) {
                    void var9_24;
                    void var10_36;
                    C04830_awy c04830_awy = this.gV(c02568_Xz.ajZ());
                    C02447_Vk c02447_Vk = this.gameInstance.Vf().cV(c02568_Xz.ajZ());
                    String string = this.a(c02568_Xz, c02447_Vk, c04830_awy);
                    if (this.upperCaseFormatting.isTrue()) {
                        String string2 = string.toUpperCase(Locale.ROOT);
                    }
                    if (c04830_awy == null) {
                        return;
                    }
                    C05298_gp c05298_gp = this.ccw.get(c04830_awy);
                    if (c05298_gp == null) {
                        C05298_gp c05298_gp2 = new C05298_gp(c02447_Vk.getName());
                        this.ccw.put(c04830_awy, c05298_gp2);
                    }
                    if (!var10_36.getPrefix().equals(var9_24)) {
                        var10_36.setPrefix((String)var9_24);
                    }
                    String string3 = this.b(c02568_Xz);
                    var10_36.setValue(string3);
                    linkedList.add(var10_36);
                }
                this.a(this.ccO, true, linkedList.toArray(new C05298_gp[0]));
            }
        }
        super.onEvent(event);
    }

    public String b(C02568_Xz c02568_Xz) {
        String string;
        if (this.formattedDuration.isTrue()) {
            int n = c02568_Xz.ke() / 20 / 60;
            int n2 = c02568_Xz.ke() / 20 % 60;
            if (c02568_Xz.akc() || n > 999) {
                return "****";
            }
            StringBuilder stringBuilder = new StringBuilder();
            if (n > 0) {
                stringBuilder.append(n).append("m");
            }
            if (n2 > 0) {
                if (n > 0) {
                    stringBuilder.append(" ");
                }
                stringBuilder.append(n2).append("s");
            }
            string = stringBuilder.toString();
        } else {
            string = c02568_Xz.akb();
        }
        return C02535_XS.t(string, c02568_Xz.ke());
    }

    public List<C02568_Xz> v(Collection<C02568_Xz> collection) {
        if (collection.size() == 1) {
            return Collections.singletonList(collection.iterator().next());
        }
        List<C02568_Xz> list = Arrays.asList(collection.toArray(new C02568_Xz[0]));
        list.sort((c02568_Xz, c02568_Xz2) -> this.a(this.gV(c02568_Xz.ajZ()), this.gV(c02568_Xz2.ajZ())));
        return list;
    }

    public List<C06719_br> aB(List<C06719_br> list) {
        list.sort((c06719_br, c06719_br2) -> this.a(this.gV(c06719_br.bfh().ajZ()), this.gV(c06719_br2.bfh().ajZ())));
        return list;
    }

    private int a(C04830_awy c04830_awy, C04830_awy c04830_awy2) {
        if (c04830_awy == null || c04830_awy2 == null || !c04830_awy.isEnabled() || !c04830_awy2.isEnabled()) {
            return 0;
        }
        return Integer.compare(c04830_awy.getOrder(), c04830_awy2.getOrder());
    }

    public boolean bfj() {
        return !this.isEnabled() || this.vanillaPotions.getValue() != false;
    }

    public String a(C02568_Xz c02568_Xz, C02447_Vk c02447_Vk, C04830_awy c04830_awy) {
        String string;
        String string2 = string = c04830_awy == null || c04830_awy.bkF().isEmpty() ? C05125_db.minecraft.d(c02447_Vk.getName(), new Object[0]) : c04830_awy.bkF();
        if (c02568_Xz.aka() == 1) {
            string = string + " " + C05125_db.minecraft.d("enchantment.level.2", new Object[0]);
        } else if (c02568_Xz.aka() == 2) {
            string = string + " " + C05125_db.minecraft.d("enchantment.level.3", new Object[0]);
        } else if (c02568_Xz.aka() == 3) {
            string = string + " " + C05125_db.minecraft.d("enchantment.level.4", new Object[0]);
        } else if (c02568_Xz.aka() == 4) {
            string = string + " " + C05125_db.minecraft.d("enchantment.level.5", new Object[0]);
        } else if (c02568_Xz.aka() == 5) {
            string = string + " " + C05125_db.minecraft.d("enchantment.level.6", new Object[0]);
        } else if (c02568_Xz.aka() == 6) {
            string = string + " " + C05125_db.minecraft.d("enchantment.level.7", new Object[0]);
        }
        return string;
    }

    public C02797_aCO bfk() {
        return this.circleRemainingOutline;
    }

    public C02797_aCO bfl() {
        return this.circleBackgroundColor;
    }

    public MutableDouble bfm() {
        return this.circleOutlineSize;
    }

    public C02797_aCO bfn() {
        return this.timeTextColor;
    }

    public C02797_aCO bfo() {
        return this.potionTextColor;
    }

    public MutableBoolean bfp() {
        return this.formattedDuration;
    }

    public Set<C06719_br> bfq() {
        return this.ccz;
    }

    public MutableBoolean bfr() {
        return this.renderMinimalCircles;
    }

    static /* synthetic */ N08251_a a(C06720_bs c06720_bs) {
        return c06720_bs.potionStatusType;
    }

    static /* synthetic */ N08251_a a(C06720_bs c06720_bs, N08251_a n08251_a) {
        c06720_bs.potionStatusType = n08251_a;
        return c06720_bs.potionStatusType;
    }

    private static enum N08251_a {
        VANILLA(115, 160, C01883_LC.cW("Vanilla")),
        CIRCLE(50, 105, C01883_LC.cW("Minimal"));

        private final int x;
        private final int y;
        private final String niceName;
        private final C05203_f defaultBox;

        private N08251_a(int n2, int n3, String string2) {
            this.defaultBox = new C04991_b(C05521_l.MIDDLE_LEFT, 0.0f, 0.5f, n2, n3, 1920, 1080);
            this.x = n2;
            this.y = n3;
            this.niceName = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }
    }
}

