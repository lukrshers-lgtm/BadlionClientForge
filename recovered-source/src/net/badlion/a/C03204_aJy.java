/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public abstract class C03204_aJy<B> {
    protected final B cJO;
    private final float[] cJS;
    private final int cJQ;
    private final int cJR;
    private int index;

    public C03204_aJy(B b2, float[] fArray, int n, int n2) {
        this.cJO = b2;
        this.cJS = fArray;
        this.cJQ = n;
        this.cJR = n2;
    }

    public C03204_aJy(B b2, float[] fArray, int n) {
        this(b2, fArray, 0, n);
    }

    public C03204_aJy(B b2, float[] fArray) {
        this(b2, fArray, 0, fArray.length);
    }

    public C03204_aJy(B b2, int n) {
        this(b2, new float[n]);
    }

    public final void ed(float f2) {
        int n = this.index;
        float[] fArray = this.cJS;
        if (n == this.cJR) {
            this.b(fArray, this.cJQ, n);
            n = 0;
            this.index = 1;
        } else {
            this.index = n + 1;
        }
        fArray[n] = f2;
    }

    public final void flush() {
        int n = this.index;
        if (n != 0) {
            this.b(this.cJS, this.cJQ, n);
            this.index = 0;
        }
    }

    public final B bDv() {
        return this.cJO;
    }

    protected abstract void b(float[] var1, int var2, int var3);
}

