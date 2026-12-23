/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.hooks;

import net.badlion.a.C02404_Uu;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02537_XU;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C03274_aLO;
import net.badlion.a.C05125_db;

public class C06402_j {
    public static final C02474_WK aoO = C05125_db.jd.dY("blc/textures/white.png");
    public static boolean aoP = true;
    public static boolean aoQ = false;

    private C06402_j() {
    }

    public static boolean a(C02599_Yd c02599_Yd, float f2, C02404_Uu c02404_Uu, boolean bl, float f3, float f4) {
        C03274_aLO[] c03274_aLOArray = C05125_db.jU.bFZ();
        if (c02599_Yd == null || c03274_aLOArray == null) {
            return false;
        }
        int n = C06402_j.b(c02599_Yd.anj());
        int n2 = n - C05125_db.jU.bGa();
        if (n2 >= 0 && n2 < c03274_aLOArray.length) {
            C03274_aLO c03274_aLO = c03274_aLOArray[n2];
            if (c03274_aLO == null) {
                return false;
            }
            return c03274_aLO.a(c02599_Yd, f2, c02404_Uu, bl, f3, f4);
        }
        return false;
    }

    private static int b(C02537_XU c02537_XU) {
        int n = c02537_XU.getId();
        if (n == Integer.MIN_VALUE) {
            n = 0;
        }
        return n;
    }
}

