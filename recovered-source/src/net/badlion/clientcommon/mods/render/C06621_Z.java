/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02667_Zs;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04709_auj;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06649_aa;
import net.badlion.clientcommon.mods.render.C06650_ab;
import net.badlion.clientcommon.mods.render.C06651_ac;
import net.badlion.clientcommon.mods.render.C06652_ad;
import net.badlion.clientcommon.mods.render.C06653_ae;
import net.badlion.clientcommon.mods.render.C06654_af;
import net.badlion.clientcommon.mods.render.C06655_ag;
import net.badlion.clientcommon.mods.render.C06657_ai;
import net.badlion.clientcommon.mods.render.C06658_aj;
import net.badlion.clientcommon.mods.render.C06659_ak;
import net.badlion.clientcommon.mods.render.C06660_al;
import net.badlion.clientcommon.mods.render.C06661_am;
import net.badlion.clientcommon.mods.render.C06662_an;
import net.badlion.clientcommon.mods.render.C06663_ao;
import net.badlion.clientcommon.mods.render.C06664_ap;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06784_cz;
import net.badlion.clientcommon.util.C06885_A;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06621_Z
extends C06681_bF {
    @C02746_aBQ
    private C02797_aCO primaryColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO secondaryColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO biomeColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO directionColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO chunksPrimaryColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO chunksColor = new C02797_aCO(-1);
    @C02746_aBQ
    private final C06966_az roundLocation = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az biomeEnabled = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az directionEnabled = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az chunksEnabled = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az hideXYZ = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az hideC = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az hideBiome = new C06966_az(false);
    @C02746_aBQ
    private C04709_auj modOrientation = C04709_auj.VERTICAL;
    @C02746_aBQ
    private final C06966_az textModCustomPrefix = new C06966_az(false);
    @C02746_aBQ
    private String textModX = "X";
    @C02746_aBQ
    private String textModY = "Y";
    @C02746_aBQ
    private String textModZ = "Z";
    @C02746_aBQ
    private String textModF = "F";
    @C02746_aBQ
    private String textModBiome = "Biome";
    @C02746_aBQ
    private String textModChunk = "Chunk";
    @C02746_aBQ
    private final MutableInt textModDecimal = new MutableInt(0);
    @C02746_aBQ
    private final C06966_az textModOneLine = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az textModShowXZ = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az textModShowY = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az textModShowDirection = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az textModShowBiome = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az textModShowChunks = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az biomeColors = new C06966_az(true);
    private final transient MutableInt[] bEK = new MutableInt[34];
    private final transient C04708_aui aUG;
    private transient LinkedList<C05298_gp> caY = new LinkedList();
    private final transient MutableInt[] caZ = new MutableInt[34];
    private transient boolean cba = false;
    private final transient C07049_cx aTR = new C06649_aa(this);

    public C06621_Z() {
        super(C01883_LC.cW("Coordinates"), C01883_LC.cW("Display coordinates and world information"), false, C02618_Yw.POPULAR, C02618_Yw.PVP);
        int n;
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931660-Coordinates-Mod");
        this.iconDimension = new C06935_aU(40, 78);
        this.names.addAll(Arrays.asList("Coords", "xyz", "Location"));
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 173.0f, 99.0f, 1920, 1080));
        for (n = 0; n < this.bEK.length; ++n) {
            this.bEK[n] = new MutableInt(-1);
        }
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.aUG = new C04708_aui(this);
        this.bdX();
        this.bC(160, this.caY.size());
        for (n = 0; n < this.caZ.length; ++n) {
            this.caZ[n] = new MutableInt(-1);
        }
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        super.init();
        this.aTR.update("init");
        this.bdX();
        this.bC(160, this.caY.size());
    }

    @Override
    public void reset() {
        this.primaryColor = new C02797_aCO(-47872);
        this.secondaryColor = new C02797_aCO(-1);
        this.biomeColor = new C02797_aCO(-1);
        this.directionColor = new C02797_aCO(-47872);
        this.chunksPrimaryColor = new C02797_aCO(-47872);
        this.chunksColor = new C02797_aCO(-1);
        this.roundLocation.setTrue();
        this.biomeEnabled.setTrue();
        this.directionEnabled.setTrue();
        this.chunksEnabled.setFalse();
        this.hideXYZ.setFalse();
        this.hideC.setFalse();
        this.hideBiome.setFalse();
        this.modOrientation = C04709_auj.VERTICAL;
        this.textModX = "X";
        this.textModY = "Y";
        this.textModZ = "Z";
        this.textModF = "F";
        this.textModBiome = C01883_LC.cW("Biome");
        this.textModChunk = C01883_LC.cW("Chunk");
        this.textModShowXZ.setTrue();
        this.textModShowY.setTrue();
        this.textModShowDirection.setTrue();
        this.textModShowBiome.setFalse();
        this.textModShowChunks.setFalse();
        this.textModCustomPrefix.setFalse();
        this.biomeColors.setTrue();
        this.textModOneLine.setFalse();
        this.textModDecimal.setValue(0);
        this.selectedRenderMode = C05284_gb.GRAPHICS;
        this.ccU = C05284_gb.GRAPHICS;
        this.setChanged(true);
        this.bal();
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        C02587_YR c02587_YR2 = c02585_YP.a(C02580_YK.COLOR);
        C02587_YR c02587_YR3 = c02585_YP.a(C02580_YK.ADVANCED);
        if (this.ccU == C05284_gb.TEXT) {
            c02587_YR.a(new C02661_Zm(C01883_LC.b("Decimal Count", new Object[0]), new C06657_ai(this), this.textModDecimal.floatValue(), 0.0f, 5.0f, 1.0f), new C02657_Zi(C01883_LC.b("XZ", new Object[0]), this.textModShowXZ, this.aTR), new C02657_Zi(C01883_LC.b("Y", new Object[0]), this.textModShowY, this.aTR), new C02657_Zi(C01883_LC.b("One Line", new Object[0]), this.textModOneLine, new C06658_aj(this)));
            if (this.textModeSettings.jP().getValue().booleanValue()) {
                c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Custom Prefix", new Object[0]), this.textModCustomPrefix, new C06659_ak(this))});
                if (this.textModCustomPrefix.getValue().booleanValue()) {
                    c02587_YR.a(new C02667_Zs(C01883_LC.b("X:", new Object[0]), this.textModX, new C06660_al(this)), new C02667_Zs(C01883_LC.b("Y:", new Object[0]), this.textModY, new C06661_am(this)), new C02667_Zs(C01883_LC.b("Z:", new Object[0]), this.textModZ, new C06662_an(this)), new C02667_Zs(C01883_LC.b("Direction:", new Object[0]), this.textModF, new C06663_ao(this)), new C02667_Zs(C01883_LC.b("Biome:", new Object[0]), this.textModBiome, new C06664_ap(this)), new C02667_Zs(C01883_LC.b("Chunks:", new Object[0]), this.textModChunk, new C06650_ab(this)));
                }
                this.bdX();
            }
            this.ccY = true;
            super.a(c02585_YP, f2);
            c02587_YR3.a(new C02657_Zi(C01883_LC.b("Show Biome", new Object[0]), this.textModShowBiome, this.aTR), new C02657_Zi(C01883_LC.b("Biome Colors", new Object[0]), this.biomeColors, this.aTR), new C02657_Zi(C01883_LC.b("Show Direction", new Object[0]), this.textModShowDirection, this.aTR), new C02657_Zi(C01883_LC.b("Show Chunks", new Object[0]), this.textModShowChunks, this.aTR));
            if (!C05125_db.eX()) {
                c02587_YR3.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.textModeSettings.iG(), new C06651_ac(this))});
                c02587_YR3.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.textModeSettings.jq(), new C06652_ad(this))});
            }
        } else {
            this.ccY = true;
            super.a(c02585_YP, f2);
            c02587_YR2.a(new C02659_Zk(C01883_LC.b("XYZ", new Object[0]), this.primaryColor), new C02659_Zk(C01883_LC.b("Coordinates", new Object[0]), this.secondaryColor));
            c02587_YR3.a(new C02657_Zi(C01883_LC.b("Round Location", new Object[0]), this.roundLocation, this.aTR), new C02657_Zi(C01883_LC.b("Biome", new Object[0]), this.biomeEnabled, this.aTR), new C02657_Zi(C01883_LC.b("Hide Biome Prefix", new Object[0]), this.hideBiome, this.aTR), new C02657_Zi(C01883_LC.b("Vanilla Biome Colors", new Object[0]), this.biomeColors, this.aTR), new C02657_Zi(C01883_LC.b("Direction", new Object[0]), this.directionEnabled, this.aTR), new C02657_Zi(C01883_LC.b("Chunks", new Object[0]), this.chunksEnabled, this.aTR), new C02657_Zi(C01883_LC.b("Hide C (Chunks)", new Object[0]), this.hideC, this.aTR), new C02657_Zi(C01883_LC.b("Hide XYZ", new Object[0]), this.hideXYZ, this.aTR), new C02659_Zk(C01883_LC.b("Custom Biome Color", new Object[0]), this.biomeColor, this.aTR), new C02659_Zk(C01883_LC.b("Direction Color", new Object[0]), this.directionColor, this.aTR), new C02659_Zk(C01883_LC.b("Chunks Main Color", new Object[0]), this.chunksPrimaryColor, this.aTR), new C02659_Zk(C01883_LC.b("Chunks Secondary Color", new Object[0]), this.chunksColor, this.aTR), new C02654_Zf<C04709_auj>(C01883_LC.b("Display Orientation", new Object[0]), this.modOrientation, C04709_auj.values(), new C06653_ae(this)));
            if (!C05125_db.eX()) {
                c02587_YR3.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.iG(), new C06654_af(this))});
                c02587_YR3.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.graphicModeSettings.jq(), new C06655_ag(this))});
            }
        }
        this.biomeColor.init();
        this.directionColor.init();
        this.chunksPrimaryColor.init();
        this.chunksColor.init();
        this.primaryColor.init();
        this.secondaryColor.init();
        return c02585_YP.r(this);
    }

    @Override
    public void bdr() {
        super.bdr();
        this.box.setSize(190.0f, 109.0f);
    }

    private void bdW() {
        C05203_f c05203_f = this.mz();
        float f2 = c05203_f.getWidth();
        float f3 = c05203_f.getHeight();
        switch (this.modOrientation) {
            case HORIZONTAL: {
                double d2 = (double)c05203_f.getWidth() * ((double)this.defaultBox.getWidth() / (double)this.defaultBox.getHeight() / ((double)c05203_f.getWidth() / (double)c05203_f.getHeight()));
                f2 = (int)Math.round(d2);
                break;
            }
            case VERTICAL: {
                double d3 = (double)c05203_f.getHeight() / ((double)this.defaultBox.getWidth() / (double)this.defaultBox.getHeight() / ((double)c05203_f.getWidth() / (double)c05203_f.getHeight()));
                f3 = (int)Math.round(d3);
            }
        }
        if (c05203_f.getWidth() != f2 || c05203_f.getHeight() != f3) {
            if (c05203_f instanceof C05362_i) {
                C05307_gy.a((C05362_i)c05203_f);
                c05203_f = this.mz();
            }
            c05203_f.setSize(f2, f3);
        }
    }

    @Override
    public void onEvent(Event event) {
        block104: {
            boolean bl;
            block106: {
                float f2;
                float f3;
                float f4;
                float f5;
                C01953_MT c01953_MT;
                float f6;
                float f7;
                float f8;
                float f9;
                float f10;
                String string;
                String string2;
                String string3;
                String string4;
                String string5;
                String string6;
                float f11;
                float f12;
                float f13;
                float f14;
                float f15;
                block105: {
                    float f16;
                    String string7;
                    if (!(event instanceof C05206_fC) || !this.isEnabled()) break block104;
                    if (this.cba) {
                        this.cba = false;
                        this.bdW();
                    }
                    this.biomeColor.awr();
                    this.directionColor.awr();
                    this.primaryColor.awr();
                    this.secondaryColor.awr();
                    this.chunksPrimaryColor.awr();
                    this.chunksColor.awr();
                    if (this.ccU == C05284_gb.TEXT) {
                        this.bdY();
                        this.a(this.ccO, this.textModOneLine.getValue() == false, this.caY.toArray(new C05298_gp[0]));
                        super.onEvent(event);
                        return;
                    }
                    f15 = 3.0f;
                    f14 = 1.0f;
                    f13 = 1.0f;
                    int n = 0;
                    if (this.modOrientation == C04709_auj.VERTICAL) {
                        n = 22;
                        if (this.biomeEnabled.isTrue()) {
                            n += 12;
                        }
                        if (this.chunksEnabled.isTrue()) {
                            n += 12;
                        }
                    }
                    f12 = 0.0f;
                    f11 = (8.0f + f15 * 2.0f + (float)n) * 2.0f + f15;
                    if (this.modOrientation == C04709_auj.HORIZONTAL) {
                        f11 -= this.graphicModeSettings.iG().getValue() != false ? 5.0f : 2.0f;
                    }
                    string6 = "";
                    string5 = "";
                    string4 = "";
                    C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
                    if (this.roundLocation.getValue().booleanValue()) {
                        if (C05125_db.getInstance().fD().isOpen()) {
                            string3 = "100";
                            string2 = "70";
                            string = "-100";
                        } else {
                            string3 = String.valueOf((int)c02374_UQ.lO());
                            string2 = String.valueOf((int)c02374_UQ.getMinY());
                            string = String.valueOf((int)c02374_UQ.lQ());
                        }
                    } else if (C05125_db.getInstance().fD().isOpen()) {
                        string3 = "100.5";
                        string2 = "70.2";
                        string = "-100.5";
                    } else {
                        string3 = this.h(c02374_UQ.lO(), 1);
                        string2 = this.h(c02374_UQ.getMinY(), 1);
                        string = this.h(c02374_UQ.lQ(), 1);
                    }
                    string2 = string2 + C05125_db.getInstance().getWrapper().getActiveModProfile().getHeightLimitBlockOverlay().beB();
                    if (this.biomeEnabled.isTrue()) {
                        if (C05125_db.getInstance().fD().isOpen()) {
                            string6 = "Plains";
                            string5 = "plains";
                        } else {
                            string6 = c02374_UQ.kA().R((int)c02374_UQ.lO(), (int)c02374_UQ.lP(), (int)c02374_UQ.lQ());
                            string5 = c02374_UQ.kA().S((int)c02374_UQ.lO(), (int)c02374_UQ.lP(), (int)c02374_UQ.lQ());
                        }
                    }
                    if (this.chunksEnabled.isTrue()) {
                        string4 = C05125_db.getInstance().fD().isOpen() ? "54/10000 (s)" : C05125_db.minecraft.Vn().substring(3);
                    }
                    f10 = 0.0f;
                    f9 = 0.0f;
                    f8 = 0.0f;
                    f7 = 0.0f;
                    boolean bl2 = this.graphicModeSettings.iG().getValue();
                    f6 = 2.0f * (float)this.getScaleY();
                    c01953_MT = C01953_MT.OPEN_SANS_SEMIBOLD;
                    bl = bl2 || !C05125_db.jn.Mm() || this.ccO;
                    f5 = !bl2 ? (float)C05125_db.minecraft.UP().abV() : f6 * 11.0f;
                    if (!bl2) {
                        f4 = C05125_db.minecraft.UP().cq("X: " + string3);
                        f3 = C05125_db.minecraft.UP().cq("Y: " + string2);
                        f2 = C05125_db.minecraft.UP().cq("Z: " + string);
                        if (this.biomeEnabled.isTrue()) {
                            f8 = C05125_db.minecraft.UP().cq(string6);
                            if (this.hideBiome.isFalse()) {
                                f8 += 32.0f;
                            }
                        }
                        if (this.chunksEnabled.isTrue()) {
                            string7 = this.hideC.isTrue() ? "" : "C: ";
                            f7 = C05125_db.minecraft.UP().cq(string7 + string4);
                        }
                        f16 = C05125_db.minecraft.UP().cq(" ");
                    } else {
                        f4 = C05125_db.customFontManager.a(c01953_MT, f5, "X: " + string3) / f6;
                        f3 = C05125_db.customFontManager.a(c01953_MT, f5, "Y: " + string2) / f6;
                        f2 = C05125_db.customFontManager.a(c01953_MT, f5, "Z: " + string) / f6;
                        if (this.biomeEnabled.isTrue()) {
                            f8 = C05125_db.customFontManager.a(c01953_MT, f5, string6) / f6;
                            if (this.hideBiome.isFalse()) {
                                f8 += C05125_db.customFontManager.a(c01953_MT, f5, "Biome: ") / f6;
                            }
                        }
                        if (this.chunksEnabled.isTrue()) {
                            string7 = this.hideC.isTrue() ? "" : "C: ";
                            f7 = C05125_db.customFontManager.a(c01953_MT, f5, string7 + string4) / f6;
                        }
                        f16 = C05125_db.customFontManager.a(c01953_MT, f5, " ") / f6;
                    }
                    if (this.modOrientation.equals((Object)C04709_auj.VERTICAL)) {
                        f10 = Math.max(f4, Math.max(f3, Math.max(f2, Math.max(f8, f7))));
                    } else {
                        int n2 = 2;
                        if (this.biomeEnabled.isTrue()) {
                            f10 += f8;
                            n2 += 3;
                        }
                        if (this.chunksEnabled.isTrue()) {
                            f10 += f7;
                            n2 += 3;
                        }
                        f10 += f4 + f3 + f2 + f16 * (float)n2;
                    }
                    if (this.directionEnabled.isTrue() && !this.modOrientation.equals((Object)C04709_auj.VERTICAL)) {
                        f10 += 32.0f;
                    }
                    if (this.hideXYZ.isTrue() && this.modOrientation.equals((Object)C04709_auj.HORIZONTAL)) {
                        f10 = bl2 ? (f10 -= 17.0f) : (f10 -= 17.0f);
                    }
                    if (this.chunksEnabled.isTrue() && this.hideC.isTrue() && this.modOrientation.equals((Object)C04709_auj.HORIZONTAL)) {
                        f10 = bl2 ? (f10 -= 6.0f) : (f10 -= 7.0f);
                    }
                    if (bl2) break block105;
                    if (this.modOrientation.equals((Object)C04709_auj.VERTICAL)) {
                        f9 = Math.max(f4, Math.max(f3, Math.max(f2, 30.0f)));
                        if (this.directionEnabled.isTrue()) {
                            f9 += 45.0f;
                            if (this.chunksEnabled.isTrue() && this.biomeEnabled.isTrue()) {
                                if (f7 > f8) {
                                    if (f7 > f9) {
                                        f9 = f7;
                                    }
                                } else if (f8 > f9) {
                                    f9 = f8;
                                }
                            } else if (this.chunksEnabled.isTrue()) {
                                if (f7 > f9) {
                                    f9 = f7;
                                }
                            } else if (this.biomeEnabled.isTrue() && f8 > f9) {
                                f9 = f8;
                            }
                        }
                        f10 = Math.max(f9, f10);
                    }
                    float f17 = f12 + Math.max((float)this.ayh(), (f10 + f15 * 2.0f) * 2.0f);
                    this.c((int)f17, (int)f11, bl);
                    this.aUG.c(0.0f, 0.0f, (int)f17, (int)f11, this.graphicModeSettings.jg());
                    int n3 = 0;
                    f14 = (float)((int)((double)f14 / this.getScaleX())) + f15;
                    f13 = (float)((int)((double)f13 / this.getScaleY())) + f15;
                    switch (this.modOrientation) {
                        case VERTICAL: {
                            int n4;
                            int n5 = (int)f13;
                            int n6 = 0;
                            int n7 = 0;
                            int n8 = 0;
                            if (this.hideXYZ.isFalse()) {
                                n6 = C05125_db.minecraft.UP().cq("X: ");
                                this.a(this.caZ[n3++], f14, (float)n5, "X: ", this.primaryColor);
                            }
                            int n9 = n5;
                            this.a(this.caZ[n3++], (float)(n6 + 2), (float)n5, string3, this.secondaryColor);
                            int n10 = n5 += 12;
                            if (this.hideXYZ.isFalse()) {
                                n7 = C05125_db.minecraft.UP().cq("Y: ");
                                this.a(this.caZ[n3++], f14, (float)n5, "Y: ", this.primaryColor);
                            }
                            this.a(this.caZ[n3++], (float)(n7 + 2), (float)n5, string2, this.secondaryColor);
                            int n11 = n5 += 12;
                            if (this.hideXYZ.isFalse()) {
                                n8 = C05125_db.minecraft.UP().cq("Z: ");
                                this.a(this.caZ[n3++], f14, (float)n5, "Z: ", this.primaryColor);
                            }
                            this.a(this.caZ[n3++], (float)(n8 + 2), (float)n5, string, this.secondaryColor);
                            if (this.biomeEnabled.isTrue()) {
                                n5 += 12;
                                n4 = 0;
                                if (this.hideBiome.isFalse()) {
                                    this.a(this.caZ[n3++], f14, (float)n5, "Biome: ", this.biomeColor);
                                    n4 = C05125_db.minecraft.UP().cq("Biome: ");
                                }
                                if (this.biomeColors.isTrue()) {
                                    C02489_WZ c02489_WZ = C06885_A.mm(string5);
                                    if (c02489_WZ == null) {
                                        this.a(this.caZ[n3++], f14 + (float)n4, (float)n5, string6, this.biomeColor);
                                    } else {
                                        this.a(this.caZ[n3++], f14 + (float)n4, (float)n5, string6, c02489_WZ.getModColor());
                                    }
                                } else {
                                    this.a(this.caZ[n3++], f14 + (float)n4, (float)n5, string6, this.biomeColor);
                                }
                            }
                            if (this.chunksEnabled.isTrue()) {
                                n5 += 12;
                                n4 = 0;
                                if (this.hideC.isFalse()) {
                                    n4 = C05125_db.minecraft.UP().cq("C: ");
                                    this.a(this.caZ[n3++], f14, (float)n5, "C: ", this.chunksPrimaryColor);
                                }
                                this.a(this.caZ[n3++], f14 + (float)n4, (float)n5, string4, this.chunksColor);
                            }
                            if (!this.directionEnabled.isTrue()) break;
                            C06784_cz.N08320_a n08320_a = C06784_cz.N08320_a.values()[C02524_XH.w((double)(C05125_db.minecraft.UQ().WK() * 4.0f / 180.0f) + 0.5) & 7];
                            this.a(this.caZ[n3++], f9 - 8.0f, (float)n10, n08320_a.name(), this.directionColor);
                            if (!n08320_a.first.isEmpty()) {
                                this.a(this.caZ[n3++], f9 - 8.0f, (float)n9, n08320_a.first, this.directionColor);
                            }
                            if (!n08320_a.second.isEmpty()) {
                                this.a(this.caZ[n3++], f9 - 8.0f, (float)n11, n08320_a.second, this.directionColor);
                                break;
                            }
                            break block106;
                        }
                        case HORIZONTAL: {
                            Enum enum_;
                            String string8 = this.hideXYZ.isTrue() ? "(" : "X:";
                            String string9 = this.hideXYZ.isTrue() ? ", " : "Y:";
                            String string10 = this.hideXYZ.isTrue() ? ", " : "Z:";
                            StringBuilder stringBuilder = new StringBuilder();
                            this.a(this.caZ[n3++], f14, f13, string8, this.primaryColor);
                            stringBuilder.append(string8);
                            String string11 = this.hideXYZ.isFalse() ? " " + string3 : string3;
                            this.a(this.caZ[n3++], f14 + (float)C05125_db.minecraft.UP().cq(stringBuilder.toString()), f13, string11, this.secondaryColor);
                            stringBuilder.append(string11);
                            string11 = this.hideXYZ.isFalse() ? " " + string9 : string9;
                            this.a(this.caZ[n3++], f14 + (float)C05125_db.minecraft.UP().cq(stringBuilder.toString()), f13, string11, this.primaryColor);
                            stringBuilder.append(string11);
                            string11 = this.hideXYZ.isFalse() ? " " + string2 : string2;
                            this.a(this.caZ[n3++], f14 + (float)C05125_db.minecraft.UP().cq(stringBuilder.toString()), f13, string11, this.secondaryColor);
                            stringBuilder.append(string11);
                            string11 = this.hideXYZ.isFalse() ? " " + string10 : string10;
                            this.a(this.caZ[n3++], f14 + (float)C05125_db.minecraft.UP().cq(stringBuilder.toString()), f13, string11, this.primaryColor);
                            stringBuilder.append(string11);
                            string11 = this.hideXYZ.isFalse() ? " " + string : string;
                            this.a(this.caZ[n3++], f14 + (float)C05125_db.minecraft.UP().cq(stringBuilder.toString()), f13, string11, this.secondaryColor);
                            stringBuilder.append(string11);
                            if (this.hideXYZ.isTrue()) {
                                this.a(this.caZ[n3++], f14 + (float)C05125_db.minecraft.UP().cq(stringBuilder.toString()), f13, ")", this.primaryColor);
                                stringBuilder.append(")");
                            }
                            if (this.biomeEnabled.isTrue()) {
                                stringBuilder.append("  ");
                                if (this.hideBiome.isFalse()) {
                                    this.a(this.caZ[n3++], f14 + (float)C05125_db.minecraft.UP().cq(stringBuilder.toString()), f13, "Biome: ", this.biomeColor);
                                    stringBuilder.append("Biome: ");
                                }
                                if (this.biomeColors.isTrue()) {
                                    enum_ = C06885_A.mm(string5);
                                    if (enum_ == null) {
                                        this.a(this.caZ[n3++], f14 + (float)C05125_db.minecraft.UP().cq(stringBuilder.toString()), f13, string6, this.biomeColor);
                                    } else {
                                        this.a(this.caZ[n3++], f14 + (float)C05125_db.minecraft.UP().cq(stringBuilder.toString()), f13, string6, ((C02489_WZ)enum_).getModColor());
                                    }
                                } else {
                                    this.a(this.caZ[n3++], f14 + (float)C05125_db.minecraft.UP().cq(stringBuilder.toString()), f13, string6, this.biomeColor);
                                }
                                stringBuilder.append(string6);
                            }
                            if (this.chunksEnabled.isTrue()) {
                                stringBuilder.append("  ");
                                if (this.hideC.isFalse()) {
                                    string11 = "C: ";
                                    this.a(this.caZ[n3++], f14 + (float)C05125_db.minecraft.UP().cq(stringBuilder.toString()), f13, string11, this.chunksPrimaryColor);
                                    stringBuilder.append(string11);
                                }
                                string11 = string4;
                                this.a(this.caZ[n3++], f14 + (float)C05125_db.minecraft.UP().cq(stringBuilder.toString()), f13, string11, this.chunksColor);
                                stringBuilder.append(string11);
                            }
                            if (!this.directionEnabled.isTrue()) break;
                            enum_ = C06784_cz.N08320_a.values()[C02524_XH.w((double)(C05125_db.minecraft.UQ().WK() * 4.0f / 180.0f) + 0.5) & 7];
                            this.a(this.caZ[n3++], f10 - 10.0f, f13, enum_.name(), this.directionColor);
                            int n12 = 24;
                            if (!((C06784_cz.N08320_a)enum_).first.isEmpty()) {
                                this.a(this.caZ[n3++], f10 - (float)n12, f13 - 4.0f, ((C06784_cz.N08320_a)enum_).first, this.directionColor);
                            }
                            if (((C06784_cz.N08320_a)enum_).second.isEmpty()) break;
                            this.a(this.caZ[n3++], f10 - (float)n12, f13 + 3.0f, ((C06784_cz.N08320_a)enum_).second, this.directionColor);
                        }
                    }
                    break block106;
                }
                if (this.modOrientation.equals((Object)C04709_auj.VERTICAL)) {
                    f9 = Math.max(f4, Math.max(f3, Math.max(f2, 36.0f)));
                    if (this.directionEnabled.isTrue()) {
                        f9 += 45.0f;
                        if (this.chunksEnabled.isTrue() && this.biomeEnabled.isTrue()) {
                            if (f7 > f8) {
                                if (f7 > f9) {
                                    f9 = f7;
                                }
                            } else if (f8 > f9) {
                                f9 = f8;
                            }
                        } else if (this.chunksEnabled.isTrue()) {
                            if (f7 > f9) {
                                f9 = f7;
                            }
                        } else if (this.biomeEnabled.isTrue() && f8 > f9) {
                            f9 = f8;
                        }
                        if (this.roundLocation.isFalse()) {
                            f9 += 2.0f;
                        }
                    }
                    f10 = Math.max(f9, f10);
                }
                float f18 = f12 + Math.max((float)this.ayh(), (f10 + f15 * 2.0f) * 2.0f);
                this.bn((int)f18, (int)f11);
                this.aUG.c(0.0f, 0.0f, (int)f18, (int)f11, this.graphicModeSettings.jg());
                f14 = f15;
                f13 = f15 - 2.0f;
                switch (this.modOrientation) {
                    case VERTICAL: {
                        float f19 = f13;
                        boolean bl3 = this.hideXYZ.isFalse();
                        this.a(null, f14, f19, bl3 ? "X:" : "", this.primaryColor);
                        float f20 = f19 += 12.0f;
                        this.a(null, f14, f19, bl3 ? "Y:" : "", this.primaryColor);
                        float f21 = f19 += 12.0f;
                        this.a(null, f14, f19, bl3 ? "Z:" : "", this.primaryColor);
                        f19 = f13;
                        float f22 = C05125_db.customFontManager.a(c01953_MT, f5, bl3 ? "X: " : "") / f6;
                        this.a(null, f14 + f22, f19, string3, this.secondaryColor);
                        float f23 = C05125_db.customFontManager.a(c01953_MT, f5, bl3 ? "Y: " : "") / f6;
                        this.a(null, f14 + f23, f19 += 12.0f, string2, this.secondaryColor);
                        float f24 = C05125_db.customFontManager.a(c01953_MT, f5, bl3 ? "Z: " : "") / f6;
                        this.a(null, f14 + f24, f19 += 12.0f, string, this.secondaryColor);
                        if (this.biomeEnabled.isTrue()) {
                            f19 += 12.0f;
                            float f25 = 0.0f;
                            if (this.hideBiome.isFalse()) {
                                f25 = this.a(null, f14, f19, "Biome: ", this.biomeColor);
                            }
                            boolean bl4 = this.biomeColors.isFalse();
                            if (this.biomeColors.isTrue()) {
                                C02489_WZ c02489_WZ = C06885_A.mm(string5);
                                if (c02489_WZ == null) {
                                    bl4 = true;
                                } else {
                                    this.a(null, f14 + f25, f19, (Object)((Object)c02489_WZ) + string6, this.biomeColor);
                                }
                            }
                            if (bl4) {
                                this.a(null, f14 + f25, f19, string6, this.biomeColor);
                            }
                        }
                        if (this.chunksEnabled.isTrue()) {
                            boolean bl5 = this.hideC.isFalse();
                            float f26 = this.a(null, f14, f19 += 12.0f, bl5 ? "C: " : "", this.chunksPrimaryColor);
                            this.a(null, f14 + f26, f19, string4, this.chunksColor);
                        }
                        if (!this.directionEnabled.isTrue()) break;
                        C06784_cz.N08320_a n08320_a = C06784_cz.N08320_a.values()[C02524_XH.w((double)(C05125_db.minecraft.UQ().WK() * 4.0f / 180.0f) + 0.5) & 7];
                        this.a(null, f9 - 13.0f, f20, n08320_a.name(), this.directionColor);
                        if (!n08320_a.first.isEmpty()) {
                            this.a(null, f9 - 13.0f, f13, n08320_a.first, this.directionColor);
                        }
                        if (n08320_a.second.isEmpty()) break;
                        this.a(null, f9 - 13.0f, f21, n08320_a.second, this.directionColor);
                        break;
                    }
                    case HORIZONTAL: {
                        String string12 = this.hideXYZ.isFalse() ? "X:" : "(";
                        String string13 = this.hideXYZ.isFalse() ? "Y:" : ", ";
                        String string14 = this.hideXYZ.isFalse() ? "Z:" : ", ";
                        float f27 = this.a(null, f14, f13, string12, this.primaryColor);
                        String string15 = this.hideXYZ.isFalse() ? " " + string3 : string3;
                        f27 += this.a(null, f14 + f27, f13, string15, this.secondaryColor);
                        string15 = this.hideXYZ.isFalse() ? " " + string13 : string13;
                        f27 += this.a(null, f14 + f27, f13, string15, this.primaryColor);
                        string15 = this.hideXYZ.isFalse() ? " " + string2 : string2;
                        f27 += this.a(null, f14 + f27, f13, string15, this.secondaryColor);
                        string15 = this.hideXYZ.isFalse() ? " " + string14 : string14;
                        f27 += this.a(null, f14 + f27, f13, string15, this.primaryColor);
                        string15 = this.hideXYZ.isFalse() ? " " + string : string;
                        f27 += this.a(null, f14 + f27, f13, string15, this.secondaryColor);
                        if (this.hideXYZ.isTrue()) {
                            f27 += this.a(null, f14 + f27, f13, ")", this.primaryColor);
                        }
                        if (this.biomeEnabled.isTrue()) {
                            f27 = this.hideBiome.isFalse() ? (f27 += this.a(null, f14 + f27, f13, "   Biome: ", this.biomeColor)) : (f27 += this.a(null, f14 + f27, f13, "   ", this.biomeColor));
                            boolean bl6 = this.biomeColors.isFalse();
                            if (this.biomeColors.isTrue()) {
                                C02489_WZ c02489_WZ = C06885_A.mm(string5);
                                if (c02489_WZ == null) {
                                    bl6 = true;
                                } else {
                                    f27 += this.a(null, f14 + f27, f13, (Object)((Object)c02489_WZ) + string6, this.biomeColor);
                                }
                            }
                            if (bl6) {
                                f27 += this.a(null, f14 + f27, f13, string6, this.biomeColor);
                            }
                        }
                        if (this.chunksEnabled.isTrue()) {
                            if (this.hideC.isFalse()) {
                                string15 = "   C: ";
                                f27 += this.a(null, f14 + f27, f13, string15, this.chunksPrimaryColor);
                            }
                            string15 = (this.hideC.isTrue() ? "   " : "") + string4;
                            this.a(null, f14 + f27, f13, string15, this.chunksColor);
                        }
                        if (!this.directionEnabled.isTrue()) break;
                        C06784_cz.N08320_a n08320_a = C06784_cz.N08320_a.values()[C02524_XH.w((double)(C05125_db.minecraft.UQ().WK() * 4.0f / 180.0f) + 0.5) & 7];
                        float f28 = (n08320_a.name().length() == 1 ? f10 - 5.0f : f10 - 10.0f) - C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, this.getGraphicModeSettings().js().getValue().floatValue() * 2.0f * (float)this.getScaleY(), n08320_a.name());
                        this.a(null, f28, f13, n08320_a.name(), this.directionColor);
                        if (!n08320_a.first.isEmpty()) {
                            this.a(null, f10 - 23.0f + (float)StringUtils.countMatches((CharSequence)n08320_a.first, (CharSequence)"-"), f13 - 3.0f, n08320_a.first, this.directionColor);
                        }
                        if (n08320_a.second.isEmpty()) break;
                        this.a(null, f10 - 23.0f + (float)StringUtils.countMatches((CharSequence)n08320_a.second, (CharSequence)"-"), f13 + 3.0f, n08320_a.second, this.directionColor);
                    }
                }
            }
            this.fe(bl);
        }
        super.onEvent(event);
    }

    @Override
    public void aSy() {
        this.modOrientation = C04709_auj.VERTICAL;
        this.textModOneLine.setFalse();
        this.aTR.update(null);
    }

    private void bal() {
        int n;
        int n2;
        if (this.modOrientation == C04709_auj.VERTICAL) {
            n2 = 83;
            if (this.roundLocation.isFalse()) {
                n2 += 15;
            }
            if (this.chunksEnabled.isTrue()) {
                n2 += 85;
            }
            if (this.biomeEnabled.isTrue() && this.chunksEnabled.isFalse() && this.hideBiome.isFalse()) {
                n2 += 55;
                if (this.directionEnabled.isTrue()) {
                    n2 += 15;
                }
            }
            if (this.directionEnabled.isTrue()) {
                n2 = n2 < 100 ? (n2 += 90) : (n2 += 20);
            }
        } else {
            n2 = 265;
            if (this.roundLocation.isTrue()) {
                n2 = this.graphicModeSettings.iG().isTrue() ? (n2 -= 55) : (n2 -= 55);
            }
            if (this.biomeEnabled.isTrue()) {
                n2 = this.graphicModeSettings.iG().isTrue() ? (n2 += 162) : (n2 += 142);
                if (this.hideBiome.getValue().booleanValue()) {
                    n2 -= 60;
                }
            }
            if (this.chunksEnabled.isTrue()) {
                n2 = this.graphicModeSettings.iG().isTrue() ? (n2 += 174) : (n2 += 185);
            }
            if (this.directionEnabled.isTrue()) {
                n2 += 67;
            }
            if (this.hideXYZ.isTrue()) {
                n2 = this.graphicModeSettings.iG().isTrue() ? (n2 -= 34) : (n2 -= 46);
            }
        }
        if (this.modOrientation.equals((Object)C04709_auj.VERTICAL)) {
            n = 76;
            if (this.biomeEnabled.isTrue()) {
                n += 23;
            }
            if (this.chunksEnabled.isTrue()) {
                n += 23;
            }
        } else {
            n = 32;
        }
        this.defaultBox.setSize(n2, n);
        int n3 = 2;
        int n4 = 5;
        int n5 = this.modOrientation == C04709_auj.VERTICAL ? this.caY.size() : 1;
        int n6 = C05125_db.minecraft.UP().abV() * n3 * n5 + n4 * n5;
        this.ccW.setSize(n2, n6);
    }

    private void bdX() {
        LinkedList<C05298_gp> linkedList = new LinkedList<C05298_gp>();
        boolean bl = this.textModeSettings.jP().getValue();
        boolean bl2 = this.textModCustomPrefix.getValue();
        if (this.textModShowXZ.getValue().booleanValue()) {
            linkedList.add(new C05298_gp(bl ? (bl2 ? this.textModX : "X") : null));
        }
        if (this.textModShowY.getValue().booleanValue()) {
            linkedList.add(new C05298_gp(bl ? (bl2 ? this.textModY : "Y") : null));
        }
        if (this.textModShowXZ.getValue().booleanValue()) {
            linkedList.add(new C05298_gp(bl ? (bl2 ? this.textModZ : "Z") : null));
        }
        if (this.textModShowDirection.getValue().booleanValue()) {
            linkedList.add(new C05298_gp(bl ? (bl2 ? this.textModF : "F") : null));
        }
        if (this.textModShowBiome.getValue().booleanValue()) {
            linkedList.add(new C05298_gp(bl ? (bl2 ? C01883_LC.translate(this.textModBiome, new Object[0]) : C01883_LC.b("Biome", new Object[0])) : null));
        }
        if (this.textModShowChunks.getValue().booleanValue()) {
            linkedList.add(new C05298_gp(bl ? (bl2 ? C01883_LC.translate(this.textModChunk, new Object[0]) : C01883_LC.b("Chunk", new Object[0])) : null));
        }
        this.caY = linkedList;
    }

    private void bdY() {
        CharSequence charSequence;
        Object object;
        if (this.caY.size() == 0) {
            this.bdX();
        }
        Iterator iterator = this.caY.iterator();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        boolean bl = this.textModShowXZ.getValue();
        if (bl) {
            object = this.h(c02374_UQ.lO(), this.textModDecimal.getValue());
            if (this.ccO || C05125_db.getInstance().fD().isOpen()) {
                object = this.roundLocation.getValue() != false ? "100" : "100.5";
            }
            ((C05298_gp)iterator.next()).setValue((String)object);
        }
        if (this.textModShowY.getValue().booleanValue()) {
            object = this.h(c02374_UQ.getMinY(), this.textModDecimal.getValue());
            if (this.ccO || C05125_db.getInstance().fD().isOpen()) {
                object = this.roundLocation.getValue() != false ? "70" : "70.2";
            }
            ((C05298_gp)iterator.next()).setValue((String)object + C05125_db.getInstance().getWrapper().getActiveModProfile().getHeightLimitBlockOverlay().beB());
        }
        if (bl) {
            object = this.h(c02374_UQ.lQ(), this.textModDecimal.getValue());
            if (this.ccO || C05125_db.getInstance().fD().isOpen()) {
                object = this.roundLocation.getValue() != false ? "-100" : "-100.5";
            }
            ((C05298_gp)iterator.next()).setValue((String)object);
        }
        try {
            if (this.textModShowDirection.getValue().booleanValue()) {
                object = C06784_cz.N08320_a.values()[C02524_XH.w((double)(C05125_db.minecraft.UQ().WK() * 4.0f / 180.0f) + 0.5) & 7];
                if (this.ccO || C05125_db.getInstance().fD().isOpen()) {
                    object = C06784_cz.N08320_a.SW;
                }
                charSequence = new StringBuilder(((Enum)object).name());
                for (int i = 0; i < 3 - ((Enum)object).name().length(); ++i) {
                    ((StringBuilder)charSequence).append(" ");
                }
                ((StringBuilder)charSequence).append('(');
                if (!((C06784_cz.N08320_a)((Object)object)).first.isEmpty()) {
                    ((StringBuilder)charSequence).append('X').append(((C06784_cz.N08320_a)((Object)object)).first);
                    if (!((C06784_cz.N08320_a)((Object)object)).second.isEmpty()) {
                        ((StringBuilder)charSequence).append("  ");
                    }
                }
                if (!((C06784_cz.N08320_a)((Object)object)).second.isEmpty()) {
                    ((StringBuilder)charSequence).append('Z').append(((C06784_cz.N08320_a)((Object)object)).second);
                }
                ((C05298_gp)iterator.next()).setValue(((StringBuilder)charSequence).append(')').toString());
            }
        }
        catch (Exception exception) {
            System.out.println("Coords crashed");
        }
        if (this.textModShowBiome.getValue().booleanValue()) {
            C02489_WZ c02489_WZ;
            if (C05125_db.getInstance().fD().isOpen()) {
                object = "Plains";
                charSequence = "plains";
            } else {
                object = C05125_db.minecraft.kA().R((int)c02374_UQ.lO(), (int)c02374_UQ.getMinY(), (int)c02374_UQ.lQ());
                charSequence = C05125_db.minecraft.kA().S((int)c02374_UQ.lO(), (int)c02374_UQ.getMinY(), (int)c02374_UQ.lQ());
            }
            if (this.biomeColors.isTrue() && (c02489_WZ = C06885_A.mm((String)charSequence)) != null) {
                object = (Object)((Object)c02489_WZ) + (String)object;
            }
            ((C05298_gp)iterator.next()).setValue((String)object);
        }
        if (this.textModShowChunks.getValue().booleanValue()) {
            object = C05125_db.minecraft.Vn().substring(3);
            ((C05298_gp)iterator.next()).setValue((String)object);
        }
    }

    private String h(double d2, int n) {
        return String.format(Locale.ROOT, "%." + n + "f", d2);
    }

    static /* synthetic */ void a(C06621_Z c06621_Z) {
        c06621_Z.bdX();
    }

    static /* synthetic */ void b(C06621_Z c06621_Z) {
        c06621_Z.bal();
    }

    static /* synthetic */ boolean a(C06621_Z c06621_Z, boolean bl) {
        c06621_Z.cba = bl;
        return c06621_Z.cba;
    }

    static /* synthetic */ void c(C06621_Z c06621_Z) {
        c06621_Z.bdW();
    }

    static /* synthetic */ MutableInt d(C06621_Z c06621_Z) {
        return c06621_Z.textModDecimal;
    }

    static /* synthetic */ C07049_cx e(C06621_Z c06621_Z) {
        return c06621_Z.aTR;
    }

    static /* synthetic */ C04709_auj a(C06621_Z c06621_Z, C04709_auj c04709_auj) {
        c06621_Z.modOrientation = c04709_auj;
        return c06621_Z.modOrientation;
    }

    static /* synthetic */ String a(C06621_Z c06621_Z, String string) {
        c06621_Z.textModX = string;
        return c06621_Z.textModX;
    }

    static /* synthetic */ String b(C06621_Z c06621_Z, String string) {
        c06621_Z.textModY = string;
        return c06621_Z.textModY;
    }

    static /* synthetic */ String c(C06621_Z c06621_Z, String string) {
        c06621_Z.textModZ = string;
        return c06621_Z.textModZ;
    }

    static /* synthetic */ String d(C06621_Z c06621_Z, String string) {
        c06621_Z.textModF = string;
        return c06621_Z.textModF;
    }

    static /* synthetic */ String e(C06621_Z c06621_Z, String string) {
        c06621_Z.textModBiome = string;
        return c06621_Z.textModBiome;
    }

    static /* synthetic */ String f(C06621_Z c06621_Z, String string) {
        c06621_Z.textModChunk = string;
        return c06621_Z.textModChunk;
    }
}

