/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02468_WE;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04736_avJ;
import net.badlion.a.C04755_avc;
import net.badlion.a.C04756_avd;
import net.badlion.a.C04757_ave;
import net.badlion.a.C04761_avi;
import net.badlion.a.C04762_avj;
import net.badlion.a.C04763_avk;
import net.badlion.a.C04764_avl;
import net.badlion.a.C04765_avm;
import net.badlion.a.C04766_avn;
import net.badlion.a.C04767_avo;
import net.badlion.a.C04768_avp;
import net.badlion.a.C04991_b;
import net.badlion.a.C05112_dO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05230_fa;
import net.badlion.a.C05232_fc;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05309_h;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06637_aO;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06811_a;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06812_b;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06813_c;
import net.badlion.clientcommon.mods.render.keystrokes.animations.KeystrokesAnimationConfig;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04754_avb
extends C06637_aO<C04768_avp> {
    @C02746_aBQ
    public int childCounter;
    @C02746_aBQ
    private C02797_aCO keystrokeBackgroundColor = new C02797_aCO(Integer.MIN_VALUE);
    @C02746_aBQ
    private C02797_aCO keystrokeColorClicked = new C02797_aCO(0x66FFFFFF);
    @C02746_aBQ
    private C02797_aCO fontColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO fontColorClicked = new C02797_aCO(-12084809);
    @C02746_aBQ
    private final C02797_aCO outlineColor = new C02797_aCO(-14737633, false);
    @C02746_aBQ
    private final MutableDouble fadeTime = new MutableDouble(100.0);
    @C02746_aBQ
    private final MutableDouble spacebarThickness = new MutableDouble(2.0);
    @C02746_aBQ
    private N06049_b selectedDirectionIndicator = N06049_b.WASD;
    @C02746_aBQ
    private N06048_a selectedCPSMode = N06048_a.SMALL;
    @C02746_aBQ
    private boolean convertedKeycodes = false;
    @C02746_aBQ
    protected C05112_dO graphicModeSettings = new C05112_dO();
    @C02746_aBQ
    private KeystrokesAnimationConfig animationConfig = new KeystrokesAnimationConfig();
    private static final int cis = 20;
    private transient boolean firstLoaded = false;
    private transient boolean cit = false;
    private transient boolean ciu = false;
    private final transient Map<String, MutableInt> caf;
    private transient C01312_AO<?> civ;

    public C04754_avb() {
        super(C01883_LC.cW("Keystrokes"), C01883_LC.cW("Display your key presses on screen"), false, C02618_Yw.POPULAR, C02618_Yw.PVP);
        this.iconDimension = new C06935_aU(114, 61);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931200-KeyStrokes-Mod");
        this.names.addAll(Arrays.asList("WASD", "Keyboard"));
        this.caf = new HashMap<String, MutableInt>();
        int n = this.outlineColor.brd();
        int n2 = this.graphicModeSettings.jh().brd();
        if (n != -14737633 && n2 == -1) {
            this.graphicModeSettings.jh().setColor(n);
        }
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.RENDER_GAME);
        this.registerEvent(C06391_a.MOTION_UPDATE);
        this.registerEvent(C06391_a.GUI_KEY_PRESS);
        this.registerEvent(C06391_a.GUI_CLICK_MOUSE);
        if (this.childMods == null || this.childMods.size() == 0) {
            this.biR();
        }
        if (this.graphicModeSettings.js().getValue().floatValue() > 1.3f) {
            this.graphicModeSettings.js().setValue(Float.valueOf(1.3f));
        }
        for (C04768_avp c04768_avp : this.childMods) {
            if (!(c04768_avp.getGraphicModeSettings().js().getValue().floatValue() > 1.3f)) continue;
            c04768_avp.getGraphicModeSettings().js().setValue(Float.valueOf(1.3f));
        }
        if (!this.convertedKeycodes) {
            this.bje();
        }
        super.init();
        this.convertedKeycodes = true;
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled()) {
            if (event instanceof C05206_fC) {
                this.keystrokeBackgroundColor.awr();
                this.keystrokeColorClicked.awr();
                this.fontColor.awr();
                this.fontColorClicked.awr();
                this.animationConfig.color.awr();
                this.animationConfig.startColor.awr();
                this.animationConfig.centerColor.awr();
                this.animationConfig.endColor.awr();
            }
            if (event instanceof C05246_fq && this.firstLoaded) {
                this.lock();
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Keystrokes Update!", new Object[0])).lN(C01883_LC.b("We have upgraded Keystrokes Mod and had to reset some of your settings for new awesome features.", new Object[0])).a(C03056_aHI.N04018_a.WARNING).aC(10000L).byT());
                this.firstLoaded = false;
            }
            if (event instanceof C05232_fc) {
                if (!this.cit) {
                    return;
                }
                this.hn(((C05232_fc)event).kO());
                this.gH(false);
            }
            if (event instanceof C05230_fa) {
                if (!this.cit) {
                    return;
                }
                this.hn(((C05230_fa)event).kM() - 100);
                this.gH(false);
            }
        }
        if (event instanceof C05206_fC) {
            if (this.childMods.size() >= 20) {
                if (this.civ != null) {
                    this.civ.setLabel(C01883_LC.b("Can't add more keystrokes!", new Object[0]));
                }
            } else if (this.civ != null) {
                this.civ.setLabel(this.cit ? C01883_LC.b("Listening...", new Object[0]) : C01883_LC.b("Add new key", new Object[0]));
            }
        }
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        C02587_YR c02587_YR2 = c02585_YP.a(C02580_YK.COLOR);
        C02587_YR c02587_YR3 = c02585_YP.fg(C01883_LC.b("Edit Keystrokes", new Object[0]));
        c02587_YR3.K(new C01565_FC(this, f2, this.childMods, new C04755_avc(this), new C04757_ave(this)));
        if (this.isEnabled()) {
            String string = C01883_LC.b("Add new key", new Object[0]);
            this.civ = (C01312_AO)((C01312_AO)new C01312_AO(string).bT("mod-option-button")).f(new C04761_avi(this));
            c02587_YR3.b(string, this.civ);
        }
        c02587_YR.a(C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Text Shadow", new Object[0]), this.graphicModeSettings.jp(), new C04764_avl(this)), new C02654_Zf<N06048_a>(C01883_LC.b("Global CPS Mode", new Object[0]), this.selectedCPSMode, N06048_a.values(), new C04765_avm(this)), new C02657_Zi(C01883_LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo()), new C02661_Zm(C01883_LC.b("Space Thickness", new Object[0]), this.spacebarThickness, 1.0f, 20.0f, 1.0f), new C02661_Zm(C01883_LC.b("Fade Delay", new Object[0]), this.fadeTime, 0.0f, 1000.0f, 1.0f), new C02661_Zm(C01883_LC.b("Border Width", new Object[0]), new C04762_avj(this), this.graphicModeSettings.jt(), 1.0f, 10.0f, 1.0f), new C02661_Zm(C01883_LC.b("Text Size", new Object[0]), new C04763_avk(this), this.graphicModeSettings.js().getValue().floatValue(), 0.2f, 1.5f, 0.1f));
        c02587_YR2.a(new C02668_Zt(C01883_LC.b("Background", new Object[0]), this.keystrokeBackgroundColor).aoM(), new C02668_Zt(C01883_LC.b("Brackets Mode", new Object[0]), this.graphicModeSettings.jj()), new C02668_Zt(C01883_LC.b("Background Clicked", new Object[0]), this.keystrokeColorClicked).aoM(), new C02668_Zt(C01883_LC.b("Font", new Object[0]), this.fontColor), new C02668_Zt(C01883_LC.b("Font Clicked", new Object[0]), this.fontColorClicked), new C02668_Zt(C01883_LC.b("Border", new Object[0]), this.graphicModeSettings.jh()).aoM());
        c02585_YP.a(C02580_YK.ADVANCED).a(C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.iG()), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.graphicModeSettings.jq(), new C04767_avo(this)), new C02657_Zi(C01883_LC.b("Lock Keys", new Object[0]), this.locked, new C04766_avn(this)), new C02654_Zf<N06049_b>(C01883_LC.b("Direction", new Object[0]), this.selectedDirectionIndicator, N06049_b.values(), new C04756_avd(this)));
        c02585_YP.fg(C01883_LC.b("Animations", new Object[0])).a(new C02657_Zi(C01883_LC.b("Animate", new Object[0]), this.animationConfig.animate), new C02654_Zf<C06812_b>(C01883_LC.b("Animation Type", new Object[0]), this.animationConfig.animationType, C06812_b.values(), c06812_b -> {
            this.animationConfig.animationType = c06812_b;
        }, C06812_b::getName), new C02654_Zf<C04736_avJ>(C01883_LC.b("Timer Type", new Object[0]), this.animationConfig.timerType, C04736_avJ.values(), c04736_avJ -> {
            this.animationConfig.timerType = c04736_avJ;
        }, C04736_avJ::getName), new C02654_Zf<C06813_c>(C01883_LC.b("Animation", new Object[0]), this.animationConfig.animation, C06813_c.values(), c06813_c -> {
            this.animationConfig.animation = c06813_c;
        }, C06813_c::getName), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.animationConfig.color), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Animate color", new Object[0]), this.animationConfig.animateColor, this.refreshSettingsPageCallback()), this.animationConfig.animateColor, this::refreshSettingsPage).b(new C02659_Zk(C01883_LC.b("Animation Start Color", new Object[0]), C01883_LC.b("Color when animation is starting.", new Object[0]), this.animationConfig.startColor), new C02659_Zk(C01883_LC.b("Animation Center Color", new Object[0]), C01883_LC.b("Mid point color.", new Object[0]), this.animationConfig.centerColor), new C02659_Zk(C01883_LC.b("Animation End Color", new Object[0]), C01883_LC.b("Color when the animation is ending.", new Object[0]), this.animationConfig.endColor)), new C02661_Zm(C01883_LC.b("Animation Duration", new Object[0]), this.animationConfig.duration, 0.1f, 1.0f, 0.01f), new C02654_Zf<C06811_a>(C01883_LC.b("Timing Function", new Object[0]), this.animationConfig.timingFunction, C06811_a.values(), c06811_a -> {
            this.animationConfig.timingFunction = c06811_a;
        }, C06811_a::getName));
        return c02585_YP.r(this);
    }

    private void hn(int n) {
        Object object2;
        if (this.childMods.size() == 20) {
            return;
        }
        for (Object object2 : this.childMods) {
            if (object2.bjr() != n) continue;
            return;
        }
        boolean bl = this.isLocked();
        if (bl) {
            this.unlock();
        }
        object2 = C04754_avb.ho(n);
        C04768_avp c04768_avp = new C04768_avp(n, (C04768_avp.N06064_a)((Object)object2));
        C04991_b c04991_b = new C04991_b(C05521_l.TOP_RIGHT, 1.0f, 0.5f, ((C04768_avp.N06064_a)((Object)object2)).sizeX, ((C04768_avp.N06064_a)((Object)object2)).sizeY, C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        c04768_avp.g(c04991_b);
        c04991_b.setIdentifier(c04768_avp.getBoxId());
        this.addChild(c04768_avp);
        c04768_avp.setEnabled(this.isEnabled());
        this.refreshSettingsPage();
    }

    @Override
    public void reset() {
        this.keystrokeBackgroundColor = new C02797_aCO(Integer.MIN_VALUE);
        this.keystrokeColorClicked = new C02797_aCO(0x66FFFFFF);
        this.fontColor = new C02797_aCO(-1);
        this.fontColorClicked = new C02797_aCO(-12084809);
        this.spacebarThickness.setValue(2.0);
        this.graphicModeSettings.iG().setValue(false);
        this.fadeTime.setValue(100.0);
        this.selectedCPSMode = N06048_a.SMALL;
        this.selectedDirectionIndicator = N06049_b.WASD;
        this.animationConfig = new KeystrokesAnimationConfig();
        this.graphicModeSettings = C05125_db.getInstance().getWrapper().getActiveModProfile().getGraphicModeSettings().ju();
        this.clearChildren();
        this.biR();
        super.reset();
        this.registerChildren();
        this.refreshSettingsPage();
    }

    @Override
    public C05309_h createDefaultBox() {
        C06681_bF c06681_bF;
        C05203_f c05203_f;
        ArrayList<C05362_i> arrayList = new ArrayList<C05362_i>();
        if (!this.childMods.isEmpty()) {
            c05203_f = new C05362_i(0.34375f, 0.0f, 0.3125f, 0.2469f);
            c06681_bF = (C06681_bF)this.childMods.get(0);
            ((C05362_i)c05203_f).setIdentifier(c06681_bF.getBoxId());
            c06681_bF.g(c05203_f);
            arrayList.add((C05362_i)c05203_f);
        }
        if (this.childMods.size() > 1) {
            c05203_f = new C05362_i(0.0f, 0.2716f, 0.3125f, 0.2469f);
            c06681_bF = (C06681_bF)this.childMods.get(1);
            ((C05362_i)c05203_f).setIdentifier(c06681_bF.getBoxId());
            c06681_bF.g(c05203_f);
            arrayList.add((C05362_i)c05203_f);
        }
        if (this.childMods.size() > 2) {
            c05203_f = new C05362_i(0.34375f, 0.2716f, 0.3125f, 0.2469f);
            c06681_bF = (C06681_bF)this.childMods.get(2);
            ((C05362_i)c05203_f).setIdentifier(c06681_bF.getBoxId());
            c06681_bF.g(c05203_f);
            arrayList.add((C05362_i)c05203_f);
        }
        if (this.childMods.size() > 3) {
            c05203_f = new C05362_i(0.6875f, 0.2716f, 0.3125f, 0.2469f);
            c06681_bF = (C06681_bF)this.childMods.get(3);
            ((C05362_i)c05203_f).setIdentifier(c06681_bF.getBoxId());
            c06681_bF.g(c05203_f);
            arrayList.add((C05362_i)c05203_f);
        }
        if (this.childMods.size() > 4) {
            c05203_f = new C05362_i(0.0f, 0.5432f, 0.484375f, 0.2469f);
            c06681_bF = (C06681_bF)this.childMods.get(4);
            ((C05362_i)c05203_f).setIdentifier(c06681_bF.getBoxId());
            c06681_bF.g(c05203_f);
            arrayList.add((C05362_i)c05203_f);
        }
        if (this.childMods.size() > 5) {
            c05203_f = new C05362_i(0.515625f, 0.5432f, 0.484375f, 0.2469f);
            c06681_bF = (C06681_bF)this.childMods.get(5);
            ((C05362_i)c05203_f).setIdentifier(c06681_bF.getBoxId());
            c06681_bF.g(c05203_f);
            arrayList.add((C05362_i)c05203_f);
        }
        if (this.childMods.size() > 6) {
            c05203_f = new C05362_i(0.0f, 0.8148f, 1.0f, 0.18518518f);
            c06681_bF = (C06681_bF)this.childMods.get(6);
            ((C05362_i)c05203_f).setIdentifier(c06681_bF.getBoxId());
            c06681_bF.g(c05203_f);
            arrayList.add((C05362_i)c05203_f);
        }
        c05203_f = new C05309_h(arrayList, C05521_l.TOP_RIGHT, 0.9953125f, 0.0055555557f, 130.0f, 162.0f, 1920, 1080);
        ((C04991_b)c05203_f).setIdentifier(this.getBoxId());
        ((C05309_h)c05203_f).setEditable(false);
        return c05203_f;
    }

    public void gH(boolean bl) {
        this.cit = bl;
        C06227_yQ.bc(bl);
    }

    private void biR() {
        C02468_WE c02468_WE = C05125_db.minecraft.getGameSettings().agH();
        C02468_WE c02468_WE2 = C05125_db.minecraft.getGameSettings().agI();
        C02468_WE c02468_WE3 = C05125_db.minecraft.getGameSettings().agJ();
        C02468_WE c02468_WE4 = C05125_db.minecraft.getGameSettings().agK();
        C02468_WE c02468_WE5 = C05125_db.minecraft.getGameSettings().agS();
        C02468_WE c02468_WE6 = C05125_db.minecraft.getGameSettings().agQ();
        C02468_WE c02468_WE7 = C05125_db.minecraft.getGameSettings().agL();
        C04768_avp c04768_avp = new C04768_avp(c02468_WE.getKeyCode(), C04768_avp.N06064_a.REGULAR);
        C04768_avp c04768_avp2 = new C04768_avp(c02468_WE2.getKeyCode(), C04768_avp.N06064_a.REGULAR);
        C04768_avp c04768_avp3 = new C04768_avp(c02468_WE3.getKeyCode(), C04768_avp.N06064_a.REGULAR);
        C04768_avp c04768_avp4 = new C04768_avp(c02468_WE4.getKeyCode(), C04768_avp.N06064_a.REGULAR);
        C04768_avp c04768_avp5 = new C04768_avp(c02468_WE5.getKeyCode(), C04768_avp.N06064_a.MOUSE);
        C04768_avp c04768_avp6 = new C04768_avp(c02468_WE6.getKeyCode(), C04768_avp.N06064_a.MOUSE);
        C04768_avp c04768_avp7 = new C04768_avp(c02468_WE7.getKeyCode(), C04768_avp.N06064_a.SPACEBAR);
        this.childMods.add(c04768_avp);
        this.childMods.add(c04768_avp2);
        this.childMods.add(c04768_avp3);
        this.childMods.add(c04768_avp4);
        this.childMods.add(c04768_avp5);
        this.childMods.add(c04768_avp6);
        this.childMods.add(c04768_avp7);
        for (C04768_avp c04768_avp8 : this.childMods) {
            c04768_avp8.init();
            c04768_avp8.setEnabled(true);
        }
    }

    public void biS() {
        for (C04768_avp c04768_avp : this.childMods) {
            if (!c04768_avp.getDisplayName().equals("SNEAK") && c04768_avp.bjr() != C05125_db.minecraft.getGameSettings().agM().getKeyCode()) continue;
            c04768_avp.setName(C04768_avp.getKeyName(c04768_avp.bjr()));
            double d2 = c04768_avp.getScaleX();
            double d3 = c04768_avp.getScaleY();
            C04768_avp.N06064_a n06064_a = C04754_avb.ho(c04768_avp.bjr());
            c04768_avp.a(n06064_a);
            c04768_avp.h(n06064_a.defaultBox);
            c04768_avp.h(d2, d3);
        }
    }

    public static C04768_avp.N06064_a ho(int n) {
        int n2 = C04768_avp.getKeyName(n).length();
        if (n < 0) {
            return C04768_avp.N06064_a.MOUSE;
        }
        if (n < 2 && C05125_db.getInstance().fr().is1_14()) {
            return C04768_avp.N06064_a.MOUSE;
        }
        if (C04768_avp.getKeyName(n).equalsIgnoreCase("space")) {
            return C04768_avp.N06064_a.SPACEBAR;
        }
        if (n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_LSHIFT) || n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_RSHIFT) || n == C05125_db.minecraft.getGameSettings().agM().getKeyCode()) {
            return C04768_avp.N06064_a.SHIFT;
        }
        if (n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_LCONTROL) || n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_RCONTROL)) {
            return C04768_avp.N06064_a.CTRL;
        }
        if (n2 > 2) {
            switch (n2) {
                case 3: {
                    return C04768_avp.N06064_a.THREE;
                }
                case 4: {
                    return C04768_avp.N06064_a.FOUR;
                }
                case 5: {
                    return C04768_avp.N06064_a.FIVE;
                }
                case 6: {
                    return C04768_avp.N06064_a.SIX;
                }
            }
            return C04768_avp.N06064_a.SPECIAL;
        }
        return C04768_avp.N06064_a.REGULAR;
    }

    public MutableDouble biT() {
        return this.fadeTime;
    }

    public C02797_aCO biU() {
        return this.keystrokeBackgroundColor;
    }

    public C02797_aCO biV() {
        return this.keystrokeColorClicked;
    }

    public C02797_aCO biW() {
        return this.fontColor;
    }

    public C02797_aCO biX() {
        return this.fontColorClicked;
    }

    public C02797_aCO Jd() {
        return this.graphicModeSettings.jh();
    }

    public N06049_b biY() {
        return this.selectedDirectionIndicator;
    }

    public N06048_a biZ() {
        return this.selectedCPSMode;
    }

    public MutableDouble bja() {
        return this.spacebarThickness;
    }

    public Map<String, MutableInt> bjb() {
        return this.caf;
    }

    public boolean bjc() {
        return !this.convertedKeycodes && this.ciu;
    }

    public KeystrokesAnimationConfig bjd() {
        return this.animationConfig;
    }

    public void bje() {
        if (this.childMods.size() >= 4) {
            C04768_avp c04768_avp = (C04768_avp)this.childMods.get(1);
            C04768_avp c04768_avp2 = (C04768_avp)this.childMods.get(3);
            if (c04768_avp.bjm() == 30 || c04768_avp2.bjm() == 32) {
                this.ciu = true;
            }
        }
    }

    static /* synthetic */ LinkedList a(C04754_avb c04754_avb) {
        return c04754_avb.childMods;
    }

    static /* synthetic */ boolean b(C04754_avb c04754_avb) {
        return c04754_avb.cit;
    }

    static /* synthetic */ LinkedList c(C04754_avb c04754_avb) {
        return c04754_avb.childMods;
    }

    static /* synthetic */ N06048_a a(C04754_avb c04754_avb, N06048_a n06048_a) {
        c04754_avb.selectedCPSMode = n06048_a;
        return c04754_avb.selectedCPSMode;
    }

    static /* synthetic */ LinkedList d(C04754_avb c04754_avb) {
        return c04754_avb.childMods;
    }

    static /* synthetic */ N06049_b a(C04754_avb c04754_avb, N06049_b n06049_b) {
        c04754_avb.selectedDirectionIndicator = n06049_b;
        return c04754_avb.selectedDirectionIndicator;
    }

    public static enum N06049_b {
        WASD(C01883_LC.cW("WASD")),
        ARROW_KEYS(C01883_LC.cW("Arrow Keys"));

        private final String niceName;

        private N06049_b(String string2) {
            this.niceName = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }
    }

    public static enum N06048_a {
        LARGE,
        SMALL,
        NONE;


        public String toString() {
            String string = this.name().toLowerCase(Locale.ROOT);
            return string.substring(0, 1).toUpperCase(Locale.ROOT) + string.substring(1);
        }
    }
}

