/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02116_PX;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02399_Up;
import net.badlion.a.C02508_Ws;

public class C02398_Uo {
    private static final long aKW = 700L;
    private final C02508_Ws aKX;
    private final C02116_PX eM;
    private int acd = 0;
    private int ace = 0;
    private long aKY = 0L;

    public C02398_Uo(C02508_Ws c02508_Ws, C02116_PX c02116_PX) {
        this.aKX = c02508_Ws;
        this.eM = c02116_PX;
    }

    public void aO(int n, int n2) {
        C02117_PY c02117_PY = this.aP(n, n2);
        if (c02117_PY == null) {
            return;
        }
        C02399_Up c02399_Up = c02117_PY.Tw();
        if (c02399_Up == null) {
            return;
        }
        if (n != this.acd || n2 != this.ace) {
            this.acd = n;
            this.ace = n2;
            this.aKY = System.currentTimeMillis();
            return;
        }
        if (System.currentTimeMillis() >= this.aKY + (c02117_PY.Tx() ? 60L : 700L)) {
            c02399_Up.a(this.aKX, n, n2);
        }
    }

    private C02117_PY aP(int n, int n2) {
        for (C02117_PY c02117_PY : this.eM) {
            C02172_Qa c02172_Qa = c02117_PY.Tv();
            int n3 = c02117_PY.getWidth();
            int n4 = c02117_PY.getHeight();
            int n5 = c02172_Qa.aL(n3, this.aKX.getWidth());
            int n6 = c02172_Qa.aM(n4, this.aKX.getHeight());
            if (n < n5 || n2 < n6 || n > n5 + n3 || n2 > n6 + n4) continue;
            return c02117_PY;
        }
        return null;
    }
}

