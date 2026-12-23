/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02442_Vf;

public class C04178_aki {
    private final C02442_Vf qC;
    private final String itemName;
    private final int bqV;
    private long bqW;

    public C04178_aki(C02442_Vf c02442_Vf, String string, int n) {
        this.qC = c02442_Vf;
        this.itemName = string;
        this.bqV = n * 1000;
        this.bqW = System.currentTimeMillis();
    }

    public C02442_Vf kC() {
        return this.qC;
    }

    public String aaG() {
        return this.itemName;
    }

    public int aIj() {
        return this.bqV;
    }

    public void aIk() {
        this.bqW = System.currentTimeMillis();
    }

    public long aIl() {
        return this.bqW;
    }

    public double aIm() {
        double d2 = (double)(System.currentTimeMillis() - this.bqW) / (double)this.bqV;
        if (d2 > 1.0) {
            return 1.0;
        }
        return d2;
    }
}

