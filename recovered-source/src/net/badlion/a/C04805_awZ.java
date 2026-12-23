/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.File;
import java.io.FileInputStream;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04805_awZ {
    private static final Logger LOGGER = LogManager.getLogger(C04805_awZ.class);
    public static final C02444_Vh clt = C05125_db.minecraft.UX().b(C05125_db.getInstance().fr().ordinal() > C02749_aBT.v1_12.ordinal() ? C02382_UY.GRASS_BLOCK : C02382_UY.GRASS);

    public static C02425_VO t(File file) {
        try {
            return C05125_db.minecraft.Vq().f(new FileInputStream(file));
        }
        catch (Exception exception) {
            LOGGER.warn("Failed compressed read, trying normal read...", (Throwable)exception);
            return C05125_db.minecraft.Vq().l(file);
        }
    }

    public static C02444_Vh kV(String string) {
        C02474_WK c02474_WK = null;
        int n = 0;
        String[] stringArray = string.split(",");
        if (stringArray.length >= 1) {
            c02474_WK = C05125_db.jd.dY(stringArray[0]);
            if (stringArray.length >= 2) {
                try {
                    n = Integer.parseInt(stringArray[1]);
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
        if (c02474_WK == null) {
            return clt;
        }
        C02444_Vh c02444_Vh = C05125_db.minecraft.UX().a(C05125_db.minecraft.UX().m(c02474_WK), 1, n);
        if (!c02444_Vh.isEmpty()) {
            return c02444_Vh;
        }
        C02444_Vh c02444_Vh2 = C05125_db.minecraft.UX().a(C05125_db.minecraft.UX().n(c02474_WK), 1, n);
        if (!c02444_Vh2.isEmpty()) {
            return c02444_Vh2;
        }
        return clt;
    }

    public static C02444_Vh w(C02425_VO c02425_VO) {
        C02444_Vh c02444_Vh = clt.aaM();
        if (c02425_VO != null && c02425_VO.ej("Icon")) {
            c02444_Vh.c(c02425_VO.en("Icon"));
            if (c02444_Vh.isEmpty()) {
                c02444_Vh = clt;
            }
        }
        return c02444_Vh;
    }

    public static C02444_Vh u(File file) {
        try {
            return C04805_awZ.w(C04805_awZ.t(file));
        }
        catch (Exception exception) {
            LOGGER.error("Failed to read schematic icon!", (Throwable)exception);
            return clt;
        }
    }
}

