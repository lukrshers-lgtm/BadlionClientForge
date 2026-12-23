/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.hooks.C06398_f;

public class C01934_MA<T> {
    int x;
    int y;
    int z;
    T axu;
    int axv;

    public C01934_MA(int n, int n2, int n3, T t) {
        this.b(n, n2, n3, t);
    }

    public boolean G(int n, int n2, int n3) {
        return n != this.x || n2 != this.y || n3 != this.z || C06398_f.KS() != this.axv;
    }

    public void b(int n, int n2, int n3, T t) {
        this.x = n;
        this.y = n2;
        this.z = n3;
        this.axu = t;
        this.axv = C06398_f.KS();
    }

    public T Or() {
        return this.axu;
    }
}

