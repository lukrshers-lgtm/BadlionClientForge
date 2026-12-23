/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C03873_aev {
    int aYW = 0;
    int aYX = 0;
    int aYY = 0;
    int aYZ = 0;
    int aZa = 0;
    int aZb = 0;
    int aZc = 0;
    int aZd = 0;
    int aZe = 0;
    int aZf = 0;
    int aZg = 0;
    int aZh = 0;
    int aZi = 0;
    int aZj = 0;
    int aZk = 0;
    int aZl = 0;
    int aZm = 0;
    int aZn = 0;

    public void e(byte by) {
        int n = by & 0xF;
        int n2 = (by & 0xF0) >> 4;
        this.aYW += n;
        this.aYX += n2;
        ++this.aYY;
    }

    public void f(byte by) {
        int n = by & 0xF;
        int n2 = (by & 0xF0) >> 4;
        this.aYZ += n;
        this.aZa += n2;
        ++this.aZb;
    }

    public void g(byte by) {
        int n = by & 0xF;
        int n2 = (by & 0xF0) >> 4;
        this.aZc += n;
        this.aZd += n2;
        ++this.aZe;
    }

    public void h(byte by) {
        int n = by & 0xF;
        int n2 = (by & 0xF0) >> 4;
        this.aZf += n;
        this.aZg += n2;
        ++this.aZh;
    }

    public void i(byte by) {
        int n = by & 0xF;
        int n2 = (by & 0xF0) >> 4;
        this.aZi += n;
        this.aZj += n2;
        ++this.aZk;
    }

    public void j(byte by) {
        int n = by & 0xF;
        int n2 = (by & 0xF0) >> 4;
        this.aZl += n;
        this.aZm += n2;
        ++this.aZn;
    }

    public byte avg() {
        if (this.aYY == 0) {
            return -16;
        }
        int n = this.aYX / this.aYY;
        int n2 = this.aYW / this.aYY;
        return (byte)((n & 0xF) << 4 | n2 & 0xF);
    }

    public byte avh() {
        if (this.aZb == 0) {
            return -16;
        }
        int n = this.aZa / this.aZb;
        int n2 = this.aYZ / this.aZb;
        return (byte)((n & 0xF) << 4 | n2 & 0xF);
    }

    public byte avi() {
        if (this.aZe == 0) {
            return -16;
        }
        int n = this.aZd / this.aZe;
        int n2 = this.aZc / this.aZe;
        return (byte)((n & 0xF) << 4 | n2 & 0xF);
    }

    public byte avj() {
        if (this.aZh == 0) {
            return -16;
        }
        int n = this.aZg / this.aZh;
        int n2 = this.aZf / this.aZh;
        return (byte)((n & 0xF) << 4 | n2 & 0xF);
    }

    public byte avk() {
        if (this.aZk == 0) {
            return -16;
        }
        int n = this.aZj / this.aZk;
        int n2 = this.aZi / this.aZk;
        return (byte)((n & 0xF) << 4 | n2 & 0xF);
    }

    public byte avl() {
        if (this.aZn == 0) {
            return -16;
        }
        int n = this.aZm / this.aZn;
        int n2 = this.aZl / this.aZn;
        return (byte)((n & 0xF) << 4 | n2 & 0xF);
    }

    public void reset() {
        this.aYW = 0;
        this.aYX = 0;
        this.aYY = 0;
        this.aYZ = 0;
        this.aZa = 0;
        this.aZb = 0;
        this.aZc = 0;
        this.aZd = 0;
        this.aZe = 0;
        this.aZf = 0;
        this.aZg = 0;
        this.aZh = 0;
        this.aZi = 0;
        this.aZj = 0;
        this.aZk = 0;
        this.aZl = 0;
        this.aZm = 0;
        this.aZn = 0;
    }
}

