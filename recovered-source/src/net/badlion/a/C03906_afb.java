/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Map;
import java.util.UUID;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C03907_afc;
import net.badlion.a.C03908_afd;
import net.badlion.a.C03909_afe;
import net.badlion.a.C03910_aff;
import net.badlion.a.C03911_afg;
import net.badlion.a.C03912_afh;
import net.badlion.a.C03913_afi;
import net.badlion.a.C03919_afo;
import net.badlion.a.C03963_agf;
import net.badlion.a.C04079_aip;
import net.badlion.a.C04619_asz;
import net.badlion.a.C05125_db;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C03906_afb
extends C02615_Yt {
    private static final C02797_aCO baU = new C02797_aCO(0x40000000);
    @C02746_aBQ
    private final MutableBoolean showInF5 = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean showInF1 = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean textShadow = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean badlionFont = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean badlionUnicode = new MutableBoolean(false);
    @C02746_aBQ
    private final C02797_aCO backgroundColor = new C02797_aCO(0x40000000);
    @C02746_aBQ
    private final C02797_aCO personalTextColor = new C02797_aCO(-1, false);
    @C02746_aBQ
    private final C05295_gm toggleNameTagsKeybind = new C05295_gm();
    @C02746_aBQ
    @C02754_aBY(bpX="3.13")
    private final C05295_gm togglePlayerNameTagsKeybind = new C05295_gm();
    @C02746_aBQ
    private final MutableBoolean nameTagIcons = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean insiderMessages = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean nameTagBorders = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    private final MutableBoolean roundedCorners = new MutableBoolean(false);
    @C02754_aBY(bpX="4.5")
    @C02746_aBQ
    private final C06966_az skillTiers = new C06966_az(false);
    @C02754_aBY(bpX="4.5")
    @C02746_aBQ
    private final MutableBoolean showOwnSkillTier = new MutableBoolean(false);
    @C02754_aBY(bpX="4.5")
    @C02746_aBQ
    private final C02797_aCO skillTierColor = new C02797_aCO(-5592406);
    @C02754_aBY(bpX="4.5")
    @C02746_aBQ
    private final MutableBoolean mcTiersDisplay = new MutableBoolean(false);
    @C02754_aBY(bpX="4.5")
    @C02746_aBQ
    private C03913_afi skillTierGamemode = C03913_afi.DIAPOT;
    @C02754_aBY(bpX="4.5")
    @C02746_aBQ
    private final MutableBoolean autoSkillTierMode = new MutableBoolean(true);
    @C02754_aBY(bpX="4.5")
    @C02746_aBQ
    private final MutableBoolean autoSkillTierModeFallback = new MutableBoolean(true);
    private static final C07049_cx<C02797_aCO> baV = new C03907_afc();
    private transient boolean baW;
    private transient boolean baX;

    public C03906_afb() {
        super(C01883_LC.cW("Name Tags"), C01883_LC.cW("Change how Name Tags are displayed in the world."), true, C02618_Yw.POPULAR, C02618_Yw.VISUAL);
        this.iconDimension = new C06935_aU(94, 122);
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.WORLD_RENDER);
        super.init();
        this.skillTiers.a(false, C01883_LC.b("Temporarily disabled", new Object[0]));
        if (this.backgroundColor.getAlpha() > 0.25f) {
            this.awD();
            this.backgroundColor.d(C02797_aCO.N03726_a.STATIC);
        }
    }

    @Override
    public void reset() {
        this.showInF5.setValue(false);
        this.showInF1.setValue(false);
        this.textShadow.setValue(false);
        this.badlionFont.setValue(false);
        this.badlionUnicode.setValue(false);
        this.backgroundColor.setColor(0x40000000);
        this.backgroundColor.d(C02797_aCO.N03726_a.STATIC);
        this.personalTextColor.setColor(-1);
        this.personalTextColor.setEnabled(false);
        this.personalTextColor.d(C02797_aCO.N03726_a.STATIC);
        this.toggleNameTagsKeybind.reset();
        this.nameTagIcons.setValue(true);
        this.insiderMessages.setValue(true);
        this.nameTagBorders.setValue(true);
        this.baW = false;
        this.togglePlayerNameTagsKeybind.reset();
        this.baX = false;
        this.roundedCorners.setValue(false);
        this.skillTiers.setFalse();
        this.showOwnSkillTier.setFalse();
        this.skillTierColor.setColor(-5592406);
        this.mcTiersDisplay.setFalse();
        this.skillTierGamemode = C03913_afi.DIAPOT;
        this.autoSkillTierMode.setTrue();
        this.autoSkillTierModeFallback.setTrue();
        super.reset();
    }

    @Override
    public void setEnabled(boolean bl) {
        this.baW = false;
        this.baX = false;
        super.setEnabled(bl);
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Name Tags", new Object[0]), C01883_LC.b("Toggle Show Name Tags", new Object[0]), this.toggleNameTagsKeybind, new C03908_afd(this)));
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Name Tags", new Object[0]), C01883_LC.b("Toggle Show Name Tags", new Object[0]), this.togglePlayerNameTagsKeybind, new C03909_afe(this)));
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Show Name Tag in F5", new Object[0]), C01883_LC.b("Turn on/off seeing your own name tag while in 2nd or 3rd person perspective.", new Object[0]), this.showInF5), new C02657_Zi(C01883_LC.b("Show Name Tags in F1", new Object[0]), C01883_LC.b("Turn on/off seeing name tags while the HUD is disabled.", new Object[0]), this.showInF1), new C02657_Zi(C01883_LC.b("Text Shadow", new Object[0]), C01883_LC.b("Turn on/off text shadow for name tags. Enabling this setting may decrease FPS if there are a lot of name tags visible.", new Object[0]), this.textShadow, new C03910_aff(this)), new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.badlionFont, new C03911_afg(this)), new C02665_Zq(C01883_LC.b("Toggle All Name Tags", new Object[0]), C01883_LC.b("Set the keybind to turn on/off visibility for all name tags.", new Object[0]), this.toggleNameTagsKeybind), new C02665_Zq(C01883_LC.b("Toggle Player Name Tags", new Object[0]), C01883_LC.b("Set the keybind to turn on/off visibility for player name tags.", new Object[0]), this.togglePlayerNameTagsKeybind).ff("togglePlayerNameTagsKeybind"), new C02657_Zi(C01883_LC.b("Rounded Corners", new Object[0]), this.roundedCorners)});
        c02585_YP.a(C02580_YK.COLOR).a(new C02668_Zt(C01883_LC.b("Background Color", new Object[0]), C01883_LC.b("Change the background opacity. This can't be greater than the vanilla opacity", new Object[0]), this.backgroundColor, baV).aoL(), new C02668_Zt(C01883_LC.b("Personal Tag Text Color", new Object[0]), C01883_LC.b("Change the text color of your own tag. Note: only you can see this change.", new Object[0]), this.personalTextColor).aoL());
        c02585_YP.a(C02580_YK.COSMETIC).a(new C02657_Zi(C01883_LC.b("Show Name Tag Icons", new Object[0]), C01883_LC.b("Turn on/off insider and B:C user name tag icons.", new Object[0]), this.nameTagIcons), new C02657_Zi(C01883_LC.b("Show Premium Custom Messages", new Object[0]), C01883_LC.b("Turn on/off custom messages that appear above an premium user's name tag.", new Object[0]), this.insiderMessages), new C02657_Zi(C01883_LC.b("Show Name Tag Borders", new Object[0]), C01883_LC.b("Turn on/off insider name tag borders.", new Object[0]), this.nameTagBorders));
        c02585_YP.a(C02580_YK.ADVANCED).a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Badlion Font Unicode", new Object[0]), C01883_LC.b("When using Badlion font with a custom server resource pack, it will replace some characters.", new Object[0]), this.badlionUnicode));
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05228_fY) {
            if (this.backgroundColor.getAlpha() > 0.25f) {
                this.awD();
            }
            this.backgroundColor.awr();
            this.personalTextColor.awr();
        }
    }

    private void awD() {
        int n = this.backgroundColor.brd();
        n = n & 0xFFFFFF | 0x40000000;
        this.backgroundColor.setColor(n);
    }

    public MutableBoolean awE() {
        return this.showInF5;
    }

    public boolean awF() {
        return this.isEnabled() && this.showInF5.booleanValue();
    }

    public MutableBoolean awG() {
        return this.showInF1;
    }

    public boolean awH() {
        return this.isEnabled() && this.showInF1.booleanValue();
    }

    public MutableBoolean jp() {
        return this.textShadow;
    }

    public boolean awI() {
        return this.isEnabled() && this.textShadow.booleanValue();
    }

    public MutableBoolean awJ() {
        return this.badlionFont;
    }

    @C02746_aBQ
    public boolean isBadlionFont() {
        return this.isEnabled() && this.badlionFont.booleanValue();
    }

    public C02797_aCO Ic() {
        return this.isEnabled() ? this.backgroundColor : baU;
    }

    public C02797_aCO awK() {
        return this.personalTextColor;
    }

    public MutableBoolean awL() {
        return this.nameTagIcons;
    }

    public boolean awM() {
        return !this.isEnabled() || this.nameTagIcons.booleanValue();
    }

    public MutableBoolean awN() {
        return this.insiderMessages;
    }

    public boolean awO() {
        return !this.isEnabled() || this.insiderMessages.booleanValue();
    }

    public MutableBoolean awP() {
        return this.nameTagBorders;
    }

    public boolean awQ() {
        return !this.isEnabled() || this.nameTagBorders.booleanValue();
    }

    public boolean awR() {
        return this.isEnabled() && this.roundedCorners.getValue() != false;
    }

    public boolean o(C02367_UJ c02367_UJ) {
        boolean bl = C05125_db.minecraft.getGameSettings().isHideGUI();
        if (c02367_UJ != null && C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().highlightStarredMobs.U(c02367_UJ)) {
            return true;
        }
        if (this.isEnabled()) {
            return this.baW || bl && !this.showInF1.booleanValue() || c02367_UJ != null && this.baX && C04619_asz.aa(c02367_UJ);
        }
        return bl;
    }

    public Pair<String, String> g(C02374_UQ c02374_UQ) {
        C03913_afi c03913_afi;
        if (!this.isEnabled() || !this.skillTiers.isTrue()) {
            return null;
        }
        if (c02374_UQ.WM().equals(C05125_db.minecraft.lT().getPlayerUUID()) && !this.showOwnSkillTier.isTrue()) {
            return null;
        }
        C03913_afi c03913_afi2 = c03913_afi = this.autoSkillTierMode.isTrue() ? this.awS() : this.skillTierGamemode;
        if (c03913_afi == null) {
            return null;
        }
        C03912_afh c03912_afh = C05125_db.getInstance().fH().LV().a(c02374_UQ.WM(), c03913_afi);
        if (c03912_afh != null) {
            String string;
            String string2 = string = this.mcTiersDisplay.isTrue() ? c03912_afh.getMcTiersDisplay() : c03912_afh.getSkillTierDisplay();
            if (this.skillTierColor.isEnabled()) {
                return Pair.of(c03913_afi.getDisplayName() + " | ", string);
            }
            return Pair.of("", string);
        }
        return null;
    }

    private C03913_afi awS() {
        C03255_aKw.N04287_b n04287_b = C05125_db.getInstance().getActiveModProfile().getHypixelDetector().bEc();
        if (n04287_b == null) {
            return this.skillTierGamemode;
        }
        switch (n04287_b.bEl()) {
            case "SKYWARS": {
                return C03913_afi.SKYWARS;
            }
            case "BEDWARS": {
                return C03913_afi.BEDWARS;
            }
        }
        String string = n04287_b.getMode();
        if (string.startsWith("DUELS_SUMO")) {
            return C03913_afi.SUMO;
        }
        if (string.startsWith("DUELS_BRIDGE")) {
            return C03913_afi.BRIDGE;
        }
        if (string.startsWith("DUELS_SW")) {
            return C03913_afi.SKYWARS;
        }
        if (this.autoSkillTierModeFallback.isTrue()) {
            return this.skillTierGamemode;
        }
        return null;
    }

    public C02797_aCO awT() {
        return this.skillTierColor;
    }

    public MutableBoolean awU() {
        return this.badlionUnicode;
    }

    public static String getSelfName() {
        String string = null;
        if (C05125_db.getInstance().fC().ayw()) {
            C04079_aip c04079_aip;
            C03963_agf c03963_agf = C05125_db.getInstance().fC().ayk();
            if (c03963_agf != null && (c04079_aip = c03963_agf.azj()) != null && c04079_aip.getSelfName() != null) {
                string = c04079_aip.getSelfName();
            }
            if (string == null) {
                string = C05125_db.minecraft.lT().getUsername();
            }
        } else {
            string = C05125_db.minecraft.UQ().getName();
        }
        return C02489_WZ.stripColorCodesIncludingInvalid(C03919_afo.nickManager.apply(string));
    }

    public static UUID awV() {
        if (C05125_db.getInstance().fC().ayw()) {
            C04079_aip c04079_aip;
            C03963_agf c03963_agf = C05125_db.getInstance().fC().ayk();
            if (c03963_agf != null && (c04079_aip = c03963_agf.azj()) != null && c04079_aip.awV() != null) {
                return c04079_aip.awV();
            }
            return C05125_db.minecraft.lT().getPlayerUUID();
        }
        return C05125_db.minecraft.UQ().WM();
    }

    public static C03906_afb awW() {
        return C05125_db.getInstance().getActiveModProfile().getNameTags();
    }

    static /* synthetic */ boolean a(C03906_afb c03906_afb, boolean bl) {
        c03906_afb.baW = bl;
        return c03906_afb.baW;
    }

    static /* synthetic */ boolean a(C03906_afb c03906_afb) {
        return c03906_afb.baW;
    }

    static /* synthetic */ boolean b(C03906_afb c03906_afb, boolean bl) {
        c03906_afb.baX = bl;
        return c03906_afb.baX;
    }

    static /* synthetic */ boolean b(C03906_afb c03906_afb) {
        return c03906_afb.baX;
    }
}

