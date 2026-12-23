/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02660_Zl;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02664_Zp;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C03667_abA;
import net.badlion.a.C03668_abB;
import net.badlion.a.C03669_abC;
import net.badlion.a.C03711_abs;
import net.badlion.a.C03712_abt;
import net.badlion.a.C03713_abu;
import net.badlion.a.C03714_abv;
import net.badlion.a.C03715_abw;
import net.badlion.a.C03716_abx;
import net.badlion.a.C03717_aby;
import net.badlion.a.C03718_abz;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05959_tN;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06622_a;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.jetbrains.annotations.NotNull;

public class C03710_abr
extends C02615_Yt {
    public static final String aUR = "pt_barrier_outline";
    public static final int aUS = 64;
    public static Object aUT = null;
    @C02746_aBQ
    private final MutableBoolean customFire = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableDouble customFireHeight = new MutableDouble(10.0);
    @C02746_aBQ
    private final MutableDouble customFireOpacity = new MutableDouble(0.9);
    @C02746_aBQ
    private final MutableBoolean transparentUI = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableDouble transparentUIOpacity = new MutableDouble(1.0);
    @C02746_aBQ
    private final MutableBoolean lowerShield = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableDouble shieldHeight = new MutableDouble(5.0);
    @C02746_aBQ
    private final MutableBoolean hideTotemOffhand = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean noPumpkin = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean visibleString = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean biggerUhcItems = new MutableBoolean(false);
    @C02746_aBQ
    private final C02797_aCO fishingRodColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    private final MutableDouble fishingRodLineWidth = new MutableDouble(1.0);
    @C02746_aBQ
    private final C02797_aCO tripWireColor = new C02797_aCO(-65536);
    @C02746_aBQ
    private final MutableBoolean removeFrost = new MutableBoolean(false);
    @C02746_aBQ
    private final List<N04802_a> itemEntries = new ArrayList<N04802_a>();
    @C02746_aBQ
    private final MutableDouble waterOpacity = new MutableDouble(1.0);
    @C02746_aBQ
    private final transient C02797_aCO blackColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    private final C06966_az customSky = new C06966_az(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    private final C02797_aCO xpOrbColor = new C02797_aCO(-65536, false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    private final MutableBoolean biomeBlending = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.9")
    private final C06966_az enableOreOverlays = new C06966_az(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    private final MutableBoolean removeMobFireOverlay = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    private final MutableBoolean hideMobDeathAnimation = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    private final MutableBoolean hideDamageOverlay = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3.1")
    private final MutableBoolean barrierOutlines = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3.1")
    private final MutableDouble barrierOutlineThickness = new MutableDouble(4.0);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3.1")
    private final C02797_aCO barrierOutlineColor = new C02797_aCO(-1073807360).e(C02797_aCO.N03726_a.STATIC);

    public C03710_abr() {
        super(C01883_LC.cW("Pack Tweaks"), C01883_LC.cW("Useful Resource Pack Tweaks"), false, C02618_Yw.VISUAL);
        this.iconDimension = new C06935_aU(86, 73);
        this.names.addAll(Arrays.asList("Resource pack tweaks", "Texture pack tweaks"));
        this.forceAddMod = true;
        this.setSection(C04906_ayU.cou);
    }

    @Override
    public void init() {
        super.init();
        if (!C05125_db.iW.aeD()) {
            this.customSky.a(false, "OpenGL 3.2 needs to be supported!");
        } else if (C05125_db.getInstance().ft()) {
            this.customSky.a(false, "Optifine overrides this setting!");
        }
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getEnableOreOverlays().isTrue()) {
            this.enableOreOverlays.setValue(true);
            C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getEnableOreOverlays().setValue(false);
        }
        this.registerEvent(C06391_a.TICK_EVENT);
        this.barrierOutlineColor.e(C02797_aCO.N03726_a.STATIC);
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        if (this.visibleString.booleanValue() || this.enableOreOverlays.booleanValue() || bl && this.barrierOutlines.isTrue()) {
            this.reloadTextures();
        }
        if (this.customSky.booleanValue()) {
            C05125_db.jz.SD();
        }
        aUT = null;
        C05125_db.minecraft.Vh();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C02587_YR c02587_YR = c02585_YP.fg(C01883_LC.b("Miscellaneous", new Object[0]));
        c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Hide Pumpkin Overlay", new Object[0]), this.noPumpkin).aow(), new C02657_Zi(C01883_LC.b("Visible Tripwires", new Object[0]), this.visibleString, new C03711_abs(this)).aow(), new C02657_Zi(C01883_LC.b("Custom Skies", new Object[0]), C01883_LC.b("Loads in custom skies from texture packs.", new Object[0]), this.customSky, new C03714_abv(this)).aow(), new C02657_Zi(C01883_LC.b("Ore Overlays", new Object[0]), this.enableOreOverlays, new C03715_abw(this))});
        if (C05125_db.getInstance().fr().is1_8AndUp()) {
            c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Biome Blending", new Object[0]), this.biomeBlending, new C03716_abx(this)));
        }
        c02587_YR.a(new C02657_Zi(C01883_LC.b("Hide Mob Death Animation", new Object[0]), this.hideMobDeathAnimation), new C02657_Zi(C01883_LC.b("Remove Mob Damage Overlay", new Object[0]), C01883_LC.b("This feature only works in Singeplayer.", new Object[0]), this.hideDamageOverlay), new C02657_Zi(C01883_LC.b("Remove Fire Overlay From Mobs", new Object[0]), this.removeMobFireOverlay));
        C02587_YR c02587_YR2 = c02585_YP.fg(C01883_LC.b("Barriers", new Object[0]));
        Runnable runnable = () -> {
            aUT = null;
            C05125_db.minecraft.Vi();
            C05125_db.minecraft.Vh();
        };
        c02587_YR2.a(new C02657_Zi(C01883_LC.b("Barrier Outlines", new Object[0]), this.barrierOutlines, mutableBoolean -> runnable.run()), new C02659_Zk(C01883_LC.b("Barrier Outline Color", new Object[0]), this.barrierOutlineColor), new C02661_Zm(C01883_LC.b("Barrier Outline Thickness", new Object[0]), this.barrierOutlineThickness, 1.0f, 10.0f, 1.0f));
        c02587_YR2.a(C01883_LC.b("Apply & Reload Barriers", new Object[0]), runnable::run);
        if (C05125_db.getInstance().fr().is1_17AndUp()) {
            c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Remove Frost Effect Overlay", new Object[0]), this.removeFrost)});
        }
        if (C05125_db.getInstance().fr().is1_12AndUp()) {
            c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Hide Totem in Off Hand", new Object[0]), this.hideTotemOffhand)});
            c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Lower Shields", new Object[0]), this.lowerShield, this.refreshSettingsPageCallback())});
            if (this.lowerShield.isTrue()) {
                c02587_YR.a(new C02584_YO[]{new C02661_Zm(C01883_LC.b("Shield Height", new Object[0]), this.shieldHeight, 0.0f, 10.0f, 0.1f)});
            }
        }
        c02587_YR.a(new C02584_YO[]{((C02659_Zk)new C02659_Zk(C01883_LC.b("Trip Wire Color", new Object[0]), C01883_LC.b("Close the GUI for this setting to take effect.", new Object[0]), this.tripWireColor).aow()).aoL(), ((C02659_Zk)new C02659_Zk(C01883_LC.b("XP Orb Color", new Object[0]), this.xpOrbColor).aow()).aoL(), new C02660_Zl(C01883_LC.b("Fishing Line", new Object[0]), C01883_LC.b("Use slider for line width", new Object[0]), this.fishingRodLineWidth, 1.0f, 5.0f, 0.01f).C(this.fishingRodColor).aow(), new C02661_Zm(C01883_LC.b("Water Opacity", new Object[0]), new C03717_aby(this), this.waterOpacity.floatValue(), 0.2f, 1.0f, 0.01f)});
        c02585_YP.a(C02580_YK.ADVANCED).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Custom Fire", new Object[0]), this.customFire, new C03718_abz(this))});
        if (this.customFire.booleanValue() || C05125_db.getInstance().fI().q(C05959_tN.class)) {
            c02585_YP.a(C02580_YK.ADVANCED).a(new C02661_Zm(C01883_LC.b("Fire Height", new Object[0]), this.customFireHeight, 0.0f, 10.0f, 0.1f), new C02661_Zm(C01883_LC.b("Fire Opacity", new Object[0]), this.customFireOpacity, 0.1f, 1.0f, 0.1f));
        }
        c02585_YP.a(C02580_YK.ADVANCED).a(new C02584_YO[]{new C02664_Zp(C01883_LC.b("UI Opacity", new Object[0]), this.transparentUIOpacity, 0.0f, 1.0f, 0.1f).P(this.transparentUI).aow()});
        C06622_a c06622_a = C05125_db.getInstance().getWrapper().getActiveModProfile().getClearWater();
        c02585_YP.a(C02580_YK.ADVANCED).a(new C02584_YO[]{new C02664_Zp(C01883_LC.b("Water Fog", new Object[0]), c06622_a.getOpacity(), 0.0f, 100.0f, 10.0f).P(c06622_a.getEnabled())});
        c02585_YP.fg(C01883_LC.b("Bigger Items", new Object[0])).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Bigger Items", new Object[0]), this.biggerUhcItems, new C03667_abA(this)).aow()});
        if (this.biggerUhcItems.isTrue()) {
            C02587_YR c02587_YR3 = c02585_YP.fg(C01883_LC.b("Bigger Items", new Object[0]));
            c02587_YR3.K(new C01565_FC(this, f2, this.itemEntries, new C03668_abB(this), new C03669_abC(this)));
            c02587_YR3.a(C01883_LC.b("Add Item Scale", new Object[0]), new C03712_abt(this));
        }
        return c02585_YP.r(this);
    }

    @Override
    public void reset() {
        this.customFire.setValue(false);
        this.customFireHeight.setValue(10.0);
        this.customFireOpacity.setValue(0.9);
        this.transparentUI.setValue(false);
        this.transparentUIOpacity.setValue(1.0);
        this.lowerShield.setValue(false);
        this.shieldHeight.setValue(5.0);
        this.hideTotemOffhand.setValue(false);
        this.noPumpkin.setValue(false);
        boolean bl = this.visibleString.booleanValue();
        this.visibleString.setValue(false);
        this.biggerUhcItems.setValue(false);
        this.fishingRodColor.setColor(-16777216);
        this.tripWireColor.setColor(-65536);
        this.xpOrbColor.setColor(-65536);
        this.xpOrbColor.d(C02797_aCO.N03726_a.STATIC);
        this.xpOrbColor.setEnabled(false);
        this.biomeBlending.setValue(false);
        this.fishingRodLineWidth.setValue(1.0);
        this.removeFrost.setValue(false);
        this.waterOpacity.setValue(1.0);
        this.itemEntries.clear();
        this.enableOreOverlays.setValue(false);
        this.removeMobFireOverlay.setValue(false);
        this.hideMobDeathAnimation.setValue(false);
        this.hideDamageOverlay.setValue(false);
        this.barrierOutlines.setValue(false);
        this.barrierOutlineThickness.setValue(4.0);
        this.barrierOutlineColor.setColor(-1073807360);
        this.barrierOutlineColor.e(C02797_aCO.N03726_a.STATIC);
        C05125_db.getInstance().getWrapper().getActiveModProfile().getClearWater().reset();
        super.reset();
        if (bl) {
            this.reloadTextures();
            C05125_db.minecraft.Vh();
        }
    }

    @Override
    public void onEvent(Event event) {
        this.tripWireColor.awr();
        this.xpOrbColor.awr();
    }

    public boolean aqZ() {
        return this.isEnabled() && this.transparentUI.booleanValue();
    }

    public boolean t(C02444_Vh c02444_Vh) {
        C02444_Vh c02444_Vh2 = C05125_db.minecraft.UX().b(C02449_Vm.SHIELD);
        return this.isEnabled() && this.lowerShield.booleanValue() && c02444_Vh.aaG().equals(c02444_Vh2.aaG());
    }

    public float ara() {
        return 0.6f - (this.lowerShield.booleanValue() ? 0.060000002f * this.shieldHeight.floatValue() : 0.0f);
    }

    public boolean arb() {
        return this.isEnabled() && this.hideTotemOffhand.booleanValue();
    }

    public boolean arc() {
        return this.isEnabled() && this.noPumpkin.booleanValue();
    }

    public boolean ard() {
        return this.isEnabled() && this.biggerUhcItems.booleanValue();
    }

    public boolean are() {
        return this.isEnabled() && this.visibleString.booleanValue();
    }

    public float arf() {
        return -0.6f - (this.arm() ? -0.030000001f * this.customFireHeight.floatValue() : -0.3f);
    }

    public float arg() {
        return this.arm() ? this.customFireOpacity.floatValue() : 0.9f;
    }

    public float arh() {
        return this.aqZ() ? this.transparentUIOpacity.floatValue() : 1.0f;
    }

    public boolean ari() {
        return this.isEnabled() && this.removeFrost.isTrue();
    }

    public boolean arj() {
        return this.isEnabled() && this.enableOreOverlays.isTrue();
    }

    public void ark() {
        if (this.aqZ()) {
            C05125_db.iW.aea();
        }
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, this.arh());
    }

    public void arl() {
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.aqZ()) {
            C05125_db.iW.aeb();
        }
    }

    public float u(@NotNull C02444_Vh c02444_Vh) {
        if (!this.ard() || c02444_Vh.isEmpty()) {
            return 0.5f;
        }
        N04802_a n04802_a = this.fq(this.p(c02444_Vh));
        return n04802_a == null || !n04802_a.isEnabled() ? 0.5f : n04802_a.getScale() * (C05125_db.getInstance().fr().is1_12AndUp() ? 2.0f : 1.0f);
    }

    public float v(@NotNull C02444_Vh c02444_Vh) {
        if (!this.ard() || c02444_Vh.isEmpty()) {
            return C05125_db.getInstance().fr() == C02749_aBT.v1_7 ? 0.5f : 1.0f;
        }
        N04802_a n04802_a = this.fq(this.p(c02444_Vh));
        return n04802_a == null || !n04802_a.isEnabled() ? (C05125_db.getInstance().fr() == C02749_aBT.v1_7 ? 0.5f : 1.0f) : n04802_a.getScale() * (C05125_db.getInstance().fr().is1_8AndUp() ? 2.0f : 1.0f);
    }

    private N04802_a fq(String string) {
        for (N04802_a n04802_a : this.itemEntries) {
            if (!n04802_a.aqM().equals(string)) continue;
            return n04802_a;
        }
        return null;
    }

    private String p(C02444_Vh c02444_Vh) {
        String string = c02444_Vh.aaG().replace("minecraft:", "").toLowerCase(Locale.ROOT);
        return this.fo(string);
    }

    private String fo(String string) {
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        if (c02749_aBT.is1_14AndUp()) {
            switch (string) {
                case "enchanted_golden_apple": {
                    string = "golden_apple";
                    break;
                }
                case "oak_planks": 
                case "spruce_planks": 
                case "birch_planks": 
                case "jungle_planks": 
                case "acacia_planks": 
                case "dark_oak_planks": {
                    string = "planks";
                    break;
                }
                case "oak_log": 
                case "spruce_log": 
                case "birch_log": 
                case "jungle_log": 
                case "acacia_log": 
                case "dark_oak_log": {
                    string = "log";
                    break;
                }
                case "splash_potion": {
                    string = "potion";
                }
            }
        } else {
            switch (string) {
                case "splash_potion": {
                    string = "potion";
                    break;
                }
                case "oak_wood": 
                case "spruce_wood": 
                case "birch_wood": 
                case "jungle_wood": 
                case "acacia_wood": 
                case "dark_oak_wood": {
                    string = "log";
                    break;
                }
                case "oak_wood_planks": 
                case "spruce_wood_planks": 
                case "birch_wood_planks": 
                case "jungle_wood_planks": 
                case "acacia_wood_planks": 
                case "dark_oak_wood_planks": {
                    string = "planks";
                    break;
                }
            }
        }
        return string;
    }

    private boolean arm() {
        return this.isEnabled() && this.customFire.booleanValue();
    }

    public C02797_aCO arn() {
        return this.isEnabled() ? this.fishingRodColor : this.blackColor;
    }

    public float aro() {
        return this.isEnabled() ? this.fishingRodLineWidth.floatValue() : 1.0f;
    }

    public MutableDouble arp() {
        return this.fishingRodLineWidth;
    }

    public C02797_aCO arq() {
        return this.tripWireColor;
    }

    public float arr() {
        return this.waterOpacity.floatValue();
    }

    public boolean ars() {
        return C03210_aKD.bEz() && C05125_db.getInstance().fK().q("ofCustomSky", true) != false || this.isEnabled() && this.customSky.getValue() != false;
    }

    public C06966_az art() {
        return this.customSky;
    }

    public boolean aru() {
        return this.isEnabled() && this.biomeBlending.isTrue();
    }

    public boolean arv() {
        return this.isEnabled() && this.removeMobFireOverlay.isTrue();
    }

    public boolean arw() {
        return this.isEnabled() && this.hideMobDeathAnimation.isTrue();
    }

    public boolean arx() {
        return C05125_db.minecraft.Vu() && this.isEnabled() && this.hideDamageOverlay.isTrue();
    }

    public Runnable ary() {
        return new C03713_abu(this);
    }

    public int eh(int n) {
        if (!this.isEnabled()) {
            return n;
        }
        C02797_aCO c02797_aCO = this.xpOrbColor;
        return c02797_aCO.isEnabled() ? C06910_W.c(c02797_aCO.Ay()) : n;
    }

    public int j(int n, float f2) {
        Object object;
        if (this.isEnabled() && ((C02797_aCO)(object = this.xpOrbColor)).isEnabled()) {
            return C06910_W.c(((C02797_aCO)object).Ay());
        }
        if (C05125_db.jU.isActive() && (object = C05125_db.jU.eh(f2)) != null && (Integer)object != -1) {
            int n2 = (Integer)object >> 16 & 0xFF;
            int n3 = (Integer)object >> 8 & 0xFF;
            int n4 = (Integer)object & 0xFF;
            return 0xFF000000 | n2 << 16 | n3 << 8 | n4;
        }
        return n;
    }

    public boolean arz() {
        return this.isEnabled() && this.barrierOutlines.isTrue();
    }

    public BufferedImage arA() {
        int n = 64;
        int n2 = this.barrierOutlineThickness.intValue();
        C02797_aCO c02797_aCO = this.barrierOutlineColor;
        BufferedImage bufferedImage = new BufferedImage(64, 64, 2);
        Graphics graphics = bufferedImage.getGraphics();
        graphics.setColor(new Color(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()));
        graphics.fillRect(0, 0, n2, 64);
        graphics.fillRect(n2, 0, 64 - n2, n2);
        graphics.fillRect(64 - n2, n2, n2, 64 - n2);
        graphics.fillRect(n2, 64 - n2, 64 - n2 * 2, n2);
        graphics.dispose();
        return bufferedImage;
    }

    public static C03710_abr arB() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        if (c02608_Ym == null) {
            return null;
        }
        return c02608_Ym.getPackTweaks();
    }

    static /* synthetic */ C06966_az a(C03710_abr c03710_abr) {
        return c03710_abr.customSky;
    }

    static /* synthetic */ MutableDouble b(C03710_abr c03710_abr) {
        return c03710_abr.waterOpacity;
    }

    static /* synthetic */ MutableBoolean c(C03710_abr c03710_abr) {
        return c03710_abr.biggerUhcItems;
    }

    static /* synthetic */ List d(C03710_abr c03710_abr) {
        return c03710_abr.itemEntries;
    }

    static /* synthetic */ String a(C03710_abr c03710_abr, String string) {
        return c03710_abr.fo(string);
    }

    static /* synthetic */ String a(C03710_abr c03710_abr, C02444_Vh c02444_Vh) {
        return c03710_abr.p(c02444_Vh);
    }

    static /* synthetic */ MutableDouble e(C03710_abr c03710_abr) {
        return c03710_abr.fishingRodLineWidth;
    }

    private static class N04802_a
    implements C03080_aHg {
        @C02746_aBQ
        private float scale = 2.0f;
        @C02746_aBQ
        private String itemKey = "golden_apple";
        @C02746_aBQ
        private boolean enabled;
        private transient boolean subMenuOpen = false;
        private transient boolean confirmingDeletion = false;

        private N04802_a() {
        }

        @Override
        public boolean isEnabled() {
            return this.enabled;
        }

        @Override
        public void setEnabled(boolean bl) {
            this.enabled = bl;
        }

        @Override
        public String apw() {
            StringBuilder stringBuilder = new StringBuilder();
            for (String string : this.itemKey.split("_")) {
                stringBuilder.append(StringUtils.capitalize((String)string)).append(" ");
            }
            return stringBuilder.toString().trim();
        }

        @Override
        public String aqJ() {
            return this.apw();
        }

        @Override
        public String getName() {
            return "PackTweaks-Item-" + this.itemKey;
        }

        @Override
        public void setName(String string) {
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

        public float getScale() {
            return this.scale / 2.0f;
        }

        public void setScale(float f2) {
            this.scale = f2;
        }

        public String aqM() {
            return this.itemKey;
        }

        public void fp(String string) {
            this.itemKey = string;
        }

        /* synthetic */ N04802_a(C03711_abs c03711_abs) {
            this();
        }
    }
}

