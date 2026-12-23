/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.hooks;

import net.badlion.a.C01855_Kb;
import net.badlion.a.C01980_Mu;
import net.badlion.a.C02058_OS;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06397_e {
    private static Logger aoK = LogManager.getLogger(C06397_e.class);

    @C02746_aBQ
    public static void MinecraftHandleDisplayResize(int n, int n2) {
        C02608_Ym c02608_Ym;
        if (n == 0 || n2 == 0) {
            return;
        }
        int n3 = C05125_db.minecraft.UI();
        int n4 = C05125_db.minecraft.UJ();
        int n5 = C05125_db.minecraft.UG();
        int n6 = C05125_db.minecraft.UH();
        if (n5 > 0 && n6 > 0) {
            C01855_Kb.DISPLAY_MULTIPLIER = (float)n4 / (float)n6;
        } else {
            aoK.warn("Invalid canvas dimensions! " + n + " : " + n2 + " : " + n3 + " : " + n4 + " : " + n5 + " : " + n6);
        }
        C05125_db c05125_db = C05125_db.getInstance();
        if (c05125_db == null) {
            return;
        }
        if (c05125_db.getModProfileManager() != null) {
            c05125_db.getModProfileManager().aoo().j(n3, n4);
        }
        if ((c02608_Ym = c05125_db.getActiveModProfile()) != null) {
            c02608_Ym.getReplay().azo().bl(n, n2);
        }
        c05125_db.fI().j(n3, n4);
        if (C05125_db.getInstance().fr().is1_18AndUp()) {
            C02058_OS.aD(n, n2);
        }
        if (c02608_Ym != null && C05125_db.getInstance().fY().lC != null) {
            MutableDouble mutableDouble = c02608_Ym.getBetterframesConfig().getAmdfsrRes();
            C05125_db.getInstance().fY().lC.as((int)((double)n * mutableDouble.doubleValue()), (int)((double)n2 * mutableDouble.doubleValue()));
        }
        C01980_Mu.awC.resize(n3, n4);
    }
}

