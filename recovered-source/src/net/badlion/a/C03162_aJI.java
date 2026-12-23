/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import net.badlion.a.C03203_aJx;

public final class C03162_aJI
extends C03203_aJx<ByteBuffer> {
    public C03162_aJI(ByteBuffer byteBuffer, byte[] byArray, int n, int n2) {
        super(byteBuffer, byArray, n, n2);
    }

    public C03162_aJI(ByteBuffer byteBuffer, byte[] byArray, int n) {
        super(byteBuffer, byArray, n);
    }

    public C03162_aJI(ByteBuffer byteBuffer, byte[] byArray) {
        super(byteBuffer, byArray);
    }

    public C03162_aJI(ByteBuffer byteBuffer, int n) {
        super(byteBuffer, n);
    }

    @Override
    protected void c(byte[] byArray, int n, int n2) {
        ((ByteBuffer)this.cJO).put(byArray, n, n2);
    }
}

