/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03862_aek;

public class C03859_aeh {
    protected C03862_aek aYv;
    private byte[] aYw;
    private short[] aYx;
    private int[] aYy;
    protected int len;

    public C03859_aeh() {
        this(8);
    }

    public C03859_aeh(int n) {
        this(n, C03862_aek.BYTE);
    }

    public C03859_aeh(C03862_aek c03862_aek) {
        this(8, c03862_aek);
    }

    public C03859_aeh(int n, C03862_aek c03862_aek) {
        this.aYv = c03862_aek;
        switch (c03862_aek) {
            case BYTE: {
                this.aYw = new byte[n];
                break;
            }
            case SHORT: {
                this.aYx = new short[n];
                break;
            }
            case INTEGER: {
                this.aYy = new int[n];
            }
        }
    }

    public void put(int n, int n2) {
        C03862_aek c03862_aek;
        int n3 = this.getCapacity();
        if (n >= n3) {
            this.resize(Math.max(n + 1, Math.max(n3 << 1, 8)));
        }
        if ((c03862_aek = C03862_aek.minContaining(n2)).ordinal() > this.aYv.ordinal()) {
            this.a(c03862_aek, this.getCapacity());
        }
        switch (this.aYv) {
            case BYTE: {
                this.aYw[n] = (byte)n2;
                break;
            }
            case SHORT: {
                this.aYx[n] = (short)n2;
                break;
            }
            case INTEGER: {
                this.aYy[n] = n2;
            }
        }
        if (n + 1 > this.len) {
            this.len = n + 1;
        }
    }

    public void push(int n) {
        this.put(this.len, n);
    }

    protected void resize(int n) {
        this.a(this.aYv, n);
    }

    public void a(C03862_aek c03862_aek, int n) {
        switch (c03862_aek) {
            case BYTE: {
                this.ev(n);
                return;
            }
            case SHORT: {
                this.ew(n);
                return;
            }
            case INTEGER: {
                this.ex(n);
                return;
            }
        }
        throw new IllegalStateException();
    }

    private void ev(int n) {
        byte[] byArray = new byte[n];
        switch (this.aYv) {
            case BYTE: {
                System.arraycopy(this.aYw, 0, byArray, 0, this.aYw.length);
                break;
            }
            case SHORT: {
                for (int i = 0; i < this.aYx.length; ++i) {
                    byArray[i] = this.a(this.aYx[i]);
                }
                this.aYx = null;
                break;
            }
            case INTEGER: {
                for (int i = 0; i < this.aYy.length; ++i) {
                    byArray[i] = this.ey(this.aYy[i]);
                }
                this.aYy = null;
            }
        }
        this.aYw = byArray;
        this.aYv = C03862_aek.BYTE;
    }

    private void ew(int n) {
        short[] sArray = new short[n];
        switch (this.aYv) {
            case BYTE: {
                for (int i = 0; i < this.aYw.length; ++i) {
                    sArray[i] = this.d(this.aYw[i]);
                }
                this.aYw = null;
                break;
            }
            case SHORT: {
                System.arraycopy(this.aYx, 0, sArray, 0, this.aYx.length);
                break;
            }
            case INTEGER: {
                for (int i = 0; i < this.aYy.length; ++i) {
                    sArray[i] = this.ez(this.aYy[i]);
                }
                this.aYy = null;
            }
        }
        this.aYx = sArray;
        this.aYv = C03862_aek.SHORT;
    }

    private void ex(int n) {
        int[] nArray = new int[n];
        switch (this.aYv) {
            case BYTE: {
                for (int i = 0; i < this.aYw.length; ++i) {
                    nArray[i] = this.toInt(this.aYw[i]);
                }
                this.aYw = null;
                break;
            }
            case SHORT: {
                for (int i = 0; i < this.aYx.length; ++i) {
                    nArray[i] = this.b(this.aYx[i]);
                }
                this.aYx = null;
                break;
            }
            case INTEGER: {
                System.arraycopy(this.aYy, 0, nArray, 0, this.aYy.length);
            }
        }
        this.aYy = nArray;
        this.aYv = C03862_aek.INTEGER;
    }

    protected int getCapacity() {
        switch (this.aYv) {
            case BYTE: {
                return this.aYw.length;
            }
            case SHORT: {
                return this.aYx.length;
            }
            case INTEGER: {
                return this.aYy.length;
            }
        }
        throw new IllegalStateException();
    }

    public int get(int n) {
        switch (this.aYv) {
            case BYTE: {
                return this.aYw[n];
            }
            case SHORT: {
                return this.aYx[n];
            }
            case INTEGER: {
                return this.aYy[n];
            }
        }
        throw new IllegalStateException();
    }

    protected byte a(short s) {
        return (byte)s;
    }

    protected byte ey(int n) {
        return (byte)n;
    }

    protected short d(byte by) {
        return by;
    }

    protected short ez(int n) {
        return (short)n;
    }

    protected int toInt(byte by) {
        return by;
    }

    protected int b(short s) {
        return s;
    }

    public C03862_aek auY() {
        return this.aYv;
    }

    public int size() {
        return this.len;
    }
}

