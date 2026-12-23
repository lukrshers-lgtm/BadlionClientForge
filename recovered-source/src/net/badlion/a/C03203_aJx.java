/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public abstract class C03203_aJx<B> {
    protected final B cJO;
    private final byte[] cJP;
    private final int cJQ;
    private final int cJR;
    private int index;

    public C03203_aJx(B b2, byte[] byArray, int n, int n2) {
        this.cJO = b2;
        this.cJP = byArray;
        this.cJQ = n;
        this.cJR = n2;
    }

    public C03203_aJx(B b2, byte[] byArray, int n) {
        this(b2, byArray, 0, n);
    }

    public C03203_aJx(B b2, byte[] byArray) {
        this(b2, byArray, 0, byArray.length);
    }

    public C03203_aJx(B b2, int n) {
        this(b2, new byte[n]);
    }

    public final void k(byte by) {
        int n = this.index;
        byte[] byArray = this.cJP;
        if (n == this.cJR) {
            this.c(byArray, this.cJQ, n);
            n = 0;
            this.index = 1;
        } else {
            this.index = n + 1;
        }
        byArray[n] = by;
    }

    public final void flush() {
        int n = this.index;
        if (n != 0) {
            this.c(this.cJP, this.cJQ, n);
            this.index = 0;
        }
    }

    public final B bDv() {
        return this.cJO;
    }

    protected abstract void c(byte[] var1, int var2, int var3);
}

