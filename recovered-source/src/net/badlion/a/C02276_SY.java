/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02393_Uj;

public class C02276_SY
implements C02393_Uj {
    private final int x;
    private final int y;

    public C02276_SY(int n, int n2) {
        this.x = n;
        this.y = n2;
    }

    @Override
    public int aL(int n, int n2) {
        return n2 / 2 + this.x;
    }

    @Override
    public int aM(int n, int n2) {
        return n2 / 6 + this.y;
    }
}

