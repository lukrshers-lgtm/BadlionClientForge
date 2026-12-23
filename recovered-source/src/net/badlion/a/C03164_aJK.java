/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;
import net.badlion.a.C03154_aJA;
import net.badlion.a.C03155_aJB;
import net.badlion.a.C03165_aJL;
import net.badlion.a.C03201_aJv;
import net.badlion.a.C03202_aJw;
import net.badlion.clientcommon.util.Internals;

public abstract class C03164_aJK
extends C03201_aJv {
    protected C03164_aJK(long l, int n) {
        super(l, -1, 0, n, n);
    }

    protected C03164_aJK(long l, int n, int n2, int n3, int n4) {
        super(l, n, n2, n3, n4);
    }

    protected abstract C03164_aJK g(long var1, int var3);

    protected abstract C03164_aJK b(long var1, int var3, int var4, int var5, int var6);

    @Override
    public Class<? extends C03155_aJB> bDw() {
        return C03165_aJL.class;
    }

    @Override
    public C03154_aJA bDx() {
        return this.g(this.cJG, this.remaining());
    }

    @Override
    public C03154_aJA cf(int n, int n2) {
        return this.g(this.ath + (long)n, n2);
    }

    @Override
    public C03154_aJA bDy() {
        long l = Internals.UNSAFE.allocateMemory(this.capacity);
        Internals.UNSAFE.copyMemory(this.ath, l, this.capacity);
        return this.b(l, this.mark, this.position(), this.limit, this.capacity);
    }

    @Override
    public C03154_aJA bDz() {
        Internals.UNSAFE.copyMemory(this.cJG, this.ath, this.remaining());
        this.iG(this.remaining());
        this.limit = this.capacity;
        this.mark = -1;
        return this;
    }

    @Override
    public byte get() {
        return Internals.UNSAFE.getByte(this.cJG++);
    }

    @Override
    public C03154_aJA l(byte by) {
        Internals.UNSAFE.putByte(this.cJG++, by);
        return this;
    }

    @Override
    public byte get(int n) {
        return Internals.UNSAFE.getByte(this.ath + (long)n);
    }

    @Override
    public C03154_aJA a(int n, byte by) {
        Internals.UNSAFE.putByte(this.ath + (long)n, by);
        return this;
    }

    @Override
    public C03154_aJA i(ByteBuffer byteBuffer) {
        int n = byteBuffer.position();
        int n2 = byteBuffer.remaining();
        long l = C03202_aJw.getAddress0(byteBuffer);
        Internals.UNSAFE.copyMemory(l + (long)n, this.address(), n2);
        int n3 = this.position();
        this.iG(n3 + n2);
        byteBuffer.position(n + n2);
        return this;
    }

    @Override
    public C03154_aJA a(C03154_aJA c03154_aJA) {
        int n = c03154_aJA.position();
        int n2 = c03154_aJA.remaining();
        long l = c03154_aJA.address();
        Internals.UNSAFE.copyMemory(l, this.address(), n2);
        int n3 = this.position();
        this.iG(n3 + n2);
        c03154_aJA.iG(n + n2);
        return this;
    }

    @Override
    public C03154_aJA a(int n, ByteBuffer byteBuffer, int n2, int n3) {
        long l = C03202_aJw.getAddress0(byteBuffer) + (long)n2;
        long l2 = this.ath + (long)n;
        Internals.UNSAFE.copyMemory(l, l2, n3);
        return this;
    }

    @Override
    public C03154_aJA a(int n, C03154_aJA c03154_aJA, int n2, int n3) {
        long l = c03154_aJA.bDo() + (long)n2;
        long l2 = this.ath + (long)n;
        Internals.UNSAFE.copyMemory(l, l2, n3);
        return this;
    }

    @Override
    public ByteBuffer bDA() {
        ByteBuffer byteBuffer = C03202_aJw.e(this.bDo(), this.capacity());
        byteBuffer.position(this.position());
        byteBuffer.limit(this.limit());
        return byteBuffer;
    }

    @Override
    public ByteBuffer bDB() {
        return C03202_aJw.e(this.bDo(), this.capacity());
    }

    @Override
    public ShortBuffer asShortBuffer() {
        return this.bDB().asShortBuffer();
    }

    @Override
    public IntBuffer asIntBuffer() {
        return this.bDB().asIntBuffer();
    }

    @Override
    public FloatBuffer asFloatBuffer() {
        return this.bDB().asFloatBuffer();
    }

    @Override
    public DoubleBuffer asDoubleBuffer() {
        return this.bDB().asDoubleBuffer();
    }

    @Override
    public LongBuffer asLongBuffer() {
        return this.bDB().asLongBuffer();
    }

    public static boolean isSupported() {
        return Internals.UNSAFE != null;
    }
}

