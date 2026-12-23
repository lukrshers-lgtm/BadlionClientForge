/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02057_OR;
import net.badlion.a.C02129_Pk;
import net.badlion.a.C02131_Pm;

public class C02132_Pn
extends C02129_Pk<Float[]> {
    private final C02131_Pm[] aFD;

    public C02132_Pn(String string, int n) {
        super(string);
        this.aFD = new C02131_Pm[n];
        for (int i = 0; i < n; ++i) {
            this.aFD[i] = new C02131_Pm(string + "[" + i + "]");
        }
    }

    protected void a(int n, Float[] floatArray) {
        for (int i = 0; i < floatArray.length; ++i) {
            this.aFD[i].a(n, floatArray[i]);
        }
    }

    @Override
    public void b(C02057_OR c02057_OR) {
        for (C02131_Pm c02131_Pm : this.aFD) {
            c02131_Pm.b(c02057_OR);
        }
    }

    @Override
    protected /* synthetic */ void d(int n, Object object) {
        this.a(n, (Float[])object);
    }
}

