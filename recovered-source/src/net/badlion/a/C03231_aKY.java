/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03228_aKV;
import net.badlion.a.C03230_aKX;
import net.badlion.a.C03305_aLt;
import net.badlion.a.C03345_aMg;

public class C03231_aKY {
    private final List<N04257_b> cNc = new ArrayList<N04257_b>();
    private int cNd = -1;
    List<N04256_a> cNe = null;
    private boolean cNf = false;

    C03231_aKY() {
    }

    public C03231_aKY a(int[] nArray, C02474_WK c02474_WK) {
        this.cNc.add(new N04257_b(nArray, c02474_WK));
        return this;
    }

    public void reset() {
        this.cNc.clear();
        this.cNd = -1;
        this.cNf = false;
    }

    public void a(C03228_aKV c03228_aKV) {
        int n = c03228_aKV.bFj();
        C03345_aMg c03345_aMg = c03228_aKV.bFk();
        C03305_aLt c03305_aLt = c03228_aKV.bFl();
        this.cNf = true;
        if (this.cNe == null) {
            this.cNe = new ArrayList<N04256_a>();
        }
        for (int i = 0; i < this.cNc.size(); ++i) {
            N04257_b n04257_b = this.cNc.get(i);
            this.cNe.add(new N04256_a(n04257_b.cNj, n, c03345_aMg, c03305_aLt, c03228_aKV.bFa(), this.cNd));
        }
        this.cNc.clear();
    }

    public boolean bFq() {
        return this.cNe != null && !this.cNe.isEmpty();
    }

    public int bFr() {
        return this.cNd;
    }

    public void iT(int n) {
        this.cNd = n;
    }

    public List<N04257_b> bFs() {
        return this.cNc;
    }

    public List<N04256_a> bFt() {
        return this.cNe;
    }

    public void bFu() {
        if (this.cNe != null) {
            this.cNe.clear();
        }
    }

    public boolean bFv() {
        return this.cNf && this.cNc.isEmpty();
    }

    public static class N04256_a {
        public final C02474_WK cNg;
        public final int cMz;
        public final C03345_aMg cMA;
        public final C03305_aLt cMB;
        public final C03230_aKX cNh;
        public final int cNd;

        public N04256_a(C02474_WK c02474_WK, int n, C03345_aMg c03345_aMg, C03305_aLt c03305_aLt, C03230_aKX c03230_aKX, int n2) {
            this.cNg = c02474_WK;
            this.cMz = n;
            this.cMA = c03345_aMg;
            this.cMB = c03305_aLt;
            this.cNh = c03230_aKX;
            this.cNd = n2;
        }
    }

    public static class N04257_b {
        public final int[] cNi;
        public final C02474_WK cNj;

        public N04257_b(int[] nArray, C02474_WK c02474_WK) {
            this.cNi = nArray;
            this.cNj = c02474_WK;
        }
    }
}

