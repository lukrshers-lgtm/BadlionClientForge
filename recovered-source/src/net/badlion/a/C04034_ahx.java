/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03986_ahB;
import net.badlion.a.C03997_ahM;
import net.badlion.a.C04035_ahy;
import net.badlion.a.C04036_ahz;

public class C04034_ahx
extends C03986_ahB {
    public C04034_ahx() {
        super(3);
    }

    @Override
    protected void a(double[][] dArray, double[] dArray2, double[] dArray3, int n, C04035_ahy c04035_ahy) {
        double d2;
        int n2 = 0;
        if (c04035_ahy != null) {
            dArray3[0] = c04035_ahy.getValue();
            d2 = dArray2[0];
            dArray[n2][0] = 3.0 * d2 * d2;
            dArray[n2][1] = 2.0 * d2;
            dArray[n2][2] = 1.0;
            dArray[n2][n * 4] = c04035_ahy.aBs();
            dArray[++n2][0] = 6.0 * d2;
            dArray[n2][1] = 2.0;
            dArray[n2][n * 4] = c04035_ahy.aBt();
            ++n2;
        } else {
            dArray[n2][0] = 6.0 * dArray2[0];
            dArray[n2][1] = 2.0;
            dArray[++n2][(n - 1) * 4] = 6.0 * dArray2[dArray2.length - 1];
            dArray[n2][(n - 1) * 4 + 1] = 2.0;
            ++n2;
        }
        for (int i = 0; i < n; ++i) {
            d2 = dArray2[i];
            dArray[n2][i * 4] = d2 * d2 * d2;
            dArray[n2][i * 4 + 1] = d2 * d2;
            dArray[n2][i * 4 + 2] = d2;
            dArray[n2][i * 4 + 3] = 1.0;
            dArray[n2][n * 4] = dArray3[i];
            d2 = dArray2[i + 1];
            dArray[++n2][i * 4] = d2 * d2 * d2;
            dArray[n2][i * 4 + 1] = d2 * d2;
            dArray[n2][i * 4 + 2] = d2;
            dArray[n2][i * 4 + 3] = 1.0;
            dArray[n2][n * 4] = dArray3[i + 1];
            ++n2;
            if (i < n - 1) {
                d2 = dArray2[i + 1];
                double d3 = 3.0 * d2 * d2;
                dArray[n2][i * 4 + 4] = d3;
                dArray[n2][i * 4] = -d3;
                double d4 = 2.0 * d2;
                dArray[n2][i * 4 + 5] = d4;
                dArray[n2][i * 4 + 1] = -d4;
                dArray[n2][i * 4 + 6] = 1.0;
                dArray[n2][i * 4 + 2] = -1.0;
                ++n2;
            }
            if (i >= n - 1) continue;
            d2 = dArray2[i + 1];
            double d5 = 6.0 * d2;
            dArray[n2][i * 4 + 4] = d5;
            dArray[n2][i * 4] = -d5;
            dArray[n2][i * 4 + 5] = 2.0;
            dArray[n2][i * 4 + 1] = -2.0;
            ++n2;
        }
    }

    @Override
    public C04036_ahz aBr() {
        C04034_ahx c04034_ahx = new C04034_ahx();
        for (C03997_ahM c03997_ahM : this.aBo()) {
            c04034_ahx.f(c03997_ahM);
        }
        return c04034_ahx;
    }

    public boolean equals(Object object) {
        return object instanceof C04034_ahx && this.c((C04036_ahz)object);
    }
}

