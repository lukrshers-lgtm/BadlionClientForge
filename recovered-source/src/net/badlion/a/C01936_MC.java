/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01938_ME;
import net.badlion.a.C01985_Mz;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.ModelBatchRenderer;
import net.badlion.clientcommon.hooks.C06398_f;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06925_aK;
import net.badlion.clientcommon.util.C07003_bj;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class C01936_MC {
    private boolean axz = true;
    private int axA;
    private int axB = 0;
    private long axC;
    private int axD;
    private ModelBatchRenderer.N02818_b axE;
    private Matrix4f[] axF;
    private Matrix4f[] axG;
    private Matrix4f[] axH;
    private C01985_Mz axI;
    private int axJ;
    private int axK;
    private C01985_Mz axL;
    private int axM;
    private int axN;
    private C01985_Mz axO;
    private int axP;
    private int axQ;
    private C02367_UJ qw;
    private String texture;
    private String axR;
    private String axS;
    private String axT;
    private C01936_MC[] axU;
    private C01936_MC axV;
    private C01936_MC axW;
    private boolean axX;
    private int axY;
    private byte axZ;
    private byte aya;
    private byte ayb = 0;
    private int ayc = -1;
    private int ayd = -1;
    private int aye;
    private int ayf;
    private float ayg;
    private int ayh;
    private int ayi;
    private int ayj;
    private int asr;
    private boolean ayk = false;
    private C01938_ME.N02748_a ayl = null;
    private float[] aym = new float[6];
    private List<C01936_MC> ayn;

    public C01936_MC(ModelBatchRenderer.N02818_b n02818_b, C02367_UJ c02367_UJ, String string) {
        this.axE = n02818_b;
        this.qw = c02367_UJ;
        this.texture = string;
        this.a((ModelBatchRenderer.N02818_b)null);
    }

    public void a(ModelBatchRenderer.N02818_b n02818_b, String string) {
        int n;
        int n2;
        Object object;
        if (string != this.texture) {
            object = this.texture;
            this.texture = string;
            this.da((String)object);
        }
        if (this.axE != n02818_b) {
            object = this.axE;
            this.axE = n02818_b;
            this.a((ModelBatchRenderer.N02818_b)object);
        }
        if ((n2 = (n = C06398_f.KS()) - this.axA) > 1) {
            this.axB = 0;
        }
        if (n2 > 0) {
            this.axA = n;
            this.axz = true;
            this.axC = 0L;
            this.axR = null;
            this.a(null, false, 0.0f);
            this.ayb = 0;
            this.axZ = 0;
            this.aya = 0;
            this.ayj = 0;
        } else {
            this.axz = false;
        }
        this.aye = -1;
        this.asr = C06920_aF.cGe.y << 16 | C06920_aF.cGe.x & 0xFF;
    }

    public void a(Vector4f vector4f, boolean bl, float f2) {
        if (!this.axz) {
            return;
        }
        if (vector4f == null) {
            this.axY = -1;
        } else {
            int n = (int)(vector4f.x * 255.0f);
            int n2 = (int)(vector4f.y * 255.0f);
            int n3 = (int)(vector4f.z * 255.0f);
            int n4 = (int)(vector4f.w * 255.0f);
            this.axY = n4 << 24 | n3 << 16 | n2 << 8 | n;
        }
        if (bl) {
            C02797_aCO c02797_aCO = C05125_db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint().getGlintColor();
            this.ayh = C06910_W.S(c02797_aCO.Ay().getAlpha(), c02797_aCO.Ay().getBlue(), c02797_aCO.Ay().getGreen(), c02797_aCO.Ay().getRed());
            this.ayi = 1;
        } else {
            this.ayh = -1;
            this.ayi = 0;
        }
        this.ayg = f2;
    }

    public void finish() {
        if (this.axz) {
            ++this.axB;
        }
    }

    public C01936_MC bS(int n) {
        if (this.axU == null) {
            return null;
        }
        return this.axU[n];
    }

    public C01936_MC a(int n, ModelBatchRenderer.N02818_b n02818_b, String string) {
        C01936_MC c01936_MC;
        if (this.axU == null) {
            this.axU = new C01936_MC[4];
        }
        if ((c01936_MC = this.axU[n]) == null) {
            this.axU[n] = c01936_MC = new C01936_MC(n02818_b, null, string);
        }
        return c01936_MC;
    }

    private void a(ModelBatchRenderer.N02818_b n02818_b) {
        int n = this.axE.axc.size();
        this.axF = new Matrix4f[n];
        this.axG = new Matrix4f[n];
        this.axH = new Matrix4f[n];
        this.axB = 0;
        this.axC = 0L;
        this.axD = n;
        this.ayn = null;
    }

    private void da(String string) {
        this.ayn = null;
    }

    public void a(int n, Matrix4f matrix4f) {
        Matrix4f matrix4f2;
        if (!this.axz) {
            throw new RuntimeException("Should not be capturing transforms");
        }
        this.axF[n] = this.axG[n];
        this.axG[n] = matrix4f2 = new Matrix4f((Matrix4fc)matrix4f);
        ModelBatchRenderer modelBatchRenderer = ModelBatchRenderer.Ok();
        C02367_UJ c02367_UJ = C05125_db.minecraft.Vk();
        double d2 = modelBatchRenderer.awV - c02367_UJ.lO();
        double d3 = modelBatchRenderer.awW - c02367_UJ.lP();
        double d4 = modelBatchRenderer.awX - c02367_UJ.lQ();
        matrix4f2.m30((float)((double)matrix4f2.m30() + d2));
        matrix4f2.m31((float)((double)matrix4f2.m31() + d3));
        matrix4f2.m32((float)((double)matrix4f2.m32() + d4));
        this.bV(n);
        if (this.axB >= 1) {
            Matrix4f matrix4f3 = this.axH[n];
            if (matrix4f3 == null) {
                this.axH[n] = matrix4f3 = new Matrix4f();
            }
            matrix4f3.identity();
            C07003_bj.a(this.axF[n], this.axG[n], matrix4f3);
        }
    }

    public void a(int n, Vector3f vector3f) {
        Matrix4f matrix4f = this.axH[n];
        if (matrix4f == null) {
            return;
        }
        matrix4f.m00(vector3f.x);
        matrix4f.m01(vector3f.y);
        matrix4f.m02(vector3f.z);
        matrix4f.m20(vector3f.x);
        matrix4f.m21(vector3f.y);
        matrix4f.m22(vector3f.z);
        this.ayk = true;
    }

    public void Ou() {
        this.axJ = this.axK;
        this.axK = C06398_f.KS();
        if (this.axI == null) {
            this.axI = new C01985_Mz();
        }
        ModelBatchRenderer modelBatchRenderer = ModelBatchRenderer.Ok();
        this.axI.a(C06920_aF.cFX.bzz().bBz(), modelBatchRenderer.awV, modelBatchRenderer.awW, modelBatchRenderer.awX);
    }

    public void bT(int n) {
        this.axM = this.axN;
        if (n != this.ayc) {
            this.axM = 0;
            this.ayc = n;
        }
        this.axN = C06398_f.KS();
        if (this.axL == null) {
            this.axL = new C01985_Mz();
        }
        ModelBatchRenderer modelBatchRenderer = ModelBatchRenderer.Ok();
        this.axL.a(C06920_aF.cFX.bzz().bBz(), modelBatchRenderer.awV, modelBatchRenderer.awW, modelBatchRenderer.awX);
    }

    public void bU(int n) {
        this.axP = this.axQ;
        if (n != this.ayd) {
            this.axP = 0;
            this.ayd = n;
        }
        this.axQ = C06398_f.KS();
        if (this.axO == null) {
            this.axO = new C01985_Mz();
        }
        ModelBatchRenderer modelBatchRenderer = ModelBatchRenderer.Ok();
        this.axO.a(C06920_aF.cFX.bzz().bBz(), modelBatchRenderer.awV, modelBatchRenderer.awW, modelBatchRenderer.awX);
    }

    public void a(C06925_aK c06925_aK) {
        c06925_aK.a(this.aym, 0, 6);
        this.axX = false;
    }

    public void Ov() {
        this.aym[0] = Float.intBitsToFloat(this.ayj);
        int n = (this.asr & 0xFF) << 24 | (this.asr >> 16 & 0xFF) << 16;
        n |= (this.ayb << 3 | this.aya << 2 | this.axZ << 1 | this.ayi) << 8;
        this.aym[1] = Float.intBitsToFloat(Integer.reverseBytes(n |= (byte)((this.aye != -1 ? this.aye << 1 : 0) | (this.aye == -1 ? 0 : 1))));
        this.aym[2] = this.ayf;
        this.aym[3] = Float.intBitsToFloat(this.axY);
        this.aym[4] = Float.intBitsToFloat(this.ayh);
        this.aym[5] = this.ayg;
    }

    public void invalidate() {
        this.axB = 0;
        this.axJ = -1;
        this.axK = -1;
        this.axM = -1;
        this.axN = -1;
        this.axP = -1;
        this.axQ = -1;
    }

    private void bV(int n) {
        this.axC |= 1L << n;
    }

    public void db(String string) {
        this.axR = string;
    }

    public String Ow() {
        return this.axR;
    }

    public boolean Ox() {
        return this.axz;
    }

    public boolean Oy() {
        return C06398_f.KS() != this.axA;
    }

    public String getTexture() {
        return this.texture;
    }

    public ModelBatchRenderer.N02818_b Oz() {
        return this.axE;
    }

    public C02367_UJ kw() {
        return this.qw;
    }

    public C01936_MC[] OA() {
        if (this.axU == null) {
            this.axU = new C01936_MC[4];
        }
        return this.axU;
    }

    public boolean OB() {
        return this.axB >= 2;
    }

    public boolean OC() {
        return this.axX;
    }

    public void OD() {
        this.axX = true;
        if (this.axz) {
            this.ayk = true;
        }
    }

    public C01936_MC OE() {
        return this.axV;
    }

    public C01936_MC OF() {
        return this.axW;
    }

    public C01936_MC b(ModelBatchRenderer.N02818_b n02818_b, String string) {
        if (this.axV == null) {
            this.axV = new C01936_MC(n02818_b, null, string);
        }
        return this.axV;
    }

    public C01936_MC c(ModelBatchRenderer.N02818_b n02818_b, String string) {
        if (this.axW == null) {
            this.axW = new C01936_MC(n02818_b, null, string);
        }
        return this.axW;
    }

    public void dd(boolean bl) {
        this.axZ = (byte)(bl ? (char)'\u0001' : '\u0000');
    }

    public void de(boolean bl) {
        this.aya = (byte)(bl ? (char)'\u0001' : '\u0000');
    }

    public void aS(boolean bl) {
        this.ayb = (byte)(bl ? (char)'\u0001' : '\u0000');
    }

    public boolean OG() {
        return this.ayb == 1;
    }

    public void bW(int n) {
        this.axY = n;
    }

    public void bX(int n) {
        this.aye = n;
    }

    public void bY(int n) {
        this.ayf = n;
    }

    public void bZ(int n) {
        this.ayj = n;
    }

    public long OH() {
        return this.axC;
    }

    public int On() {
        return this.axD;
    }

    public Matrix4f[] OI() {
        return this.axG;
    }

    public void b(byte by) {
        this.axZ = by;
    }

    public byte OJ() {
        return this.axZ;
    }

    public boolean OK() {
        return this.axI != null;
    }

    public void b(float f2, Matrix4f matrix4f) {
        this.axI.a(f2, matrix4f);
    }

    public void c(float f2, Matrix4f matrix4f) {
        this.axL.a(f2, matrix4f);
    }

    public void d(float f2, Matrix4f matrix4f) {
        this.axO.a(f2, matrix4f);
    }

    public int OL() {
        return this.aye;
    }

    public void dc(String string) {
        this.axS = string;
    }

    public String OM() {
        return this.axS;
    }

    public void dd(String string) {
        this.axT = string;
    }

    public String ON() {
        return this.axT;
    }

    public Matrix4f[] OO() {
        return this.axH;
    }

    public boolean OP() {
        return this.axK == C06398_f.KS() && this.axJ == this.axK - 1;
    }

    public boolean OQ() {
        return this.axN == C06398_f.KS() && this.axM == this.axN - 1;
    }

    public boolean OR() {
        return this.axQ == C06398_f.KS() && this.axP == this.axQ - 1;
    }

    public int OS() {
        return this.ayc;
    }

    public int OT() {
        return this.ayd;
    }

    public boolean OU() {
        return this.ayk;
    }

    public void df(boolean bl) {
        this.ayk = bl;
    }

    public C01938_ME.N02748_a OV() {
        return this.ayl;
    }

    public void a(C01938_ME.N02748_a n02748_a) {
        this.ayl = n02748_a;
    }

    public void A(List<C01936_MC> list) {
        this.ayn = list;
    }

    public List<C01936_MC> OW() {
        return this.ayn;
    }

    public boolean OX() {
        return this.axA == C06398_f.KS() && this.OB();
    }

    public String toString() {
        return "RenderInstance{captureTransforms=" + this.axz + ", continousTicksCaptured=" + this.axB + ", boxCount=" + this.axD + ", layerLerpCache=" + this.axI + ", heldLayerCache=" + this.axL + ", hatLayerCache=" + this.axO + ", texture=" + this.texture + ", playerSkullTexture=" + this.axT + ", entityClass=" + this.axE.Oo().getName() + ", spectator=" + (this.aya == 1) + ", invisible=" + (this.ayb == 1) + '}';
    }
}

