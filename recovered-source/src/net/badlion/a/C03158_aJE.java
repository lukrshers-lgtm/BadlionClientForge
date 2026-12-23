/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;
import net.badlion.a.C03154_aJA;
import net.badlion.a.C03155_aJB;
import net.badlion.a.C03159_aJF;
import net.badlion.a.C03202_aJw;
import net.badlion.clientcommon.util.Internals;

public class C03158_aJE
implements C03154_aJA {
    private final ByteBuffer cJW;

    public C03158_aJE(ByteBuffer byteBuffer) {
        this.cJW = byteBuffer;
    }

    @Override
    public Class<? extends C03155_aJB> bDw() {
        return C03159_aJF.class;
    }

    @Override
    public long address() {
        return C03202_aJw.getAddress(this.cJW);
    }

    @Override
    public ByteOrder order() {
        return this.cJW.order();
    }

    @Override
    public long bDo() {
        return C03202_aJw.getAddress0(this.cJW);
    }

    @Override
    public long iF(int n) {
        return this.bDo() + (long)n;
    }

    @Override
    public int bDp() {
        return C03202_aJw.a(this.cJW);
    }

    @Override
    public int limit() {
        return this.cJW.limit();
    }

    @Override
    public int position() {
        return this.cJW.position();
    }

    @Override
    public int capacity() {
        return this.cJW.capacity();
    }

    @Override
    public int remaining() {
        return this.cJW.remaining();
    }

    @Override
    public boolean hasRemaining() {
        return this.cJW.hasRemaining();
    }

    @Override
    public C03154_aJA bDq() {
        this.cJW.mark();
        return this;
    }

    @Override
    public C03154_aJA iG(int n) {
        this.cJW.position(n);
        return this;
    }

    @Override
    public C03154_aJA iH(int n) {
        this.cJW.limit(n);
        return this;
    }

    @Override
    public C03154_aJA iI(int n) {
        C03202_aJw.b(this.cJW, n);
        return this;
    }

    @Override
    public C03154_aJA bDr() {
        this.cJW.reset();
        return this;
    }

    @Override
    public C03154_aJA bDs() {
        this.cJW.clear();
        return this;
    }

    @Override
    public C03154_aJA bDt() {
        this.cJW.flip();
        return this;
    }

    @Override
    public C03154_aJA bDu() {
        this.cJW.rewind();
        return this;
    }

    @Override
    public C03154_aJA bDx() {
        ByteBuffer byteBuffer = this.cJW.slice();
        return new C03158_aJE(byteBuffer);
    }

    @Override
    public C03154_aJA cf(int n, int n2) {
        ByteBuffer byteBuffer = C03202_aJw.e(this.bDo() + (long)n, n2);
        return new C03158_aJE(byteBuffer);
    }

    @Override
    public C03154_aJA bDy() {
        int n = this.capacity();
        long l = Internals.UNSAFE.allocateMemory(n);
        Internals.UNSAFE.copyMemory(this.bDo(), l, n);
        return new C03158_aJE(C03202_aJw.a(l, this.bDp(), this.position(), this.limit(), n));
    }

    @Override
    public C03154_aJA bDz() {
        int n = this.capacity();
        Internals.UNSAFE.copyMemory(this.address(), this.bDo(), n);
        this.iG(this.remaining());
        this.iH(n);
        C03202_aJw.a((Buffer)this.cJW, -1);
        return this;
    }

    @Override
    public byte get() {
        return this.cJW.get();
    }

    @Override
    public C03154_aJA l(byte by) {
        this.cJW.put(by);
        return this;
    }

    @Override
    public char getChar() {
        return this.cJW.getChar();
    }

    @Override
    public C03154_aJA m(char c2) {
        this.cJW.putChar(c2);
        return this;
    }

    @Override
    public short getShort() {
        return this.cJW.getShort();
    }

    @Override
    public C03154_aJA d(short s) {
        this.cJW.putShort(s);
        return this;
    }

    @Override
    public int getInt() {
        return this.cJW.getInt();
    }

    @Override
    public C03154_aJA iK(int n) {
        this.cJW.putInt(n);
        return this;
    }

    @Override
    public float getFloat() {
        return this.cJW.getFloat();
    }

    @Override
    public C03154_aJA ef(float f2) {
        this.cJW.putFloat(f2);
        return this;
    }

    @Override
    public double getDouble() {
        return this.cJW.getDouble();
    }

    @Override
    public C03154_aJA az(double d2) {
        this.cJW.putDouble(d2);
        return this;
    }

    @Override
    public long getLong() {
        return this.cJW.getLong();
    }

    @Override
    public C03154_aJA aQ(long l) {
        this.cJW.putLong(l);
        return this;
    }

    @Override
    public byte get(int n) {
        return this.cJW.get(n);
    }

    @Override
    public C03154_aJA a(int n, byte by) {
        this.cJW.put(n, by);
        return this;
    }

    @Override
    public char getChar(int n) {
        return this.cJW.getChar(n);
    }

    @Override
    public C03154_aJA a(int n, char c2) {
        this.cJW.putChar(n, c2);
        return this;
    }

    @Override
    public short getShort(int n) {
        return this.cJW.getShort(n);
    }

    @Override
    public C03154_aJA b(int n, short s) {
        this.cJW.putShort(n, s);
        return this;
    }

    @Override
    public int getInt(int n) {
        return this.cJW.getInt(n);
    }

    @Override
    public C03154_aJA cg(int n, int n2) {
        this.cJW.putInt(n, n2);
        return this;
    }

    @Override
    public float getFloat(int n) {
        return this.cJW.getFloat(n);
    }

    @Override
    public C03154_aJA p(int n, float f2) {
        this.cJW.putFloat(n, f2);
        return this;
    }

    @Override
    public double getDouble(int n) {
        return this.cJW.getDouble();
    }

    @Override
    public C03154_aJA a(int n, double d2) {
        this.cJW.putDouble(n, d2);
        return this;
    }

    @Override
    public long getLong(int n) {
        return this.cJW.getLong(n);
    }

    @Override
    public C03154_aJA k(byte[] byArray) {
        this.cJW.get(byArray);
        return this;
    }

    @Override
    public C03154_aJA l(byte[] byArray) {
        this.cJW.put(byArray);
        return this;
    }

    @Override
    public C03154_aJA a(int n, long l) {
        this.cJW.putLong(n, l);
        return this;
    }

    @Override
    public C03154_aJA i(ByteBuffer byteBuffer) {
        this.cJW.put(byteBuffer);
        return this;
    }

    @Override
    public C03154_aJA a(C03154_aJA c03154_aJA) {
        this.cJW.put(c03154_aJA.bDA());
        return this;
    }

    @Override
    public C03154_aJA a(int n, ByteBuffer byteBuffer, int n2, int n3) {
        long l = C03202_aJw.getAddress0(byteBuffer) + (long)n2;
        long l2 = this.bDo() + (long)n;
        Internals.UNSAFE.copyMemory(l, l2, n3);
        return this;
    }

    @Override
    public C03154_aJA a(int n, C03154_aJA c03154_aJA, int n2, int n3) {
        long l = c03154_aJA.bDo() + (long)n2;
        long l2 = this.bDo() + (long)n;
        Internals.UNSAFE.copyMemory(l, l2, n3);
        return this;
    }

    @Override
    public ByteBuffer bDA() {
        return this.cJW;
    }

    @Override
    public ByteBuffer bDB() {
        return C03202_aJw.e(this.address(), this.remaining());
    }

    @Override
    public ShortBuffer asShortBuffer() {
        return this.cJW.asShortBuffer();
    }

    @Override
    public IntBuffer asIntBuffer() {
        return this.cJW.asIntBuffer();
    }

    @Override
    public FloatBuffer asFloatBuffer() {
        return this.cJW.asFloatBuffer();
    }

    @Override
    public DoubleBuffer asDoubleBuffer() {
        return this.cJW.asDoubleBuffer();
    }

    @Override
    public LongBuffer asLongBuffer() {
        return this.cJW.asLongBuffer();
    }
}

