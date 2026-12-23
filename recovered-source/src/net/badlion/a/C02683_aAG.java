/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02680_aAD;
import net.badlion.clientcommon.util.C06909_V;

public class C02683_aAG {
    public final float x;
    public final float y;
    public final float z;
    public final float cqU;
    public final float cqV;
    public final int cqW;
    private byte aXY;

    public C02683_aAG(float f2, float f3, float f4, float f5, float f6, int n) {
        this.x = f2;
        this.y = f3;
        this.z = f4;
        this.cqU = f5;
        this.cqV = f6;
        this.cqW = C06909_V.ARGB.to(C06909_V.RGBA, n);
    }

    public void c(C02680_aAD c02680_aAD) {
        byte by = C02683_aAG.e(c02680_aAD);
        this.aXY = (byte)(this.aXY | by);
    }

    public boolean d(C02680_aAD c02680_aAD) {
        byte by = C02683_aAG.e(c02680_aAD);
        return (by & this.aXY) == by;
    }

    private static byte e(C02680_aAD c02680_aAD) {
        switch (c02680_aAD) {
            case UP: {
                return 1;
            }
            case DOWN: {
                return 2;
            }
            case NORTH: {
                return 4;
            }
            case SOUTH: {
                return 8;
            }
            case EAST: {
                return 16;
            }
            case WEST: {
                return 32;
            }
        }
        return 0;
    }
}

