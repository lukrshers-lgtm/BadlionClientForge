/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C03254_aKv;

public abstract class C03248_aKp<T>
implements C03254_aKv<T> {
    private final int length;
    private final int step;
    private final int offset;
    private final FloatBuffer cGm;
    private int i = 0;

    public C03248_aKp(int n, int n2, int n3, FloatBuffer floatBuffer) {
        this.length = n;
        this.step = n2;
        this.offset = n3;
        this.cGm = floatBuffer;
    }

    @Override
    public void V(T t) {
        this.a(t, this.i * this.step + this.offset, this.cGm);
        ++this.i;
    }

    public abstract void a(T var1, int var2, FloatBuffer var3);

    @Override
    public boolean hasNext() {
        return this.i < this.length;
    }
}

