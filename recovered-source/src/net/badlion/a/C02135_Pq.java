/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 */
package net.badlion.a;

import net.badlion.a.C02057_OR;
import net.badlion.a.C02129_Pk;
import net.badlion.a.C02136_Pr;
import org.joml.Matrix4f;

public class C02135_Pq
extends C02129_Pk<Matrix4f[]> {
    private final C02136_Pr[] aFF;

    public C02135_Pq(String string, int n) {
        super(string);
        this.aFF = new C02136_Pr[n];
        for (int i = 0; i < n; ++i) {
            this.aFF[i] = new C02136_Pr(string + "[" + i + "]");
        }
    }

    protected void a(int n, Matrix4f[] matrix4fArray) {
        for (int i = 0; i < matrix4fArray.length; ++i) {
            this.aFF[i].b(n, matrix4fArray[i]);
        }
    }

    @Override
    public void b(C02057_OR c02057_OR) {
        for (C02136_Pr c02136_Pr : this.aFF) {
            c02136_Pr.b(c02057_OR);
        }
    }

    @Override
    protected /* synthetic */ void d(int n, Object object) {
        this.a(n, (Matrix4f[])object);
    }
}

