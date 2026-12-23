/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Math
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.util.C07034_ci;
import org.joml.Math;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class C04432_apX
extends C04054_aiQ {
    private static final Map<String, Vector3ic> bMX = new HashMap<String, Vector3ic>();
    private static final Map<String, Vector3ic> bMY = new HashMap<String, Vector3ic>();
    private static final C02797_aCO bMZ = new C02797_aCO(-16711936);
    private static final C02797_aCO bNa = new C02797_aCO(0x5500FF00);
    private N05628_a bNb = null;
    private String bNc = null;
    @C04045_aiH
    private final C04170_aka.N05315_a bNd = new C04170_aka.N05315_a().aHX().hq("You completed your rescue quest! Visit the Town Board to claim the rewards.").a((c04171_akb, matcher) -> {
        this.bNc = null;
    });

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (C05125_db.minecraft.UT() == null || !C05125_db.minecraft.UT().afO() || !(c02374_UQ.Zi() instanceof C02437_Va)) {
            return;
        }
        C02437_Va c02437_Va = (C02437_Va)c02374_UQ.Zi();
        if (c02437_Va.ZR() == null || !C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR()).equals("Rescue")) {
            return;
        }
        C02444_Vh c02444_Vh = c02437_Va.cJ(22);
        if (c02444_Vh.isEmpty() || !c02444_Vh.aaH()) {
            return;
        }
        List<String> list = c02444_Vh.dB(false);
        if (list.isEmpty() || !C02489_WZ.getTextWithoutFormattingCodes(list.get(list.size() - 1)).equals("In progress")) {
            return;
        }
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).trim();
        if (!string.isEmpty()) {
            this.bNc = String.valueOf(string.charAt(0));
            double d2 = Math.abs((double)(c02374_UQ.lO() + 580.0)) + Math.abs((double)(c02374_UQ.lP() - 100.0)) + Math.abs((double)(c02374_UQ.lQ() + 687.0));
            this.bNb = d2 > 100.0 ? N05628_a.MAGE : N05628_a.BARBARIAN;
        }
    }

    @C04045_aiH
    private void f(C05244_fo c05244_fo) {
        if (!c05244_fo.lb()) {
            return;
        }
        this.bNc = null;
        this.bNb = null;
    }

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        if (this.bNc == null || this.bNb == null) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.showHostageWaypoints.isFalse()) {
            return;
        }
        Vector3ic vector3ic = this.bNb == N05628_a.BARBARIAN ? bMX.get(this.bNc) : bMY.get(this.bNc);
        float f2 = C05125_db.minecraft.US().akf();
        if (vector3ic != null) {
            C07034_ci.a((double)vector3ic.x(), (double)vector3ic.y(), (double)vector3ic.z(), 1.0, 2.0, 1.0, bMZ, false, false, f2);
            C07034_ci.a((double)vector3ic.x(), (double)vector3ic.y(), (double)vector3ic.z(), 1.0, 2.0, 1.0, bNa, true, false, f2);
            C07034_ci.a((double)vector3ic.x() + 0.5, (double)vector3ic.y() + 2.5, (double)vector3ic.z() + 0.5, "Hostage", false, true, false, f2);
        }
    }

    static {
        bMX.put("\u24b6", (Vector3ic)new Vector3i(16, 148, -929));
        bMX.put("\u24b7", (Vector3ic)new Vector3i(-37, 122, -1020));
        bMX.put("\u24b8", (Vector3ic)new Vector3i(-30, 137, -888));
        bMX.put("\u24b9", (Vector3ic)new Vector3i(-6, 156, -881));
        bMY.put("\u24b6", (Vector3ic)new Vector3i(-664, 124, -981));
        bMY.put("\u24b7", (Vector3ic)new Vector3i(-635, 160, -1056));
        bMY.put("\u24b8", (Vector3ic)new Vector3i(-726, 123, -997));
        bMY.put("\u24b9", (Vector3ic)new Vector3i(-685, 124, -1049));
    }

    static enum N05628_a {
        BARBARIAN,
        MAGE;

    }
}

