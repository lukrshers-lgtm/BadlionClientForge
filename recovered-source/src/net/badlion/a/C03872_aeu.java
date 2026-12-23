/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.BitSet;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02567_Xy;
import net.badlion.a.C02604_Yi;
import net.badlion.a.C03793_adU;
import net.badlion.a.C03795_adW;
import net.badlion.a.C05125_db;

public class C03872_aeu {
    public static final byte aYR = -16;
    private final C02604_Yi[] aYS;
    private final C03795_adW aXA;
    private final BitSet aYT = new BitSet();
    private final byte[] aYU;
    private final C02567_Xy aYV = C05125_db.minecraft.Vs().U(0, 0, 0);

    public C03872_aeu(C02604_Yi[] c02604_YiArray, C03795_adW c03795_adW) {
        this.aYS = c02604_YiArray;
        this.aXA = c03795_adW;
        this.aYU = new byte[c02604_YiArray.length * 16 * 16 * 382 - -68];
    }

    public void avd() {
        this.ave();
        this.avf();
    }

    private void ave() {
        for (int i = 382; i > -68; --i) {
            for (int j = 0; j < 64; ++j) {
                for (int k = 0; k < 64; ++k) {
                    C02541_XY c02541_XY = this.X(j, i, k);
                    if (!c02541_XY.amt()) continue;
                    int n = this.u(j, i, k);
                    this.aYT.set(n);
                }
            }
        }
    }

    private void avf() {
        for (int i = 382; i > -68; --i) {
            for (int j = 0; j < 64; ++j) {
                for (int k = 0; k < 64; ++k) {
                    int n = this.Y(j, i, k);
                    if (n <= 0) continue;
                    this.b(j, i, k, n, true);
                }
            }
        }
    }

    private void b(int n, int n2, int n3, int n4, boolean bl) {
        int n5 = this.u(n, n2, n3);
        boolean bl2 = this.aYT.get(n5);
        if (bl2 && !bl) {
            return;
        }
        if (!bl2) {
            byte by = this.aYU[n5];
            byte by2 = (byte)(by & 0xF);
            if (n4 <= by2) {
                return;
            }
            this.aYU[n5] = (byte)(by & 0xF0 | n4);
        }
        if (n4 == 1) {
            return;
        }
        if (n < 63) {
            this.b(n + 1, n2, n3, n4 - 1, false);
        }
        if (n > 0) {
            this.b(n - 1, n2, n3, n4 - 1, false);
        }
        if (n2 < 381) {
            this.b(n, n2 + 1, n3, n4 - 1, false);
        }
        if (n2 > -68) {
            this.b(n, n2 - 1, n3, n4 - 1, false);
        }
        if (n3 < 63) {
            this.b(n, n2, n3 + 1, n4 - 1, false);
        }
        if (n3 > 0) {
            this.b(n, n2, n3 - 1, n4 - 1, false);
        }
    }

    private C02541_XY X(int n, int n2, int n3) {
        int n4 = n / 16;
        int n5 = n3 / 16;
        int n6 = n4 * 4 + n5;
        C02604_Yi c02604_Yi = this.aYS[n6];
        return c02604_Yi.k(this.aYV.N(n % 16, n2, n3 % 16));
    }

    private int Y(int n, int n2, int n3) {
        int n4 = n / 16;
        int n5 = n3 / 16;
        int n6 = n4 * 4 + n5;
        C02604_Yi c02604_Yi = this.aYS[n6];
        return c02604_Yi.r(this.aYV.N(n % 16, n2, n3 % 16));
    }

    public byte Z(int n, int n2, int n3) {
        int n4 = this.u(n -= this.aXA.auP(), n2, n3 -= this.aXA.auQ());
        if (this.aYT.get(n4)) {
            return -16;
        }
        return (byte)(this.aYU[n4] | 0xFFFFFFF0);
    }

    private int u(int n, int n2, int n3) {
        int n4 = n & (1 << 4 + C03793_adU.aXh) - 1;
        int n5 = C02524_XH.O(n2, -68, 382);
        int n6 = n3 & (1 << 4 + C03793_adU.aXh) - 1;
        return (n5 - -68 << 8 + (C03793_adU.aXh << 1)) + (n4 << 4 + C03793_adU.aXh) + n6;
    }
}

