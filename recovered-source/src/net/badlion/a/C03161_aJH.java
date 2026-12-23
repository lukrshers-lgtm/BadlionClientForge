/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03204_aJy;
import net.badlion.clientcommon.util.C06925_aK;

public final class C03161_aJH
extends C03204_aJy<C06925_aK> {
    public C03161_aJH(C06925_aK c06925_aK, float[] fArray, int n, int n2) {
        super(c06925_aK, fArray, n, n2);
    }

    public C03161_aJH(C06925_aK c06925_aK, float[] fArray, int n) {
        super(c06925_aK, fArray, n);
    }

    public C03161_aJH(C06925_aK c06925_aK, float[] fArray) {
        super(c06925_aK, fArray);
    }

    public C03161_aJH(C06925_aK c06925_aK, int n) {
        super(c06925_aK, n);
    }

    @Override
    protected void b(float[] fArray, int n, int n2) {
        C06925_aK c06925_aK = (C06925_aK)this.cJO;
        c06925_aK.ensureCapacity(n2);
        c06925_aK.bBA().put(fArray, n, n2);
    }
}

