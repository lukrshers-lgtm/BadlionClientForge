/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02108_PP;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02202_RD;
import net.badlion.a.C02203_RE;
import net.badlion.a.C02204_RF;
import net.badlion.a.C02205_RG;
import net.badlion.a.C02206_RH;
import net.badlion.a.C02207_RI;
import net.badlion.a.C02208_RJ;
import net.badlion.a.C02209_RK;
import net.badlion.a.C02210_RL;
import net.badlion.a.C02211_RM;
import net.badlion.a.C02212_RN;
import net.badlion.a.C02213_RO;
import net.badlion.a.C02214_RP;
import net.badlion.a.C02215_RQ;
import net.badlion.a.C02216_RR;
import net.badlion.a.C02217_RS;
import net.badlion.a.C02218_RT;
import net.badlion.a.C02219_RU;
import net.badlion.a.C02220_RV;
import net.badlion.a.C02221_RW;
import net.badlion.a.C02222_RX;
import net.badlion.a.C02223_RY;
import net.badlion.a.C02224_RZ;
import net.badlion.a.C02271_ST;
import net.badlion.a.C02276_SY;
import net.badlion.a.C02278_Sa;
import net.badlion.a.C02279_Sb;
import net.badlion.a.C02280_Sc;
import net.badlion.a.C02281_Sd;
import net.badlion.a.C02282_Se;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02396_Um;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C03213_aKG;
import net.badlion.a.C03221_aKO;
import net.badlion.a.C03340_aMb;
import net.badlion.a.C03710_abr;
import net.badlion.a.C04963_azY;
import net.badlion.a.C05125_db;

