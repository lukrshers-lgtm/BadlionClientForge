/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02550_Xh;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06990_bW;
import net.badlion.clientcommon.util.C06991_bX;
import net.badlion.clientcommon.util.C06997_bd;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;

public class C06989_bV {
    private static final C02550_Xh<C06989_bV> aBx = C06989_bV.QH();
    private static final C02550_Xh<C06989_bV> aBy = C06989_bV.QI();
    static final Random aBD = new Random();
    public C02555_Xm cIO = C06942_ab.bBb();
    public float azy;
    public float azz;
    private float[] azF;
    private float[] cIP;
    private float[] cIQ;
    private float azG;
    private float azH;
    private float azI;
    private float azJ;
    private float azK;
    public boolean azN;
    private int azL = 0;
    public C02797_aCO defaultColor;
    public List<N08569_b> aBq;
    public List<N08568_a> aBr;
    public boolean shadow;
    public boolean cIR;
    public int cIS;
    private final Matrix4f cIT = new Matrix4f();
    boolean cHb;
    C02797_aCO caC;
    boolean aBQ;
    float aBR;
    boolean aBS;
    float aBT;
    float aBU;
    float aBV;
    float aBW;
    float cIU;
    int cIV;

    C06989_bV(C02555_Xm c02555_Xm, int n, int n2, C02797_aCO c02797_aCO, boolean bl, boolean bl2) {
        this.aBr = new ArrayList<N08568_a>();
        this.a(c02555_Xm, n, n2, c02797_aCO, true, bl, bl2);
    }

    private boolean PD() {
        C06920_aF.N08489_a n08489_a = C06920_aF.cFX.bzz();
        if (n08489_a == null) {
            return false;
        }
        boolean bl = false;
        Matrix4f matrix4f = n08489_a.bBz();
        if (!this.cHb) {
            float f2 = matrix4f.m00();
            float f3 = matrix4f.m11();
            float f4 = matrix4f.m30();
            float f5 = matrix4f.m31();
            float f6 = matrix4f.m32();
            f6 += C05125_db.minecraft.Vb().adO();
            if (this.azG != f2) {
                this.azG = f2;
                bl = true;
            }
            if (this.azH != f3) {
                this.azH = f3;
                bl = true;
            }
            if (this.azI != f4) {
                this.azI = f4;
                bl = true;
            }
            if (this.azJ != f5) {
                this.azJ = f5;
                bl = true;
            }
            if (this.azK != f6) {
                this.azK = f6;
                bl = true;
            }
        } else if (!matrix4f.equals((Object)this.cIT)) {
            this.cIT.set((Matrix4fc)matrix4f);
            bl = true;
        }
        return bl;
    }

