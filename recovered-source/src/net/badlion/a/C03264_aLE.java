/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import javax.imageio.ImageIO;
import net.badlion.a.C02473_WJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02517_XA;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02553_Xk;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C03263_aLD;
import net.badlion.a.C03265_aLF;
import net.badlion.a.C03266_aLG;
import net.badlion.a.C03267_aLH;
import net.badlion.a.C03268_aLI;
import net.badlion.a.C03343_aMe;
import net.badlion.a.C03344_aMf;
import net.badlion.a.C03345_aMg;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06908_U;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03264_aLE
extends C03343_aMe {
    private static final Logger LOGGER = LogManager.getLogger(C03264_aLE.class);
    private static final C02517_XA cNU = C05125_db.jd.abU();
    private final C03344_aMf<N04298_a> cNV = new C03344_aMf();
    final C03344_aMf<List<C03345_aMg>> cNW = new C03344_aMf();
    private final C03344_aMf<C02474_WK> cNX = new C03344_aMf();
    private final C03344_aMf<C06908_U> cNY = new C03344_aMf();
    private final C03344_aMf<Integer> cNZ = new C03344_aMf<Integer>().Y(0);
    private final C03344_aMf<Integer> cOa = new C03344_aMf<Integer>().Y(0);
    private int width;
    private int height;
    private int[] cqt;
    private float[][] cOb;
    private volatile boolean Nd = false;

    @Override
    protected void bED() {
        this.cNV.w(new C03265_aLF(this));
        this.a("format", this.cNV, C03355_aMq.q(N04298_a.values()));
        this.cNW.w(new C03266_aLG(this));
        this.a("blocks", this.cNW, C03355_aMq.a(C03345_aMg.cNy));
        this.cNX.w(new C03267_aLH(this));
        this.a("source", this.cNX, C03355_aMq.cQu);
        this.cNY.w(new C03268_aLI(this));
        this.a("color", this.cNY, C03355_aMq.cQr);
        this.a("yVariance", this.cNZ, C03355_aMq.cQp);
        this.a("yOffset", this.cOa, C03355_aMq.cQp);
    }

    public boolean k(C02541_XY c02541_XY) {
        for (C03345_aMg c03345_aMg : this.cNW.get()) {
            if (!c03345_aMg.k(c02541_XY)) continue;
            return true;
        }
        return false;
    }

    public C06908_U a(C02553_Xk c02553_Xk, C02554_Xl c02554_Xl, int n) {
        if (this.Nd) {
            return null;
        }
        if (this.cNV.get() == N04298_a.FIXED) {
            return this.cNY.get();
        }
        C03263_aLD c03263_aLD = new C03263_aLD();
        if (n > 0) {
            int n2 = 0;
            int n3 = 0;
            int n4 = 0;
            int n5 = 0;
            int n6 = c02554_Xl.getX();
            int n7 = c02554_Xl.getZ();
            int n8 = c02554_Xl.getY();
            for (int i = n6 - n; i <= n6 + n; ++i) {
                for (int j = n7 - n; j <= n7 + n; ++j) {
                    c02553_Xk.a(c03263_aLD, i, n8, j);
                    C06908_U c06908_U = this.b(c03263_aLD, i, n8, j);
                    if (c06908_U == null) continue;
                    n2 += c06908_U.getRed();
                    n3 += c06908_U.getGreen();
                    n4 += c06908_U.getBlue();
                    ++n5;
                }
            }
            if (n5 > 0) {
                return new C06908_U(n2 / n5, n3 / n5, n4 / n5);
            }
        }
        c02553_Xk.a(c03263_aLD, c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ());
        return this.b(c03263_aLD, c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ());
    }

    public Integer iW(int n) {
        if (this.Nd) {
            return null;
        }
        if (this.cNV.get() == N04298_a.FIXED) {
            return C05125_db.jU.e(this.cNY.get());
        }
        if (!this.bFH()) {
            return null;
        }
        if ((n = Math.min(this.cqt.length - 1, Math.max(0, n))) >= this.cqt.length) {
            return null;
        }
        return this.cqt[n] & 0xFFFFFF;
    }

    public C06908_U b(C03263_aLD c03263_aLD, int n, int n2, int n3) {
        int n4;
        Integer n5;
        int n6;
        int n7;
        if (!this.bFH() || c03263_aLD == null || this.Nd) {
            return null;
        }
        if (this.cNV.get() == N04298_a.VANILLA) {
            n7 = (int)((1.0f - c03263_aLD.cNS) * ((float)this.width - 1.0f));
            n6 = (int)((1.0f - c03263_aLD.cNT * c03263_aLD.cNS) * ((float)this.height - 1.0f));
            n5 = this.iW(n7 + n6 * this.width);
        } else if (this.cNV.get() == N04298_a.GRID) {
            n7 = c03263_aLD.cNR;
            n6 = n2;
            n4 = this.cNZ.get();
            if (n4 > 0) {
                long l = Double.doubleToLongBits(n);
                long l2 = 31 + (int)(l ^ l >>> 32);
                l = Double.doubleToLongBits(n2);
                l2 = 31L * l2 + (long)((int)(l ^ l >>> 32));
                l = Double.doubleToLongBits(n3);
                l2 = 31L * l2 + (long)((int)(l ^ l >>> 32));
                n6 = (int)((long)n6 + (l2 % (long)(1 + n4 * 2) - (long)n4));
            }
            n5 = this.iW(n7 + (n6 -= this.cOa.get().intValue()) * this.width);
        } else {
            return this.cNY.get();
        }
        if (n5 == null) {
            return null;
        }
        n7 = n5 >> 16 & 0xFF;
        n6 = n5 >> 8 & 0xFF;
        n4 = n5 & 0xFF;
        return new C06908_U(n7, n6, n4);
    }

    public Integer bFG() {
        if (!this.bFH()) {
            return null;
        }
        return this.iW(cNU.nextInt(this.cqt.length));
    }

    public int size() {
        if (!this.bFH() || this.Nd) {
            return 0;
        }
        return this.width * this.height;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public synchronized boolean bFH() {
        if (this.cqt != null && this.cqt.length == 0) {
            return false;
        }
        if (this.cqt != null) {
            return true;
        }
        this.Nd = true;
        try {
            boolean bl;
            Throwable throwable;
            InputStream inputStream;
            block21: {
                block22: {
                    C02474_WK c02474_WK = this.cNX.get();
                    C02473_WJ c02473_WJ = C05125_db.minecraft.UO().o(c02474_WK);
                    if (c02473_WJ == null) {
                        LOGGER.error("Could not find colormap file: {}", (Object)c02474_WK);
                        this.height = 0;
                        this.width = 0;
                        this.cqt = new int[0];
                        boolean bl2 = false;
                        return bl2;
                    }
                    inputStream = c02473_WJ.getInputStream();
                    throwable = null;
                    BufferedImage bufferedImage = ImageIO.read(inputStream);
                    int n = this.width = bufferedImage.getWidth();
                    int n2 = this.height = bufferedImage.getHeight();
                    this.cqt = bufferedImage.getRGB(0, 0, n, n2, null, 0, n);
                    boolean bl3 = bl = this.cqt.length != 0;
                    if (inputStream == null) break block21;
                    if (throwable == null) break block22;
                    try {
                        inputStream.close();
                    }
                    catch (Throwable throwable2) {
                        throwable.addSuppressed(throwable2);
                    }
                    break block21;
                }
                inputStream.close();
            }
            return bl;
            catch (Throwable throwable3) {
                try {
                    try {
                        throwable = throwable3;
                        throw throwable3;
                    }
                    catch (Throwable throwable4) {
                        if (inputStream != null) {
                            if (throwable != null) {
                                try {
                                    inputStream.close();
                                }
                                catch (Throwable throwable5) {
                                    throwable.addSuppressed(throwable5);
                                }
                            } else {
                                inputStream.close();
                            }
                        }
                        throw throwable4;
                    }
                }
                catch (IOException iOException) {
                    LOGGER.catching((Throwable)iOException);
                    this.height = 0;
                    this.width = 0;
                    this.cqt = new int[0];
                    boolean bl4 = false;
                    return bl4;
                }
            }
        }
        finally {
            this.Nd = false;
        }
    }

    public int width() {
        return this.width;
    }

    public int height() {
        return this.height;
    }

    public float[][] bFI() {
        if (this.cOb == null) {
            if (this.cqt == null) {
                this.bFH();
            }
            this.cOb = new float[this.cqt.length][3];
            for (int i = 0; i < this.cqt.length; ++i) {
                int n = this.cqt[i];
                float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
                float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
                float f4 = (float)(n & 0xFF) / 255.0f;
                float[] fArray = this.cOb[i];
                fArray[0] = f2;
                fArray[1] = f3;
                fArray[2] = f4;
            }
        }
        return this.cOb;
    }

    public C03344_aMf<C02474_WK> bFJ() {
        return this.cNX;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C03264_aLE c03264_aLE = (C03264_aLE)object;
        return this.bGs().equals(c03264_aLE.bGs());
    }

    public int hashCode() {
        return this.bGs().hashCode();
    }

    static /* synthetic */ C03344_aMf a(C03264_aLE c03264_aLE) {
        return c03264_aLE.cNV;
    }

    static /* synthetic */ int b(C03264_aLE c03264_aLE) {
        return c03264_aLE.width;
    }

    public static enum N04298_a {
        FIXED,
        VANILLA,
        GRID;

    }
}

