/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class C04393_aol {
    public static final int WIDTH = 7;
    public static final int HEIGHT = 6;
    private static final long bDR = C04393_aol.bw(7, 6);
    private static final long bDS = bDR * 63L;
    public long bDT;
    public long bDU;
    public int bDV = 0;

    public void clear() {
        this.bDT = 0L;
        this.bDU = 0L;
        this.bDV = 0;
    }

    public void e(C04393_aol c04393_aol) {
        this.bDT = c04393_aol.bDT;
        this.bDU = c04393_aol.bDU;
        this.bDV = c04393_aol.bDV;
    }

    public boolean gg(int n) {
        return (this.bDU & C04393_aol.gj(n)) == 0L;
    }

    public void gh(int n) {
        this.bDT ^= this.bDU;
        this.bDU |= this.bDU + C04393_aol.gk(n);
        ++this.bDV;
    }

    public void aRi() {
        this.bDT ^= this.bDU;
    }

    public boolean gi(int n) {
        return C04393_aol.T(this.bDT | this.bDU + C04393_aol.gk(n) & C04393_aol.gl(n));
    }

    public long aRj() {
        return this.bDT + this.bDU;
    }

    public int aRk() {
        return this.bDV;
    }

    public boolean aRl() {
        return this.bDV == 42;
    }

    public boolean aRm() {
        return (this.aRp() & this.aRn()) != 0L;
    }

    private long aRn() {
        return this.bDU + bDR & bDS;
    }

    public long aRo() {
        long l = this.bDU + bDR & bDS;
        long l2 = this.aRq();
        long l3 = l & l2;
        if (l3 != 0L) {
            if ((l3 & l3 - 1L) != 0L) {
                return 0L;
            }
            l = l3;
        }
        return l & (l2 >> 1 ^ 0xFFFFFFFFFFFFFFFFL);
    }

    private long aRp() {
        return C04393_aol.d(this.bDT, this.bDU);
    }

    private long aRq() {
        return C04393_aol.d(this.bDT ^ this.bDU, this.bDU);
    }

    public int S(long l) {
        return Long.bitCount(C04393_aol.d(this.bDT | l, this.bDU));
    }

    public static boolean T(long l) {
        return C04393_aol.U(l) || C04393_aol.V(l) || C04393_aol.W(l) || C04393_aol.X(l);
    }

    private static boolean U(long l) {
        long l2 = l & l >> 7;
        return (l2 & l2 >> 14) != 0L;
    }

    private static boolean V(long l) {
        long l2 = l & l >> 1;
        return (l2 & l2 >> 2) != 0L;
    }

    private static boolean W(long l) {
        long l2 = l & l >> 6;
        return (l2 & l2 >> 12) != 0L;
    }

    private static boolean X(long l) {
        long l2 = l & l >> 8;
        return (l2 & l2 >> 16) != 0L;
    }

    private static long gj(int n) {
        return 32L << n * 7;
    }

    private static long gk(int n) {
        return 1L << n * 7;
    }

    public static long gl(int n) {
        return 63L << n * 7;
    }

    private static long bw(int n, int n2) {
        if (n == 0) {
            return 0L;
        }
        return C04393_aol.bw(n - 1, n2) | 1L << (n - 1) * (n2 + 1);
    }

    private static long d(long l, long l2) {
        return (C04393_aol.Y(l) | C04393_aol.Z(l) | C04393_aol.aa(l) | C04393_aol.ab(l)) & (bDS ^ l2);
    }

    private static long Y(long l) {
        long l2 = l << 7 & l << 14;
        long l3 = l2 & l << 21;
        l3 |= l2 & l >> 7;
        l2 = l >> 7 & l >> 14;
        l3 |= l2 & l << 7;
        return l3 |= l2 & l >> 21;
    }

    private static long Z(long l) {
        return l << 1 & l << 2 & l << 3;
    }

    private static long aa(long l) {
        long l2 = l << 8 & l << 16;
        long l3 = l2 & l << 24;
        l3 |= l2 & l >> 8;
        l2 = l >> 8 & l >> 16;
        l3 |= l2 & l << 8;
        return l3 |= l2 & l >> 24;
    }

    private static long ab(long l) {
        long l2 = l << 6 & l << 12;
        long l3 = l2 & l << 18;
        l3 |= l2 & l >> 6;
        l2 = l >> 6 & l >> 12;
        l3 |= l2 & l << 6;
        return l3 |= l2 & l >> 18;
    }

    public static Set<C04393_aol> gm(int n) {
        return C04393_aol.b(new C04393_aol(), n);
    }

    private static Set<C04393_aol> b(C04393_aol c04393_aol, int n) {
        long l = c04393_aol.aRo();
        if (l == 0L) {
            return null;
        }
        HashSet<C04393_aol> hashSet = new HashSet<C04393_aol>();
        C04393_aol c04393_aol2 = new C04393_aol();
        for (int i = 0; i < 7; ++i) {
            Object object;
            if ((l & C04393_aol.gl(i)) == 0L) continue;
            if (n == 1) {
                object = new C04393_aol();
                ((C04393_aol)object).e(c04393_aol);
                ((C04393_aol)object).gh(i);
                hashSet.add((C04393_aol)object);
                continue;
            }
            c04393_aol2.e(c04393_aol);
            c04393_aol2.gh(i);
            object = C04393_aol.b(c04393_aol2, n - 1);
            if (object == null) continue;
            hashSet.addAll((Collection<C04393_aol>)object);
        }
        return hashSet;
    }

    public boolean equals(Object object) {
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C04393_aol c04393_aol = (C04393_aol)object;
        return this.bDT == c04393_aol.bDT && this.bDU == c04393_aol.bDU && this.bDV == c04393_aol.bDV;
    }

    public int hashCode() {
        return Objects.hash(this.bDT, this.bDU, this.bDV);
    }
}

