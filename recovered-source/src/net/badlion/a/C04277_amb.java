/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04233_alk;
import net.badlion.a.C04246_alx;
import net.badlion.clientcommon.util.C07064_p;

public class C04277_amb {
    private final C07064_p bwI;
    private final C07064_p bwJ;
    private final C04246_alx bwK;

    public C04277_amb(double d2, double d3, C04246_alx c04246_alx) {
        this.bwI = new C07064_p(d2, C07064_p.N08660_a.LINEAR);
        this.bwJ = new C07064_p(d3, C07064_p.N08660_a.LINEAR);
        this.bwK = c04246_alx;
    }

    public static C04277_amb a(int n, int n2, C04246_alx c04246_alx) {
        return new C04277_amb(n * 32 + c04246_alx.bvk.x(), n2 * 32 + c04246_alx.bvk.y(), c04246_alx);
    }

    public double aMb() {
        return this.bwI.getValue();
    }

    public double aMc() {
        return this.bwJ.getValue();
    }

    public void J(double d2) {
        this.bwI.d(d2, 0L);
    }

    public void K(double d2) {
        this.bwJ.d(d2, 0L);
    }

    public void b(double d2, long l) {
        this.bwI.d(d2, l);
    }

    public void c(double d2, long l) {
        this.bwJ.d(d2, l);
    }

    public int aMd() {
        return (int)((this.bwI.getValue() - (double)this.bwK.bvk.x()) / 32.0);
    }

    public int aMe() {
        return (int)((this.bwJ.getValue() - (double)this.bwK.bvk.y()) / 32.0);
    }

    public double b(C04233_alk c04233_alk) {
        int n = this.bwK.aKU();
        int n2 = this.bwK.aKV();
        double d2 = 0.0;
        if (n2 > n) {
            d2 += 0.5 / (double)n;
        }
        double d3 = (this.bwI.getValue() - (double)this.bwK.bvk.x()) / 32.0;
        return (d2 + d3 / (double)Math.max(n, n2)) * (100.0 - c04233_alk.aKA() * 2.0);
    }

    public double c(C04233_alk c04233_alk) {
        int n = this.bwK.aKU();
        int n2 = this.bwK.aKV();
        double d2 = 0.0;
        if (n > n2) {
            d2 += 0.5 / (double)n2;
        }
        double d3 = (this.bwJ.getValue() - (double)this.bwK.bvk.y()) / 32.0;
        return (d2 + d3 / (double)Math.max(n, n2)) * (100.0 - c04233_alk.aKA() * 2.0);
    }

    public boolean equals(Object object) {
        return object instanceof C04277_amb && ((C04277_amb)object).aMd() == this.aMd() && ((C04277_amb)object).aMe() == this.aMe();
    }
}

