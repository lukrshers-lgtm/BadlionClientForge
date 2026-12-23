/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C02015_Nc {
    private final int id;
    private final N02856_b aAh;
    private final N02857_c aAi;
    private final N02855_a aAj;
    private final int aAk;

    C02015_Nc(int n, N02856_b n02856_b, N02857_c n02857_c, N02855_a n02855_a, int n2) {
        this.id = n;
        this.aAh = n02856_b;
        this.aAi = n02857_c;
        this.aAj = n02855_a;
        this.aAk = n2;
    }

    public int getId() {
        return this.id;
    }

    public N02856_b PZ() {
        return this.aAh;
    }

    public N02857_c Qa() {
        return this.aAi;
    }

    public int Qb() {
        return this.aAk;
    }

    public N02855_a Qc() {
        return this.aAj;
    }

    public static class N02855_a {
        public final int aAl;
        public final int aAm;

        public N02855_a() {
            this.aAl = 33071;
            this.aAm = 9728;
        }

        public N02855_a(int n, int n2) {
            this.aAl = n;
            this.aAm = n2;
        }
    }

    public static enum N02857_c {
        COLOR_FLOAT,
        COLOR,
        DEPTH,
        DEPTH_16,
        MC_DEPTH,
        STENCIL;

    }

    public static enum N02856_b {
        TEXTURE,
        BUFFER,
        BUFFER_MULTI_SAMPLE;

    }
}

