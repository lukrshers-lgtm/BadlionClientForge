/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04486_aqY;
import net.badlion.a.C04542_arb;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05234_fe;

public class C04541_ara
extends C04054_aiQ {
    private static final int[] bQS = new int[]{12, 13, 14, 21, 22, 23, 30, 31, 32};
    private static final HashMap<Integer, Integer> bQT = new C04542_arb();
    private final transient int[] bQU = new int[9];

    @C04045_aiH
    private void l(C05223_fT c05223_fT) {
        int n;
        if (!this.aXL()) {
            return;
        }
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        for (int i = 0; i < 9; ++i) {
            int n2 = bQS[i];
            C02448_Vl c02448_Vl = c02437_Va.cK(n2);
            if (c02448_Vl == null || !c02448_Vl.abv()) {
                return;
            }
            n = c02448_Vl.la().aaJ();
            if (bQT.containsKey(n)) continue;
            return;
        }
        int[] nArray = new int[9];
        int[] nArray2 = new int[9];
        int n3 = 10000;
        for (n = 0; n < 5; ++n) {
            int n4 = 0;
            for (int i = 0; i < 9; ++i) {
                int n5 = bQS[i];
                C02448_Vl c02448_Vl = c02437_Va.cK(n5);
                int n6 = c02448_Vl.la().aaJ();
                int n7 = bQT.get(n6);
                nArray[i] = n7 - n > 2 ? (n7 - n - 5) % 5 : (n7 - n < -2 ? (n7 - n + 5) % 5 : n7 - n);
                n4 += Math.abs(nArray[i]);
            }
            if (n4 >= n3) continue;
            n3 = n4;
            nArray2 = (int[])nArray.clone();
        }
        System.arraycopy(nArray2, 0, this.bQU, 0, 9);
    }

    @C04045_aiH
    private void d(C05234_fe c05234_fe) {
        if (!this.aXL()) {
            return;
        }
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        for (int i = 0; i < 9; ++i) {
            int n = bQS[i];
            int n2 = this.bQU[i];
            C04486_aqY.a(c02437_Va.cK(n), null, n2);
        }
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.aXL();
    }

    private boolean aXL() {
        return C04569_asB.bbc().filter(string -> string.equals("Change all to same color!")).isPresent();
    }

    public boolean aUL() {
        return this.aXL();
    }
}

