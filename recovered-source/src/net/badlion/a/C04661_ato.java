/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02468_WE;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02667_Zs;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04621_atA;
import net.badlion.a.C04622_atB;
import net.badlion.a.C04623_atC;
import net.badlion.a.C04624_atD;
import net.badlion.a.C04625_atE;
import net.badlion.a.C04660_atn;
import net.badlion.a.C04662_atp;
import net.badlion.a.C04663_atq;
import net.badlion.a.C04664_atr;
import net.badlion.a.C04665_ats;
import net.badlion.a.C04666_att;
import net.badlion.a.C04667_atu;
import net.badlion.a.C04668_atv;
import net.badlion.a.C04670_atx;
import net.badlion.a.C04671_aty;
import net.badlion.a.C04672_atz;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05245_fp;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06950_aj;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07042_cq;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07056_h;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04661_ato
extends C06681_bF {
    @C02746_aBQ
    private final transient C06966_az flySpeed = new C06966_az(true);
    @C02746_aBQ
    private boolean sprintingToggle;
    private transient int bYZ = 0;
    private transient boolean bZa;
    private final transient C02474_WK bZb = C05125_db.jd.dY("blc/textures/gui/sprinting.png");
    private final transient C02474_WK bZc = C05125_db.jd.dY("blc/textures/gui/sneaking.png");
    @C02746_aBQ
    private final MutableBoolean useSeparateToggleButtons = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean useSeparateFlySpeedButton = new MutableBoolean(false);
    @C02746_aBQ
    private final C02565_Xw.N03455_a toggleSprintKey = C02565_Xw.N03455_a.KEY_UNKNOWN;
    @C02746_aBQ
    private boolean migratedKeys = false;
    @C02746_aBQ
    private final C05295_gm toggleKeybind = new C05295_gm();
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    private final C05295_gm boostKeybind = new C05295_gm();
    @C02746_aBQ
    private N05935_a toggleSneakRenderMode = N05935_a.CLASSIC;
    @C02746_aBQ
    private String sprintingText = "Sprinting";
    @C02746_aBQ
    private String flyingText = "Flying";
    @C02746_aBQ
    private boolean warned;
    @C02746_aBQ
    private final MutableBoolean indicator = new MutableBoolean(true);
    @C02746_aBQ
    private MutableDouble flyModifier = new MutableDouble(4.0);
    @C02746_aBQ
    private final MutableBoolean flyIndicator = new MutableBoolean(true);
    private final transient C04708_aui aUG = new C04708_aui(this);
    private transient boolean bZd;
    private transient boolean bZe = true;
    private final transient MutableInt stringRenderId = new MutableInt(-1);
    private final transient C05298_gp bYY = new C05298_gp("ToggleSprint");
    private final transient C07049_cx<Boolean> bZf = bl -> {
        boolean bl2;
        boolean bl3 = bl2 = this.indicator.isFalse() && this.flyIndicator.isFalse() && this.getToggleSneak().bcw().isFalse();
        if (bl.booleanValue() && !bl2) {
            if (this.box == null) {
                this.box = this.defaultBox.clone();
                this.box.setIdentifier(this.getBoxId());
            }
            this.getActiveModProfile().registerBox(this.box);
        } else if (bl2) {
            if (this.box instanceof C05362_i) {
                C05307_gy.a((C05362_i)this.box);
            }
            this.getActiveModProfile().unregisterBox(this.box);
        }
    };

    public C04661_ato() {
        super(C01883_LC.cW("ToggleSprint"), C01883_LC.cW("Toggle your sprint and sneak keys"), false, C02618_Yw.POPULAR, C02618_Yw.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991219-ToggleSprint-Mod");
        this.iconDimension = new C06935_aU(128, 128);
        this.h(new C04991_b(C05521_l.BOTTOM_CENTER, 0.6640625f, 0.76666665f, 220.0f, 17.0f, 1920, 1080));
        this.bC(360, 1);
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.forceAddMod = true;
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.toggleKeybind.b(this.toggleSprintKey);
            this.migratedKeys = true;
        }
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("ToggleSprint", new Object[0]), C01883_LC.b("Toggle Sprint Key", new Object[0]), this.toggleKeybind, null));
        c02614_Ys.a(new C05296_gn(C01883_LC.b("ToggleSprint", new Object[0]), C01883_LC.b("Fly Boost Key", new Object[0]), this.boostKeybind, null));
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.KEY_PRESS);
        this.bcF();
        super.init();
    }

    @Override
    public void setEnabled(boolean bl) {
        this.bcF();
        super.setEnabled(bl);
    }

    @Override
    protected boolean bcm() {
        return true;
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, this.getToggleSneak());
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        C02587_YR c02587_YR2 = c02585_YP.a(C02580_YK.COLOR);
        C02587_YR c02587_YR3 = c02585_YP.fg(C01883_LC.b("Keybinds", new Object[0]));
        if (this.ccU == C05284_gb.GRAPHICS) {
            c02587_YR2.a(new C02659_Zk(C01883_LC.b("Background Color", new Object[0]), this.graphicModeSettings.jg()).eA(true), new C02659_Zk(C01883_LC.b("Sprinting Text", new Object[0]), (C02797_aCO)this.graphicModeSettings.ji(), new C04662_atp(this)), !this.getToggleSneak().isEnabled() ? null : new C02659_Zk(C01883_LC.b("Sneaking Text", new Object[0]), (C02797_aCO)this.getToggleSneak().getGraphicModeSettings().ji(), new C04670_atx(this)));
        }
        c02587_YR.a(new C02657_Zi(C01883_LC.b("Enable ToggleSneak", new Object[0]), new MutableBoolean(this.getToggleSneak().isEnabled()), new C04671_aty(this)), new C02654_Zf<N05935_a>(C01883_LC.b("Render Mode", new Object[0]), this.toggleSneakRenderMode, N05935_a.values(), new C04625_atE(this)), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Text Shadow", new Object[0]), this.graphicModeSettings.jp(), new C04663_atq(this)), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.iG(), new C04664_atr(this)), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.graphicModeSettings.jq(), new C04665_ats(this)), new C02667_Zs(C01883_LC.b("Sprinting Text", new Object[0]), this.sprintingText, new C04621_atA(this)).R(this.indicator).O(new C04672_atz(this)), new C02667_Zs(C01883_LC.b("Flying Text", new Object[0]), this.flyingText, new C04623_atC(this)).R(this.flyIndicator).O(new C04622_atB(this)), !this.getToggleSneak().isEnabled() ? null : new C02667_Zs(C01883_LC.b("Sneaking Text", new Object[0]), this.getToggleSneak().bct(), new C04667_atu(this)).R(this.getToggleSneak().bcw()).O(new C04666_att(this)), !this.getToggleSneak().isEnabled() ? null : new C02657_Zi(C01883_LC.b("Inventory Sneak", new Object[0]), C01883_LC.b("Inventory sneaking may be considered an unfair advantage on some servers!", new Object[0]), this.getToggleSneak().bcu(), new C04668_atv(this)), new C02661_Zm(C01883_LC.b("Fly Speed", new Object[0]), C01883_LC.b("This speed is not applied while in spectator, use the vanilla mouse scroll feature to adjust speed while spectator", new Object[0]), new C04624_atD(this), this.flyModifier.floatValue(), 1.0f, 10.0f, 1.0f), new C02657_Zi(C01883_LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo()));
        c02587_YR3.a(new C02665_Zq(C01883_LC.b("Toggle Sprint Keybind", new Object[0]), C01883_LC.b("Uses the keybinds below for toggling sprint", new Object[0]), this.toggleKeybind).Q(this.useSeparateToggleButtons), new C02665_Zq(C01883_LC.b("Fly Boost Keybind", new Object[0]), C01883_LC.b("Fly faster depending on the Fly Boost setting while holding down this key", new Object[0]), this.boostKeybind).Q(this.useSeparateFlySpeedButton), !this.getToggleSneak().isEnabled() ? null : new C02665_Zq(C01883_LC.b("Toggle Sneak Keybind", new Object[0]), C01883_LC.b("Uses the keybinds below for toggling sneak", new Object[0]), this.getToggleSneak().getToggleKeybind()).Q(this.useSeparateToggleButtons));
        super.a(c02585_YP, f2);
        return c02585_YP.r(this);
    }

    @Override
    public void reset() {
        for (N05935_a n05935_a : N05935_a.values()) {
            n05935_a.reset();
        }
        this.toggleSneakRenderMode = N05935_a.CLASSIC;
        this.toggleKeybind.reset();
        this.boostKeybind.reset();
        this.sprintingText = C01883_LC.cW("Sprinting");
        this.flyingText = C01883_LC.cW("Flying");
        this.warned = false;
        this.indicator.setValue(true);
        this.flyIndicator.setValue(true);
        this.useSeparateToggleButtons.setValue(false);
        this.useSeparateFlySpeedButton.setValue(false);
        this.flyModifier = new MutableDouble(4.0);
        this.getToggleSneak().reset();
        super.reset();
        this.bfA();
    }

    @Override
    public C05203_f aDT() {
        if (this.ccU == C05284_gb.TEXT) {
            return super.aDT();
        }
        return this.toggleSneakRenderMode.defaultBox;
    }

    private boolean bcx() {
        return this.bZa;
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        if (event instanceof C05246_fq && this.flySpeed.isTrue()) {
            object = C05125_db.minecraft.UQ();
            if (this.isEnabled()) {
                if (this.flyModifier.doubleValue() > 1.9 && this.bcy()) {
                    this.bZd = true;
                    if (object.YV()) {
                        if ((double)object.Ze() != (double)0.05f * this.flyModifier.doubleValue()) {
                            object.ce((float)((double)0.05f * this.flyModifier.doubleValue()));
                        }
                    } else if (object.Ze() != 0.05f) {
                        object.ce(0.05f);
                    }
                } else if (this.bZd) {
                    this.bZd = false;
                    object.ce(0.05f);
                }
            } else if (this.bZd) {
                this.bZd = false;
                object.ce(0.05f);
            }
        }
        if (!this.isEnabled()) {
            super.onEvent(event);
            return;
        }
        if (event instanceof C05245_fp) {
            object = (C05245_fp)event;
            C02468_WE c02468_WE = C05125_db.minecraft.getGameSettings().agN();
            if (C05125_db.minecraft.UT() == null && !C05125_db.minecraft.UQ().XQ()) {
                if (((C05245_fp)object).isPressed()) {
                    if (((C05245_fp)object).kO() == c02468_WE.getKeyCode()) {
                        if (!this.useSeparateToggleButtons.booleanValue()) {
                            this.sprintingToggle = !this.sprintingToggle;
                        } else if (!this.sprintingToggle) {
                            this.bZa = true;
                            this.bYZ = 0;
                        }
                    } else if (this.useSeparateToggleButtons.booleanValue() && this.toggleKeybind.aa(((C05245_fp)object).kO())) {
                        boolean bl = this.sprintingToggle = !this.sprintingToggle;
                        if (!this.sprintingToggle) {
                            c02468_WE.setPressed(false);
                        }
                    }
                } else if (((C05245_fp)object).kO() == c02468_WE.getKeyCode()) {
                    this.bZa = false;
                    if (this.bcB()) {
                        ((C05245_fp)object).setPressed(true);
                        ((Event)object).setCancelled(true);
                    }
                }
            }
        }
        if (event instanceof C05246_fq) {
            object = C05125_db.minecraft.getGameSettings().agN();
            if (this.bcx() && C05125_db.minecraft.UT() == null) {
                this.bYZ = Math.min(20, ++this.bYZ);
            } else if (!this.bcC()) {
                this.bYZ = 0;
            }
            if (this.bcC()) {
                if (this.bcx()) {
                    this.sprintingToggle = false;
                }
                if (!C05125_db.minecraft.UQ().YS() && !this.bcx()) {
                    this.bYZ = 0;
                }
            }
            if (this.bcB()) {
                object.setPressed(true);
            }
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        if (this.flySpeed.isFalse() && C05125_db.minecraft.UQ() != null) {
            C05125_db.minecraft.UQ().ce(0.05f);
        }
        if (this.getToggleSneak().bcw().isFalse() && this.indicator.isFalse() && this.flyIndicator.isFalse()) {
            return;
        }
        switch (this.ccU) {
            case TEXT: {
                String string;
                if (this.bcq()) {
                    string = this.bZe ? this.bcn() : this.getToggleSneak().bcn();
                } else {
                    string = this.getToggleSneak().bcn();
                    if (string == null) {
                        string = this.bcn();
                    }
                }
                if (string == null) break;
                this.bYY.setValue(string);
                this.a(bl, this.bYY);
                break;
            }
            case GRAPHICS: {
                this.aDZ();
                if (this.bcn() != null) {
                    this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), this.graphicModeSettings.jg());
                }
                if (this.toggleSneakRenderMode.equals((Object)N05935_a.CLASSIC)) {
                    this.bcz();
                } else if (this.toggleSneakRenderMode.equals((Object)N05935_a.ICONS)) {
                    this.bcA();
                }
                this.aEa();
            }
        }
    }

    @Override
    public boolean apI() {
        return this.indicator.isTrue() || this.flyIndicator.isTrue();
    }

    private String bcn() {
        return this.X(this.bcD(), this.bcE());
    }

    private String X(String string, String string2) {
        if ("Sprinting".equals(string)) {
            string = C01883_LC.translate(string, new Object[0]);
        }
        if ("Flying".equals(string2)) {
            string2 = C01883_LC.translate(string2, new Object[0]);
        }
        if (this.bcq()) {
            return C01883_LC.b("[{0} (Toggled)]", string);
        }
        if (C05125_db.minecraft.UQ().YT() && this.flyIndicator.isTrue()) {
            double d2 = this.bcy() && this.flyModifier.doubleValue() > 1.9 ? this.flyModifier.doubleValue() : 1.0;
            return C01883_LC.b("[{0} ({1}x Boost)]", string2, String.valueOf(d2));
        }
        if (this.indicator.isFalse()) {
            return null;
        }
        if (this.bcB()) {
            return C01883_LC.b("[{0} (Toggled)]", string);
        }
        if (this.bcC()) {
            if (C05125_db.minecraft.UQ().YS()) {
                if (this.bcx()) {
                    return C01883_LC.b("[{0} (Key Held)]", string);
                }
                if (C05125_db.minecraft.UT() == null) {
                    return C01883_LC.b("[{0} (Vanilla)]", string);
                }
            }
        } else if (C05125_db.minecraft.UQ().YS()) {
            return C01883_LC.b("[{0} (Vanilla)]", string);
        }
        return null;
    }

    private boolean bcy() {
        C02565_Xw.N03455_a n03455_a = this.useSeparateFlySpeedButton.isTrue() ? this.boostKeybind.mh() : (this.useSeparateToggleButtons.isTrue() ? this.toggleKeybind.mh() : C05125_db.jG.dL(C05125_db.minecraft.getGameSettings().agN().getKeyCode()));
        return C05125_db.jG.k(n03455_a);
    }

    private void bcz() {
        String string;
        boolean bl = true;
        if (this.bcq()) {
            string = this.bZe ? this.bcn() : this.getToggleSneak().bcn();
            bl = !this.bZe;
        } else {
            string = this.getToggleSneak().bcn();
            if (string == null) {
                string = this.bcn();
                bl = false;
            }
        }
        if (string != null) {
            this.a(this.stringRenderId, C06942_ab.mp(string), (C02797_aCO)(bl ? this.getToggleSneak().getGraphicModeSettings().ji() : this.graphicModeSettings.ji()));
        }
    }

    private void bcA() {
        C02474_WK c02474_WK = null;
        C04660_atn c04660_atn = this.getToggleSneak();
        C06950_aj c06950_aj = c04660_atn.getGraphicModeSettings().ji();
        C06950_aj c06950_aj2 = this.graphicModeSettings.ji();
        if (this.bcq()) {
            c02474_WK = this.bZe ? this.bZb : this.bZc;
            this.a(15, new C07042_cq(this.stringRenderId, C06942_ab.mp(C01883_LC.b("[Toggled]", new Object[0])), 0.8f, (C02797_aCO)(this.bZe ? c06950_aj2 : c06950_aj)));
        } else {
            if (c04660_atn.bcp()) {
                this.a(15, new C07042_cq(this.stringRenderId, C06942_ab.mp(C01883_LC.b("[Toggled]", new Object[0])), 0.8f, (C02797_aCO)c06950_aj));
                c02474_WK = this.bZc;
            } else if (c04660_atn.bcs() && C05125_db.minecraft.UQ().lL()) {
                this.a(15, new C07042_cq(this.stringRenderId, C06942_ab.mp(C01883_LC.b("[Held]", new Object[0])), 0.8f, (C02797_aCO)c06950_aj));
                c02474_WK = this.bZc;
            }
            if (c02474_WK == null) {
                if (this.bcB()) {
                    c02474_WK = this.bZb;
                    this.a(15, new C07042_cq(this.stringRenderId, C06942_ab.mp(C01883_LC.b("[Toggled]", new Object[0])), 0.8f, (C02797_aCO)c06950_aj2));
                } else if (this.bcC()) {
                    if (C05125_db.minecraft.UQ().YS()) {
                        if (this.bcx()) {
                            this.a(15, new C07042_cq(this.stringRenderId, C06942_ab.mp(C01883_LC.b("[Held]", new Object[0])), 0.8f, (C02797_aCO)c06950_aj2));
                        } else if (C05125_db.minecraft.UT() == null) {
                            this.a(15, new C07042_cq(this.stringRenderId, C06942_ab.mp(C01883_LC.b("[Vanilla]", new Object[0])), 0.8f, (C02797_aCO)c06950_aj2));
                        }
                        c02474_WK = this.bZb;
                    }
                } else if (C05125_db.minecraft.UQ().YS()) {
                    this.a(15, new C07042_cq(this.stringRenderId, C06942_ab.mp(C01883_LC.b("[Vanilla]", new Object[0])), 0.8f, (C02797_aCO)c06950_aj2));
                    c02474_WK = this.bZb;
                }
            }
        }
        if (c02474_WK != null) {
            C05125_db.iW.adU();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.a(c02474_WK, 24, 2, 48, 48, 1.0);
        }
    }

    private boolean bcB() {
        return this.sprintingToggle;
    }

    private boolean bcq() {
        return C05125_db.getInstance().fD().isOpen() || this.ccO;
    }

    public boolean bcC() {
        return this.bYZ >= 10;
    }

    public String bcD() {
        return this.sprintingText;
    }

    public String bcE() {
        return this.flyingText;
    }

    public void ks(String string) {
        float f2;
        float f3;
        if (this.sprintingText.equals(string)) {
            return;
        }
        this.ccO = true;
        String string2 = this.bYY.getPrefix();
        String string3 = this.textModeSettings.jO().getValue().formatString(string2, this.bcn());
        String string4 = this.textModeSettings.jO().getValue().formatString(string2, this.X(string, this.bcE()));
        if (this.graphicModeSettings.iG().isTrue()) {
            f3 = C05125_db.badlionFontRenderer.a(string3, 10.0f, C07056_h.N08647_a.TITLE);
            f2 = C05125_db.badlionFontRenderer.a(string4, 10.0f, C07056_h.N08647_a.TITLE);
        } else {
            f3 = C05125_db.minecraft.UP().cq(string3);
            f2 = C05125_db.minecraft.UP().cq(string4);
        }
        this.ccO = false;
        double d2 = f2 - f3;
        d2 *= 2.0;
        if (this.box instanceof C05362_i) {
            C05307_gy.a((C05362_i)this.box);
        } else if (this.box == null) {
            this.box = this.aDT().clone();
        }
        this.box.setSize((int)Math.round((double)this.box.getWidth() + d2), this.box.getHeight());
        this.toggleSneakRenderMode.defaultBox.setSize(Math.round(f2 * 2.0f), this.toggleSneakRenderMode.defaultBox.getHeight());
        this.sprintingText = string;
    }

    private void bcF() {
        this.bZd = false;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null) {
            c02374_UQ.ce(0.05f);
        }
    }

    private C04660_atn getToggleSneak() {
        return C05125_db.getInstance().getActiveModProfile().getToggleSneak();
    }

    static /* synthetic */ boolean a(C04661_ato c04661_ato, boolean bl) {
        c04661_ato.bZe = bl;
        return c04661_ato.bZe;
    }

    static /* synthetic */ C04660_atn a(C04661_ato c04661_ato) {
        return c04661_ato.getToggleSneak();
    }

    static /* synthetic */ N05935_a a(C04661_ato c04661_ato, N05935_a n05935_a) {
        c04661_ato.toggleSneakRenderMode = n05935_a;
        return c04661_ato.toggleSneakRenderMode;
    }

    static /* synthetic */ MutableBoolean b(C04661_ato c04661_ato) {
        return c04661_ato.indicator;
    }

    static /* synthetic */ C07049_cx c(C04661_ato c04661_ato) {
        return c04661_ato.bZf;
    }

    static /* synthetic */ String a(C04661_ato c04661_ato, String string) {
        c04661_ato.sprintingText = string;
        return c04661_ato.sprintingText;
    }

    static /* synthetic */ MutableBoolean d(C04661_ato c04661_ato) {
        return c04661_ato.flyIndicator;
    }

    static /* synthetic */ String b(C04661_ato c04661_ato, String string) {
        c04661_ato.flyingText = string;
        return c04661_ato.flyingText;
    }

    static /* synthetic */ boolean e(C04661_ato c04661_ato) {
        return c04661_ato.warned;
    }

    static /* synthetic */ boolean b(C04661_ato c04661_ato, boolean bl) {
        c04661_ato.warned = bl;
        return c04661_ato.warned;
    }

    static /* synthetic */ MutableDouble f(C04661_ato c04661_ato) {
        return c04661_ato.flyModifier;
    }

    private static enum N05935_a {
        CLASSIC(220, 24),
        ICONS(92, 74);

        private final int width;
        private final int height;
        public final C05203_f defaultBox;

        private N05935_a(int n2, int n3) {
            this.width = n2;
            this.height = n3;
            this.defaultBox = new C04991_b(C05521_l.TOP_CENTER, 0.5f, 0.0f, n2, n3, 1920, 1080);
        }

        public void reset() {
            this.defaultBox.setSize(this.width, this.height);
        }
    }
}

