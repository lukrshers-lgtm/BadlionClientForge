/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02107_PO;
import net.badlion.a.C02108_PP;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02146_QA;
import net.badlion.a.C02147_QB;
import net.badlion.a.C02148_QC;
import net.badlion.a.C02149_QD;
import net.badlion.a.C02150_QE;
import net.badlion.a.C02151_QF;
import net.badlion.a.C02152_QG;
import net.badlion.a.C02153_QH;
import net.badlion.a.C02154_QI;
import net.badlion.a.C02155_QJ;
import net.badlion.a.C02156_QK;
import net.badlion.a.C02157_QL;
import net.badlion.a.C02158_QM;
import net.badlion.a.C02159_QN;
import net.badlion.a.C02160_QO;
import net.badlion.a.C02161_QP;
import net.badlion.a.C02162_QQ;
import net.badlion.a.C02163_QR;
import net.badlion.a.C02164_QS;
import net.badlion.a.C02165_QT;
import net.badlion.a.C02166_QU;
import net.badlion.a.C02167_QV;
import net.badlion.a.C02168_QW;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02195_Qx;
import net.badlion.a.C02196_Qy;
import net.badlion.a.C02197_Qz;
import net.badlion.a.C02271_ST;
import net.badlion.a.C02276_SY;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C04963_azY;
import net.badlion.a.C05125_db;

