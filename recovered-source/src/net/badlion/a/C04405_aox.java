/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C07034_ci;

public class C04405_aox {
    private final String apiName;
    private final String ingameName;
    private final int x;
    private final int y;
    private final int z;
    private final String bEh;
    private final int bEi;
    private final int bEj;
    private final int bEk;
    private N05595_a bEl = N05595_a.UNKNOWN;

    public C04405_aox(String string, String string2, int n, int n2, int n3) {
        this.apiName = string;
        this.ingameName = string2;
        this.x = n;
        this.y = n2;
        this.z = n3;
        this.bEh = null;
        this.bEi = 0;
        this.bEj = 0;
        this.bEk = 0;
    }

    public C04405_aox(String string, String string2, int n, int n2, int n3, String string3, int n4, int n5, int n6) {
        this.apiName = string;
        this.ingameName = string2;
        this.x = n;
        this.y = n2;
        this.z = n3;
        this.bEh = string3;
        this.bEi = n4;
        this.bEj = n5;
        this.bEk = n6;
    }

    public void a(float f2, C02797_aCO c02797_aCO) {
        if (this.bEl == N05595_a.COLLECTED) {
            return;
        }
        C02797_aCO c02797_aCO2 = c02797_aCO.brl().dL(0.39215687f);
        C07034_ci.a((double)this.x, (double)this.y, (double)this.z, 1.0, 1.0, 1.0, c02797_aCO, false, 3.0f, false, f2);
        C07034_ci.a((double)this.x, (double)this.y, (double)this.z, 1.0, 1.0, 1.0, c02797_aCO2, true, 1.0f, false, f2);
        if (this.bEh != null) {
            C07034_ci.a((double)this.bEi + 0.5, (double)this.bEj + 0.5, (double)this.bEk + 0.5, this.bEh, false, true, false, f2);
        }
    }

    public String getApiName() {
        return this.apiName;
    }

    public String getIngameName() {
        return this.ingameName;
    }

    public N05595_a aRu() {
        return this.bEl;
    }

    public void a(N05595_a n05595_a) {
        this.bEl = n05595_a;
    }

    public double R(double d2, double d3, double d4) {
        return Math.pow(d2 - (double)this.x, 2.0) + Math.pow(d3 - (double)this.y, 2.0) + Math.pow(d4 - (double)this.z, 2.0);
    }

    public static enum N05595_a {
        NOT_COLLECTED,
        UNKNOWN,
        COLLECTED;

    }
}

