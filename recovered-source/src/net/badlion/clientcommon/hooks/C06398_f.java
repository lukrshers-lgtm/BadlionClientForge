/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.hooks;

import net.badlion.a.C01961_Mb;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C03340_aMb;
import net.badlion.a.C03372_aNG;
import net.badlion.a.C03416_aNy;
import net.badlion.a.C04782_awC;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;
import net.badlion.clientcommon.hooks.C06395_c;
import net.badlion.clientcommon.hooks.C06396_d;
import net.badlion.clientcommon.hooks.C06399_g;

public class C06398_f {
    private static int Xk;
    public static int Se;
    private static int aoL;

    public static void cU(boolean bl) {
        C06396_d.SERVER_VIEW_DISTANCE = -1;
        C05125_db c05125_db = C05125_db.getInstance();
        c05125_db.getPlayerVisManager().LW();
        c05125_db.getWrapper().getActiveModProfile().getNewMiniMap().bjC();
        C05125_db.jT.clearCache();
        C03416_aNy.bHa();
        if (bl) {
            if (C03372_aNG.isAvailable()) {
                C03372_aNG.bHx().bHu();
            }
            C03340_aMb.clearCache();
            C05125_db.jY.clearCache();
            C06395_c.aoz.clear();
            C02807_aCY c02807_aCY = c05125_db.eY();
            c02807_aCY.bsb().invalidateAll();
            c02807_aCY.bsc().clear();
            c02807_aCY.bso();
            c02807_aCY.bsh();
            c02807_aCY.bss().cleanUp();
            c05125_db.fa().boZ();
            C05125_db.jn.clearCache();
            C05125_db.customFontManager.clearCache();
        }
    }

    public static void KN() {
        C05125_db.minecraft.q(new C06399_g());
        C01961_Mb.Nb().MY();
        C04782_awC.reloadTextures();
    }

    public static void KO() {
        ++Xk;
        C05125_db.jT.KO();
        C05125_db.jV.tick();
        if (C03372_aNG.isAvailable()) {
            C03372_aNG.bHx().bHv();
        }
        if (!C05125_db.minecraft.Vt()) {
            ++aoL;
        }
    }

    public static void KP() {
        C06223_yM.TF = 0;
    }

    public static int KQ() {
        return Xk;
    }

    public static void KR() {
        ++Se;
    }

    public static int yi() {
        return Se;
    }

    public static int KS() {
        return aoL;
    }
}

