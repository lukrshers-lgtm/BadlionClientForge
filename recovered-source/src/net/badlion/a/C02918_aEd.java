/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.joml.Vector3f
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL13
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02428_VR;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02858_aDW;
import net.badlion.a.C02861_aDZ;
import net.badlion.a.C02919_aEe;
import net.badlion.a.C02920_aEf;
import net.badlion.a.C02921_aEg;
import net.badlion.a.C03254_aKv;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06403_k;
import net.badlion.clientcommon.mods.render.C06634_aL;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C02918_aEd {
    private static boolean cvg;
    private static C02055_OP dS;
    private static int amQ;
    private static int cre;
    private static int cwE;
    private static int color;
    private static int aBj;
    private static int aBk;
    private static int atT;
    private static int crf;
    private static int cwF;
    private static int cvu;
    private static long startTime;
    private final int cxg;
    private final float cxh;
    private final float cxi;
    private Integer cxj = null;
    private int cwJ = -1;
    private FloatBuffer aFG;
    private int cxk;
    public static boolean cvz;

    public C02918_aEd(int n, float f2, float f3) {
        this.cxg = n;
        this.cxh = f2;
        this.cxi = f3;
    }

    private void bvv() {
        float f2;
        float f3;
        float f4;
        int n;
        this.cxj = GL11.glGenLists((int)1);
        float f5 = 22.0f;
        float f6 = 23.0f;
        float f7 = 1.0f / f6;
        float f8 = 17.0f / f6;
        float f9 = 1.0f / f5;
        float f10 = 11.0f / f5;
        float f11 = 12.0f / f5;
        float f12 = 22.0f / f5;
        float f13 = 21.0f / f5;
        Vector3f vector3f = C07002_bi.N(0.0f, 0.0f, 5.0f);
        Vector3f vector3f2 = C07002_bi.N(0.0f + this.cxh, -16.0f + this.cxi, 5.0f);
        Vector3f vector3f3 = C07002_bi.N(0.0f + this.cxh, -16.0f + this.cxi, -5.0f);
        Vector3f vector3f4 = C07002_bi.N(0.0f, 0.0f, -5.0f);
        Vector3f vector3f5 = C07002_bi.N(1.0f, 0.0f, 5.0f);
        Vector3f vector3f6 = C07002_bi.N(1.0f + this.cxh, -16.0f + this.cxi, 5.0f);
        Vector3f vector3f7 = C07002_bi.N(1.0f + this.cxh, -16.0f + this.cxi, -5.0f);
        Vector3f vector3f8 = C07002_bi.N(1.0f, 0.0f, -5.0f);
        Vector3f vector3f9 = C07002_bi.N(0.0f, -10.0f, -5.0f);
        Vector3f vector3f10 = C07002_bi.N(0.0f, -10.0f, -5.0f);
        GL11.glNewList((int)this.cxj, (int)4864);
        C05125_db.ja.a(5, C02496_Wg.N03373_a.POSITION_TEX);
        for (n = 0; n <= this.cxg; ++n) {
            f4 = (float)n / (float)this.cxg;
            f3 = (1.0f - f4) * (1.0f - f4) * vector3f7.x + 2.0f * (1.0f - f4) * f4 * vector3f9.x + f4 * f4 * vector3f8.x;
            f2 = (1.0f - f4) * (1.0f - f4) * vector3f7.y + 2.0f * (1.0f - f4) * f4 * vector3f9.y + f4 * f4 * vector3f8.y;
            C05125_db.ja.A(f3, f2, vector3f5.z).b(f9, f8 - (f8 - f7) * f4).endVertex();
            C05125_db.ja.A(f3, f2, vector3f8.z).b(f10, f8 - (f8 - f7) * f4).endVertex();
        }
        C05125_db.ja.A(vector3f5.x, vector3f5.y, vector3f5.z).b(f9, f7).endVertex();
        C05125_db.ja.A(vector3f8.x, vector3f8.y, vector3f8.z).b(f10, f7).endVertex();
        C05125_db.ja.A(vector3f.x, vector3f.y, vector3f.z).b(f9, 0.0).endVertex();
        C05125_db.ja.A(vector3f4.x, vector3f4.y, vector3f4.z).b(f10, 0.0).endVertex();
        for (n = 0; n <= this.cxg; ++n) {
            f4 = (float)n / (float)this.cxg;
            f3 = (1.0f - f4) * (1.0f - f4) * vector3f4.x + 2.0f * (1.0f - f4) * f4 * vector3f10.x + f4 * f4 * vector3f3.x;
            f2 = (1.0f - f4) * (1.0f - f4) * vector3f4.y + 2.0f * (1.0f - f4) * f4 * vector3f10.y + f4 * f4 * vector3f3.y;
            C05125_db.ja.A(f3, f2, vector3f8.z).b(f11, f7 + (f8 - f7) * f4).endVertex();
            f3 = (1.0f - f4) * (1.0f - f4) * vector3f8.x + 2.0f * (1.0f - f4) * f4 * vector3f9.x + f4 * f4 * vector3f7.x;
            f2 = (1.0f - f4) * (1.0f - f4) * vector3f8.y + 2.0f * (1.0f - f4) * f4 * vector3f9.y + f4 * f4 * vector3f7.y;
            C05125_db.ja.A(f3, f2, vector3f8.z).b(f10, f7 + (f8 - f7) * f4).endVertex();
        }
        C05125_db.ja.A(vector3f7.x, vector3f7.y, vector3f7.z).b(f13, 0.0).endVertex();
        C05125_db.ja.A(vector3f6.x, vector3f6.y, vector3f6.z).b(f10, 0.0).endVertex();
        C05125_db.ja.A(vector3f3.x, vector3f3.y, vector3f3.z).b(f13, f7).endVertex();
        C05125_db.ja.A(vector3f2.x, vector3f2.y, vector3f2.z).b(f10, f7).endVertex();
        for (n = 0; n <= this.cxg; ++n) {
            f4 = (float)n / (float)this.cxg;
            f3 = (1.0f - f4) * (1.0f - f4) * vector3f3.x + 2.0f * (1.0f - f4) * f4 * vector3f10.x + f4 * f4 * vector3f4.x;
            f2 = (1.0f - f4) * (1.0f - f4) * vector3f3.y + 2.0f * (1.0f - f4) * f4 * vector3f10.y + f4 * f4 * vector3f4.y;
            C05125_db.ja.A(f3, f2, vector3f8.z).b(f11, f8 - (f8 - f7) * f4).endVertex();
            C05125_db.ja.A(f3, f2, vector3f5.z).b(f12, f8 - (f8 - f7) * f4).endVertex();
        }
        for (n = 0; n <= this.cxg; ++n) {
            f4 = (float)n / (float)this.cxg;
            if (n == 0) {
                f3 = (1.0f - f4) * (1.0f - f4) * vector3f4.x + 2.0f * (1.0f - f4) * f4 * vector3f10.x + f4 * f4 * vector3f3.x;
                f2 = (1.0f - f4) * (1.0f - f4) * vector3f4.y + 2.0f * (1.0f - f4) * f4 * vector3f10.y + f4 * f4 * vector3f3.y;
                C05125_db.ja.A(f3, f2, vector3f5.z).b(0.0, f7 + (f8 - f7) * f4).endVertex();
                C05125_db.ja.A(f3, f2, vector3f5.z).b(0.0, f7 + (f8 - f7) * f4).endVertex();
            }
            f3 = (1.0f - f4) * (1.0f - f4) * vector3f8.x + 2.0f * (1.0f - f4) * f4 * vector3f9.x + f4 * f4 * vector3f7.x;
            f2 = (1.0f - f4) * (1.0f - f4) * vector3f8.y + 2.0f * (1.0f - f4) * f4 * vector3f9.y + f4 * f4 * vector3f7.y;
            C05125_db.ja.A(f3, f2, vector3f5.z).b(f9, f7 + (f8 - f7) * f4).endVertex();
            f3 = (1.0f - f4) * (1.0f - f4) * vector3f4.x + 2.0f * (1.0f - f4) * f4 * vector3f10.x + f4 * f4 * vector3f3.x;
            f2 = (1.0f - f4) * (1.0f - f4) * vector3f4.y + 2.0f * (1.0f - f4) * f4 * vector3f10.y + f4 * f4 * vector3f3.y;
            C05125_db.ja.A(f3, f2, vector3f5.z).b(0.0, f7 + (f8 - f7) * f4).endVertex();
        }
        C05125_db.ja.RI();
        GL11.glEndList();
    }

    private boolean buO() {
        if (!cvg && C05125_db.iW.aeD() && C05125_db.getInstance().fr().is1_17AndUp()) {
            dS = new C02055_OP(C02861_aDZ.bvh(), C02861_aDZ.bvi(), false, false);
            if (dS.getProgram() == -1) {
                dS = null;
            } else {
                GL20.glBindAttribLocation((int)dS.getProgram(), (int)0, (CharSequence)"position");
                GL20.glBindAttribLocation((int)dS.getProgram(), (int)1, (CharSequence)"texCoord");
                dS.RF();
                if (dS.getProgram() == -1) {
                    dS = null;
                } else {
                    dS.enable();
                    int n = dS.getProgram();
                    amQ = GL20.glGetUniformLocation((int)n, (CharSequence)"projectionMatrix");
                    cre = GL20.glGetUniformLocation((int)n, (CharSequence)"modelViewMatrix");
                    cwE = GL20.glGetUniformLocation((int)n, (CharSequence)"textureMatrix");
                    color = GL20.glGetUniformLocation((int)n, (CharSequence)"color");
                    aBj = GL20.glGetUniformLocation((int)n, (CharSequence)"FogStart");
                    aBk = GL20.glGetUniformLocation((int)n, (CharSequence)"FogEnd");
                    atT = GL20.glGetUniformLocation((int)n, (CharSequence)"FogColor");
                    crf = GL20.glGetUniformLocation((int)n, (CharSequence)"lightCoords");
                    cwF = GL20.glGetUniformLocation((int)n, (CharSequence)"cloakFX");
                    cvu = GL20.glGetUniformLocation((int)n, (CharSequence)"iTime");
                    int n2 = GL20.glGetUniformLocation((int)n, (CharSequence)"lightTexture");
                    GL20.glUniform1i((int)n2, (int)1);
                    dS.disable();
                }
            }
            cvg = true;
        }
        if (dS != null && this.cwJ == -1) {
            this.cwJ = GL30.glGenVertexArrays();
            GL30.glBindVertexArray((int)this.cwJ);
            this.bvw();
            GL15.glBindBuffer((int)34962, (int)GL15.glGenBuffers());
            GL15.glBufferData((int)34962, (FloatBuffer)this.aFG, (int)35044);
            GL20.glEnableVertexAttribArray((int)0);
            GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)20, (long)0L);
            GL20.glEnableVertexAttribArray((int)1);
            GL20.glVertexAttribPointer((int)1, (int)2, (int)5126, (boolean)false, (int)20, (long)12L);
            GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        }
        return dS != null;
    }

    public void bvw() {
        float f2;
        float f3;
        float f4;
        int n;
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer((int)((12 + (this.cxg + 1) * 8) * 5));
        float f5 = 22.0f;
        float f6 = 23.0f;
        float f7 = 1.0f / f6;
        float f8 = 17.0f / f6;
        float f9 = 1.0f / f5;
        float f10 = 11.0f / f5;
        float f11 = 12.0f / f5;
        float f12 = 22.0f / f5;
        float f13 = 21.0f / f5;
        Vector3f vector3f = C07002_bi.N(0.0f, 0.0f, 5.0f);
        Vector3f vector3f2 = C07002_bi.N(0.0f + this.cxh, -16.0f + this.cxi, 5.0f);
        Vector3f vector3f3 = C07002_bi.N(0.0f + this.cxh, -16.0f + this.cxi, -5.0f);
        Vector3f vector3f4 = C07002_bi.N(0.0f, 0.0f, -5.0f);
        Vector3f vector3f5 = C07002_bi.N(1.0f, 0.0f, 5.0f);
        Vector3f vector3f6 = C07002_bi.N(1.0f + this.cxh, -16.0f + this.cxi, 5.0f);
        Vector3f vector3f7 = C07002_bi.N(1.0f + this.cxh, -16.0f + this.cxi, -5.0f);
        Vector3f vector3f8 = C07002_bi.N(1.0f, 0.0f, -5.0f);
        Vector3f vector3f9 = C07002_bi.N(0.0f, -10.0f, -5.0f);
        Vector3f vector3f10 = C07002_bi.N(0.0f, -10.0f, -5.0f);
        for (n = 0; n <= this.cxg; ++n) {
            f4 = (float)n / (float)this.cxg;
            f3 = (1.0f - f4) * (1.0f - f4) * vector3f7.x + 2.0f * (1.0f - f4) * f4 * vector3f9.x + f4 * f4 * vector3f8.x;
            f2 = (1.0f - f4) * (1.0f - f4) * vector3f7.y + 2.0f * (1.0f - f4) * f4 * vector3f9.y + f4 * f4 * vector3f8.y;
            floatBuffer.put(f3);
            floatBuffer.put(f2);
            floatBuffer.put(vector3f5.z);
            floatBuffer.put(f9);
            floatBuffer.put(f8 - (f8 - f7) * f4);
            floatBuffer.put(f3);
            floatBuffer.put(f2);
            floatBuffer.put(vector3f8.z);
            floatBuffer.put(f10);
            floatBuffer.put(f8 - (f8 - f7) * f4);
        }
        floatBuffer.put(vector3f5.x);
        floatBuffer.put(vector3f5.y);
        floatBuffer.put(vector3f5.z);
        floatBuffer.put(f9);
        floatBuffer.put(f7);
        floatBuffer.put(vector3f8.x);
        floatBuffer.put(vector3f8.y);
        floatBuffer.put(vector3f8.z);
        floatBuffer.put(f10);
        floatBuffer.put(f7);
        floatBuffer.put(vector3f.x);
        floatBuffer.put(vector3f.y);
        floatBuffer.put(vector3f.z);
        floatBuffer.put(f9);
        floatBuffer.put(0.0f);
        floatBuffer.put(vector3f4.x);
        floatBuffer.put(vector3f4.y);
        floatBuffer.put(vector3f4.z);
        floatBuffer.put(f10);
        floatBuffer.put(0.0f);
        for (n = 0; n <= this.cxg; ++n) {
            f4 = (float)n / (float)this.cxg;
            f3 = (1.0f - f4) * (1.0f - f4) * vector3f4.x + 2.0f * (1.0f - f4) * f4 * vector3f10.x + f4 * f4 * vector3f3.x;
            f2 = (1.0f - f4) * (1.0f - f4) * vector3f4.y + 2.0f * (1.0f - f4) * f4 * vector3f10.y + f4 * f4 * vector3f3.y;
            floatBuffer.put(f3);
            floatBuffer.put(f2);
            floatBuffer.put(vector3f8.z);
            floatBuffer.put(f11);
            floatBuffer.put(f7 + (f8 - f7) * f4);
            f3 = (1.0f - f4) * (1.0f - f4) * vector3f8.x + 2.0f * (1.0f - f4) * f4 * vector3f9.x + f4 * f4 * vector3f7.x;
            f2 = (1.0f - f4) * (1.0f - f4) * vector3f8.y + 2.0f * (1.0f - f4) * f4 * vector3f9.y + f4 * f4 * vector3f7.y;
            floatBuffer.put(f3);
            floatBuffer.put(f2);
            floatBuffer.put(vector3f8.z);
            floatBuffer.put(f10);
            floatBuffer.put(f7 + (f8 - f7) * f4);
        }
        floatBuffer.put(vector3f7.x);
        floatBuffer.put(vector3f7.y);
        floatBuffer.put(vector3f7.z);
        floatBuffer.put(f13);
        floatBuffer.put(0.0f);
        floatBuffer.put(vector3f6.x);
        floatBuffer.put(vector3f6.y);
        floatBuffer.put(vector3f6.z);
        floatBuffer.put(f10);
        floatBuffer.put(0.0f);
        floatBuffer.put(vector3f3.x);
        floatBuffer.put(vector3f3.y);
        floatBuffer.put(vector3f3.z);
        floatBuffer.put(f13);
        floatBuffer.put(f7);
        floatBuffer.put(vector3f2.x);
        floatBuffer.put(vector3f2.y);
        floatBuffer.put(vector3f2.z);
        floatBuffer.put(f10);
        floatBuffer.put(f7);
        for (n = 0; n <= this.cxg; ++n) {
            f4 = (float)n / (float)this.cxg;
            f3 = (1.0f - f4) * (1.0f - f4) * vector3f3.x + 2.0f * (1.0f - f4) * f4 * vector3f10.x + f4 * f4 * vector3f4.x;
            f2 = (1.0f - f4) * (1.0f - f4) * vector3f3.y + 2.0f * (1.0f - f4) * f4 * vector3f10.y + f4 * f4 * vector3f4.y;
            floatBuffer.put(f3);
            floatBuffer.put(f2);
            floatBuffer.put(vector3f8.z);
            floatBuffer.put(f11);
            floatBuffer.put(f8 - (f8 - f7) * f4);
            floatBuffer.put(f3);
            floatBuffer.put(f2);
            floatBuffer.put(vector3f5.z);
            floatBuffer.put(f12);
            floatBuffer.put(f8 - (f8 - f7) * f4);
        }
        for (n = 0; n <= this.cxg; ++n) {
            f4 = (float)n / (float)this.cxg;
            if (n == 0) {
                f3 = (1.0f - f4) * (1.0f - f4) * vector3f4.x + 2.0f * (1.0f - f4) * f4 * vector3f10.x + f4 * f4 * vector3f3.x;
                f2 = (1.0f - f4) * (1.0f - f4) * vector3f4.y + 2.0f * (1.0f - f4) * f4 * vector3f10.y + f4 * f4 * vector3f3.y;
                floatBuffer.put(f3);
                floatBuffer.put(f2);
                floatBuffer.put(vector3f5.z);
                floatBuffer.put(0.0f);
                floatBuffer.put(f7 + (f8 - f7) * f4);
                floatBuffer.put(f3);
                floatBuffer.put(f2);
                floatBuffer.put(vector3f5.z);
                floatBuffer.put(0.0f);
                floatBuffer.put(f7 + (f8 - f7) * f4);
            }
            f3 = (1.0f - f4) * (1.0f - f4) * vector3f8.x + 2.0f * (1.0f - f4) * f4 * vector3f9.x + f4 * f4 * vector3f7.x;
            f2 = (1.0f - f4) * (1.0f - f4) * vector3f8.y + 2.0f * (1.0f - f4) * f4 * vector3f9.y + f4 * f4 * vector3f7.y;
            floatBuffer.put(f3);
            floatBuffer.put(f2);
            floatBuffer.put(vector3f5.z);
            floatBuffer.put(f9);
            floatBuffer.put(f7 + (f8 - f7) * f4);
            f3 = (1.0f - f4) * (1.0f - f4) * vector3f4.x + 2.0f * (1.0f - f4) * f4 * vector3f10.x + f4 * f4 * vector3f3.x;
            f2 = (1.0f - f4) * (1.0f - f4) * vector3f4.y + 2.0f * (1.0f - f4) * f4 * vector3f10.y + f4 * f4 * vector3f3.y;
            floatBuffer.put(f3);
            floatBuffer.put(f2);
            floatBuffer.put(vector3f5.z);
            floatBuffer.put(0.0f);
            floatBuffer.put(f7 + (f8 - f7) * f4);
        }
        floatBuffer.flip();
        this.aFG = floatBuffer;
        this.cxk = this.aFG.limit() / 5;
    }

    public void ap(C02804_aCV c02804_aCV) {
        if (C06403_k.KV() > 0) {
            if (this.aFG == null) {
                this.bvw();
            }
            C06403_k.aoS.renderAsEntity(new C06403_k.N07824_b<Vector3f>(this.bvq(), this.bvr(), this.bvs(), null, false, c02804_aCV == null ? null : c02804_aCV.getModColor()).a(c02804_aCV == null ? null : c02804_aCV.brU()));
        } else if (C05125_db.iW.aeD() && this.buO()) {
            dS.enable();
            C06920_aF.matrixToBuffer(5889);
            C05125_db.jh.glUniformMatrix4(amQ, false, C06920_aF.getMatrixBuffer(5889));
            C06920_aF.matrixToBuffer(5888);
            C05125_db.jh.glUniformMatrix4(cre, false, C06920_aF.getMatrixBuffer(5888));
            C06920_aF.matrixToBuffer(5890);
            C05125_db.jh.glUniformMatrix4(cwE, false, C06920_aF.getMatrixBuffer(5890));
            GL20.glUniform1f((int)aBj, (float)(C02055_OP.aEl ? 20000.0f : C05125_db.iW.aef()));
            GL20.glUniform1f((int)aBk, (float)C05125_db.iW.aeg());
            GL20.glUniform4f((int)atT, (float)C02428_VR.adE(), (float)C02428_VR.adF(), (float)C02428_VR.adG(), (float)C02428_VR.adH());
            GL20.glUniform1i((int)cwF, (int)(c02804_aCV != null && c02804_aCV.brv() == 891 ? 1 : 0));
            GL20.glUniform1f((int)cvu, (float)((float)(System.currentTimeMillis() - startTime) / 1000.0f));
            if (c02804_aCV != null && c02804_aCV.getModColor() != null) {
                C06908_U c06908_U = c02804_aCV.getModColor().Ay();
                float f2 = (float)c06908_U.getAlpha() / 255.0f;
                if (cvz) {
                    GL20.glUniform4f((int)color, (float)((float)c06908_U.getRed() / 255.0f), (float)((float)c06908_U.getGreen() / 255.0f), (float)((float)c06908_U.getBlue() / 255.0f), (float)f2);
                } else {
                    GL20.glUniform4f((int)color, (float)1.0f, (float)1.0f, (float)1.0f, (float)f2);
                }
            } else {
                GL20.glUniform4f((int)color, (float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            }
            int n = 240;
            int n2 = 240;
            if (!C02839_aDD.cvy) {
                n = C06920_aF.cGe.x;
                n2 = C06920_aF.cGe.y;
            }
            C05125_db.iW.dh(33985);
            C06920_aF.bindLightmap();
            C05125_db.iW.dh(33984);
            GL20.glUniform2f((int)crf, (float)n, (float)n2);
            C05125_db.iW.aea();
            GL30.glBindVertexArray((int)this.cwJ);
            GL11.glDrawArrays((int)5, (int)0, (int)this.cxk);
            if (c02804_aCV != null && c02804_aCV.brT()) {
                C02858_aDW c02858_aDW = C02858_aDW.bvf();
                c02858_aDW.a(() -> GL11.glDrawArrays((int)5, (int)0, (int)this.cxk), cwE, color, c02804_aCV.getGlintColor());
            }
            GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
            C05125_db.iW.aeb();
            dS.disable();
        } else {
            if (this.cxj == null) {
                this.bvv();
            }
            C02055_OP c02055_OP = null;
            if (c02804_aCV != null && c02804_aCV.brv() == 891) {
                c02055_OP = C02861_aDZ.buS();
            }
            if (c02055_OP != null) {
                c02055_OP.enable();
                GL20.glUniform1f((int)c02055_OP.dq("iTime"), (float)((float)(System.currentTimeMillis() - startTime) / 1000.0f));
                GL20.glUniform1i((int)c02055_OP.dq("cloakFX"), (int)1);
                GL20.glUniform1f((int)c02055_OP.dq("FogStart"), (float)(C02055_OP.aEl ? 20000.0f : C05125_db.iW.aef()));
                GL20.glUniform1f((int)c02055_OP.dq("FogEnd"), (float)C05125_db.iW.aeg());
                GL20.glUniform4f((int)c02055_OP.dq("FogColor"), (float)C02428_VR.adE(), (float)C02428_VR.adF(), (float)C02428_VR.adG(), (float)C02428_VR.adH());
            }
            C05125_db.iW.aea();
            if (c02804_aCV != null && c02804_aCV.getModColor() != null && C02861_aDZ.cvz) {
                c02804_aCV.getModColor().bind();
            } else {
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
            C06634_aL c06634_aL = null;
            boolean bl = false;
            if (C05125_db.minecraft.kA() == null && !(c06634_aL = C05125_db.getInstance().getActiveModProfile().getFullbright()).isEnabled()) {
                c06634_aL.setEnabled(true);
                bl = true;
            }
            int n = 240;
            int n3 = 240;
            if (!C02839_aDD.cvy) {
                n = C06920_aF.cGe.x;
                n3 = C06920_aF.cGe.y;
            }
            C05125_db.iW.dh(33985);
            C06920_aF.bindLightmap();
            C05125_db.iW.dh(33984);
            GL13.glMultiTexCoord2f((int)33985, (float)n, (float)n3);
            if (bl) {
                c06634_aL.setEnabled(false);
            }
            GL11.glCallList((int)this.cxj);
            if (c02804_aCV != null && c02804_aCV.brT()) {
                C02858_aDW c02858_aDW = C02858_aDW.bvf();
                c02858_aDW.a(() -> GL11.glCallList((int)this.cxj), c02804_aCV.getGlintColor());
            }
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aeb();
            if (c02055_OP != null) {
                c02055_OP.disable();
            }
        }
    }

    public C03254_aKv<Vector3f> bvq() {
        return new C02919_aEe(this, (this.cxk - 2) * 3, 1, 0, this.aFG);
    }

    public C03254_aKv<Vector2f> bvr() {
        return new C02920_aEf(this, (this.cxk - 2) * 3, 1, 0, this.aFG);
    }

    public C03254_aKv<Vector3f> bvs() {
        return new C02921_aEg(this, (this.cxk - 2) * 3, 1, 0, this.aFG);
    }

    static {
        startTime = System.currentTimeMillis();
    }
}

