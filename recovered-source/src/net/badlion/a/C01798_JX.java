/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01860_Kg;
import net.badlion.a.C01863_Kj;
import net.badlion.a.C05264_gH;
import net.badlion.a.C06310_zu;

public class C01798_JX
implements Cloneable {
    private C01863_Kj anY = C05264_gH.sT;
    private C01863_Kj anZ = C05264_gH.sT;
    private C01863_Kj aoa = C05264_gH.sT;
    private C01863_Kj aob = C05264_gH.sT;

    public float Ke() {
        return this.anY == null || this.anY instanceof C01860_Kg ? 0.0f : this.anY.Ky();
    }

    public C01798_JX c(C01863_Kj c01863_Kj) {
        this.anY = c01863_Kj;
        return this;
    }

    public float Kf() {
        return this.aoa == null || this.aoa instanceof C01860_Kg ? 0.0f : this.aoa.Ky();
    }

    public C01798_JX d(C01863_Kj c01863_Kj) {
        this.aoa = c01863_Kj;
        return this;
    }

    public float Kg() {
        return this.anZ == null || this.anZ instanceof C01860_Kg ? 0.0f : this.anZ.Ky();
    }

    public C01798_JX e(C01863_Kj c01863_Kj) {
        this.anZ = c01863_Kj;
        return this;
    }

    public float Kh() {
        return this.aob == null || this.aob instanceof C01860_Kg ? 0.0f : this.aob.Ky();
    }

    public C01798_JX f(C01863_Kj c01863_Kj) {
        this.aob = c01863_Kj;
        return this;
    }

    public C01863_Kj Ki() {
        return this.anY;
    }

    public C01863_Kj Kj() {
        return this.aoa;
    }

    public C01863_Kj Kk() {
        return this.anZ;
    }

    public C01863_Kj Kl() {
        return this.aob;
    }

    public void o(C06310_zu<?> c06310_zu) {
        C01863_Kj c01863_Kj = null;
        C01863_Kj c01863_Kj2 = null;
        if (c06310_zu != null) {
            c01863_Kj = c06310_zu.nk();
            c01863_Kj2 = c06310_zu.nl();
        }
        if (!this.anY.isInitialized()) {
            this.anY.a(c06310_zu, c01863_Kj2, c06310_zu, C01863_Kj.N02659_a.HEIGHT);
        }
        if (!this.anZ.isInitialized()) {
            this.anZ.a(c06310_zu, c01863_Kj, c06310_zu, C01863_Kj.N02659_a.WIDTH);
        }
        if (!this.aoa.isInitialized()) {
            this.aoa.a(c06310_zu, c01863_Kj2, c06310_zu, C01863_Kj.N02659_a.HEIGHT);
        }
        if (!this.aob.isInitialized()) {
            this.aob.a(c06310_zu, c01863_Kj, c06310_zu, C01863_Kj.N02659_a.WIDTH);
        }
    }

    public void invalidateSizes() {
        if (this.anY != null) {
            this.anY.invalidate();
        }
        if (this.anZ != null) {
            this.anZ.invalidate();
        }
        if (this.aoa != null) {
            this.aoa.invalidate();
        }
        if (this.aob != null) {
            this.aob.invalidate();
        }
    }

    public void c(C01798_JX c01798_JX) {
        if (this.anY != null && !C05264_gH.sT.equals(this.anY)) {
            c01798_JX.anY = this.anY;
        }
        if (this.anZ != null && !C05264_gH.sT.equals(this.anZ)) {
            c01798_JX.anZ = this.anZ;
        }
        if (this.aoa != null && !C05264_gH.sT.equals(this.aoa)) {
            c01798_JX.aoa = this.aoa;
        }
        if (this.aob != null && !C05264_gH.sT.equals(this.aob)) {
            c01798_JX.aob = this.aob;
        }
    }

    public List<String> oG() {
        return this.cF("");
    }

    public List<String> cF(String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (this.anY instanceof C01860_Kg) {
            arrayList.add(string + "Margin Top: Auto");
        } else if (this.Ke() != 0.0f) {
            arrayList.add(string + "Margin Top: " + this.Ke());
        }
        if (this.anZ instanceof C01860_Kg) {
            arrayList.add(string + "Margin Right: Auto");
        } else if (this.Kg() != 0.0f) {
            arrayList.add(string + "Margin Right: " + this.Kg());
        }
        if (this.aoa instanceof C01860_Kg) {
            arrayList.add(string + "Margin Bottom: Auto");
        } else if (this.Kf() != 0.0f) {
            arrayList.add(string + "Margin Bottom: " + this.Kf());
        }
        if (this.aob instanceof C01860_Kg) {
            arrayList.add(string + "Margin Left: Auto");
        } else if (this.Kh() != 0.0f) {
            arrayList.add(string + "Margin Left: " + this.Kh());
        }
        return arrayList;
    }

    public C01798_JX Km() {
        C01798_JX c01798_JX = new C01798_JX();
        if (this.anY != null) {
            c01798_JX.anY = this.anY.KC();
        }
        if (this.anZ != null) {
            c01798_JX.anZ = this.anZ.KC();
        }
        if (this.aoa != null) {
            c01798_JX.aoa = this.aoa.KC();
        }
        if (this.aob != null) {
            c01798_JX.aob = this.aob.KC();
        }
        return c01798_JX;
    }

    public /* synthetic */ Object clone() {
        return this.Km();
    }
}

