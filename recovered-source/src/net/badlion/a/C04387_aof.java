/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.util.C07034_ci;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class C04387_aof
extends C04054_aiQ {
    private static final N05575_a[] bDq = new N05575_a[]{new N05575_a(5, -62, 71, -83), new N05575_a(1, -44, 71, -62), new N05575_a(11, -66, 72, -119), new N05575_a(3, -33, 70, -134), new N05575_a(6, -110, 73, -107), new N05575_a(10, -89, 73, -115), new N05575_a(4, -39, 71, -95), new N05575_a(14, -69, 65, -63)};
    public static final String bDr = "Hacked Terminal Color Picker";
    public static final String bDs = "RETRO_ENCABULATING_VISOR";

    public void cZ(float f2) {
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        if (!C04617_asx.isInTheRift() || c04083_ait.riftTerminalHelper.isFalse()) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        String string = C04569_asB.ad(c02374_UQ.cI(4));
        if (!bDs.equals(string)) {
            return;
        }
        for (N05575_a n05575_a : bDq) {
            n05575_a.cM(f2);
        }
    }

    public void a(int n, float f2, float f3, C02444_Vh c02444_Vh) {
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        if (!C04617_asx.isInTheRift() || c04083_ait.riftTerminalHelper.isFalse()) {
            return;
        }
        if (c02444_Vh == null || c02444_Vh.isEmpty() || c02444_Vh.kC() == null) {
            return;
        }
        if (C05125_db.minecraft.UQ() == null || C05125_db.minecraft.UQ().Zi() == null || !(C05125_db.minecraft.UQ().Zi() instanceof C02437_Va)) {
            return;
        }
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR());
        if (bDr.equals(string)) {
            if (!c02444_Vh.aba()) {
                return;
            }
            if (c02444_Vh.aaJ() == this.aQY()) {
                C05265_gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, new C02797_aCO(0.0f, 1.0f, 0.0f, 1.0f));
            }
            return;
        }
        if (n < 9 || !string.equals("Hacking") && !string.startsWith("Hacking ") || n > 53 || !c02444_Vh.kC().aae()) {
            return;
        }
        int n2 = n / 9 - 1;
        C02444_Vh c02444_Vh2 = c02437_Va.cJ(2 + n2);
        if (c02444_Vh2.isEmpty() || c02444_Vh2.kC() == null || !c02444_Vh2.kC().aae()) {
            return;
        }
        int n3 = c02444_Vh2.getStackSize();
        if (n3 != c02444_Vh.getStackSize()) {
            return;
        }
        int n4 = n % 9 - 2;
        if (n4 == n2) {
            C05265_gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, new C02797_aCO(0.0f, 1.0f, 0.0f, 1.0f));
        } else {
            C05265_gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, new C02797_aCO(1.0f, 0.0f, 0.0f, 1.0f));
        }
    }

    private int aQY() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return -1;
        }
        int n = -1;
        double d2 = Double.POSITIVE_INFINITY;
        for (N05575_a n05575_a : bDq) {
            double d3 = n05575_a.J(c02374_UQ);
            if (!(d3 < d2)) continue;
            d2 = d3;
            n = n05575_a.getColor();
        }
        return n;
    }

    private static class N05575_a {
        private final int color;
        private final Vector3ic bDt;

        public N05575_a(int n, int n2, int n3, int n4) {
            this.color = n;
            this.bDt = new Vector3i(n2, n3, n4);
        }

        public double J(C02367_UJ c02367_UJ) {
            return this.bDt.distanceSquared((int)c02367_UJ.lO(), (int)c02367_UJ.lP(), (int)c02367_UJ.lQ());
        }

        public int getColor() {
            return this.color;
        }

        public void cM(float f2) {
            C07034_ci.a((double)this.bDt.x() + 0.5, this.bDt.y() + 1, (double)this.bDt.z() + 0.5, (Object)((Object)C02489_WZ.LIGHT_PURPLE) + "TERMINAL!", false, true, false, true, f2);
        }
    }
}

