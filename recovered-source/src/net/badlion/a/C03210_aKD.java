/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03213_aKG;
import net.badlion.a.C03221_aKO;
import net.badlion.a.C03282_aLW;
import net.badlion.a.C03340_aMb;
import net.badlion.a.C03416_aNy;
import net.badlion.a.C04963_azY;
import net.badlion.a.C05125_db;

public final class C03210_aKD {
    private static volatile Boolean cLa = null;

    private C03210_aKD() {
    }

    public static boolean bEz() {
        if (cLa == null) {
            cLa = !C05125_db.getInstance().ft() && C05125_db.getInstance().fr().is1_19AndUp();
        }
        return cLa;
    }

    public static boolean bEA() {
        String string = C05125_db.getInstance().getWrapper().getVersionName();
        return "{client_version}".equals(string) || string.contains("TEST") || string.contains("CUSTOM");
    }

    public static void init() {
        C04963_azY c04963_azY = C05125_db.getInstance().fK();
        C03340_aMb.update(c04963_azY.q("ofNaturalTextures", false));
        C03416_aNy.update(c04963_azY.q("ofSmartAnimations", false));
        C05125_db.jU.hG(c04963_azY.q("ofCustomColors", true));
        C05125_db.jT.update(c04963_azY.q("ofRandomEntities", true));
        C03221_aKO.update(c04963_azY.q("ofBetterSnow", false));
        C03282_aLW.update(c04963_azY.C("ofDynamicLights", 0));
        C03213_aKG.update(c04963_azY.C("ofBetterGrass", 3));
        C05125_db.jW.update(c04963_azY.q("ofEmissiveTextures", false));
        C05125_db.jX.update(c04963_azY.q("ofCustomItems", true));
        C05125_db.jY.update(c04963_azY.C("ofConnectedTextures", 3));
    }
}

