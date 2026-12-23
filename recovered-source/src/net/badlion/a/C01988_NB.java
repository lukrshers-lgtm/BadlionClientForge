/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL13
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import net.badlion.a.C01888_LH;
import net.badlion.a.C01989_NC;
import net.badlion.a.C01990_ND;
import net.badlion.a.C01992_NF;
import net.badlion.a.C02035_Nw;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02550_Xh;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C02795_aCM;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06634_aL;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07056_h;
import net.badlion.clientcommon.util.C07058_j;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;

public class C01988_NB {
    private static final boolean aBw = C05125_db.getInstance().fr().is1_14AndUp();
    private static final Logger LOGGER = LogManager.getLogger(C01988_NB.class);
    private static final C02550_Xh<C01988_NB> aBx = C01988_NB.QH();
    private static final C02550_Xh<C01988_NB> aBy = C01988_NB.QI();
    static final boolean aBz = !C05125_db.getInstance().ft();
    private C02555_Xm qE;
    private float azy;
    private float azz;
    private boolean shadow;
    private float[] amn;
    private int avL = 0;
    private int azL = 0;
    private int aBA;
    private int aBB;
    private int aAg;
    private List<N02826_c> aBq;
    private final List<N02825_b> aBr;
    protected C02035_Nw aBC;
    private boolean azN;
    private static final Random aBD = new Random();
    protected final C01992_NF aBE;
    private int aBF;
    public C03379_aNN aBG;
    public C02804_aCV aBH;
    public C07058_j.N08650_a hL;
    private int aBI = 0;
    private C02795_aCM borderStyle;
    private int aBJ;
    private boolean aBK;
    private float aBL = 0.0f;
    protected int aBM;
    int aBN = -1;
    private boolean aBO;
    private int aBP;
    boolean aBQ;
    float aBR;
    boolean aBS;
    float aBT;
    float aBU;
    float aBV;
    float aBW;
    boolean aBX;
    float aBY;
    int aBZ;
    int aCa;
    int aCb;

    public C01988_NB(C02555_Xm c02555_Xm, int n, int n2, int n3, int n4, boolean bl, boolean bl2, double d2, double d3, double d4, int n5, C02795_aCM c02795_aCM, int n6, boolean bl3, C02804_aCV c02804_aCV, int n7, boolean bl4) {
        this.aBE = new C01992_NF(d2, d3, d4);
        this.aBF = n3;
        this.aBH = c02804_aCV;
        if (c02804_aCV != null) {
            this.aBG = C05125_db.getInstance().eY().a(c02804_aCV.brL());
            if (this.aBG != null && this.aBG.bHI() != null) {
                this.aBC = new C02035_Nw(this.aBH, this, n3, n2);
                this.aBH = null;
                this.aBG = null;
                c02804_aCV = null;
            }
        }
        this.aBr = new ArrayList<N02825_b>();
        this.azN = false;
        if (c02795_aCM != null) {
            this.borderStyle = new C02795_aCM(c02795_aCM);
        }
        this.aBO = bl4;
        float f2 = this.getScale();
        n = (int)((float)n * f2);
        n2 = (int)((float)n2 * f2);
        this.a(c02555_Xm, n, n2, n3, n4, true, bl, bl2, d2, d3, d4, n5, c02795_aCM, n6, bl3, c02804_aCV, this.aBM, bl4);
    }

    protected int NC() {
        int n = this.azL + 1;
        n += this.Qy();
        if (this.aBH != null && this.hL != null) {
            ++n;
        }
        return n;
    }

    private int Qy() {
        if (this.borderStyle == null) {
            return 0;
        }
        if (this.borderStyle.bqP() == C02795_aCM.N03722_a.MOD_COLOR) {
            return 8;
        }
        return this.borderStyle.bqT() + 4;
    }

