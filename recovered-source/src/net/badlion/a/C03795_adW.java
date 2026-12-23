/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C05125_db;
import org.joml.Vector3dc;

public class C03795_adW {
    private final int x;
    private final int z;

    public C03795_adW(int n, int n2) {
        this.x = n;
        this.z = n2;
    }

    public static C03795_adW bg(int n, int n2) {
        return new C03795_adW(n / 4, n2 / 4);
    }

    public static C03795_adW bh(int n, int n2) {
        return new C03795_adW(Math.floorDiv(n, 64), Math.floorDiv(n2, 64));
    }

    public static C03795_adW b(DataInputStream dataInputStream) {
        return new C03795_adW(dataInputStream.readInt(), dataInputStream.readInt());
    }

    public void write(DataOutputStream dataOutputStream) {
        dataOutputStream.writeInt(this.x);
        dataOutputStream.writeInt(this.z);
    }

    public int auN() {
        return this.x * 4;
    }

    public int auO() {
        return this.z * 4;
    }

    public int auP() {
        return this.x * 16 * 4;
    }

    public int auQ() {
        return this.z * 16 * 4;
    }

    public int auR() {
        return (this.x + 1) * 16 * 4 - 1;
    }

    public int auS() {
        return (this.z + 1) * 16 * 4 - 1;
    }

    public long asLong() {
        return (long)this.x & 0xFFFFFFFFL | ((long)this.z & 0xFFFFFFFFL) << 32;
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
        if (!(object instanceof C03795_adW)) {
            return false;
        }
        C03795_adW c03795_adW = (C03795_adW)object;
        return this.x == c03795_adW.x && this.z == c03795_adW.z;
    }

    public double auT() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return Double.MAX_VALUE;
        }
        double d2 = c02374_UQ.lO() - (double)this.auP() - 32.0;
        double d3 = Math.max(0.0, Math.abs(c02374_UQ.lP() - 150.0) - 170.0);
        double d4 = c02374_UQ.lQ() - (double)this.auQ() - 32.0;
        return d2 * d2 + d3 * d3 + d4 * d4;
    }

    public double c(Vector3dc vector3dc) {
        double d2 = vector3dc.x() - (double)this.auP() - 32.0;
        double d3 = vector3dc.z() - (double)this.auQ() - 32.0;
        return d2 * d2 + d3 * d3;
    }

    public C03795_adW es(int n) {
        return new C03795_adW(this.x / n, this.z / n);
    }

    public int auU() {
        return this.x;
    }

    public int auV() {
        return this.z;
    }

    public double a(C03795_adW c03795_adW) {
        return Math.pow(c03795_adW.auP() - this.auP(), 2.0) + Math.pow(c03795_adW.auQ() - this.auQ(), 2.0);
    }
}

