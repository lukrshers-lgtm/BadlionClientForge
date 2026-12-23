/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03859_aeh;
import net.badlion.a.C03862_aek;

public class C03865_aen
extends C03859_aeh {
    public C03865_aen() {
    }

    public C03865_aen(int n) {
        super(n);
    }

    public C03865_aen(C03862_aek c03862_aek) {
        super(c03862_aek);
    }

    public C03865_aen(int n, C03862_aek c03862_aek) {
        super(n, c03862_aek);
    }

    public C03865_aen auZ() {
        int n = this.getCapacity();
        for (int i = 0; i < n; ++i) {
            this.put(i, 0);
        }
        return this;
    }

    @Override
    public void put(int n, int n2) {
        C03862_aek c03862_aek = C03862_aek.minUnsignedContaining(n2);
        if (c03862_aek.ordinal() > this.aYv.ordinal()) {
            this.a(c03862_aek, this.getCapacity());
        }
        int n3 = this.aYv == C03862_aek.INTEGER ? 0 : this.aYv.unsignedOffset();
        super.put(n, n2 + n3);
    }

    @Override
    public int get(int n) {
        int n2 = this.aYv == C03862_aek.INTEGER ? 0 : this.aYv.unsignedOffset();
        return super.get(n) - n2;
    }

    @Override
    protected byte a(short s) {
        return (byte)(s - C03862_aek.SHORT.unsignedOffset() + C03862_aek.BYTE.unsignedOffset());
    }

    @Override
    protected byte ey(int n) {
        return (byte)(n + C03862_aek.BYTE.unsignedOffset());
    }

    @Override
    protected short d(byte by) {
        return (short)(by - C03862_aek.BYTE.unsignedOffset() + C03862_aek.SHORT.unsignedOffset());
    }

    @Override
    protected short ez(int n) {
        return (short)(n + C03862_aek.SHORT.unsignedOffset());
    }

    @Override
    protected int toInt(byte by) {
        return by - C03862_aek.BYTE.unsignedOffset();
    }

    @Override
    protected int b(short s) {
        return s - C03862_aek.SHORT.unsignedOffset();
    }

    public int eA(int n) {
        return super.get(n);
    }

    public void bi(int n, int n2) {
        super.put(n, n2);
    }
}

