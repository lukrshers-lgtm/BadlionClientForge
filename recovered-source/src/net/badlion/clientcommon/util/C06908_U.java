/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.io.Serializable;
import java.nio.ByteBuffer;
import net.badlion.a.C02746_aBQ;

public final class C06908_U
implements Serializable {
    public static final C06908_U cEf = new C06908_U(0, 0, 0, 0);
    public static final C06908_U cEg = new C06908_U(255, 255, 255, 255);
    @C02746_aBQ
    private byte red;
    @C02746_aBQ
    private byte green;
    @C02746_aBQ
    private byte blue;
    @C02746_aBQ
    private byte alpha;

    public C06908_U() {
        this(0, 0, 0, 255);
    }

    public C06908_U(int n) {
        this(n >> 16 & 0xFF, n >> 8 & 0xFF, n & 0xFF, n >> 24 & 0xFF);
    }

    public C06908_U(int n, int n2, int n3) {
        this(n, n2, n3, 255);
    }

    public C06908_U(byte by, byte by2, byte by3) {
        this(by, by2, by3, -1);
    }

    public C06908_U(int n, int n2, int n3, int n4) {
        this.set(n, n2, n3, n4);
    }

    public C06908_U(byte by, byte by2, byte by3, byte by4) {
        this.set(by, by2, by3, by4);
    }

    public C06908_U(C06908_U c06908_U) {
        this.b(c06908_U);
    }

    public C06908_U(float f2, float f3, float f4, float f5) {
        this((int)(f2 * 255.0f), (int)(f3 * 255.0f), (int)(f4 * 255.0f), (int)(f5 * 255.0f));
    }

    public void b(C06908_U c06908_U) {
        this.set(c06908_U.red, c06908_U.green, c06908_U.blue, c06908_U.alpha);
    }

    public void set(int n) {
        this.set(n >> 16 & 0xFF, n >> 8 & 0xFF, n & 0xFF, n >> 24 & 0xFF);
    }

    public void set(int n, int n2, int n3, int n4) {
        this.red = (byte)n;
        this.green = (byte)n2;
        this.blue = (byte)n3;
        this.alpha = (byte)n4;
    }

    public void set(byte by, byte by2, byte by3, byte by4) {
        this.red = by;
        this.green = by2;
        this.blue = by3;
        this.alpha = by4;
    }

    public void set(int n, int n2, int n3) {
        this.set(n, n2, n3, 255);
    }

    public void set(byte by, byte by2, byte by3) {
        this.set(by, by2, by3, (byte)-1);
    }

    public int getRed() {
        return this.red & 0xFF;
    }

    public int getGreen() {
        return this.green & 0xFF;
    }

    public int getBlue() {
        return this.blue & 0xFF;
    }

    public int getAlpha() {
        return this.alpha & 0xFF;
    }

    public float[] bAU() {
        return new float[]{(float)this.getRed() / 255.0f, (float)this.getGreen() / 255.0f, (float)this.getBlue() / 255.0f, (float)this.getAlpha() / 255.0f};
    }

    public void setRed(int n) {
        this.red = (byte)n;
    }

    public void setGreen(int n) {
        this.green = (byte)n;
    }

    public void setBlue(int n) {
        this.blue = (byte)n;
    }

    public void setAlpha(int n) {
        this.alpha = (byte)n;
    }

    public void setRed(byte by) {
        this.red = by;
    }

    public void setGreen(byte by) {
        this.green = by;
    }

    public void setBlue(byte by) {
        this.blue = by;
    }

    public void setAlpha(byte by) {
        this.alpha = by;
    }

    public String toString() {
        return "Color [" + this.getRed() + ", " + this.getGreen() + ", " + this.getBlue() + ", " + this.getAlpha() + "]";
    }

    public boolean equals(Object object) {
        return object instanceof C06908_U && ((C06908_U)object).getRed() == this.getRed() && ((C06908_U)object).getGreen() == this.getGreen() && ((C06908_U)object).getBlue() == this.getBlue() && ((C06908_U)object).getAlpha() == this.getAlpha();
    }

    public int hashCode() {
        return this.getRed() << 24 | this.getGreen() << 16 | this.getBlue() << 8 | this.getAlpha();
    }

    public byte getAlphaByte() {
        return this.alpha;
    }

    public byte getBlueByte() {
        return this.blue;
    }

    public byte getGreenByte() {
        return this.green;
    }

    public byte getRedByte() {
        return this.red;
    }

    public void writeRGBA(ByteBuffer byteBuffer) {
        byteBuffer.put(this.red);
        byteBuffer.put(this.green);
        byteBuffer.put(this.blue);
        byteBuffer.put(this.alpha);
    }

    public void writeRGB(ByteBuffer byteBuffer) {
        byteBuffer.put(this.red);
        byteBuffer.put(this.green);
        byteBuffer.put(this.blue);
    }

    public void writeABGR(ByteBuffer byteBuffer) {
        byteBuffer.put(this.alpha);
        byteBuffer.put(this.blue);
        byteBuffer.put(this.green);
        byteBuffer.put(this.red);
    }

    public void writeARGB(ByteBuffer byteBuffer) {
        byteBuffer.put(this.alpha);
        byteBuffer.put(this.red);
        byteBuffer.put(this.green);
        byteBuffer.put(this.blue);
    }

    public void writeBGR(ByteBuffer byteBuffer) {
        byteBuffer.put(this.blue);
        byteBuffer.put(this.green);
        byteBuffer.put(this.red);
    }

    public void writeBGRA(ByteBuffer byteBuffer) {
        byteBuffer.put(this.blue);
        byteBuffer.put(this.green);
        byteBuffer.put(this.red);
        byteBuffer.put(this.alpha);
    }

    public void readRGBA(ByteBuffer byteBuffer) {
        this.red = byteBuffer.get();
        this.green = byteBuffer.get();
        this.blue = byteBuffer.get();
        this.alpha = byteBuffer.get();
    }

    public void readRGB(ByteBuffer byteBuffer) {
        this.red = byteBuffer.get();
        this.green = byteBuffer.get();
        this.blue = byteBuffer.get();
    }

    public void readARGB(ByteBuffer byteBuffer) {
        this.alpha = byteBuffer.get();
        this.red = byteBuffer.get();
        this.green = byteBuffer.get();
        this.blue = byteBuffer.get();
    }

    public void readBGRA(ByteBuffer byteBuffer) {
        this.blue = byteBuffer.get();
        this.green = byteBuffer.get();
        this.red = byteBuffer.get();
        this.alpha = byteBuffer.get();
    }

    public void readBGR(ByteBuffer byteBuffer) {
        this.blue = byteBuffer.get();
        this.green = byteBuffer.get();
        this.red = byteBuffer.get();
    }

    public void readABGR(ByteBuffer byteBuffer) {
        this.alpha = byteBuffer.get();
        this.blue = byteBuffer.get();
        this.green = byteBuffer.get();
        this.red = byteBuffer.get();
    }

    public void fromHSB(float f2, float f3, float f4) {
        if (f3 == 0.0f) {
            this.green = this.blue = (byte)(f4 * 255.0f + 0.5f);
            this.red = this.blue;
        } else {
            float f5 = (f2 - (float)Math.floor(f2)) * 6.0f;
            float f6 = f5 - (float)Math.floor(f5);
            float f7 = f4 * (1.0f - f3);
            float f8 = f4 * (1.0f - f3 * f6);
            float f9 = f4 * (1.0f - f3 * (1.0f - f6));
            switch ((int)f5) {
                case 0: {
                    this.red = (byte)(f4 * 255.0f + 0.5f);
                    this.green = (byte)(f9 * 255.0f + 0.5f);
                    this.blue = (byte)(f7 * 255.0f + 0.5f);
                    break;
                }
                case 1: {
                    this.red = (byte)(f8 * 255.0f + 0.5f);
                    this.green = (byte)(f4 * 255.0f + 0.5f);
                    this.blue = (byte)(f7 * 255.0f + 0.5f);
                    break;
                }
                case 2: {
                    this.red = (byte)(f7 * 255.0f + 0.5f);
                    this.green = (byte)(f4 * 255.0f + 0.5f);
                    this.blue = (byte)(f9 * 255.0f + 0.5f);
                    break;
                }
                case 3: {
                    this.red = (byte)(f7 * 255.0f + 0.5f);
                    this.green = (byte)(f8 * 255.0f + 0.5f);
                    this.blue = (byte)(f4 * 255.0f + 0.5f);
                    break;
                }
                case 4: {
                    this.red = (byte)(f9 * 255.0f + 0.5f);
                    this.green = (byte)(f7 * 255.0f + 0.5f);
                    this.blue = (byte)(f4 * 255.0f + 0.5f);
                    break;
                }
                case 5: {
                    this.red = (byte)(f4 * 255.0f + 0.5f);
                    this.green = (byte)(f7 * 255.0f + 0.5f);
                    this.blue = (byte)(f8 * 255.0f + 0.5f);
                }
            }
        }
    }

    public float[] toHSB(float[] fArray) {
        float f2;
        int n;
        int n2;
        int n3 = this.getRed();
        int n4 = this.getGreen();
        int n5 = this.getBlue();
        if (fArray == null) {
            fArray = new float[3];
        }
        int n6 = n2 = n3 <= n4 ? n4 : n3;
        if (n5 > n2) {
            n2 = n5;
        }
        int n7 = n = n3 >= n4 ? n4 : n3;
        if (n5 < n) {
            n = n5;
        }
        float f3 = (float)n2 / 255.0f;
        float f4 = n2 != 0 ? (float)(n2 - n) / (float)n2 : 0.0f;
        if (f4 == 0.0f) {
            f2 = 0.0f;
        } else {
            float f5 = (float)(n2 - n3) / (float)(n2 - n);
            float f6 = (float)(n2 - n4) / (float)(n2 - n);
            float f7 = (float)(n2 - n5) / (float)(n2 - n);
            f2 = n3 == n2 ? f7 - f6 : (n4 == n2 ? 2.0f + f5 - f7 : 4.0f + f6 - f5);
            if ((f2 /= 6.0f) < 0.0f) {
                f2 += 1.0f;
            }
        }
        fArray[0] = f2;
        fArray[1] = f4;
        fArray[2] = f3;
        return fArray;
    }

    public static C06908_U mn(String string) {
        long l = Long.valueOf(string, 16);
        int n = (int)(l >> 16 & 0xFFL);
        int n2 = (int)(l >> 8 & 0xFFL);
        int n3 = (int)(l & 0xFFL);
        int n4 = (int)(l >> 24 & 0xFFL);
        return new C06908_U(n, n2, n3, n4);
    }

    public C06908_U bAV() {
        int n = this.getRed();
        int n2 = this.getGreen();
        int n3 = this.getBlue();
        int n4 = this.getAlpha();
        int n5 = 3;
        if (n == 0 && n2 == 0 && n3 == 0) {
            return new C06908_U(n5, n5, n5, n4);
        }
        if (n > 0 && n < n5) {
            n = n5;
        }
        if (n2 > 0 && n2 < n5) {
            n2 = n5;
        }
        if (n3 > 0 && n3 < n5) {
            n3 = n5;
        }
        return new C06908_U(Math.min((int)((double)n / 0.7), 255), Math.min((int)((double)n2 / 0.7), 255), Math.min((int)((double)n3 / 0.7), 255), n4);
    }

    public C06908_U bAW() {
        return new C06908_U(Math.max((int)((double)this.getRed() * 0.7), 0), Math.max((int)((double)this.getGreen() * 0.7), 0), Math.max((int)((double)this.getBlue() * 0.7), 0), this.getAlpha());
    }

    public C06908_U bAX() {
        return new C06908_U(-1 - this.red, -1 - this.green, -1 - this.blue, (int)this.alpha);
    }
}