    public int PE() {
        return this.azL;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean a(C02555_Xm c02555_Xm, int n, int n2, C02797_aCO c02797_aCO, boolean bl, boolean bl2, boolean bl3) {
        boolean bl4 = this.PD();
        if (c02555_Xm == null) {
            return false;
        }
        boolean bl5 = false;
        if (c02797_aCO == null && this.defaultColor != null) {
            bl5 = true;
        } else if (c02797_aCO != null && this.defaultColor == null) {
            bl5 = true;
        } else if (this.defaultColor != null && !this.defaultColor.equals(c02797_aCO)) {
            bl5 = true;
        } else if (c02797_aCO != null && (c02797_aCO.bqV() == C02797_aCO.N03726_a.RAINBOW || c02797_aCO.bqW())) {
            bl5 = true;
        }
        boolean bl6 = this.cIO.equals(c02555_Xm);
        if (!bl6 || this.azy != (float)n || this.azz != (float)n2 || bl4 || bl || bl5 || this.shadow != bl2 || this.cIR != bl3) {
            this.cIS = c02555_Xm.ajq().length();
            this.defaultColor = c02797_aCO == null ? null : c02797_aCO.brl();
            this.cIR = bl3;
            this.shadow = bl2;
            if (this.defaultColor == null) {
                this.defaultColor = new C02797_aCO(-1);
            }
            if (this.aBq != null) {
                this.aBq.clear();
            }
            if (!this.aBr.isEmpty()) {
                this.aBr.clear();
            }
            this.cIO = c02555_Xm;
            this.azL = 0;
            boolean bl7 = C05125_db.minecraft.UP().acf();
            try {
                C05125_db.minecraft.UP().dF(this.cIR);
                c02555_Xm.a(aBx, this);
                this.azF = new float[12 * this.azL];
                this.cIP = new float[8 * this.azL];
                this.cIQ = new float[16 * this.azL];
                this.azy = n;
                this.azz = n2;
                c02555_Xm.a(aBy, this);
            }
            finally {
                C05125_db.minecraft.UP().dF(bl7);
            }
            return true;
        }
        return false;
    }

    private void a(double d2, double d3, int n, boolean bl, C02797_aCO c02797_aCO) {
        if (d2 != d3) {
            this.aBr.add(new N08568_a(C06997_bd.UNDERLINE, d2, d3, n, C06910_W.c(c02797_aCO.Ay()), bl));
        }
    }

    private void b(double d2, double d3, int n, boolean bl, C02797_aCO c02797_aCO) {
        if (d2 != d3) {
            this.aBr.add(new N08568_a(C06997_bd.STRIKE_THROUGH, d2, d3, n, C06910_W.c(c02797_aCO.Ay()), bl));
        }
    }

    private float a(String string, int n, float f2, float f3, int n2) {
        byte by = C05125_db.getInstance().fr().is1_16AndUp() ? (byte)C05125_db.minecraft.UP().h((char)n) : C05125_db.minecraft.UP().abY()[(char)n];
        if (by == 0) {
            return 0.0f;
        }
        int n3 = by & 0xFF;
        int n4 = n3 >>> 4;
        int n5 = n3 & 0xF;
        if (this.aBq == null) {
            this.aBq = new ArrayList<N08569_b>();
        }
        N08569_b n08569_b = new N08569_b(string, f2, f3, n2, this.azG, this.azH, this.azI, this.azJ, this.azK, this.cHb, this.cIT);
        this.aBq.add(n08569_b);
        ++n5;
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            return by;
        }
        return Math.round((float)(n5 - n4) / 2.0f + 1.0f);
    }

    private float a(int n, int n2, boolean bl, float f2, int n3, C02797_aCO c02797_aCO, float f3) {
        return this.a(n, n2, bl, f2, n3, c02797_aCO, f3, false);
    }

