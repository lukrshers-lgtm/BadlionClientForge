/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02552_Xj;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02567_Xy;
import net.badlion.a.C02599_Yd;

public interface C02601_Yf {
    public C02554_Xl T(int var1, int var2, int var3);

    public C02554_Xl anp();

    public List<C02554_Xl> c(C02554_Xl var1, C02554_Xl var2);

    public C02599_Yd anq();

    default public C02567_Xy U(int n, int n2, int n3) {
        return new C02525_XI(n, n2, n3);
    }

    public C02552_Xj f(double var1, double var3, double var5, double var7, double var9, double var11);
}

