/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.render;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02402_Us;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02539_XW;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02566_Xx;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06600_E;
import net.badlion.clientcommon.mods.render.C06601_F;
import net.badlion.clientcommon.mods.render.C06602_G;
import net.badlion.clientcommon.mods.render.C06603_H;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07028_cc;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3dc;

public class C06599_D
extends C06681_bF {
    @C02746_aBQ
    private final MutableBoolean alwaysShow = new MutableBoolean(false);
    @C02746_aBQ
    private C02797_aCO blockNameColor = new C02797_aCO();
    @C02746_aBQ
    private final MutableBoolean showCoords = new MutableBoolean(true);
    @C02746_aBQ
    private C02797_aCO coordsColor = new C02797_aCO();
    @C02746_aBQ
    private final MutableBoolean showCorrectTool = new MutableBoolean(true);
    @C02746_aBQ
    private C02797_aCO toolColor = new C02797_aCO();
    @C02746_aBQ
    private final MutableBoolean showBreakTime = new MutableBoolean(true);
    @C02746_aBQ
    private C02797_aCO breakTimeColor = new C02797_aCO();
    @C02746_aBQ
    private final MutableBoolean showLightLevel = new MutableBoolean(false);
    @C02746_aBQ
    private C02797_aCO lightLevelColor = new C02797_aCO();
    private final transient DecimalFormat cac = new DecimalFormat("#.##");
    private transient float cad = -1.0f;
    private transient String cae;
    private final transient Map<String, MutableInt> caf = new HashMap<String, MutableInt>();
    private transient C02554_Xl bHl;
    private transient boolean cag = false;
    private final transient C04708_aui aUG = new C04708_aui(this);
    private transient int cah;
    private transient int cai;
    private final transient C07049_cx bLJ = new C06600_E(this);
    private final transient N08113_a caj = new N08113_a();

    public C06599_D() {
        super(C01883_LC.cW("Block Info"), C01883_LC.cW("Show info about the block you are looking at"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(143, 133);
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setDecimalSeparator('.');
        this.cac.setDecimalFormatSymbols(decimalFormatSymbols);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.30625f, 0.0055555557f, 360.0f, 106.0f, 1920, 1080));
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Always Show HUD", new Object[0]), this.alwaysShow), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Text Shadow", new Object[0]), this.graphicModeSettings.jp(), new C06602_G(this)), new C02657_Zi(C01883_LC.b("Block Coords", new Object[0]), this.showCoords), new C02657_Zi(C01883_LC.b("Correct Tool", new Object[0]), this.showCorrectTool), new C02657_Zi(C01883_LC.b("Break Time", new Object[0]), this.showBreakTime), new C02661_Zm(C01883_LC.b("Border Width", new Object[0]), new C06601_F(this), this.graphicModeSettings.jt(), 1.0f, 10.0f, 1.0f));
        c02585_YP.a(C02580_YK.COLOR).a(new C02668_Zt(C01883_LC.b("Background", new Object[0]), this.graphicModeSettings.jg()).aoM(), new C02668_Zt(C01883_LC.b("Border", new Object[0]), this.graphicModeSettings.jh()).aoM(), new C02659_Zk(C01883_LC.b("Block Name", new Object[0]), this.blockNameColor), new C02659_Zk(C01883_LC.b("Text", new Object[0]), this.coordsColor), new C02659_Zk(C01883_LC.b("Tool", new Object[0]), this.toolColor), new C02659_Zk(C01883_LC.b("Break Time", new Object[0]), this.breakTimeColor));
        c02585_YP.a(C02580_YK.ADVANCED).a(new C02659_Zk(C01883_LC.b("Light Level Color", new Object[0]), this.lightLevelColor), new C02657_Zi(C01883_LC.b("Light Level", new Object[0]), this.showLightLevel), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.iG()), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.graphicModeSettings.jq(), new C06603_H(this)));
        return c02585_YP.r(this);
    }

    @Override
    public void bdr() {
        super.bdr();
        this.box.setSize(360.0f, 106.0f);
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && event instanceof C05206_fC) {
            this.blockNameColor.awr();
            this.coordsColor.awr();
            this.toolColor.awr();
            this.breakTimeColor.awr();
            this.lightLevelColor.awr();
            C02402_Us c02402_Us = C05125_db.minecraft;
            C02374_UQ c02374_UQ = c02402_Us.UQ();
            Vector3dc vector3dc = c02374_UQ.bU(0.0f);
            Vector3dc vector3dc2 = c02374_UQ.WN();
            C02566_Xx c02566_Xx = c02402_Us.kA().a(c02374_UQ, vector3dc, vector3dc2, 6, false);
            this.bHl = c02566_Xx != null && c02566_Xx.ajV() == C02566_Xx.N03457_a.BLOCK && c02566_Xx.kx() != null ? c02566_Xx.kx() : null;
            this.bds();
        }
        super.onEvent(event);
    }

    private void bds() {
        C02540_XX c02540_XX = null;
        this.cag = false;
        if (this.bHl == null) {
            this.cag = this.alwaysShow.booleanValue();
            if (!this.cag) {
                return;
            }
        } else {
            C02541_XY c02541_XY = C05125_db.minecraft.kA().k(this.bHl);
            c02540_XX = c02541_XY.alX();
        }
        this.h(c02540_XX);
        if (this.caj.isEmpty()) {
            return;
        }
        boolean bl = this.graphicModeSettings.iG().booleanValue();
        int n = 0;
        int n2 = 0;
        int n3 = n + 5;
        float f2 = this.bdt() * 2.0f;
        int n4 = (int)((float)((n3 += this.cag ? (bl ? 45 : 52) : 40) * 2) + f2 + (bl ? 12.0f : 5.0f));
        int n5 = 116;
        boolean bl2 = !C05125_db.getInstance().fr().is1_17AndUp() || !C05125_db.minecraft.getGameSettings().ahU();
        this.fd(bl2);
        if (c02540_XX != null && !this.cag) {
            Object object;
            C05125_db.iW.aet();
            C05125_db.iW.y(4.0, 4.0, 1.0);
            C05125_db.iW.s(2.0f, 4.0f, 0.0f);
            if (C05125_db.getInstance().fr().is1_14AndUp() && !c02540_XX.aaA()) {
                object = C05125_db.minecraft;
                C07028_cc.V(this.getX(), this.getY(), this.getWidth(), this.getHeight());
                object.Vd().a(this.bHl, object.kA(), 2, 4);
                C07028_cc.bCZ();
            } else {
                object = c02540_XX.f(this.bHl);
                if (!object.isEmpty()) {
                    this.a((C02444_Vh)object, 2, 4);
                }
            }
            C05125_db.iW.aeu();
        }
        this.aUG.c(n, n2, n4, n5, this.graphicModeSettings.jg());
        int n6 = n2 + 3;
        for (int i = 0; i < this.caj.getLineCount(); ++i) {
            Pair<String, C02797_aCO> pair = this.caj.gR(i);
            this.a(pair.getA(), n3, n6, pair.getB(), "blockInfo_" + i);
            n6 += 11;
        }
        this.fe(bl2);
        if (this.cah == 0 && this.cai == 0) {
            this.cah = n4;
            this.cai = n5;
            this.bLJ.update("init");
        } else if (n5 != this.cah) {
            this.cah = n4;
            this.cai = n5;
            this.bLJ.update(null);
        }
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    @Override
    public void reset() {
        this.alwaysShow.setValue(false);
        this.blockNameColor = new C02797_aCO();
        this.showCoords.setValue(true);
        this.coordsColor = new C02797_aCO();
        this.showCorrectTool.setValue(true);
        this.toolColor = new C02797_aCO();
        this.showBreakTime.setValue(true);
        this.breakTimeColor = new C02797_aCO();
        this.showLightLevel.setValue(false);
        this.lightLevelColor = new C02797_aCO();
        super.reset();
    }

    private void a(String string, int n, int n2, C02797_aCO c02797_aCO, String string2) {
        MutableInt mutableInt = this.caf.get(string2);
        if (mutableInt == null) {
            mutableInt = new MutableInt(-1);
            this.caf.put(string2, mutableInt);
        }
        this.a(mutableInt, (float)n, (float)n2, string, c02797_aCO);
    }

    private String g(C02540_XX c02540_XX) {
        if (c02540_XX.akC() < 0.0f) {
            return "Patience";
        }
        if (c02540_XX.akI()) {
            return "Hoe";
        }
        if (c02540_XX.akJ()) {
            return "Shears";
        }
        if (c02540_XX.akG()) {
            return "Axe";
        }
        if (c02540_XX.akH()) {
            return "Shovel";
        }
        if (c02540_XX.akF()) {
            return "Pickaxe";
        }
        if (c02540_XX.akK()) {
            return "Sword";
        }
        return "Hand";
    }

    private float bdt() {
        float f2 = 0.0f;
        for (int i = 0; i < this.caj.getLineCount(); ++i) {
            float f3;
            String string = this.caj.gR(i).getA();
            if (this.graphicModeSettings.iG().booleanValue()) {
                float f4 = this.getGraphicModeSettings().js().getValue().floatValue() * 11.0f;
                f3 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f4, string);
            } else {
                f3 = C05125_db.minecraft.UP().cq(string);
            }
            if (!(f3 > f2)) continue;
            f2 = f3;
        }
        return f2;
    }

    private void h(C02540_XX c02540_XX) {
        boolean bl = c02540_XX != null && (C05125_db.getInstance().fr().is1_14AndUp() || !c02540_XX.f(this.bHl).isEmpty());
        this.caj.clear();
        if (bl) {
            String string = C02489_WZ.getTextWithoutFormattingCodes(c02540_XX.e(this.bHl));
            this.caj.b((Object)((Object)C02489_WZ.BOLD) + string, this.blockNameColor);
            if (this.showCoords.booleanValue()) {
                this.caj.b("(" + this.bHl.getX() + ", " + this.bHl.getY() + ", " + this.bHl.getZ() + ")", this.coordsColor);
            }
            if (this.showCorrectTool.booleanValue()) {
                this.caj.b(C01883_LC.b("Correct Tool: ", new Object[0]) + this.g(c02540_XX), this.toolColor);
            }
            if (this.showBreakTime.booleanValue()) {
                float f2 = c02540_XX.akC();
                boolean bl2 = C05125_db.minecraft.UQ().Zv() == C02539_XW.CREATIVE;
                this.caj.b(C01883_LC.b("Break Time: ", new Object[0]) + (bl2 || f2 == 0.0f ? C01883_LC.b("Instant", new Object[0]) : (f2 < 0.0f ? C01883_LC.b("Unbreakable", new Object[0]) : C01883_LC.b("{0} seconds", this.dm(f2)))), this.breakTimeColor);
            }
            if (this.showLightLevel.booleanValue()) {
                int n = Math.max(c02540_XX.a(this.bHl, false), c02540_XX.a(this.bHl, true));
                this.caj.b(C01883_LC.b("Light Level: ", new Object[0]) + n, this.lightLevelColor);
            }
        }
        if (this.caj.isEmpty() && this.cag) {
            this.caj.b(C01883_LC.b("No block targeted.", new Object[0]), this.blockNameColor);
        }
    }

    private String dm(float f2) {
        float f3 = 0.05f;
        f2 = (float)((int)Math.ceil(f2 / f3)) * f3;
        if (this.cae == null || this.cad != f2) {
            this.cae = this.cac.format(f2);
            this.cad = f2;
        }
        return this.cae;
    }

    static /* synthetic */ int a(C06599_D c06599_D) {
        return c06599_D.cah;
    }

    static /* synthetic */ int b(C06599_D c06599_D) {
        return c06599_D.cai;
    }

    protected static class N08113_a {
        private int length;
        private final List<Pair<String, C02797_aCO>> dH = new ArrayList<Pair<String, C02797_aCO>>();

        protected N08113_a() {
        }

        public void b(String string, C02797_aCO c02797_aCO) {
            if (this.length >= this.dH.size()) {
                Pair<String, C02797_aCO> pair = new Pair<String, C02797_aCO>(string, c02797_aCO);
                this.dH.add(pair);
                ++this.length;
                return;
            }
            Pair<String, C02797_aCO> pair = this.dH.get(this.length++);
            pair.setA(string);
            pair.setB(c02797_aCO);
        }

        public Pair<String, C02797_aCO> gR(int n) {
            return this.dH.get(n);
        }

        public void clear() {
            this.length = 0;
        }

        public boolean isEmpty() {
            return this.length == 0;
        }

        public int getLineCount() {
            return this.length;
        }
    }
}

