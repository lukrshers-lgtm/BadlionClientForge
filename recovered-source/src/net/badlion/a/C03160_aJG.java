/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03203_aJx;
import net.badlion.clientcommon.util.C06924_aJ;

public final class C03160_aJG
extends C03203_aJx<C06924_aJ> {
    public C03160_aJG(C06924_aJ c06924_aJ, byte[] byArray, int n, int n2) {
        super(c06924_aJ, byArray, n, n2);
    }

    public C03160_aJG(C06924_aJ c06924_aJ, byte[] byArray, int n) {
        super(c06924_aJ, byArray, n);
    }

    public C03160_aJG(C06924_aJ c06924_aJ, byte[] byArray) {
        super(c06924_aJ, byArray);
    }

    public C03160_aJG(C06924_aJ c06924_aJ, int n) {
        super(c06924_aJ, n);
    }

    @Override
    protected void c(byte[] byArray, int n, int n2) {
        C06924_aJ c06924_aJ = (C06924_aJ)this.cJO;
        c06924_aJ.ensureCapacity(n2);
        c06924_aJ.getByteBuffer().put(byArray, n, n2);
    }
}

