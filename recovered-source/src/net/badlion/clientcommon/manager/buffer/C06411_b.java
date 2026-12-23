/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.manager.buffer;

import java.nio.ByteBuffer;
import net.badlion.clientcommon.manager.buffer.C06410_a;
import net.badlion.clientcommon.util.C06924_aJ;

public class C06411_b
extends C06410_a {
    public C06924_aJ asL = new C06924_aJ();

    public void Mu() {
        this.asL.getByteBuffer().position(0);
        this.asL.getByteBuffer().limit(this.asJ);
    }

    public void Mv() {
        this.asL.getByteBuffer().limit(this.asL.getByteBuffer().capacity());
    }

    @Override
    public void a(ByteBuffer byteBuffer, int n) {
        this.asL.getByteBuffer().position(n);
        this.asL.g(byteBuffer);
    }

    @Override
    public void r(int n, int n2, int n3) {
        int n4 = n2 - n;
        this.asK.ao(n3, n4);
        byte[] byArray = new byte[n4];
        this.asL.getByteBuffer().position(n);
        this.asL.getByteBuffer().get(byArray);
        this.asL.ca(n3, n4);
        this.asL.getByteBuffer().position(n3);
        this.asL.h(byArray);
    }
}

