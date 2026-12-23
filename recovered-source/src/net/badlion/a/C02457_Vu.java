/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C02797_aCO;

public interface C02457_Vu {
    public int abV();

    public int cq(String var1);

    public int g(C02555_Xm var1);

    public int h(char var1);

    default public float a(char c2, C02564_Xv c02564_Xv) {
        return this.h(c2);
    }

    public List<String> l(String var1, int var2);

    public int c(String var1, float var2, float var3, int var4, boolean var5);

    default public int a(String string, float f2, float f3, int n, boolean bl, int n2, boolean bl2) {
        return this.c(string, f2, f3, n, bl);
    }

    public int a(String var1, int var2, int var3, C02797_aCO var4, boolean var5, boolean var6);

    public int a(C02555_Xm var1, float var2, float var3, int var4, boolean var5);

    public int a(String var1, float var2, float var3, int var4, boolean var5, int var6);

    public int a(C02555_Xm var1, float var2, float var3, int var4, boolean var5, int var6);

    public int a(C02555_Xm var1, int var2, int var3, int var4);

    default public int a(String string, int n, int n2, C02797_aCO c02797_aCO, boolean bl) {
        return this.a(string, n, n2, c02797_aCO, bl, false);
    }

    default public int a(C02555_Xm c02555_Xm, float f2, float f3, int n, boolean bl, int n2, boolean bl2) {
        return this.a(c02555_Xm, f2, f3, n, bl);
    }

    public int a(String var1, int var2, int var3, C02797_aCO var4, float var5, boolean var6);

    public int a(C02555_Xm var1, int var2, int var3, C02797_aCO var4, float var5);

    public void b(String var1, int var2, int var3, int var4);

    public int a(C02555_Xm var1, int var2, int var3, C02797_aCO var4, boolean var5);

    public int a(C02555_Xm var1, int var2, int var3, int var4, boolean var5);

    public float abW();

    public float abX();

    public byte[] abY();

    public void cU(int var1);

    public void abZ();

    public void aca();

    public float acb();

    public float acc();

    public void dD(boolean var1);

    public int dE(boolean var1);

    public boolean acd();

    public boolean ace();

    public void dF(boolean var1);

    public boolean acf();

    public boolean acg();

    public String dZ(String var1);

    default public int h(C02555_Xm c02555_Xm) {
        return this.abV();
    }
}