public class C02201_RC
extends C02271_ST {
    private static final int aIq = C05125_db.getInstance().fK().C("ofAaLevel", 0);
    private static final Float[] aIr = new Float[]{Float.valueOf(0.0f), Float.valueOf(2.0f), Float.valueOf(4.0f), Float.valueOf(6.0f), Float.valueOf(8.0f), Float.valueOf(12.0f), Float.valueOf(16.0f)};
    private static final C02396_Um<Float> aIs = new C02202_RD();
    private static final C02392_Ui<Float> aIt = new C02213_RO();
    private static final C02392_Ui<N03054_a> aIu = new C02223_RY();
    private static final C02396_Um<Float> aIv = new C02224_RZ();
    private static final C02392_Ui<Float> aIw = new C02278_Sa();
    private static final C02396_Um<Float> aIx = new C02279_Sb();
    private static final C02392_Ui<Float> aIy = new C02280_Sc();
    private static final C02392_Ui<Boolean> aIz = new C02281_Sd();
    private static final C02392_Ui<Boolean> aIA = new C02282_Se();
    private static final C02392_Ui<Integer> aIB = new C02203_RE();
    private static final C02392_Ui<Boolean> aIC = new C02204_RF();
    private static final C02392_Ui<Boolean> aID = new C02205_RG();
    private static final C02392_Ui<Integer> aIE = new C02206_RH();
    private static final C02392_Ui<Boolean> aIF = new C02207_RI();
    private static final C02392_Ui<Boolean> aIG = new C02208_RJ();
    private static final C02392_Ui<Boolean> aIH = new C02209_RK();
    private static final C02392_Ui<Boolean> aII = new C02210_RL();
    private static final C02392_Ui<Boolean> aIJ = new C02211_RM();
    private static final C02396_Um<Float> aIK = new C02212_RN();
    private static final C02392_Ui<Float> aIL = new C02214_RP();
    private static final C02396_Um<Float> aIM = new C02215_RQ();
    private static final C02392_Ui<Float> aIN = new C02216_RR();

    public C02201_RC(C02508_Ws c02508_Ws) {
        Object object;
        C02391_Uh c02391_Uh = C02108_PP.aGB;
        C02108_PP c02108_PP = C05125_db.jd.abT().To().dw(c02391_Uh.translate("of.options.qualityTitle", new Object[0]));
        this.a(c02108_PP);
        Boolean[] booleanArray = new Boolean[]{Boolean.FALSE, Boolean.TRUE};
        this.a(c02391_Uh.translate("options.mipmapLevels", new Object[0]), C02108_PP.h("options.mipmapLevels", 6), true, aIs, aIt, new Float[]{Float.valueOf(0.0f), Float.valueOf(4.0f)}, Float.valueOf(C05125_db.minecraft.getGameSettings().ahO()));
        this.aJC.b(new C02217_RS(this));
        this.a(c02391_Uh.translate("of.options.MIPMAP_TYPE", new Object[0]), C02108_PP.h("of.options.MIPMAP_TYPE", 6), true, null, aIu, N03054_a.values(), N03054_a.values()[C05125_db.getInstance().fK().C("ofMipmapType", 0)]);
        this.aJC.b(new C02218_RT(this));
        this.a(c02391_Uh.translate("of.options.AF_LEVEL", new Object[0]), C02108_PP.h("of.options.AF_LEVEL", 6), true, aIv, aIw, new Float[]{Float.valueOf(0.0f), Float.valueOf(2.0f), Float.valueOf(4.0f), Float.valueOf(8.0f), Float.valueOf(16.0f)}, Float.valueOf(0.0f));
        int n = C05125_db.getInstance().fK().C("ofAaLevel", 0);
        if (n >= aIr.length || n < 0) {
            n = 0;
        }
        this.a(c02391_Uh.translate("of.options.AA_LEVEL", new Object[0]), C02108_PP.h("of.options.AA_LEVEL", 8), true, aIx, aIy, aIr, aIr[n]);
        this.a(c02391_Uh.translate("of.options.EMISSIVE_TEXTURES", new Object[0]), C02108_PP.h("of.options.EMISSIVE_TEXTURES", 8), false, this.dz("of.options.EMISSIVE_TEXTURES"), aIz, booleanArray, C05125_db.jW.isActive() ? booleanArray[1] : booleanArray[0]);
        this.a(c02391_Uh.translate("of.options.RANDOM_ENTITIES", new Object[0]), C02108_PP.h("of.options.RANDOM_ENTITIES", 5), false, this.dz("of.options.RANDOM_ENTITIES"), aIA, booleanArray, C05125_db.jT.isActive() ? booleanArray[1] : booleanArray[0]);
        this.a(c02391_Uh.translate("of.options.BETTER_GRASS", new Object[0]), C02108_PP.h("of.options.BETTER_GRASS", 4), false, this.dA("of.options.BETTER_GRASS"), aIB, new Integer[]{1, 2, 3}, C03213_aKG.bEI());
        this.a(c02391_Uh.translate("of.options.BETTER_SNOW", new Object[0]), C02108_PP.h("of.options.BETTER_SNOW", 5), false, this.dz("of.options.BETTER_SNOW"), aIC, booleanArray, C03221_aKO.isActive());
        this.a(c02391_Uh.translate("of.options.CUSTOM_FONTS", new Object[0]), C02108_PP.h("of.options.CUSTOM_FONTS", 5), false, this.dz("of.options.CUSTOM_FONTS"), null, booleanArray, booleanArray[0]);
        C02117_PY c02117_PY = this.aJC.Tq();
        c02117_PY.setDisabled(true);
        c02117_PY.b(false, new String[]{C01883_LC.b("This feature is no longer supported and is obsolete.", new Object[0])});
        this.a(c02391_Uh.translate("of.options.CUSTOM_COLORS", new Object[0]), C02108_PP.h("of.options.CUSTOM_COLORS", 5), false, this.dz("of.options.CUSTOM_COLORS"), aID, booleanArray, C05125_db.jU.isActive() ? booleanArray[1] : booleanArray[0]);
        this.a(c02391_Uh.translate("of.options.CONNECTED_TEXTURES", new Object[0]), C02108_PP.h("of.options.CONNECTED_TEXTURES", 8), false, this.dA("of.options.CONNECTED_TEXTURES"), aIE, new Integer[]{1, 2, 3}, C05125_db.getInstance().fK().C("ofConnectedTextures", 3));
        this.a(c02391_Uh.translate("of.options.NATURAL_TEXTURES", new Object[0]), C02108_PP.h("of.options.NATURAL_TEXTURES", 8), false, this.dz("of.options.NATURAL_TEXTURES"), aIF, booleanArray, C03340_aMb.bGp() ? booleanArray[1] : booleanArray[0]);
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        if (c02608_Ym != null) {
            object = c02608_Ym.getPackTweaks();
            boolean bl = C05125_db.getInstance().fK().q("ofCustomSky", true);
            ((C03710_abr)object).art().setValue(bl);
        }
        this.a(c02391_Uh.translate("of.options.CUSTOM_SKY", new Object[0]), C02108_PP.h("of.options.CUSTOM_SKY", 5), false, this.dz("of.options.CUSTOM_SKY"), aIJ, booleanArray, C05125_db.getInstance().fK().q("ofCustomSky", true) != false ? booleanArray[1] : booleanArray[0]);
        if (!C05125_db.iW.aeD()) {
            object = this.aJC.Tq();
            ((C02117_PY)object).setDisabled(true);
            ((C02117_PY)object).b(false, new String[]{C01883_LC.b("Your GPU doesn't support this feature (OpenGL 3.2 is needed)", new Object[0])});
        }
        this.a(c02391_Uh.translate("of.options.CUSTOM_ITEMS", new Object[0]), C02108_PP.h("of.options.CUSTOM_ITEMS", 5), false, this.dz("of.options.CUSTOM_ITEMS"), aIG, booleanArray, C05125_db.jX.isActive() ? booleanArray[1] : booleanArray[0]);
        this.a(c02391_Uh.translate("of.options.CUSTOM_ENTITY_MODELS", new Object[0]), C02108_PP.h("of.options.CUSTOM_ENTITY_MODELS", 5), false, this.dz("of.options.CUSTOM_ENTITY_MODELS"), aIH, booleanArray, booleanArray[0]);
        this.a(c02391_Uh.translate("of.options.CUSTOM_GUIS", new Object[0]), C02108_PP.h("of.options.CUSTOM_GUIS", 4), false, this.dz("of.options.CUSTOM_GUIS"), aII, booleanArray, C05125_db.getInstance().fK().q("ofCustomGuis", true) != false ? booleanArray[1] : booleanArray[0]);
        this.a(c02391_Uh.translate("options.screenEffectScale", new Object[0]), C02108_PP.h("options.screenEffectScale", 5), true, aIK, aIL, new Float[]{Float.valueOf(0.0f), Float.valueOf(100.0f)}, Float.valueOf((float)C05125_db.minecraft.getGameSettings().ahQ() * 100.0f));
        this.a(c02391_Uh.translate("options.fovEffectScale", new Object[0]), C02108_PP.h("options.fovEffectScale", 5), true, aIM, aIN, new Float[]{Float.valueOf(0.0f), Float.valueOf(100.0f)}, Float.valueOf((float)C05125_db.minecraft.getGameSettings().ahR() * 100.0f));
        c02108_PP.a(c02391_Uh.translate("gui.done", new Object[0]), new C02172_Qa(new C02276_SY(-100, 179)), C02108_PP.N02956_a.aGJ, new C02219_RU(this, c02108_PP, c02508_Ws));
        c02108_PP.b(new C02220_RV(this));
        object = c02108_PP.Tr();
        C05125_db.minecraft.k(object.dd());
    }

    private C02396_Um<Boolean> dz(String string) {
        return new C02221_RW(this, string);
    }

    private C02396_Um<Integer> dA(String string) {
        return new C02222_RX(this, string);
    }

    static /* synthetic */ int Uc() {
        return aIq;
    }

    static /* synthetic */ Float[] Ud() {
        return aIr;
    }

    public static enum N03054_a {
        NEAREST,
        LINEAR,
        BILINEAR,
        TRILINEAR;


        public String toString() {
            return C02108_PP.aGB.translate("of.options.mipmap." + this.name().toLowerCase(Locale.ROOT), new Object[0]);
        }

        public static int getGlConstant() {
            if (!C03210_aKD.bEz()) {
                return 9986;
            }
            C04963_azY c04963_azY = C05125_db.getInstance().fK();
            int n = c04963_azY.C("ofMipmapType", 0);
            boolean bl = c04963_azY.C("ofAfLevel", 1) > 1 || c04963_azY.C("ofAaLevel", 0) > 0;
            switch (n) {
                case 0: {
                    return 9984;
                }
                case 1: {
                    return 9986;
                }
                case 2: {
                    return bl ? 9985 : 9986;
                }
                case 3: {
                    return bl ? 9987 : 9986;
                }
            }
            return 9986;
        }
    }
}

