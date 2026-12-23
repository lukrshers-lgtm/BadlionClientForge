/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02524_XH;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06909_V;

public class C02428_VR {
    private static final boolean aLC = !C05125_db.getInstance().fr().is1_17AndUp();
    private static final boolean aLD = C05125_db.getInstance().fr().is1_19AndUp();
    private static float aug;
    private static float auh;
    private static float aui;
    private static float auj;

    public static boolean adD() {
        if (aLC) {
            return C05125_db.iW.adD();
        }
        if (C05125_db.iV.isPresent()) {
            return C05125_db.iV.get().Wh().aim() != 3;
        }
        if (aLD) {
            return C03210_aKD.bEz() && C05125_db.getInstance().fK().C("ofFogType", 1) != 3;
        }
        return true;
    }

    public static float adE() {
        if (aLC) {
            return aug;
        }
        return C06909_V.RGBA.getRedF(C05125_db.iW.aei());
    }

    public static float adF() {
        if (aLC) {
            return auh;
        }
        return C06909_V.RGBA.getGreenF(C05125_db.iW.aei());
    }

    public static float adG() {
        if (aLC) {
            return aui;
        }
        return C06909_V.RGBA.getBlueF(C05125_db.iW.aei());
    }

    public static float adH() {
        if (aLC) {
            return auj;
        }
        return C06909_V.RGBA.getAlphaF(C05125_db.iW.aei());
    }

    public static void y(float f2, float f3, float f4, float f5) {
        aug = C02524_XH.v(f2, 0.0f, 1.0f);
        auh = C02524_XH.v(f3, 0.0f, 1.0f);
        aui = C02524_XH.v(f4, 0.0f, 1.0f);
        auj = C02524_XH.v(f5, 0.0f, 1.0f);
    }
}

