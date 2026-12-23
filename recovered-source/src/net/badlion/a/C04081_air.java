/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.InputStream;

final class C04081_air
extends InputStream {
    boolean closed;
    final /* synthetic */ InputStream bgO;

    C04081_air(InputStream inputStream) {
        this.bgO = inputStream;
    }

    @Override
    public void close() {
        this.closed = true;
    }

    @Override
    public int read() {
        if (this.closed) {
            return -1;
        }
        return this.bgO.read();
    }

    @Override
    public int read(byte[] byArray, int n, int n2) {
        if (this.closed) {
            return -1;
        }
        return this.bgO.read(byArray, n, n2);
    }

    @Override
    public int available() {
        return this.bgO.available();
    }

    @Override
    public long skip(long l) {
        if (this.closed) {
            return 0L;
        }
        return this.bgO.skip(l);
    }

    @Override
    public synchronized void mark(int n) {
        this.bgO.mark(n);
    }

    @Override
    public synchronized void reset() {
        this.bgO.reset();
    }

    @Override
    public boolean markSupported() {
        return this.bgO.markSupported();
    }

    @Override
    public int read(byte[] byArray) {
        if (this.closed) {
            return -1;
        }
        return this.bgO.read(byArray);
    }
}

