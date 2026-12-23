/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteOrder;
import net.badlion.a.C03154_aJA;

public abstract class C03201_aJv
implements C03154_aJA {
    protected final long ath;
    protected long cJG;
    protected int mark;
    protected int limit;
    protected int capacity;

    protected C03201_aJv(long l, int n, int n2, int n3, int n4) {
        this.ath = l;
        this.cJG = l + (long)n2;
        this.mark = n;
        this.limit = n3;
        this.capacity = n4;
    }

    @Override
    public ByteOrder order() {
        return ByteOrder.nativeOrder();
    }

    @Override
    public long address() {
        return this.cJG;
    }

    @Override
    public long bDo() {
        return this.ath;
    }

    @Override
    public long iF(int n) {
        return this.ath + (long)n;
    }

    @Override
    public int bDp() {
        return this.mark;
    }

    @Override
    public int limit() {
        return this.limit;
    }

    @Override
    public int position() {
        return (int)(this.cJG - this.ath);
    }

    @Override
    public int capacity() {
        return this.capacity;
    }

    @Override
    public int remaining() {
        return this.limit - this.position();
    }

    @Override
    public boolean hasRemaining() {
        return this.position() < this.limit;
    }

    @Override
    public C03154_aJA bDq() {
        this.mark = this.position();
        return this;
    }

    @Override
    public C03154_aJA iG(int n) {
        this.cJG = this.ath + (long)n;
        return this;
    }

    @Override
    public C03154_aJA iH(int n) {
        this.limit = n;
        return this;
    }

    @Override
    public C03154_aJA iI(int n) {
        this.capacity = n;
        return this;
    }

    @Override
    public C03154_aJA bDr() {
        this.iG(this.mark);
        return this;
    }

    @Override
    public C03154_aJA bDs() {
        this.iG(0);
        this.limit = this.capacity;
        this.mark = -1;
        return this;
    }

    @Override
    public C03154_aJA bDt() {
        this.limit = this.position();
        this.iG(0);
        this.mark = -1;
        return this;
    }

    @Override
    public C03154_aJA bDu() {
        this.iG(0);
        this.mark = -1;
        return this;
    }

    @Override
    public C03154_aJA k(byte[] byArray) {
        for (int i = 0; i < byArray.length; ++i) {
            byArray[i] = this.get();
        }
        return this;
    }

    @Override
    public C03154_aJA l(byte[] byArray) {
        for (byte by : byArray) {
            this.l(by);
        }
        return this;
    }
}