    public boolean a(C02555_Xm c02555_Xm, int n, int n2, int n3, int n4, boolean bl, boolean bl2, boolean bl3, double d2, double d3, double d4, int n5, C02795_aCM c02795_aCM, int n6, boolean bl4, C02804_aCV c02804_aCV, int n7, boolean bl5) {
        int n8;
        int n9;
        this.aBE.r(d2, d3, d4);
        boolean bl6 = false;
        if (this.aBC != null && c02804_aCV == this.aBC.CH()) {
            c02804_aCV = null;
        }
        if (this.aBH != c02804_aCV) {
            bl6 = true;
            if (c02804_aCV != null) {
                C03379_aNN c03379_aNN = C05125_db.getInstance().eY().M(c02804_aCV);
                if (c03379_aNN != null && c03379_aNN.bHI() != null) {
                    this.aBC = new C02035_Nw(c02804_aCV, this, n3, n2);
                    this.aBH = null;
                } else {
                    this.aBH = c02804_aCV;
                    this.hL = null;
                    this.aBG = null;
                }
            } else {
                this.aBH = c02804_aCV;
                this.hL = null;
                this.aBG = null;
            }
        }
        if (this.aBM != n7) {
            this.aBM = n7;
        }
        if (bl6 && this.aBH != null) {
            this.aBG = C05125_db.getInstance().eY().a(c02804_aCV.brL());
        }
        if (this.hL == null && this.aBH != null) {
            this.hL = C05125_db.kG.Qx().J(this.aBH);
            bl6 = true;
        }
        if (this.aBO != bl5) {
            bl6 = true;
            this.aBO = bl5;
        }
        if (this.aBO && this.aBP != (n9 = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags().awK().brd())) {
            bl6 = true;
            this.aBP = n9;
        }
        int n10 = this.getIconWidth();
        this.aBF = n3;
        if (C05125_db.getInstance().fr().is1_19_4AndUp() && this.QE()) {
            this.aBF += n10 + 7;
        }
        n -= n3 / 2;
        n = C05125_db.getInstance().fr().is1_19_4AndUp() && this.QE() ? (n += n10 + 1) : (n += n10 * 2);
        if (c02795_aCM != null) {
            if (!c02795_aCM.equals(this.borderStyle)) {
                this.borderStyle = new C02795_aCM(c02795_aCM);
                bl6 = true;
            }
            n8 = this.aBF / 2;
            int n11 = -n8 - 1;
            int n12 = n8 + 1;
            int n13 = -1;
            int n14 = 8;
            this.borderStyle.hK((n12 - n11) * 2 + (n14 - n13) * 2 + 4);
        } else if (this.borderStyle != null) {
            this.borderStyle = null;
            bl6 = true;
        }
        if (aBw) {
            n4 = C06910_W.ik(n4);
        }
        if ((double)n3 % 2.0 != 0.0 && !C05125_db.getInstance().fr().is1_12AndUp()) {
            n = (int)((double)n - 0.5);
        }
        int n15 = n8 = bl || bl6 || !Objects.equals(this.qE, c02555_Xm) || this.azy != (float)n || this.azz != (float)n2 || this.aAg != n4 || this.shadow != bl2 || bl3 || this.azN && n5 != this.aBI || this.borderStyle != null && this.borderStyle.bqU() ? 1 : 0;
        if (n8 != 0 || this.aBJ != n6 || bl4) {
            this.aBI = n5;
            this.aAg = n4;
            this.shadow = bl2;
            if (this.aBq != null) {
                this.aBq.clear();
            }
            if (!this.aBr.isEmpty()) {
                this.aBr.clear();
            }
            this.aBA = n4;
            this.aBB = n4;
            this.qE = c02555_Xm;
            this.shadow = bl2;
            this.aBJ = n6;
            this.aBK = bl4;
            this.azL = 0;
            this.aBY = C05125_db.minecraft.UP().acb();
            c02555_Xm.a(aBx, this);
            this.amn = new float[28 * this.NC()];
            this.avL = 0;
            this.azy = n;
            this.azz = n2;
            this.aBX = bl3;
            if (c02804_aCV != null && this.hL != null) {
                this.QA();
            }
            this.Qz();
            c02555_Xm.a(aBy, this);
            return true;
        }
        return false;
    }

