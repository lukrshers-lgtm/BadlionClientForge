/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01860_Kg;
import net.badlion.a.C01863_Kj;
import net.badlion.a.C05264_gH;

public class C01799_JY
implements Cloneable {
    private C01863_Kj aoc = C05264_gH.sT;
    private C01863_Kj aod = C05264_gH.sT;
    private C01863_Kj aoe = C05264_gH.sT;
    private C01863_Kj aof = C05264_gH.sT;

    public float Kn() {
        return this.aoc.Ky();
    }

    public C01799_JY g(C01863_Kj c01863_Kj) {
        if (c01863_Kj instanceof C01860_Kg) {
            throw new RuntimeException("If you need auto padding use auto margin on the child!");
        }
        this.aoc = c01863_Kj;
        return this;
    }

    public float Ko() {
        return this.aoe.Ky();
    }

    public C01799_JY h(C01863_Kj c01863_Kj) {
        if (c01863_Kj instanceof C01860_Kg) {
            throw new RuntimeException("If you need auto padding use auto margin on the child!");
        }
        this.aoe = c01863_Kj;
        return this;
    }

    public float Kp() {
        return this.aod.Ky();
    }

    public C01799_JY i(C01863_Kj c01863_Kj) {
        if (c01863_Kj instanceof C01860_Kg) {
            throw new RuntimeException("If you need auto padding use auto margin on the child!");
        }
        this.aod = c01863_Kj;
        return this;
    }

    public float Kq() {
        return this.aof.Ky();
    }

    public C01799_JY j(C01863_Kj c01863_Kj) {
        if (c01863_Kj instanceof C01860_Kg) {
            throw new RuntimeException("If you need auto padding use auto margin on the child!");
        }
        this.aof = c01863_Kj;
        return this;
    }

    public void b(C01863_Kj c01863_Kj, C01863_Kj c01863_Kj2) {
        if (!this.aoc.isInitialized()) {
            this.aoc.a(null, c01863_Kj2, null, C01863_Kj.N02659_a.HEIGHT);
        }
        if (!this.aod.isInitialized()) {
            this.aod.a(null, c01863_Kj, null, C01863_Kj.N02659_a.WIDTH);
        }
        if (!this.aoe.isInitialized()) {
            this.aoe.a(null, c01863_Kj2, null, C01863_Kj.N02659_a.HEIGHT);
        }
        if (!this.aof.isInitialized()) {
            this.aof.a(null, c01863_Kj, null, C01863_Kj.N02659_a.WIDTH);
        }
    }

    public void invalidateSizes() {
        if (this.aoc != null) {
            this.aoc.invalidate();
        }
        if (this.aod != null) {
            this.aod.invalidate();
        }
        if (this.aoe != null) {
            this.aoe.invalidate();
        }
        if (this.aof != null) {
            this.aof.invalidate();
        }
    }

    public void b(C01799_JY c01799_JY) {
        if (this.aoc != null && !C05264_gH.sT.equals(this.aoc)) {
            c01799_JY.aoc = this.aoc;
        }
        if (this.aod != null && !C05264_gH.sT.equals(this.aod)) {
            c01799_JY.aod = this.aod;
        }
        if (this.aoe != null && !C05264_gH.sT.equals(this.aoe)) {
            c01799_JY.aoe = this.aoe;
        }
        if (this.aof != null && !C05264_gH.sT.equals(this.aof)) {
            c01799_JY.aof = this.aof;
        }
    }

    public List<String> oG() {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (this.Kn() != 0.0f) {
            arrayList.add("Padding Top: " + this.Kn());
        }
        if (this.Kp() != 0.0f) {
            arrayList.add("Padding Right: " + this.Kp());
        }
        if (this.Ko() != 0.0f) {
            arrayList.add("Padding Bottom: " + this.Ko());
        }
        if (this.Kq() != 0.0f) {
            arrayList.add("Padding Left: " + this.Kq());
        }
        return arrayList;
    }

    public C01799_JY Kr() {
        C01799_JY c01799_JY = new C01799_JY();
        if (this.aoc != null) {
            c01799_JY.aoc = this.aoc.KC();
        }
        if (this.aod != null) {
            c01799_JY.aod = this.aod.KC();
        }
        if (this.aoe != null) {
            c01799_JY.aoe = this.aoe.KC();
        }
        if (this.aof != null) {
            c01799_JY.aof = this.aof.KC();
        }
        return c01799_JY;
    }

    public /* synthetic */ Object clone() {
        return this.Kr();
    }
}

