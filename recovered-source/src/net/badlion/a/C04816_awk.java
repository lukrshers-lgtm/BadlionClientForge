/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02484_WU;

public class C04816_awk {
    private int x;
    private int z;

    public C04816_awk() {
    }

    public C04816_awk(int n, int n2) {
        this.bG(n, n2);
    }

    public C04816_awk bG(int n, int n2) {
        this.x = n;
        this.z = n2;
        return this;
    }

    public boolean J(int n, int n2, int n3, int n4) {
        int n5 = this.x;
        int n6 = this.z;
        int n7 = this.x + 16;
        int n8 = this.z + 16;
        return n5 <= n3 && n6 <= n4 && n <= n7 && n2 <= n8;
    }

    public int getX() {
        return this.x;
    }

    public int getZ() {
        return this.z;
    }

    public int auN() {
        return this.x * 16;
    }

    public int auO() {
        return this.z * 16;
    }

    public int bjV() {
        return this.auN() << 4;
    }

    public int bjW() {
        return this.auO() << 4;
    }

    public int hashCode() {
        int n = 1664525 * this.x + 1013904223;
        int n2 = 1664525 * (this.z ^ 0xDEADBEEF) + 1013904223;
        return n ^ n2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof C04816_awk)) {
            return false;
        }
        C04816_awk c04816_awk = (C04816_awk)object;
        return this.x == c04816_awk.x && this.z == c04816_awk.z;
    }

    public static C04816_awk b(C02484_WU c02484_WU) {
        return C04816_awk.bH(c02484_WU.aNr, c02484_WU.aNs);
    }

    public static C04816_awk bH(int n, int n2) {
        return new C04816_awk(n / 16, n2 / 16);
    }
}

