/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C05263_gG;
import net.badlion.a.C06310_zu;

public interface C01857_Kd {
    public boolean a(C01856_Kc var1);

    public void c(C01739_IR var1);

    public void a(C01739_IR var1);

    public void nO();

    public void tick();

    public void J(boolean var1);

    public boolean a(int var1, int var2, int var3, N02652_a var4);

    public boolean m(int var1, int var2, int var3);

    public boolean n(int var1, int var2, int var3);

    public void G(int var1, int var2);

    public boolean d(int var1, int var2, boolean var3);

    public boolean aj(int var1);

    default public boolean a(char c2, int n, boolean bl) {
        return this.d(c2, n);
    }

    public boolean d(char var1, int var2);

    public boolean e(char var1, int var2);

    public C05263_gG.N06624_a B(int var1, int var2);

    public C06310_zu<?> nP();

    public void o(int var1, int var2, int var3);

    public boolean H(int var1, int var2);

    public void nQ();

    public static enum N02652_a {
        PRESS,
        RELEASE,
        DRAG;

    }
}