    private void a(double d2, double d3, int n, boolean bl) {
        if (d2 != d3) {
            int n2 = this.aBA | 0xFF000000;
            this.aBr.add(new N02825_b(N02824_a.UNDERLINE, d2, d3, n, n2, bl));
        }
    }

    private void b(double d2, double d3, int n, boolean bl) {
        if (d2 != d3) {
            int n2 = this.aBA | 0xFF000000;
            this.aBr.add(new N02825_b(N02824_a.STRIKE_THROUGH, d2, d3, n, n2, bl));
        }
    }

    private float a(String string, int n, float f2, int n2, boolean bl, C02564_Xv c02564_Xv) {
        float f3 = C05125_db.getInstance().fr().is1_16AndUp() ? (float)((byte)C05125_db.minecraft.UP().a((char)n, c02564_Xv)) : (float)C05125_db.minecraft.UP().abY()[(char)n];
        if (f3 == 0.0f) {
            return 0.0f;
        }
        if (this.aBq == null) {
            this.aBq = new ArrayList<N02826_c>();
        }
        N02826_c n02826_c = new N02826_c(string, f2, n2, this.aBB, bl, c02564_Xv);
        this.aBq.add(n02826_c);
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            return f3;
        }
        int n3 = (byte)f3 & 0xFF;
        int n4 = n3 >>> 4;
        int n5 = n3 & 0xF;
        return Math.round((float)(++n5 - n4) / 2.0f + 1.0f);
    }

    private void Qz() {
        int n = this.aBF / 2;
        float f2 = this.getScale();
        this.v((float)(-n - 1) * f2, (this.azz - 1.0f) * f2, (float)(n + 1) * f2, (this.azz + 8.0f) * f2);
        if (this.borderStyle != null) {
            try {
                float f3 = -n - 1;
                float f4 = n + 1;
                float f5 = this.azz - 1.0f;
                float f6 = this.azz + 8.0f;
                C01888_LH.a(this.amn, this.avL, f3, f4, f5, f6, f2, this.borderStyle);
                this.avL += this.Qy();
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to render a nametag border!", (Throwable)exception);
            }
        }
    }

    private void QA() {
        int n = this.aBF / 2;
        float f2 = this.getScale();
        float f3 = ((float)(-n) - 0.25f) * f2;
        float f4 = (this.azz - 0.75f) * f2;
        float f5 = ((float)(-n) + 8.25f) * f2;
        float f6 = (this.azz + 8.0f) * f2;
        float f7 = (float)this.hL.getWidth() / 256.0f;
        float f8 = (float)this.hL.getHeight() / 256.0f;
        int n2 = 0;
        n2 = this.a(n2, f3, f4, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f);
        n2 = this.a(n2, f3, f6, 0.0f, f8, 1.0f, 1.0f, 1.0f, 1.0f);
        n2 = this.a(n2, f5, f6, f7, f8, 1.0f, 1.0f, 1.0f, 1.0f);
        this.a(n2, f5, f4, f7, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f);
        ++this.avL;
    }

    public int QB() {
        boolean bl;
        if (this.aBH == null) {
            return -1;
        }
        C02797_aCO c02797_aCO = this.aBH.getModColor();
        long l = c02797_aCO.brj();
        boolean bl2 = bl = c02797_aCO.zM() && c02797_aCO.bqV() != C02797_aCO.N03726_a.BREATHING;
        if (l + 50L < System.currentTimeMillis() && c02797_aCO.isEnabled() && !bl && this.aBH.brr()) {
            this.aBH.awr();
        }
        return this.aBH.brv() == 1 ? c02797_aCO.brd() : -1;
    }

    public boolean QC() {
        if (this.aBH == null) {
            return false;
        }
        return this.aBH.getModColor().brk();
    }

    private void v(float f2, float f3, float f4, float f5) {
        if (this.aBK) {
            this.w(f2, f3, f4, f5);
        } else {
            float f6 = (float)(this.aBJ >> 24 & 0xFF) / 255.0f;
            float f7 = (float)(this.aBJ >> 16 & 0xFF) / 255.0f;
            float f8 = (float)(this.aBJ >> 8 & 0xFF) / 255.0f;
            float f9 = (float)(this.aBJ & 0xFF) / 255.0f;
            this.c(f2, f3, f4, f5, f7, f8, f9, f6);
        }
    }

    private void w(float f2, float f3, float f4, float f5) {
        C02797_aCO c02797_aCO = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags().Ic();
        float f6 = this.getScale();
        int n = (int)(f2 / f6);
        int n2 = (int)(f3 / f6);
        int n3 = (int)(f4 / f6);
        int n4 = (int)(f5 / f6);
        int n5 = C06910_W.getChromaColor(c02797_aCO.bre(), n, n2);
        int n6 = C06910_W.getChromaColor(c02797_aCO.bre(), n3, n2);
        int n7 = C06910_W.getChromaColor(c02797_aCO.bre(), n3, n4);
        int n8 = C06910_W.getChromaColor(c02797_aCO.bre(), n, n4);
        float f7 = (float)(n5 >> 24 & 0xFF) / 255.0f * c02797_aCO.getAlpha();
        float f8 = (float)(n5 >> 16 & 0xFF) / 255.0f;
        float f9 = (float)(n5 >> 8 & 0xFF) / 255.0f;
        float f10 = (float)(n5 & 0xFF) / 255.0f;
        float f11 = (float)(n6 >> 24 & 0xFF) / 255.0f * c02797_aCO.getAlpha();
        float f12 = (float)(n6 >> 16 & 0xFF) / 255.0f;
        float f13 = (float)(n6 >> 8 & 0xFF) / 255.0f;
        float f14 = (float)(n6 & 0xFF) / 255.0f;
        float f15 = (float)(n7 >> 24 & 0xFF) / 255.0f * c02797_aCO.getAlpha();
        float f16 = (float)(n7 >> 16 & 0xFF) / 255.0f;
        float f17 = (float)(n7 >> 8 & 0xFF) / 255.0f;
        float f18 = (float)(n7 & 0xFF) / 255.0f;
        float f19 = (float)(n8 >> 24 & 0xFF) / 255.0f * c02797_aCO.getAlpha();
        float f20 = (float)(n8 >> 16 & 0xFF) / 255.0f;
        float f21 = (float)(n8 >> 8 & 0xFF) / 255.0f;
        float f22 = (float)(n8 & 0xFF) / 255.0f;
        int n9 = 0;
        n9 = this.a(n9, f2, f3, -1.0f, -1.0f, f8, f9, f10, f7);
        n9 = this.a(n9, f2, f5, -1.0f, -1.0f, f20, f21, f22, f19);
        n9 = this.a(n9, f4, f5, -1.0f, -1.0f, f16, f17, f18, f15);
        this.a(n9, f4, f3, -1.0f, -1.0f, f12, f13, f14, f11);
        ++this.avL;
    }

    private void c(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        int n = 0;
        n = this.a(n, f2, f3, -1.0f, -1.0f, f6, f7, f8, f9);
        n = this.a(n, f2, f5, -1.0f, -1.0f, f6, f7, f8, f9);
        n = this.a(n, f4, f5, -1.0f, -1.0f, f6, f7, f8, f9);
        this.a(n, f4, f3, -1.0f, -1.0f, f6, f7, f8, f9);
        ++this.avL;
    }

    private int a(int n, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        try {
            this.amn[n++ + this.avL * 28] = f2;
            this.amn[n++ + this.avL * 28] = f3;
            this.amn[n++ + this.avL * 28] = this.aBL;
            this.amn[n++ + this.avL * 28] = 0.0f;
            this.amn[n++ + this.avL * 28] = f4;
            this.amn[n++ + this.avL * 28] = f5;
            int n2 = (int)(f6 * 255.0f);
            int n3 = (int)(f7 * 255.0f);
            int n4 = (int)(f8 * 255.0f);
            int n5 = (int)(f9 * 255.0f);
            int n6 = n5 << 24 | n4 << 16 | n3 << 8 | n2;
            this.amn[n++ + this.avL * 28] = Float.intBitsToFloat(n6);
        }
        catch (Exception exception) {
            LOGGER.error("Nametag border index out of bounds: " + (n++ + this.avL * 28) + "/" + this.amn.length);
        }
        return n;
    }

    private float a(int n, boolean bl, float f2, boolean bl2) {
        float f3 = n % 16 * 8;
        float f4 = n / 16 * 8;
        float f5 = bl ? 1.0f : 0.0f;
        boolean bl3 = C07056_h.cCy;
        C07056_h.cCy = true;
        float f6 = C05125_db.badlionFontRenderer.x(n);
        C07056_h.cCy = bl3;
        float f7 = C05125_db.getInstance().ft() ? 7.99f : f6 - 0.01f;
        int n2 = this.aBA;
        if (bl2) {
            int n3 = (int)(f2 + this.azy);
            int n4 = (int)this.azz;
            n2 = C06910_W.getChromaColor(n3, n4);
        }
        float f8 = this.getScale();
        float f9 = (float)C06910_W.getRed(n2) / 255.0f;
        float f10 = (float)C06910_W.getGreen(n2) / 255.0f;
        float f11 = (float)C06910_W.getBlue(n2) / 255.0f;
        float f12 = (float)C06910_W.getAlpha(n2) / 255.0f;
        float f13 = f3 / 128.0f;
        float f14 = f4 / 128.0f;
        float f15 = (f3 + f7 - 1.0f) / 128.0f;
        float f16 = (f4 + 7.99f) / 128.0f;
        int n5 = 0;
        n5 = this.a(n5, (f2 + this.azy + f5) * f8, this.azz * f8, f13, f14, f9, f10, f11, f12);
        n5 = this.a(n5, (f2 + this.azy - f5) * f8, (this.azz + 7.99f) * f8, f13, f16, f9, f10, f11, f12);
        n5 = this.a(n5, (f2 + this.azy + f7 - 1.0f - f5) * f8, (this.azz + 7.99f) * f8, f15, f16, f9, f10, f11, f12);
        this.a(n5, (f2 + this.azy + f7 - 1.0f + f5) * f8, this.azz * f8, f15, f14, f9, f10, f11, f12);
        ++this.avL;
        return f6;
    }

    protected float[] getData(int n) {
        float[] fArray = this.amn;
        for (int i = 0; i < fArray.length / 28; ++i) {
            float f2;
            int n2 = i * 28;
            int n3 = this.aBG != null && i == 0 ? 1 : 0;
            int n4 = (this.QC() ? 1 : 0) << 1;
            int n5 = this.aBH == null ? 0 : C05125_db.kG.aBa.I(this.aBH);
            int n6 = (this.aBM >> 16) / 16;
            int n7 = (this.aBM & 0xFFFF) / 16;
            int n8 = (n7 << 4 | n6) << 8 & 0xFF00;
            fArray[n2 + 3] = f2 = Float.intBitsToFloat(n << 16 | n8 | (n5 & 0x3F) << 2 | n4 | n3);
            fArray[n2 + 3 + 7] = f2;
            fArray[n2 + 3 + 14] = f2;
            fArray[n2 + 3 + 21] = f2;
        }
        return fArray;
    }

    public C01992_NF QD() {
        return this.aBE;
    }

    public float getScale() {
        if (C05125_db.getInstance().fr().is1_12AndUp()) {
            return -0.025f;
        }
        return -0.02666667f;
    }

    public boolean QE() {
        return this.aBC != null || this.aBH != null;
    }

    public int getIconWidth() {
        if (this.aBC != null) {
            return this.aBC.getWidth();
        }
        if (this.aBG != null) {
            return this.aBG.bHD().getIconWidth();
        }
        return 0;
    }

    public List<N02826_c> QF() {
        return this.aBq;
    }

    public List<N02825_b> QG() {
        return this.aBr;
    }

    private static C02550_Xh<C01988_NB> QH() {
        return C06942_ab.b(new C01989_NC());
    }

    private static C02550_Xh<C01988_NB> QI() {
        return C06942_ab.b(new C01990_ND());
    }

    static /* synthetic */ int b(C01988_NB c01988_NB) {
        return c01988_NB.azL;
    }

    static /* synthetic */ boolean c(C01988_NB c01988_NB) {
        return c01988_NB.shadow;
    }

    static /* synthetic */ int a(C01988_NB c01988_NB, int n) {
        c01988_NB.azL = n;
        return c01988_NB.azL;
    }

    static /* synthetic */ boolean d(C01988_NB c01988_NB) {
        return c01988_NB.aBO;
    }

    static /* synthetic */ C02555_Xm e(C01988_NB c01988_NB) {
        return c01988_NB.qE;
    }

    static /* synthetic */ float f(C01988_NB c01988_NB) {
        return c01988_NB.azz;
    }

    static /* synthetic */ void a(C01988_NB c01988_NB, double d2, double d3, int n, boolean bl) {
        c01988_NB.b(d2, d3, n, bl);
    }

    static /* synthetic */ void b(C01988_NB c01988_NB, double d2, double d3, int n, boolean bl) {
        c01988_NB.a(d2, d3, n, bl);
    }

    static /* synthetic */ int b(C01988_NB c01988_NB, int n) {
        c01988_NB.aBA = n;
        return c01988_NB.aBA;
    }

    static /* synthetic */ int c(C01988_NB c01988_NB, int n) {
        c01988_NB.aBB = n;
        return c01988_NB.aBB;
    }

    static /* synthetic */ int g(C01988_NB c01988_NB) {
        return c01988_NB.aBA;
    }

    static /* synthetic */ int h(C01988_NB c01988_NB) {
        return c01988_NB.aAg;
    }

    static /* synthetic */ float a(C01988_NB c01988_NB, String string, int n, float f2, int n2, boolean bl, C02564_Xv c02564_Xv) {
        return c01988_NB.a(string, n, f2, n2, bl, c02564_Xv);
    }

    static /* synthetic */ boolean a(C01988_NB c01988_NB, boolean bl) {
        c01988_NB.azN = bl;
        return c01988_NB.azN;
    }

    static /* synthetic */ Random QJ() {
        return aBD;
    }

    static /* synthetic */ float a(C01988_NB c01988_NB, float f2) {
        c01988_NB.azz = f2;
        return c01988_NB.azz;
    }

    static /* synthetic */ float b(C01988_NB c01988_NB, float f2) {
        c01988_NB.aBL = f2;
        return c01988_NB.aBL;
    }

    static /* synthetic */ float a(C01988_NB c01988_NB, int n, boolean bl, float f2, boolean bl2) {
        return c01988_NB.a(n, bl, f2, bl2);
    }

    private static enum N02824_a {
        STRIKE_THROUGH,
        UNDERLINE;

    }

    public class N02825_b {
        private final N02824_a aCd;
        private final double aCe;
        private final double aCf;
        private final double y;
        private final int color;
        private final boolean shadow;

        N02825_b(N02824_a n02824_a, double d2, double d3, double d4, int n, boolean bl) {
            this.aCd = n02824_a;
            this.aCe = d2;
            this.aCf = d3;
            this.y = d4;
            this.color = n;
            this.shadow = bl;
        }

        private void a(C02496_Wg c02496_Wg, int n, int n2) {
            switch (this.aCd) {
                case STRIKE_THROUGH: {
                    int n3 = n / 2;
                    double d2 = this.aCe + (double)C01988_NB.this.azy;
                    double d3 = this.y + (double)n3 - 1.0;
                    double d4 = this.aCf + (double)C01988_NB.this.azy;
                    double d5 = this.y + (double)n3;
                    C06910_W.bindHexColorRGBA(n2 << 24 | this.color & 0xFFFFFF);
                    this.a(d2, d5, d4, d3, c02496_Wg);
                    break;
                }
                case UNDERLINE: {
                    double d6 = this.aCe + (double)C01988_NB.this.azy - 1.0;
                    double d7 = this.y + (double)n - 1.0;
                    double d8 = this.aCf + (double)C01988_NB.this.azy - 1.0;
                    double d9 = this.y + (double)n;
                    if (this.shadow) {
                        double d10 = this.aCe + (double)C01988_NB.this.azy;
                        double d11 = this.y + (double)n;
                        double d12 = this.aCf + (double)C01988_NB.this.azy;
                        double d13 = this.y + (double)n + 1.0;
                        C06910_W.bindHexColorRGBA((this.color & 0xFCFCFC) >> 2 | this.color & 0xFF000000);
                        this.a(d10, d13, d12, d11, c02496_Wg);
                    }
                    C06910_W.bindHexColorRGBA(n2 << 24 | this.color & 0xFFFFFF);
                    this.a(d6, d9, d8, d7, c02496_Wg);
                }
            }
            C06910_W.aer();
        }

        private void a(double d2, double d3, double d4, double d5, C02496_Wg c02496_Wg) {
            if (C05125_db.getInstance().fr().is1_15AndUp()) {
                float f2 = C01988_NB.this.aBM & 0xFFFF;
                float f3 = C01988_NB.this.aBM >> 16;
                f2 /= 256.0f;
                f3 /= 256.0f;
                f2 = C02524_XH.v(f2, 0.03125f, 0.96875f);
                f3 = C02524_XH.v(f3, 0.03125f, 0.96875f);
                c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
                c02496_Wg.A(d2, d3, 0.0).b(f2, f3).endVertex();
                c02496_Wg.A(d4, d3, 0.0).b(f2, f3).endVertex();
                c02496_Wg.A(d4, d5, 0.0).b(f2, f3).endVertex();
                c02496_Wg.A(d2, d5, 0.0).b(f2, f3).endVertex();
                c02496_Wg.RI();
            } else {
                c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
                c02496_Wg.A(d2, d3, 0.0).endVertex();
                c02496_Wg.A(d4, d3, 0.0).endVertex();
                c02496_Wg.A(d4, d5, 0.0).endVertex();
                c02496_Wg.A(d2, d5, 0.0).endVertex();
                c02496_Wg.RI();
            }
        }

        public void render() {
            int n = C05125_db.minecraft.UP().abV();
            C05125_db.iW.aer();
            C02496_Wg c02496_Wg = C05125_db.ja;
            C05125_db.iW.aeo();
            C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
            float f2 = -C01988_NB.this.getScale();
            C05125_db.iW.aet();
            C05125_db.iW.z(C01988_NB.this.aBE.getX() - c02460_Vx.act(), C01988_NB.this.aBE.getY() - c02460_Vx.acu(), C01988_NB.this.aBE.lg() - c02460_Vx.acv());
            if (!C05125_db.getInstance().fr().is1_15AndUp()) {
                GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
            }
            if (C05125_db.getInstance().fr().is1_21AndUp()) {
                C05125_db.iW.A(180.0f - C05125_db.minecraft.getRenderManager().acz(), 0.0f, 1.0f, 0.0f);
                C05125_db.iW.A(-C05125_db.minecraft.getRenderManager().acy(), 1.0f, 0.0f, 0.0f);
                C05125_db.iW.r(f2, -f2, f2);
            } else {
                C05125_db.iW.A(-C05125_db.minecraft.getRenderManager().acz(), 0.0f, 1.0f, 0.0f);
                C05125_db.iW.A(C05125_db.minecraft.getRenderManager().acy(), 1.0f, 0.0f, 0.0f);
                C05125_db.iW.r(-f2, -f2, f2);
            }
            C05125_db.iW.dM(false);
            C05125_db.iW.adY();
            C05125_db.iW.aea();
            C05125_db.iW.n(770, 771, 1, 0);
            C06634_aL c06634_aL = C05125_db.getInstance().getWrapper().getActiveModProfile().getFullbright();
            if (!C05125_db.getInstance().fr().is1_15AndUp()) {
                if (!c06634_aL.useFullbright()) {
                    GL13.glMultiTexCoord2f((int)33985, (float)(C01988_NB.this.aBM & 0xFFFF), (float)(C01988_NB.this.aBM >> 16));
                }
            } else if (!c06634_aL.useFullbright()) {
                C05125_db.iW.cw(C06920_aF.cGd);
                C05125_db.iW.aen();
            }
            this.a(c02496_Wg, n, 32);
            C05125_db.iW.adZ();
            C05125_db.iW.dM(true);
            this.a(c02496_Wg, n, 255);
            C05125_db.iW.aeb();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aeu();
            C05125_db.iW.aen();
        }
    }

    class N02826_c {
        private final String string;
        private final float xOffset;
        private final int y;
        private final int color;
        private final boolean shadow;
        private final C02555_Xm qE;

        N02826_c(String string, float f2, int n, int n2, boolean bl, C02564_Xv c02564_Xv) {
            this.string = string;
            this.xOffset = f2;
            this.y = n;
            this.color = n2;
            this.shadow = bl;
            if (c02564_Xv != null) {
                this.qE = C05125_db.jd.dU(string);
                this.qE.c(c02564_Xv);
            } else {
                this.qE = null;
            }
        }

        public void render() {
            C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
            float f2 = -C01988_NB.this.getScale();
            C05125_db.iW.aet();
            C05125_db.iW.z(C01988_NB.this.aBE.getX() - c02460_Vx.act(), C01988_NB.this.aBE.getY() - c02460_Vx.acu(), C01988_NB.this.aBE.lg() - c02460_Vx.acv());
            if (!C05125_db.getInstance().fr().is1_15AndUp()) {
                GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
                C06634_aL c06634_aL = C05125_db.getInstance().getWrapper().getActiveModProfile().getFullbright();
                if (!c06634_aL.useFullbright()) {
                    GL13.glMultiTexCoord2f((int)33985, (float)(C01988_NB.this.aBM & 0xFFFF), (float)(C01988_NB.this.aBM >> 16));
                }
            }
            if (C05125_db.getInstance().fr().is1_21AndUp()) {
                C05125_db.iW.A(180.0f - C05125_db.minecraft.getRenderManager().acz(), 0.0f, 1.0f, 0.0f);
                C05125_db.iW.A(-C05125_db.minecraft.getRenderManager().acy(), 1.0f, 0.0f, 0.0f);
                C05125_db.iW.r(f2, -f2, f2);
            } else {
                C05125_db.iW.A(-C05125_db.minecraft.getRenderManager().acz(), 0.0f, 1.0f, 0.0f);
                C05125_db.iW.A(C05125_db.minecraft.getRenderManager().acy(), 1.0f, 0.0f, 0.0f);
                C05125_db.iW.r(-f2, -f2, f2);
            }
            C05125_db.iW.dM(false);
            C05125_db.iW.adY();
            C05125_db.iW.aea();
            C05125_db.iW.n(770, 771, 1, 0);
            this.dp(true);
            C05125_db.iW.adZ();
            C05125_db.iW.dM(true);
            this.dp(false);
            C05125_db.iW.aeb();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aeu();
        }

        private void dp(boolean bl) {
            int n;
            int n2 = n = bl ? C06910_W.bW(this.color, 32) : this.color;
            if (this.qE != null) {
                C05125_db.minecraft.UP().a(this.qE, this.xOffset, (float)this.y, n, this.shadow, C01988_NB.this.aBM, bl);
            } else {
                C05125_db.minecraft.UP().a(this.string, this.xOffset, (float)this.y, n, this.shadow, C01988_NB.this.aBM, bl);
            }
        }
    }
}