    private float a(int n, int n2, boolean bl, float f2, int n3, C02797_aCO c02797_aCO, float f3, boolean bl2) {
        Object object;
        if (!C05125_db.getInstance().fr().is1_12AndUp()) {
            n = n2;
        }
        float f4 = n2 % 16 * 8;
        float f5 = n2 / 16 * 8;
        float f6 = bl ? 1.0f : 0.0f;
        float f7 = C05125_db.badlionFontRenderer.x(n);
        float f8 = C05125_db.getInstance().ft() ? 7.99f : f7 - 0.01f;
        float f9 = this.azI;
        float f10 = this.azJ;
        float f11 = this.azK;
        float[] fArray = this.azF;
        if (!this.cHb) {
            fArray[n3 * 12] = f9 + (f2 + this.azy + f6) * this.azG;
            fArray[1 + n3 * 12] = f10 + this.azz * this.azH;
            fArray[2 + n3 * 12] = f11 + 0.0f;
            fArray[3 + n3 * 12] = f9 + (f2 + this.azy - f6) * this.azG;
            fArray[4 + n3 * 12] = f10 + (this.azz + 7.99f) * this.azH;
            fArray[5 + n3 * 12] = f11 + 0.0f;
            fArray[6 + n3 * 12] = f9 + (f2 + this.azy + f8 - 1.0f - f6) * this.azG;
            fArray[7 + n3 * 12] = f10 + (this.azz + 7.99f) * this.azH;
            fArray[8 + n3 * 12] = f11 + 0.0f;
            fArray[9 + n3 * 12] = f9 + (f2 + this.azy + f8 - 1.0f + f6) * this.azG;
            fArray[10 + n3 * 12] = f10 + this.azz * this.azH;
            fArray[11 + n3 * 12] = f11 + 0.0f;
        } else {
            object = C07002_bi.bBU();
            this.cIT.transform(f2 + this.azy + f6, this.azz, 0.0f, 1.0f, object);
            fArray[n3 * 12] = object.x;
            fArray[1 + n3 * 12] = object.y;
            fArray[2 + n3 * 12] = object.z;
            this.cIT.transform(f2 + this.azy - f6, this.azz + 7.99f, 0.0f, 1.0f, object);
            fArray[3 + n3 * 12] = object.x;
            fArray[4 + n3 * 12] = object.y;
            fArray[5 + n3 * 12] = object.z;
            this.cIT.transform(f2 + this.azy + f8 - 1.0f - f6, this.azz + 7.99f, 0.0f, 1.0f, object);
            fArray[6 + n3 * 12] = object.x;
            fArray[7 + n3 * 12] = object.y;
            fArray[8 + n3 * 12] = object.z;
            this.cIT.transform(f2 + this.azy + f8 - 1.0f + f6, this.azz, 0.0f, 1.0f, object);
            fArray[9 + n3 * 12] = object.x;
            fArray[10 + n3 * 12] = object.y;
            fArray[11 + n3 * 12] = object.z;
        }
        object = this.cIP;
        object[n3 * 8] = (Vector4f)(f4 / 128.0f);
        object[1 + n3 * 8] = (Vector4f)(f5 / 128.0f);
        object[2 + n3 * 8] = (Vector4f)(f4 / 128.0f);
        object[3 + n3 * 8] = (Vector4f)((f5 + 7.99f) / 128.0f);
        object[4 + n3 * 8] = (Vector4f)((f4 + f8 - 1.0f) / 128.0f);
        object[5 + n3 * 8] = (Vector4f)((f5 + 7.99f) / 128.0f);
        object[6 + n3 * 8] = (Vector4f)((f4 + f8 - 1.0f) / 128.0f);
        object[7 + n3 * 8] = (Vector4f)(f5 / 128.0f);
        int n4 = C06910_W.c(c02797_aCO.Ay());
        if (c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA) {
            int n5 = (int)(f2 + this.azy);
            int n6 = (int)this.azz;
            n4 = C06910_W.getChromaColor(c02797_aCO.bre(), n5, n6);
            if (bl2) {
                n4 = (n4 & 0xFCFCFC) >> 2 | n4 & 0xFF000000;
            }
        } else if (c02797_aCO.bqV() == C02797_aCO.N03726_a.GRADIENT) {
            n4 = c02797_aCO.Y(this.cIV, this.cIS - 1);
            if (bl2) {
                n4 = (n4 & 0xFCFCFC) >> 2 | n4 & 0xFF000000;
            }
        }
        float[] fArray2 = this.cIQ;
        fArray2[0 + n3 * 16] = (float)(n4 >> 16 & 0xFF) / 255.0f;
        fArray2[1 + n3 * 16] = (float)(n4 >> 8 & 0xFF) / 255.0f;
        fArray2[2 + n3 * 16] = (float)(n4 & 0xFF) / 255.0f;
        fArray2[3 + n3 * 16] = f3;
        fArray2[4 + n3 * 16] = (float)(n4 >> 16 & 0xFF) / 255.0f;
        fArray2[5 + n3 * 16] = (float)(n4 >> 8 & 0xFF) / 255.0f;
        fArray2[6 + n3 * 16] = (float)(n4 & 0xFF) / 255.0f;
        fArray2[7 + n3 * 16] = f3;
        fArray2[8 + n3 * 16] = (float)(n4 >> 16 & 0xFF) / 255.0f;
        fArray2[9 + n3 * 16] = (float)(n4 >> 8 & 0xFF) / 255.0f;
        fArray2[10 + n3 * 16] = (float)(n4 & 0xFF) / 255.0f;
        fArray2[11 + n3 * 16] = f3;
        fArray2[12 + n3 * 16] = (float)(n4 >> 16 & 0xFF) / 255.0f;
        fArray2[13 + n3 * 16] = (float)(n4 >> 8 & 0xFF) / 255.0f;
        fArray2[14 + n3 * 16] = (float)(n4 & 0xFF) / 255.0f;
        fArray2[15 + n3 * 16] = f3;
        return f7;
    }

    public float[] PF() {
        return this.azF;
    }

