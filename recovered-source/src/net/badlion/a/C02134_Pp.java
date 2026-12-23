/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02057_OR;
import net.badlion.a.C02129_Pk;
import net.badlion.a.C02133_Po;

public class C02134_Pp
extends C02129_Pk<Integer[]> {
    private final C02133_Po[] aFE;

    public C02134_Pp(String string, int n) {
        super(string);
        this.aFE = new C02133_Po[n];
        for (int i = 0; i < n; ++i) {
            this.aFE[i] = new C02133_Po(string + "[" + i + "]");
        }
    }

    protected void a(int n, Integer[] integerArray) {
        for (int i = 0; i < integerArray.length; ++i) {
            this.aFE[i].a(n, integerArray[i]);
        }
    }

    @Override
    public void b(C02057_OR c02057_OR) {
        for (C02133_Po c02133_Po : this.aFE) {
            c02133_Po.b(c02057_OR);
        }
    }

    @Override
    protected /* synthetic */ void d(int n, Object object) {
        this.a(n, (Integer[])object);
    }
}

