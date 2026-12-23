/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.a;

import net.badlion.a.C02057_OR;
import net.badlion.a.C02129_Pk;
import net.badlion.a.C02140_Pv;
import org.joml.Vector4f;

public class C02141_Pw
extends C02129_Pk<Vector4f[]> {
    private final C02140_Pv[] aFI;

    public C02141_Pw(String string, int n) {
        super(string);
        this.aFI = new C02140_Pv[n];
        for (int i = 0; i < n; ++i) {
            this.aFI[i] = new C02140_Pv(string + "[" + i + "]");
        }
    }

    protected void a(int n, Vector4f[] vector4fArray) {
        for (int i = 0; i < vector4fArray.length; ++i) {
            this.aFI[i].a(n, vector4fArray[i]);
        }
    }

    @Override
    public void b(C02057_OR c02057_OR) {
        for (C02140_Pv c02140_Pv : this.aFI) {
            c02140_Pv.b(c02057_OR);
        }
    }

    @Override
    protected /* synthetic */ void d(int n, Object object) {
        this.a(n, (Vector4f[])object);
    }
}

