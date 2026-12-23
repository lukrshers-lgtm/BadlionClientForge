/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.math.NumberUtils
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.commons.lang3.text.WordUtils
 */
package net.badlion.clientcommon.mods.render;

import com.google.gson.JsonObject;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02616_Yu;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05298_gp;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.hooks.C06395_c;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06580_l;
import net.badlion.clientcommon.mods.render.C06640_aR;
import net.badlion.clientcommon.mods.render.C06641_aS;
import net.badlion.clientcommon.mods.render.C06642_aT;
import net.badlion.clientcommon.mods.render.C06644_aV;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07042_cq;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07068_t;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.commons.lang3.text.WordUtils;

public class C06639_aQ
extends C06681_bF
implements C02616_Yu {
    private static final String link = "https://assets.badlion.net/mods/blockheightv3.json";
    private static final C02474_WK cbE = C05125_db.jd.dY("minecraft:blc/heightoverlay/barrier.png");
    private transient Map<String, Map<String, Integer>> cbF = new HashMap<String, Map<String, Integer>>();
    private final transient MutableInt[] caZ = new MutableInt[3];
    @C02746_aBQ
    private final MutableDouble gradientHeight = new MutableDouble(0.0);
    @C02746_aBQ
    private final C02797_aCO redClayTint = new C02797_aCO(-16776961);
    @C02746_aBQ
    private final C02797_aCO blueClayTint = new C02797_aCO(-65536);
    @C02746_aBQ
    private final C02797_aCO bedwarsTint = new C02797_aCO(-65536);
    @C02746_aBQ
    private final MutableBoolean showMapName = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean heightLimitCoordinates = new MutableBoolean(false);
    @C02746_aBQ
    private final C02797_aCO[] woolColors = new C02797_aCO[8];
    @C02746_aBQ
    private final MutableBoolean[] woolColorsCheckBoxes = new MutableBoolean[8];
    @C02746_aBQ
    private final MutableBoolean showWoolColors = new MutableBoolean(true);
    @C02746_aBQ
    private final C02797_aCO skywarsTint = new C02797_aCO(-65536);
    @C02746_aBQ
    private final MutableBoolean showBarrierOnLimit = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean topFaceOnly = new MutableBoolean(false);
    @C02746_aBQ
    private final C02797_aCO barrierTint = new C02797_aCO(-65536);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6")
    private final MutableBoolean allowModApi = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6")
    private final C02797_aCO otherTint = new C02797_aCO(-65536);
    private final transient C05298_gp cbG = new C05298_gp(C01883_LC.cW("Map"), true);
    private final transient C05298_gp cbH = new C05298_gp("Y");
    private final transient float[] cbI = new float[3];
    private final transient C04708_aui aUG = new C04708_aui(this);
    private final transient String[] cbJ = new String[]{"white", "yellow", "lime", "pink", "gray", "cyan", "blue", "red"};
    private final transient int[] cbK = new int[]{-3095613, -5132032, -16346101, -5634949, -8027261, -16755613, -16121676, -6024686};
    private transient boolean cbL = false;
    private transient boolean cbM = false;
    private transient String cbN = null;
    private transient int cbO = -1;
    private final transient C07049_cx<MutableBoolean> Pk = new C06640_aR(this);
    private final transient C07049_cx<C02797_aCO> cbP = new C06641_aS(this);

    public C06639_aQ() {
        super(C01883_LC.cW("Height Overlay"), C01883_LC.cW("Changes block color when near the height limit"), false, C02618_Yw.HYPIXEL);
        int n;
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.547f, 0.562f, 180.0f, 45.0f, 1920, 1080));
        for (n = 0; n < this.caZ.length; ++n) {
            this.caZ[n] = new MutableInt(-1);
        }
        this.iconDimension = new C06935_aU(232, 158);
        this.a(C05284_gb.GRAPHICS, C05284_gb.TEXT);
        this.bC(230, 2);
        for (n = 0; n < this.woolColors.length; ++n) {
            this.woolColorsCheckBoxes[n] = new MutableBoolean(false);
            this.woolColors[n] = new C02797_aCO(this.cbK[n]);
        }
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cos);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.WORLD_RENDER);
        super.init();
        C07068_t.c(link, new C06642_aT(this));
    }

    @Override
    public void reset() {
        this.gradientHeight.setValue(0.0);
        this.redClayTint.setColor(-16776961);
        this.blueClayTint.setColor(-65536);
        this.bedwarsTint.setColor(-65536);
        this.showMapName.setValue(true);
        this.heightLimitCoordinates.setValue(false);
        for (int i = 0; i < this.woolColors.length; ++i) {
            this.woolColors[i].setColor(this.cbK[i]);
            this.woolColorsCheckBoxes[i].setValue(false);
        }
        this.skywarsTint.setColor(-65536);
        this.showWoolColors.setValue(true);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.547f, 0.562f, 180.0f, 45.0f, 1920, 1080));
        this.bC(230, 2);
        this.Pk.update(this.heightLimitCoordinates);
        this.showBarrierOnLimit.setValue(false);
        this.topFaceOnly.setValue(false);
        this.barrierTint.setColor(-65536);
        this.allowModApi.setValue(true);
        this.otherTint.setColor(-65536);
        C05125_db.minecraft.Vh();
        super.reset();
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        C05125_db.minecraft.Vh();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        super.a(c02585_YP, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02661_Zm(C01883_LC.b("Gradient Height", new Object[0]), new C06644_aV(this), this.gradientHeight.floatValue(), 0.0f, 16.0f, 1.0f), new C02657_Zi(C01883_LC.b("Height Limit Coordinates", new Object[0]), C01883_LC.b("Appends the height limit to the Coordinates mod.", new Object[0]), this.heightLimitCoordinates, this.Pk).aow(), new C02657_Zi(C01883_LC.b("Show Map Name", new Object[0]), this.showMapName)});
        if (this.ccU == C05284_gb.GRAPHICS) {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Hide Prefix", new Object[0]), this.textModeSettings.jP()).aow()});
        }
        c02585_YP.fg(C01883_LC.b("Bridge", new Object[0])).a(new C02659_Zk(C01883_LC.b("Red Clay Tint", new Object[0]), this.redClayTint).aoL(), new C02659_Zk(C01883_LC.b("Blue Clay Tint", new Object[0]), this.blueClayTint).aoL());
        C02587_YR c02587_YR = c02585_YP.fg(C01883_LC.b("Bedwars", new Object[0]));
        c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Show Map Name", new Object[0]), this.showMapName).aow(), new C02657_Zi(C01883_LC.b("Show Wool Colors", new Object[0]), this.showWoolColors, this.refreshSettingsPageCallback()), ((C02659_Zk)new C02659_Zk(C01883_LC.b("Bedwars Tint", new Object[0]), this.bedwarsTint).K(this.cbP)).aoL()});
        if (this.showWoolColors.getValue().booleanValue()) {
            for (int i = 0; i < this.woolColors.length; ++i) {
                String string = WordUtils.capitalize((String)this.cbJ[i].replace("_", " "));
                if (string.equals("lime")) {
                    string = "Green";
                } else if (string.equals("cyan")) {
                    string = "Aqua";
                }
                c02587_YR.a(new C02584_YO[]{((C02659_Zk)new C02668_Zt(C01883_LC.b(string, new Object[0]), this.woolColors[i]).K(this.cbP)).aoL()});
            }
        }
        c02585_YP.fg(C01883_LC.b("Skywars", new Object[0])).a(new C02657_Zi(C01883_LC.b("Show Barriers", new Object[0]), this.showBarrierOnLimit), new C02657_Zi(C01883_LC.b("Top Face Only", new Object[0]), this.topFaceOnly), new C02657_Zi(C01883_LC.b("Allow Mod API", new Object[0]), C01883_LC.b("Allow other servers to hook into this mod, so it can work on other servers as well.", new Object[0]), this.allowModApi), ((C02659_Zk)new C02659_Zk(C01883_LC.b("Skywars Settings", new Object[0]), this.skywarsTint).K(this.cbP)).aoL(), new C02659_Zk(C01883_LC.b("Barrier Tint", new Object[0]), this.barrierTint).aoL(), ((C02659_Zk)new C02659_Zk(C01883_LC.b("Other Servers Tint", new Object[0]), this.otherTint).K(this.cbP)).aoL());
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05228_fY) {
            this.bez();
        }
        super.onEvent(event);
    }

    public void bez() {
        if (C06395_c.aoz.isEmpty() || !this.showBarrierOnLimit.getValue().booleanValue()) {
            return;
        }
        C05125_db.iW.adX();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        double d2 = c02460_Vx.act();
        double d3 = c02460_Vx.acu();
        double d4 = c02460_Vx.acv();
        C05125_db.iW.z(-d2, -d3, -d4);
        int n = this.barrierTint.Ay().getRed();
        int n2 = this.barrierTint.Ay().getGreen();
        int n3 = this.barrierTint.Ay().getBlue();
        int n4 = this.barrierTint.Ay().getAlpha();
        C05125_db.minecraft.UN().q(cbE);
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 1.0f;
        float f5 = 1.0f;
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
        boolean bl = this.topFaceOnly.booleanValue();
        for (Set set : C06395_c.aoz.values().toArray(new Set[0])) {
            C02554_Xl[] c02554_XlArray;
            for (C02554_Xl c02554_Xl : c02554_XlArray = set.toArray(new C02554_Xl[0])) {
                C06580_l.N08087_a n08087_a = new C06580_l.N08087_a();
                n08087_a.minX = c02554_Xl.getX();
                n08087_a.maxX = n08087_a.minX + 1.0;
                n08087_a.minY = c02554_Xl.getY();
                n08087_a.maxY = n08087_a.minY + 1.0;
                n08087_a.minZ = c02554_Xl.getZ();
                n08087_a.maxZ = n08087_a.minZ + 1.0;
                n08087_a.ae(0.01);
                if (!bl) {
                    c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.maxZ).b(f2, f3).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.maxX, n08087_a.maxY, n08087_a.maxZ).b(f4, f3).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.minX, n08087_a.maxY, n08087_a.maxZ).b(f4, f5).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.maxZ).b(f2, f5).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.minZ).b(f2, f3).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.minX, n08087_a.maxY, n08087_a.minZ).b(f4, f3).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.maxX, n08087_a.maxY, n08087_a.minZ).b(f4, f5).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.minZ).b(f2, f5).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.maxZ).b(f2, f3).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.minZ).b(f4, f3).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.minZ).b(f4, f5).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.maxZ).b(f2, f5).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.maxZ).b(f2, f3).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.minZ).b(f4, f3).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.maxX, n08087_a.maxY, n08087_a.minZ).b(f4, f5).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.maxX, n08087_a.maxY, n08087_a.maxZ).b(f2, f5).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.minZ).b(f2, f3).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.maxZ).b(f4, f3).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.minX, n08087_a.maxY, n08087_a.maxZ).b(f4, f5).p(n, n2, n3, n4).endVertex();
                    c02496_Wg.A(n08087_a.minX, n08087_a.maxY, n08087_a.minZ).b(f2, f5).p(n, n2, n3, n4).endVertex();
                }
                c02496_Wg.A(n08087_a.minX, n08087_a.maxY, n08087_a.minZ).b(f2, f3).p(n, n2, n3, n4).endVertex();
                c02496_Wg.A(n08087_a.minX, n08087_a.maxY, n08087_a.maxZ).b(f4, f3).p(n, n2, n3, n4).endVertex();
                c02496_Wg.A(n08087_a.maxX, n08087_a.maxY, n08087_a.maxZ).b(f4, f5).p(n, n2, n3, n4).endVertex();
                c02496_Wg.A(n08087_a.maxX, n08087_a.maxY, n08087_a.minZ).b(f2, f5).p(n, n2, n3, n4).endVertex();
                if (bl) continue;
                c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.maxZ).b(f2, f3).p(n, n2, n3, n4).endVertex();
                c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.minZ).b(f4, f3).p(n, n2, n3, n4).endVertex();
                c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.minZ).b(f4, f5).p(n, n2, n3, n4).endVertex();
                c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.maxZ).b(f2, f5).p(n, n2, n3, n4).endVertex();
                c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.maxZ).b(f2, f3).p(n, n2, n3, n4).endVertex();
                c02496_Wg.A(n08087_a.maxX, n08087_a.minY, n08087_a.minZ).b(f4, f3).p(n, n2, n3, n4).endVertex();
                c02496_Wg.A(n08087_a.maxX, n08087_a.maxY, n08087_a.minZ).b(f4, f5).p(n, n2, n3, n4).endVertex();
                c02496_Wg.A(n08087_a.maxX, n08087_a.maxY, n08087_a.maxZ).b(f2, f5).p(n, n2, n3, n4).endVertex();
                c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.minZ).b(f2, f3).p(n, n2, n3, n4).endVertex();
                c02496_Wg.A(n08087_a.minX, n08087_a.minY, n08087_a.maxZ).b(f4, f3).p(n, n2, n3, n4).endVertex();
                c02496_Wg.A(n08087_a.minX, n08087_a.maxY, n08087_a.maxZ).b(f4, f5).p(n, n2, n3, n4).endVertex();
                c02496_Wg.A(n08087_a.minX, n08087_a.maxY, n08087_a.minZ).b(f2, f5).p(n, n2, n3, n4).endVertex();
            }
        }
        c02496_Wg.RI();
        C05125_db.iW.z(d2, d3, d4);
        C05125_db.iW.aeb();
        C05125_db.iW.adW();
    }

    @Override
    protected void eF(boolean bl) {
        if (this.beE()) {
            this.beO();
        } else if (this.beG()) {
            this.beQ();
        }
        boolean bl2 = C05125_db.getInstance().fD().isOpen();
        if (!(this.beS() || this.beD() || this.beE() || this.beG() || bl2)) {
            return;
        }
        if (!this.showMapName.getValue().booleanValue() && this.heightLimitCoordinates.getValue().booleanValue() && !bl2) {
            return;
        }
        if (this.beM().equals("") && !bl2) {
            return;
        }
        super.eF(bl);
        switch (this.ccU) {
            case TEXT: {
                C05298_gp[] c05298_gpArray;
                C05298_gp c05298_gp = null;
                if (!this.heightLimitCoordinates.getValue().booleanValue()) {
                    int n = (int)C05125_db.minecraft.UQ().lP();
                    int n2 = bl2 ? 100 : this.beA();
                    this.cbH.setValue(n + (n2 == -1 ? "" : " / " + n2));
                    c05298_gp = this.cbH;
                }
                C05298_gp c05298_gp2 = null;
                if (this.showMapName.getValue().booleanValue() || bl2) {
                    this.cbG.setValue(bl2 ? "Hanging Gardens" : this.beM());
                    c05298_gp2 = this.cbG;
                }
                if ((c05298_gpArray = this.k(c05298_gp, c05298_gp2)) == null) break;
                this.a(bl, c05298_gpArray);
                break;
            }
            case GRAPHICS: {
                C07042_cq[] c07042_cqArray;
                boolean bl3 = this.graphicModeSettings.iG().getValue() != false || !C05125_db.jn.Mm() || bl;
                this.fd(bl3);
                this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), this.graphicModeSettings.jg());
                C07042_cq c07042_cq = null;
                if (!this.heightLimitCoordinates.getValue().booleanValue()) {
                    int n = (int)C05125_db.minecraft.UQ().lP();
                    int n3 = bl2 ? 100 : this.beA();
                    String string = n + (n3 == -1 ? "" : " / " + n3);
                    c07042_cq = new C07042_cq(this.caZ[0], (this.textModeSettings.jP().getValue() != false ? "" : "Y: ") + string);
                }
                C07042_cq c07042_cq2 = null;
                if (this.showMapName.getValue().booleanValue() || bl2) {
                    c07042_cq2 = new C07042_cq(this.caZ[1], (this.textModeSettings.jP().getValue() != false ? "" : C01883_LC.b("Map: ", new Object[0])) + (bl2 ? "Hanging Gardens" : this.beM()));
                }
                if ((c07042_cqArray = this.k(c07042_cq2, c07042_cq)) != null) {
                    this.a(c07042_cqArray);
                }
                this.fe(bl3);
                break;
            }
        }
    }

    @SafeVarargs
    public final <T> T[] k(T ... TArray) {
        int n = 0;
        for (T t : TArray) {
            if (t == null) continue;
            ++n;
        }
        if (n == 0) {
            return null;
        }
        Object[] objectArray = (Object[])Array.newInstance(TArray.getClass().getComponentType(), n);
        int n2 = 0;
        for (T t : TArray) {
            if (t == null) continue;
            objectArray[n2++] = t;
        }
        return objectArray;
    }

    public int beA() {
        if (!this.isEnabled()) {
            return -1;
        }
        if (this.beS()) {
            return this.cbO;
        }
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atB()) {
            if (this.beD()) {
                return 100;
            }
            if (this.beE() || this.beG()) {
                Map<String, Integer> map = this.cbF.get(this.beE() ? "bedwars" : "skywars");
                if (map == null) {
                    return -1;
                }
                Integer n = map.get(this.beM().toLowerCase(Locale.ROOT));
                if (n == null) {
                    return -1;
                }
                return n + (this.beE() ? 1 : 0);
            }
        }
        return -1;
    }

    public String beB() {
        int n = this.beA();
        if (n == -1 || !this.heightLimitCoordinates.getValue().booleanValue()) {
            return "";
        }
        return " / " + n;
    }

    public int beC() {
        return this.gradientHeight.getValue().intValue();
    }

    public boolean beD() {
        return this.beL().equals("DUELS_BRIDGE_DUEL");
    }

    public boolean beE() {
        return this.kP().equals("BEDWARS");
    }

    public boolean beF() {
        return this.isEnabled() && (this.beS() || this.beE() && this.beN() || this.beG() && this.beP() || this.beD());
    }

    public boolean beG() {
        return this.kP().equals("SKYWARS");
    }

    public float[] beH() {
        this.redClayTint.Ay().toHSB(this.cbI);
        return this.cbI;
    }

    public float[] beI() {
        this.blueClayTint.Ay().toHSB(this.cbI);
        return this.cbI;
    }

    public float[] kz(String string) {
        if (!string.equals("none")) {
            for (int i = 0; i < this.cbJ.length; ++i) {
                if (!this.cbJ[i].equals(string)) continue;
                if (this.woolColorsCheckBoxes[i].getValue().booleanValue()) {
                    this.woolColors[i].Ay().toHSB(this.cbI);
                } else {
                    this.bedwarsTint.Ay().toHSB(this.cbI);
                }
                return this.cbI;
            }
        }
        this.bedwarsTint.Ay().toHSB(this.cbI);
        return this.cbI;
    }

    public float[] beJ() {
        return this.skywarsTint.Ay().toHSB(this.cbI);
    }

    public float[] beK() {
        return this.otherTint.Ay().toHSB(this.cbI);
    }

    private String beL() {
        C03255_aKw c03255_aKw = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        C03255_aKw.N04287_b n04287_b = c03255_aKw.bEc();
        if (n04287_b != null && n04287_b.getMode() != null) {
            return n04287_b.getMode();
        }
        return "";
    }

    private String kP() {
        C03255_aKw c03255_aKw = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        C03255_aKw.N04287_b n04287_b = c03255_aKw.bEc();
        if (n04287_b != null && n04287_b.bEl() != null) {
            return n04287_b.bEl();
        }
        return "";
    }

    private String beM() {
        if (this.beS()) {
            return this.cbN;
        }
        C03255_aKw c03255_aKw = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        C03255_aKw.N04287_b n04287_b = c03255_aKw.bEc();
        if (n04287_b != null && n04287_b.beM() != null) {
            return n04287_b.beM();
        }
        return "";
    }

    public boolean beN() {
        return this.cbL;
    }

    public void beO() {
        if (this.beM().isEmpty()) {
            this.cbL = false;
            return;
        }
        int n = 0;
        for (String string : this.beR()) {
            if (!string.contains(": ")) continue;
            ++n;
        }
        this.cbL = n != 4;
    }

    public boolean beP() {
        return this.cbM;
    }

    public void beQ() {
        if (this.beM().isEmpty()) {
            this.cbM = false;
            return;
        }
        for (String string : this.beR()) {
            String[] stringArray;
            if (!string.contains(":") || (stringArray = string.split(": ")).length != 2 || !NumberUtils.isNumber((String)stringArray[1]) || stringArray[0].length() <= 8) continue;
            this.cbM = true;
            return;
        }
        this.cbM = false;
    }

    public String[] beR() {
        C02515_Wz c02515_Wz = C05125_db.minecraft.UQ().Zc();
        if (c02515_Wz == null) {
            return new String[0];
        }
        return c02515_Wz.agk().toArray(new String[0]);
    }

    public boolean beS() {
        return this.allowModApi.isTrue() && this.cbN != null && this.cbO > 0;
    }

    @Override
    public void h(JsonObject jsonObject) {
        String string = jsonObject.get("mapName").getAsString();
        int n = jsonObject.get("maxHeight").getAsInt();
        if (string == null || string.isEmpty()) {
            this.cbN = null;
            this.cbO = -1;
            C05125_db.minecraft.Vh();
        } else if (n <= 0) {
            this.cbN = null;
            this.cbO = -1;
            C05125_db.minecraft.Vh();
        }
        this.cbN = string;
        this.cbO = n;
    }

    @Override
    public void anE() {
        this.cbN = null;
        this.cbO = -1;
    }

    static /* synthetic */ Map a(C06639_aQ c06639_aQ, Map map) {
        c06639_aQ.cbF = map;
        return c06639_aQ.cbF;
    }

    static /* synthetic */ MutableDouble a(C06639_aQ c06639_aQ) {
        return c06639_aQ.gradientHeight;
    }
}

