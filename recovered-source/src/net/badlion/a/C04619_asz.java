/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02417_VG;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C05125_db;
import org.joml.Vector3dc;

public class C04619_asz {
    private static final int bXa = 4;
    private static final Map<UUID, Vector3dc> bXb = new HashMap<UUID, Vector3dc>();

    public static boolean c(C02438_Vb c02438_Vb) {
        if (!(c02438_Vb instanceof C02437_Va)) {
            return false;
        }
        int n = ((C02437_Va)c02438_Vb).ZS() - 5;
        C02444_Vh c02444_Vh = c02438_Vb.cJ(n);
        if (!c02444_Vh.isEmpty()) {
            if (c02444_Vh.kC().aas() && c02444_Vh.aaH() && C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).equals("Sell Item")) {
                return true;
            }
            List<String> list = c02444_Vh.dB(false);
            for (String string : list) {
                if (!C02489_WZ.getTextWithoutFormattingCodes(string).equals("Click to buyback!")) continue;
                return true;
            }
        }
        return false;
    }

    public static boolean Y(C02367_UJ c02367_UJ) {
        for (Vector3dc vector3dc : bXb.values()) {
            if (!(C04619_asz.c(c02367_UJ, vector3dc.x(), vector3dc.y(), vector3dc.z()) <= 4.0)) continue;
            return true;
        }
        return false;
    }

    public static double c(C02367_UJ c02367_UJ, double d2, double d3, double d4) {
        double d5 = c02367_UJ.lO() - d2;
        double d6 = c02367_UJ.lP() - d3;
        double d7 = c02367_UJ.lQ() - d4;
        return d5 * d5 + d6 * d6 + d7 * d7;
    }

    public static boolean Z(C02367_UJ c02367_UJ) {
        if (!c02367_UJ.WD() || c02367_UJ.lb()) {
            return false;
        }
        return c02367_UJ.WM().version() == 2 && c02367_UJ.Xw() == 20.0f && !c02367_UJ.Xx();
    }

    public static boolean aa(C02367_UJ c02367_UJ) {
        if (!c02367_UJ.WD() || c02367_UJ.lb()) {
            return false;
        }
        C02417_VG c02417_VG = C05125_db.minecraft.UZ();
        if (c02417_VG == null) {
            return false;
        }
        UUID uUID = c02367_UJ.WM();
        return uUID.version() == 4 && c02417_VG.o(uUID) != null;
    }

    public static boolean ab(C02367_UJ c02367_UJ) {
        if (!c02367_UJ.WD() || c02367_UJ.lb()) {
            return false;
        }
        return c02367_UJ.WM().version() == 2;
    }

    public static Map<UUID, Vector3dc> baT() {
        return bXb;
    }
}

