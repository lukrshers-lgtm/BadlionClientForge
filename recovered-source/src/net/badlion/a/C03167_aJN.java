/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03154_aJA;
import net.badlion.a.C03164_aJK;
import net.badlion.clientcommon.util.Internals;

public class C03167_aJN
extends C03164_aJK {
    C03167_aJN(long l, int n) {
        super(l, -1, 0, n, n);
    }

    C03167_aJN(long l, int n, int n2, int n3, int n4) {
        super(l, n, n2, n3, n4);
    }

    @Override
    protected C03164_aJK g(long l, int n) {
        return new C03167_aJN(l, n);
    }

    @Override
    protected C03164_aJK b(long l, int n, int n2, int n3, int n4) {
        return new C03167_aJN(l, n, n2, n3, n4);
    }

    @Override
    public char getChar() {
        long l = this.cJG;
        this.cJG += 2L;
        return (char)Short.reverseBytes(Internals.UNSAFE.getShort(l));
    }

    @Override
    public C03154_aJA m(char c2) {
        long l = this.cJG;
        this.cJG += 2L;
        Internals.UNSAFE.putShort(l, Short.reverseBytes((short)c2));
        return this;
    }

    @Override
    public short getShort() {
        long l = this.cJG;
        this.cJG += 2L;
        return Short.reverseBytes(Internals.UNSAFE.getShort(l));
    }

    @Override
    public C03154_aJA d(short s) {
        long l = this.cJG;
        this.cJG += 2L;
        Internals.UNSAFE.putShort(l, Short.reverseBytes(s));
        return this;
    }

    @Override
    public int getInt() {
        long l = this.cJG;
        this.cJG += 4L;
        return Integer.reverseBytes(Internals.UNSAFE.getInt(l));
    }

    @Override
    public C03154_aJA iK(int n) {
        long l = this.cJG;
        this.cJG += 4L;
        Internals.UNSAFE.putInt(l, Integer.reverseBytes(n));
        return this;
    }

    @Override
    public float getFloat() {
        long l = this.cJG;
        this.cJG += 4L;
        return Float.intBitsToFloat(Integer.reverseBytes(Internals.UNSAFE.getInt(l)));
    }

    @Override
    public C03154_aJA ef(float f2) {
        long l = this.cJG;
        this.cJG += 4L;
        Internals.UNSAFE.putInt(l, Integer.reverseBytes(Float.floatToRawIntBits(f2)));
        return this;
    }

    @Override
    public double getDouble() {
        long l = this.cJG;
        this.cJG += 8L;
        return Double.longBitsToDouble(Long.reverseBytes(Internals.UNSAFE.getLong(l)));
    }

    @Override
    public C03154_aJA az(double d2) {
        long l = this.cJG;
        this.cJG += 8L;
        Internals.UNSAFE.putLong(l, Long.reverseBytes(Double.doubleToLongBits(d2)));
        return this;
    }

    @Override
    public long getLong() {
        long l = this.cJG;
        this.cJG += 8L;
        return Long.reverseBytes(Internals.UNSAFE.getLong(l));
    }

    @Override
    public C03154_aJA aQ(long l) {
        long l2 = this.cJG;
        this.cJG += 8L;
        Internals.UNSAFE.putLong(l2, Long.reverseBytes(l));
        return this;
    }

    @Override
    public char getChar(int n) {
        return (char)Short.reverseBytes(Internals.UNSAFE.getShort(this.ath + (long)n));
    }

    @Override
    public C03154_aJA a(int n, char c2) {
        Internals.UNSAFE.putShort(this.ath + (long)n, Short.reverseBytes((short)c2));
        return this;
    }

    @Override
    public short getShort(int n) {
        return Short.reverseBytes(Internals.UNSAFE.getShort(this.ath + (long)n));
    }

    @Override
    public C03154_aJA b(int n, short s) {
        Internals.UNSAFE.putShort(this.ath + (long)n, Short.reverseBytes(s));
        return this;
    }

    @Override
    public int getInt(int n) {
        return Integer.reverseBytes(Internals.UNSAFE.getInt(this.ath + (long)n));
    }

    @Override
    public C03154_aJA cg(int n, int n2) {
        Internals.UNSAFE.putInt(this.ath + (long)n, Integer.reverseBytes(n2));
        return this;
    }

    @Override
    public float getFloat(int n) {
        return Float.intBitsToFloat(Integer.reverseBytes(Internals.UNSAFE.getInt(this.ath + (long)n)));
    }

    @Override
    public C03154_aJA p(int n, float f2) {
        Internals.UNSAFE.putInt(this.ath + (long)n, Integer.reverseBytes(Float.floatToRawIntBits(f2)));
        return this;
    }

    @Override
    public double getDouble(int n) {
        return Double.longBitsToDouble(Long.reverseBytes(Internals.UNSAFE.getLong(this.ath + (long)n)));
    }

    @Override
    public C03154_aJA a(int n, double d2) {
        Internals.UNSAFE.putLong(this.ath + (long)n, Long.reverseBytes(Double.doubleToLongBits(d2)));
        return this;
    }

    @Override
    public long getLong(int n) {
        return Long.reverseBytes(Internals.UNSAFE.getLong(this.ath + (long)n));
    }

    @Override
    public C03154_aJA a(int n, long l) {
        Internals.UNSAFE.putLong(this.ath + (long)n, Long.reverseBytes(l));
        return this;
    }
}

