/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.a.C04166_akW;
import net.badlion.a.C04204_alH;
import net.badlion.a.C04233_alk;
import net.badlion.a.C04246_alx;

public class C04225_alc {
    private final C04166_akW bsD;

    public C04225_alc(C04166_akW c04166_akW) {
        this.bsD = c04166_akW;
    }

    public void a(C04233_alk c04233_alk, C04246_alx c04246_alx, C04204_alH c04204_alH, double d2, double d3, double d4, double d5) {
    }

    public void b(C04233_alk c04233_alk, C04246_alx c04246_alx, C04204_alH c04204_alH, double d2, double d3, double d4, double d5) {
        double d6;
        double d7;
        double d8;
        double d9;
        boolean bl;
        if (c04204_alH.aLB() == null) {
            return;
        }
        C02797_aCO c02797_aCO = c04233_alk.a(c04204_alH.aLB(), true);
        boolean bl2 = bl = c04204_alH.aLC().aMe() == c04204_alH.aLD().aMe();
        if (bl) {
            d9 = c04233_alk.e(c04246_alx);
            d8 = c04233_alk.d(c04246_alx);
            d7 = d2 + c04233_alk.aKA() + c04204_alH.aLC().b(c04233_alk) + c04233_alk.c(c04246_alx);
            d6 = d3 + c04233_alk.aKA() + c04204_alH.aLC().c(c04233_alk) + c04233_alk.c(c04246_alx) / 2.0 - d8 / 2.0;
        } else {
            d9 = c04233_alk.d(c04246_alx);
            d8 = c04233_alk.e(c04246_alx);
            d7 = d2 + c04233_alk.aKA() + c04204_alH.aLC().b(c04233_alk) + c04233_alk.c(c04246_alx) / 2.0 - d9 / 2.0;
            d6 = d3 + c04233_alk.aKA() + c04204_alH.aLC().c(c04233_alk) + c04233_alk.c(c04246_alx);
        }
        this.bsD.b(d7 + c04233_alk.e(c04246_alx) / 2.0, d6 + c04233_alk.e(c04246_alx) / 2.0, d9, d8, c02797_aCO);
    }
}