    public float[] bCN() {
        return this.cIP;
    }

    public float[] bCO() {
        return this.cIQ;
    }

    public String getString() {
        if (this.cIO == null) {
            return "";
        }
        return this.cIO.ajp();
    }

    private static C02550_Xh<C06989_bV> QH() {
        return C06942_ab.b(new C06990_bW());
    }

    private static C02550_Xh<C06989_bV> QI() {
        return C06942_ab.b(new C06991_bX());
    }

    static /* synthetic */ int f(C06989_bV c06989_bV) {
        return c06989_bV.azL;
    }

    static /* synthetic */ int a(C06989_bV c06989_bV, int n) {
        c06989_bV.azL = n;
        return c06989_bV.azL;
    }

    static /* synthetic */ void a(C06989_bV c06989_bV, double d2, double d3, int n, boolean bl, C02797_aCO c02797_aCO) {
        c06989_bV.b(d2, d3, n, bl, c02797_aCO);
    }

    static /* synthetic */ void b(C06989_bV c06989_bV, double d2, double d3, int n, boolean bl, C02797_aCO c02797_aCO) {
        c06989_bV.a(d2, d3, n, bl, c02797_aCO);
    }

    static /* synthetic */ float a(C06989_bV c06989_bV, String string, int n, float f2, float f3, int n2) {
        return c06989_bV.a(string, n, f2, f3, n2);
    }

    static /* synthetic */ float a(C06989_bV c06989_bV, int n, int n2, boolean bl, float f2, int n3, C02797_aCO c02797_aCO, float f3, boolean bl2) {
        return c06989_bV.a(n, n2, bl, f2, n3, c02797_aCO, f3, bl2);
    }

    static /* synthetic */ float a(C06989_bV c06989_bV, int n, int n2, boolean bl, float f2, int n3, C02797_aCO c02797_aCO, float f3) {
        return c06989_bV.a(n, n2, bl, f2, n3, c02797_aCO, f3);
    }

    public class N08568_a {
        private final C06997_bd cIX;
        private final double aCe;
        private final double aCf;
        private final double y;
        private final int color;
        private final boolean shadow;

        N08568_a(C06997_bd c06997_bd, double d2, double d3, double d4, int n, boolean bl) {
            this.cIX = c06997_bd;
            this.aCe = d2;
            this.aCf = d3;
            this.y = d4;
            this.color = n;
            this.shadow = bl;
        }