public class C02194_Qw
extends C02271_ST {
    public C02194_Qw(C02508_Ws c02508_Ws) {
        C04963_azY c04963_azY = C05125_db.getInstance().fK();
        C02391_Uh c02391_Uh = C02108_PP.aGB;
        String string = c02391_Uh.translate("options.on", new Object[0]);
        String string2 = c02391_Uh.translate("options.off", new Object[0]);
        String string3 = c02391_Uh.translate("options.graphics.fast", new Object[0]);
        String string4 = c02391_Uh.translate("options.graphics.fancy", new Object[0]);
        String string5 = c02391_Uh.translate("options.gamma.default", new Object[0]);
        String[] stringArray = new String[]{string, string2};
        String[] stringArray2 = new String[]{string5, string3, string4, string2};
        C02108_PP c02108_PP = C05125_db.jd.abT().To().dw(c02391_Uh.translate("of.options.detailsTitle", new Object[0]));
        this.a(c02108_PP);
        C02195_Qx c02195_Qx = new C02195_Qx(this, stringArray2, c04963_azY);
        String string6 = stringArray2[C05125_db.getInstance().fK().C("ofClouds", 0)];
        c02195_Qx.onChange(string6);
        this.a(c02391_Uh.translate("of.options.CLOUDS", new Object[0]), C02108_PP.h("of.options.CLOUDS", 7), false, c02195_Qx, stringArray2, string6);
        String string7 = c02391_Uh.translate("of.options.CLOUD_HEIGHT", new Object[0]);
        this.a(string7, C02108_PP.h("of.options.CLOUD_HEIGHT", 3), true, new C02154_QI(this, string2, string7), new C02162_QQ(this, c04963_azY), new Float[]{Float.valueOf(0.0f), Float.valueOf(100.0f)}, Float.valueOf(100.0f * c04963_azY.f("ofCloudsHeight", 0.0f).floatValue()));
        String string8 = c02391_Uh.translate("of.options.TREES", new Object[0]);
        String[] stringArray3 = new String[]{string5, string3, c02391_Uh.translate("of.general.smart", new Object[0]), string4};
        this.a(string8, false, new C02163_QR(this, c02391_Uh, string8, stringArray3), new C02164_QS(this), new Integer[]{0, 1, 2, 3}, c04963_azY.C("ofTrees", 0));
        String string9 = c02391_Uh.translate("of.options.RAIN", new Object[0]);
        String[] stringArray4 = new String[]{string5, string3, string4, string2};
        this.a(string9, false, new C02165_QT(this, c02391_Uh, string9, stringArray4), new C02166_QU(this), new Integer[]{0, 1, 2, 3}, c04963_azY.C("ofRain", 0));
        this.a(c02391_Uh.translate("of.options.SKY", new Object[0]), false, new C02167_QV(this, c04963_azY, string), stringArray, c04963_azY.q("ofSky", true) != false ? string : string2);
        this.a(c02391_Uh.translate("of.options.STARS", new Object[0]), false, new C02168_QW(this, c04963_azY, string), stringArray, c04963_azY.q("ofStars", true) != false ? string : string2);
        this.a(c02391_Uh.translate("of.options.SUN_MOON", new Object[0]), false, new C02196_Qy(this, c04963_azY, string), stringArray, c04963_azY.q("ofSunMoon", true) != false ? string : string2);
        this.a(c02391_Uh.translate("of.options.SHOW_CAPES", new Object[0]), false, new C02197_Qz(this, string, c04963_azY), stringArray, c04963_azY.q("ofShowCapes", true) != false ? string : string2);
        String string10 = c02391_Uh.translate("of.options.FOG_FANCY", new Object[0]);
        String[] stringArray5 = new String[]{string4, string2};
        this.a(string10, C02108_PP.h("of.options.FOG_FANCY", 6), false, new C02146_QA(this, c02391_Uh, string10, stringArray5), new C02147_QB(this, string4, stringArray5, c04963_azY), new Integer[]{0, 1}, C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getNoFog().booleanValue() ? 1 : 0);
        String string11 = c02391_Uh.translate("of.options.FOG_START", new Object[0]);
        Double[] doubleArray = new Double[]{0.2, 0.4, 0.6, 0.8};
        this.a(string11, C02108_PP.h("of.options.FOG_START", 4), false, new C02148_QC(this, c02391_Uh, string11), new C02149_QD(this), doubleArray, c04963_azY.c("ofFogStart", 0.8));
        this.a(c02391_Uh.translate("options.viewBobbing", new Object[0]), false, new C02150_QE(this, string), stringArray, C05125_db.minecraft.getGameSettings().ahL() ? string : string2);
        this.a(c02391_Uh.translate("of.options.HELD_ITEM_TOOLTIPS", new Object[0]), false, new C02151_QF(this, string), stringArray, C05125_db.minecraft.getGameSettings().agC() ? string : string2);
        this.a(c02391_Uh.translate("options.autosaveIndicator", new Object[0]), false, new C02152_QG(this, string), stringArray, C05125_db.minecraft.getGameSettings().ahS() ? string : string2);
        this.a(c02391_Uh.translate("of.options.SWAMP_COLORS", new Object[0]), false, new C02153_QH(this, c04963_azY, string), stringArray, c04963_azY.q("ofSwampColors", true) != false ? string : string2);
        String string12 = c02391_Uh.translate("of.options.VIGNETTE", new Object[0]);
        String[] stringArray6 = new String[]{string5, string3, string4};
        this.a(string12, false, new C02155_QJ(this, c02391_Uh, string12, stringArray6), new C02156_QK(this), new Integer[]{0, 1, 2}, c04963_azY.C("ofVignette", 0));
        this.a(c02391_Uh.translate("of.options.ALTERNATE_BLOCKS", new Object[0]), false, stringArray, stringArray[1]);
        C02117_PY c02117_PY = this.aJC.Tq();
        c02117_PY.setDisabled(true);
        c02117_PY.b(false, new String[]{C01883_LC.b("This feature is no longer supported and is obsolete.", new Object[0])});
        ArrayList<Float> arrayList = new ArrayList<Float>();
        for (int i = 2; i <= 20; ++i) {
            arrayList.add(Float.valueOf((float)i * 25.0f));
        }
        Float[] floatArray = arrayList.toArray(new Float[0]);
        String string13 = c02391_Uh.translate("options.entityDistanceScaling", new Object[0]);
        this.a(string13, true, new C02157_QL(this, string13), new C02158_QM(this), floatArray, Float.valueOf((float)C05125_db.minecraft.getGameSettings().ahN() * 100.0f));
        String[] stringArray7 = new String[]{c02391_Uh.translate("options.biomeBlendRadius.1", new Object[0]), c02391_Uh.translate("options.biomeBlendRadius.3", new Object[0]), c02391_Uh.translate("options.biomeBlendRadius.5", new Object[0]), c02391_Uh.translate("options.biomeBlendRadius.7", new Object[0]), c02391_Uh.translate("options.biomeBlendRadius.9", new Object[0]), c02391_Uh.translate("options.biomeBlendRadius.11", new Object[0]), c02391_Uh.translate("options.biomeBlendRadius.13", new Object[0]), c02391_Uh.translate("options.biomeBlendRadius.15", new Object[0])};
        this.a(c02391_Uh.translate("options.biomeBlendRadius", new Object[0]), true, new C02159_QN(this, stringArray7), stringArray7, stringArray7[C05125_db.minecraft.getGameSettings().ahG()]);
        c02108_PP.a(c02391_Uh.translate("gui.done", new Object[0]), new C02172_Qa(new C02276_SY(-100, 179)), C02108_PP.N02956_a.aGJ, new C02161_QP(this, c02108_PP, c02508_Ws)).b(new C02160_QO(this));
        C02107_PO c02107_PO = c02108_PP.Tr();
        C05125_db.minecraft.k(c02107_PO.dd());
    }
}