        public void render() {
            int n = C05125_db.minecraft.UP().abV();
            C05125_db.iW.aer();
            C02496_Wg c02496_Wg = C05125_db.ja;
            C05125_db.iW.aeo();
            float f2 = (float)(this.color >> 16 & 0xFF) / 255.0f;
            float f3 = (float)(this.color >> 8 & 0xFF) / 255.0f;
            float f4 = (float)(this.color & 0xFF) / 255.0f;
            float f5 = (float)(this.color >> 24 & 0xFF) / 255.0f;
            switch (this.cIX) {
                case STRIKE_THROUGH: {
                    double d2 = (double)C06989_bV.this.azI + (this.aCe + (double)C06989_bV.this.azy) * (double)C06989_bV.this.azG;
                    double d3 = (double)C06989_bV.this.azJ + (this.y + (double)(n /= 2) - 1.0) * (double)C06989_bV.this.azH;
                    double d4 = (double)C06989_bV.this.azI + (this.aCf + (double)C06989_bV.this.azy) * (double)C06989_bV.this.azG;
                    double d5 = (double)C06989_bV.this.azJ + (this.y + (double)n) * (double)C06989_bV.this.azH;
                    c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
                    c02496_Wg.A(d2, d5, C06989_bV.this.azK).B(f2, f3, f4, f5).endVertex();
                    c02496_Wg.A(d4, d5, C06989_bV.this.azK).B(f2, f3, f4, f5).endVertex();
                    c02496_Wg.A(d4, d3, C06989_bV.this.azK).B(f2, f3, f4, f5).endVertex();
                    c02496_Wg.A(d2, d3, C06989_bV.this.azK).B(f2, f3, f4, f5).endVertex();
                    c02496_Wg.RI();
                    break;
                }
                case UNDERLINE: {
                    double d6 = (double)C06989_bV.this.azI + (this.aCe + (double)C06989_bV.this.azy - 1.0) * (double)C06989_bV.this.azG;
                    double d7 = (double)C06989_bV.this.azJ + (this.y + (double)n - 1.0) * (double)C06989_bV.this.azH;
                    double d8 = (double)C06989_bV.this.azI + (this.aCf + (double)C06989_bV.this.azy - 1.0) * (double)C06989_bV.this.azG;
                    double d9 = (double)C06989_bV.this.azJ + (this.y + (double)n) * (double)C06989_bV.this.azH;
                    if (this.shadow) {
                        double d10 = (double)C06989_bV.this.azI + (this.aCe + (double)C06989_bV.this.azy) * (double)C06989_bV.this.azG;
                        double d11 = (double)C06989_bV.this.azJ + (this.y + (double)n) * (double)C06989_bV.this.azH;
                        double d12 = (double)C06989_bV.this.azI + (this.aCf + (double)C06989_bV.this.azy) * (double)C06989_bV.this.azG;
                        double d13 = (double)C06989_bV.this.azJ + (this.y + (double)n + 1.0) * (double)C06989_bV.this.azH;
                        int n2 = (this.color & 0xFCFCFC) >> 2 | this.color & 0xFF000000;
                        float f6 = (float)(n2 >> 16 & 0xFF) / 255.0f;
                        float f7 = (float)(n2 >> 8 & 0xFF) / 255.0f;
                        float f8 = (float)(n2 & 0xFF) / 255.0f;
                        float f9 = (float)(n2 >> 24 & 0xFF) / 255.0f;
                        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
                        c02496_Wg.A(d10, d13, C06989_bV.this.azK).B(f6, f7, f8, f9).endVertex();
                        c02496_Wg.A(d12, d13, C06989_bV.this.azK).B(f6, f7, f8, f9).endVertex();
                        c02496_Wg.A(d12, d11, C06989_bV.this.azK).B(f6, f7, f8, f9).endVertex();
                        c02496_Wg.A(d10, d11, C06989_bV.this.azK).B(f6, f7, f8, f9).endVertex();
                        c02496_Wg.RI();
                    }
                    c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
                    c02496_Wg.A(d6, d9, C06989_bV.this.azK).B(f2, f3, f4, f5).endVertex();
                    c02496_Wg.A(d8, d9, C06989_bV.this.azK).B(f2, f3, f4, f5).endVertex();
                    c02496_Wg.A(d8, d7, C06989_bV.this.azK).B(f2, f3, f4, f5).endVertex();
                    c02496_Wg.A(d6, d7, C06989_bV.this.azK).B(f2, f3, f4, f5).endVertex();
                    c02496_Wg.RI();
                }
            }
            C05125_db.iW.aen();
        }
    }

    public static class N08569_b {
        private final String string;
        private final float aBW;
        private final float y;
        private final int color;
        private final float dK;
        private final float dL;
        private final float cIZ;
        private final float cJa;
        private final float cJb;
        private final boolean cHb;
        private final Matrix4f cIT;

        N08569_b(String string, float f2, float f3, int n, float f4, float f5, float f6, float f7, float f8, boolean bl, Matrix4f matrix4f) {
            this.string = string;
            this.aBW = f2;
            this.y = f3;
            this.color = n;
            this.dK = f4;
            this.dL = f5;
            this.cIZ = f6;
            this.cJa = f7;
            this.cJb = f8;
            this.cHb = bl;
            this.cIT = matrix4f;
        }

        public void render() {
            C06920_aF.glPushMatrix();
            if (!this.cHb) {
                C06920_aF.glTranslatef(this.cIZ, this.cJa, this.cJb);
                C06920_aF.glScalef(this.dK, this.dL, 1.0f);
            } else {
                if (C05125_db.getInstance().fr().is1_15AndUp() && !C05125_db.getInstance().fr().is1_20_6AndUp()) {
                    C06920_aF.identity();
                }
                C06920_aF.multMatrix(this.cIT);
            }
            C05125_db.minecraft.UP().c(this.string, this.aBW, this.y, this.color, false);
            C06920_aF.glPopMatrix();
        }
    }
}

