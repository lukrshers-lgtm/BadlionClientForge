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
import net.badlion.a.C02524_XH;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02858_aDW;
import net.badlion.a.C02915_aEa;
import net.badlion.a.C02916_aEb;
import net.badlion.a.C02917_aEc;
import net.badlion.a.C03254_aKv;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06403_k;
import net.badlion.clientcommon.mods.render.C06634_aL;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06920_aF;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C02861_aDZ {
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
    private static C02055_OP cvh;
    private static boolean cvi;
    private static long cwG;
    private static long cwH;
    private final int amN;
    private final int cwI;
    private int cwJ;
    private final FloatBuffer amO;
    private final FloatBuffer cwK;
    private int pm = 0;
    private float cwL = 0.0f;
    private float cwM = 0.0f;
    private float cwN = 0.0f;
    private boolean deleted = false;
    private final Vector3f cwO = new Vector3f();
    private float cwP;
    private float cwQ;
    private boolean ayk = false;
    public static boolean cvz;
    private final Vector3f cwR = new Vector3f();
    private final Vector3f cwS = new Vector3f();
    private final Vector3f cwT = new Vector3f();
    private final Vector3f cwU = new Vector3f();
    private final Vector3f cwV = new Vector3f();
    private final Vector3f cwW = new Vector3f();
    private final Vector3f cwX = new Vector3f();
    private final Vector3f cwY = new Vector3f();
    private final Vector3f cwZ = new Vector3f();
    private final Vector3f cxa = new Vector3f();

    public C02861_aDZ() {
        int n;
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
                    n = dS.getProgram();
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
        int n3 = n = dS != null ? 1 : 0;
        if (n != 0) {
            this.cwJ = GL30.glGenVertexArrays();
            GL30.glBindVertexArray((int)this.cwJ);
        }
        this.amO = BufferUtils.createFloatBuffer((int)294);
        this.amO.flip();
        this.amN = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.amN);
        GL15.glBufferData((int)34962, (FloatBuffer)this.amO, (int)35048);
        if (n != 0) {
            GL20.glEnableVertexAttribArray((int)0);
            GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)12, (long)0L);
        }
        this.cwK = BufferUtils.createFloatBuffer((int)196);
        this.cwK.flip();
        this.cwI = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.cwI);
        GL15.glBufferData((int)34962, (FloatBuffer)this.cwK, (int)35044);
        if (n != 0) {
            GL20.glEnableVertexAttribArray((int)1);
            GL20.glVertexAttribPointer((int)1, (int)2, (int)5126, (boolean)false, (int)8, (long)0L);
            GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        }
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
    }

    public static void ay(long l) {
        if (l - cwH > 16666666L) {
            cwH = l;
            ++cwG;
        }
    }

    public void d(float f2, float f3, boolean bl) {
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9 = (float)cwG / 10.0f;
        float f10 = f2 /= 55.0f;
        float f11 = 1.5f;
        if (this.deleted) {
            return;
        }
        if (!bl && f2 == this.cwL && f3 == this.cwM && this.cwN == f10 && f10 == 0.0f) {
            return;
        }
        this.cwN = f10;
        this.amO.clear();
        this.pm = 0;
        if (bl) {
            this.cwK.clear();
        }
        float f12 = 22.0f;
        float f13 = 23.0f;
        float f14 = 1.0f / f13;
        float f15 = 17.0f / f13;
        float f16 = 1.0f / f12;
        float f17 = 11.0f / f12;
        float f18 = 12.0f / f12;
        float f19 = 22.0f / f12;
        float f20 = 21.0f / f12;
        Vector3f vector3f = this.cwR.set(0.0f, 0.0f, 5.0f);
        Vector3f vector3f2 = this.cwS.set(0.0f, -16.0f, 5.0f);
        Vector3f vector3f3 = this.cwT.set(0.0f, -16.0f, -5.0f);
        Vector3f vector3f4 = this.cwU.set(0.0f, 0.0f, -5.0f);
        Vector3f vector3f5 = this.cwV.set(1.0f, 0.0f, 5.0f);
        Vector3f vector3f6 = this.cwW.set(1.0f, -16.0f, 5.0f);
        Vector3f vector3f7 = this.cwX.set(1.0f, -16.0f, -5.0f);
        Vector3f vector3f8 = this.cwY.set(1.0f, 0.0f, -5.0f);
        Vector3f vector3f9 = this.cwZ.set(0.0f, -10.0f, -5.0f);
        Vector3f vector3f10 = this.cxa.set(0.0f, -10.0f, -5.0f);
        float f21 = 10.0f;
        boolean bl2 = true;
        this.cwP = (float)Math.sin(Math.PI * (double)f11 + (double)f9) * f10;
        float f22 = -this.cwP;
        this.cwQ = (float)Math.sin(0.0 * (double)f11 + (double)f9) * f10 + 1.0f + f22;
        int n = 0;
        while ((float)n <= f21) {
            f8 = (float)n / f21;
            f7 = (1.0f - f8) * (1.0f - f8) * vector3f7.x + 2.0f * (1.0f - f8) * f8 * vector3f9.x + f8 * f8 * vector3f8.x;
            f6 = (1.0f - f8) * (1.0f - f8) * vector3f7.y + 2.0f * (1.0f - f8) * f8 * vector3f9.y + f8 * f8 * vector3f8.y;
            if (bl2) {
                f7 = (float)Math.sin((double)f8 * Math.PI * (double)f11 + (double)f9) * f10 + 1.0f + f22;
            }
            if (bl) {
                f5 = C02524_XH.v(1.0f - (vector3f4.y - f6) / (vector3f4.y - vector3f3.y), 0.0f, 1.0f);
                this.cwK.put(new float[]{f16, f15 - (f15 - f14) * f5});
                this.cwK.put(new float[]{f17, f15 - (f15 - f14) * f5});
            }
            this.amO.put(new float[]{f7, f6, vector3f5.z});
            this.amO.put(new float[]{f7, f6, vector3f8.z});
            this.pm += 2;
            this.cwO.set((float)Math.sin((double)f8 * Math.PI * (double)f11 + (double)f9) * f10 + 1.0f + f22, -vector3f6.y + f10, vector3f6.z);
            ++n;
        }
        if (bl) {
            this.cwK.put(new float[]{0.045454547f, 0.04347826f});
            this.cwK.put(new float[]{0.5f, 0.04347826f});
            this.cwK.put(new float[]{0.045454547f, 0.0f});
            this.cwK.put(new float[]{0.5f, 0.0f});
        }
        this.amO.put(new float[]{vector3f5.x, vector3f5.y, vector3f5.z});
        this.amO.put(new float[]{vector3f8.x, vector3f8.y, vector3f8.z});
        this.amO.put(new float[]{vector3f.x, vector3f.y, vector3f.z});
        this.amO.put(new float[]{vector3f4.x, vector3f4.y, vector3f4.z});
        this.pm += 4;
        n = 0;
        while ((float)n <= f21) {
            f8 = (float)n / f21;
            f7 = (1.0f - f8) * (1.0f - f8) * vector3f4.x + 2.0f * (1.0f - f8) * f8 * vector3f10.x + f8 * f8 * vector3f3.x;
            f6 = (1.0f - f8) * (1.0f - f8) * vector3f4.y + 2.0f * (1.0f - f8) * f8 * vector3f10.y + f8 * f8 * vector3f3.y;
            if (bl2) {
                f7 = (float)Math.sin((double)(1.0f - f8) * Math.PI * (double)f11 + (double)f9) * f10 + f22;
            }
            if (bl) {
                f5 = C02524_XH.v((vector3f4.y - f6) / (vector3f4.y - vector3f3.y), 0.0f, 1.0f);
                this.cwK.put(new float[]{f18, f14 + (f15 - f14) * f5});
                this.cwK.put(new float[]{f17, f14 + (f15 - f14) * f5});
            }
            this.amO.put(new float[]{f7, f6, vector3f8.z});
            f7 = (1.0f - f8) * (1.0f - f8) * vector3f8.x + 2.0f * (1.0f - f8) * f8 * vector3f9.x + f8 * f8 * vector3f7.x;
            f6 = (1.0f - f8) * (1.0f - f8) * vector3f8.y + 2.0f * (1.0f - f8) * f8 * vector3f9.y + f8 * f8 * vector3f7.y;
            if (bl2) {
                f7 = (float)Math.sin((double)(1.0f - f8) * Math.PI * (double)f11 + (double)f9) * f10 + 1.0f + f22;
            }
            this.amO.put(new float[]{f7, f6, vector3f8.z});
            this.pm += 2;
            ++n;
        }
        if (bl) {
            this.cwK.put(new float[]{0.95454544f, 0.0f});
            this.cwK.put(new float[]{0.5f, 0.0f});
            this.cwK.put(new float[]{0.95454544f, 0.04347826f});
            this.cwK.put(new float[]{0.5f, 0.04347826f});
        }
        float f23 = 0.0f;
        if (bl2) {
            f23 = (float)Math.sin(0.0 * (double)f11 + (double)f9) * f10 + f22;
        }
        this.amO.put(new float[]{vector3f7.x + f23, vector3f7.y, vector3f7.z});
        this.amO.put(new float[]{vector3f6.x + f23, vector3f6.y, vector3f6.z});
        this.amO.put(new float[]{vector3f3.x + f23, vector3f3.y, vector3f3.z});
        this.amO.put(new float[]{vector3f2.x + f23, vector3f2.y, vector3f2.z});
        this.pm += 4;
        int n2 = 0;
        while ((float)n2 <= f21) {
            f7 = (float)n2 / f21;
            f6 = (1.0f - f7) * (1.0f - f7) * vector3f3.x + 2.0f * (1.0f - f7) * f7 * vector3f10.x + f7 * f7 * vector3f4.x;
            f5 = (1.0f - f7) * (1.0f - f7) * vector3f3.y + 2.0f * (1.0f - f7) * f7 * vector3f10.y + f7 * f7 * vector3f4.y;
            if (bl2) {
                f6 = (float)Math.sin((double)f7 * Math.PI * (double)f11 + (double)f9) * f10 + f22;
            }
            if (bl) {
                f4 = C02524_XH.v(1.0f - (vector3f4.y - f5) / (vector3f4.y - vector3f3.y), 0.0f, 1.0f);
                this.cwK.put(new float[]{f18, f15 - (f15 - f14) * f4});
                this.cwK.put(new float[]{f19, f15 - (f15 - f14) * f4});
            }
            this.amO.put(new float[]{f6, f5, vector3f8.z});
            this.amO.put(new float[]{f6, f5, vector3f5.z});
            this.pm += 2;
            ++n2;
        }
        n2 = 0;
        while ((float)n2 <= f21) {
            f7 = (float)n2 / f21;
            if (n2 == 0) {
                f6 = (1.0f - f7) * (1.0f - f7) * vector3f4.x + 2.0f * (1.0f - f7) * f7 * vector3f10.x + f7 * f7 * vector3f3.x;
                f5 = (1.0f - f7) * (1.0f - f7) * vector3f4.y + 2.0f * (1.0f - f7) * f7 * vector3f10.y + f7 * f7 * vector3f3.y;
                if (bl2) {
                    // empty if block
                }
                if (bl) {
                    f4 = C02524_XH.v((vector3f4.y - f5) / (vector3f4.y - vector3f3.y), 0.0f, 1.0f);
                    this.cwK.put(new float[]{0.0f, f14 + (f15 - f14) * f4});
                    this.cwK.put(new float[]{0.0f, f14 + (f15 - f14) * f4});
                }
                this.amO.put(new float[]{f6, f5, vector3f5.z});
                this.amO.put(new float[]{f6, f5, vector3f5.z});
                this.pm += 2;
            }
            f6 = (1.0f - f7) * (1.0f - f7) * vector3f8.x + 2.0f * (1.0f - f7) * f7 * vector3f9.x + f7 * f7 * vector3f7.x;
            f5 = (1.0f - f7) * (1.0f - f7) * vector3f8.y + 2.0f * (1.0f - f7) * f7 * vector3f9.y + f7 * f7 * vector3f7.y;
            if (bl2) {
                f6 = (float)Math.sin((double)(1.0f - f7) * Math.PI * (double)f11 + (double)f9) * f10 + 1.0f + f22;
            }
            if (bl) {
                f4 = C02524_XH.v((vector3f4.y - f5) / (vector3f4.y - vector3f3.y), 0.0f, 1.0f);
                this.cwK.put(new float[]{f16, f14 + (f15 - f14) * f4});
                this.cwK.put(new float[]{0.0f, f14 + (f15 - f14) * f4});
            }
            this.amO.put(new float[]{f6, f5, vector3f5.z});
            f6 = (1.0f - f7) * (1.0f - f7) * vector3f4.x + 2.0f * (1.0f - f7) * f7 * vector3f10.x + f7 * f7 * vector3f3.x;
            f5 = (1.0f - f7) * (1.0f - f7) * vector3f4.y + 2.0f * (1.0f - f7) * f7 * vector3f10.y + f7 * f7 * vector3f3.y;
            if (bl2) {
                f6 = (float)Math.sin((double)(1.0f - f7) * Math.PI * (double)f11 + (double)f9) * f10 + f22;
            }
            this.amO.put(new float[]{f6, f5, vector3f5.z});
            this.pm += 2;
            ++n2;
        }
        this.amO.flip();
        if (bl) {
            GL15.glBindBuffer((int)34962, (int)this.amN);
            GL15.glBufferData((int)34962, (FloatBuffer)this.amO, (int)35048);
            this.cwK.flip();
            GL15.glBindBuffer((int)34962, (int)this.cwI);
            GL15.glBufferData((int)34962, (FloatBuffer)this.cwK, (int)35044);
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        } else {
            this.ayk = true;
        }
        this.cwL = f2;
        this.cwM = f3;
    }

    public void ao(C02804_aCV c02804_aCV) {
        if (this.deleted) {
            return;
        }
        if (C06403_k.KV() > 0) {
            C06403_k.aoS.renderAsEntity(new C06403_k.N07824_b<Vector3f>(this.bvq(), this.bvr(), this.bvs(), null, false, c02804_aCV == null ? null : c02804_aCV.getModColor()).a(c02804_aCV == null ? null : c02804_aCV.brU()));
        } else if (dS != null) {
            if (this.ayk) {
                GL15.glBindBuffer((int)34962, (int)this.amN);
                GL15.glBufferSubData((int)34962, (long)0L, (FloatBuffer)this.amO);
                GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
                this.ayk = false;
            }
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
            GL11.glDrawArrays((int)5, (int)0, (int)this.pm);
            if (c02804_aCV != null && c02804_aCV.brT()) {
                C02858_aDW c02858_aDW = C02858_aDW.bvf();
                c02858_aDW.a(() -> GL11.glDrawArrays((int)5, (int)0, (int)this.pm), cwE, color, c02804_aCV.getGlintColor());
            }
            GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
            C05125_db.iW.aeb();
            dS.disable();
        } else {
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
            if (c02804_aCV != null && c02804_aCV.getModColor() != null && cvz) {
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
            GL15.glBindBuffer((int)34962, (int)this.amN);
            if (this.ayk) {
                GL15.glBufferSubData((int)34962, (long)0L, (FloatBuffer)this.amO);
                this.ayk = false;
            }
            GL11.glVertexPointer((int)3, (int)5126, (int)0, (long)0L);
            GL15.glBindBuffer((int)34962, (int)this.cwI);
            GL11.glTexCoordPointer((int)2, (int)5126, (int)0, (long)0L);
            GL11.glEnableClientState((int)32884);
            GL11.glEnableClientState((int)32888);
            GL11.glDrawArrays((int)5, (int)0, (int)this.pm);
            if (c02804_aCV != null && c02804_aCV.brT()) {
                C02858_aDW c02858_aDW = C02858_aDW.bvf();
                c02858_aDW.a(() -> GL11.glDrawArrays((int)5, (int)0, (int)this.pm), c02804_aCV.getGlintColor());
            }
            GL11.glDisableClientState((int)32888);
            GL11.glDisableClientState((int)32884);
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aeb();
            if (c02055_OP != null) {
                c02055_OP.disable();
            }
        }
    }

    public static String bvh() {
        return "#version 150\n\nin vec3 position;\nin vec2 texCoord;\n\nout vec2 outTexCoord;\nout float vertexDistance;\nflat out vec4 lightColor;\n\nuniform mat4 projectionMatrix;\nuniform mat4 modelViewMatrix;\nuniform sampler2D lightTexture;\nuniform vec2 lightCoords;\nuniform mat4 textureMatrix;\n\nvoid main()\n{\n    lightColor = texelFetch(lightTexture, ivec2(lightCoords / 16.0), 0);\n    outTexCoord = (textureMatrix * vec4(texCoord.x, texCoord.y, 0.0, 1.0)).xy;\n    vertexDistance = length((modelViewMatrix * vec4(position, 1.0)).xyz);\n\n    gl_Position = projectionMatrix * modelViewMatrix * vec4(position, 1.0);\n}";
    }

    public static String bvi() {
        return "#version 150\n\nin vec2 outTexCoord;\nin float vertexDistance;\nflat in vec4 lightColor;\n\nout vec4 fragColor;\n\nuniform sampler2D textureSampler;\nuniform vec4 color;\n\nuniform float FogStart;\nuniform float FogEnd;\nuniform vec4 FogColor;\n\nvec4 linear_fog(vec4 inColor, float vertexDistance, float fogStart, float fogEnd, vec4 fogColor) {\n    if (vertexDistance <= fogStart) {\n        return inColor;\n    }\n\n    float fogValue = vertexDistance < fogEnd ? smoothstep(fogStart, fogEnd, vertexDistance) : 1.0;\n    return vec4(mix(inColor.rgb, fogColor.rgb, fogValue * fogColor.a), inColor.a);\n}\n\n" + C02861_aDZ.bvj() + "\nvoid main()\n{\n" + C02861_aDZ.hm(false) + "    vec4 c = texture(textureSampler, outTexCoord).rgba;\n    if (c.a == 0.0) {\n        discard;\n    }\n    \n    c *= lightColor;\n    \n    fragColor = linear_fog(c * color, vertexDistance, FogStart, FogEnd, FogColor);\n}";
    }

    private static String bvj() {
        return "\nuniform float iTime;\nuniform bool cloakFX;\n\n#define PI 3.1415926538\n#define cloakRounding 0.05\n#define cloakBlur 0.95\n#define cloakTimeMul 2.0\n#define cloakHeight 1.0\n#define cloakBoxCount 5.0\n#define cloakVerticalStretch 20.0\n\nfloat sdfRoundedBox(vec2 uv, vec2 mid, vec2 dimensions, float rounding) {\n    vec2 offset = abs(mid - uv);\n    dimensions -= rounding * 2.0;\n    vec2 dif = offset - (dimensions * 0.5);\n    return length(max(dif, 0.0));\n}\n";
    }

    private static String hm(boolean bl) {
        String string = bl ? "gl_FragColor" : "fragColor";
        return "\nif (cloakFX) {\n    vec2 uv = outTexCoord;\n    \n    vec2 mid = vec2((160.0 + 32.0) / 704.0, (256.0 + 32.0) / 736.0);\n    vec2 dimensions = vec2(320.0 / 704.0, 512.0 / 736.0);\n    float halfHeight = dimensions.y / 2.0;\n    float bot = mid.y - halfHeight;\n    float right = mid.x + dimensions.x / 2.0;\n    \n    float sdf = sdfRoundedBox(uv, mid, dimensions, 0.0);\n    \n    if (sdf <= 0.0) {\n        float yDif = (halfHeight - abs(mid.y - uv.y)) / halfHeight;\n        float xDif = (right - uv.x) / dimensions.x;\n        \n        vec2 uv2 = vec2(xDif, yDif);\n        \n        uv2 *= vec2(cloakBoxCount, cloakVerticalStretch);\n        uv2.x = fract(uv2.x);\n        if (uv2.y < cloakHeight) {\n            uv2.y = fract(uv2.y);\n        }\n        \n        float time = fract(iTime * cloakTimeMul);\n        \n        float y = min(time * 2.0, 1.0) / 2.0;\n        float x = max(time * 2.0 - 1.0, 0.0) / 2.0;\n        \n        float sdf1 = sdfRoundedBox(uv2, vec2(0.25 + x, 0.25 + y), vec2(0.5), cloakRounding);\n        float sdf2 = sdfRoundedBox(uv2, vec2(0.75 - x, 0.75 - y), vec2(0.5), cloakRounding);\n        \n        if (sdf1 <= cloakRounding) {\n            " + string + " = vec4(vec3(1.0, 0.0, 0.0), 1.0) * (1.0 - smoothstep(cloakRounding * cloakBlur, cloakRounding, sdf1));\n            " + string + " = linear_fog(" + string + ", vertexDistance, FogStart, FogEnd, FogColor);\n            return;\n        }\n        if (sdf2 <= cloakRounding) {\n            " + string + " = vec4(vec3(1.0, 0.0, 0.0), 1.0) * (1.0 - smoothstep(cloakRounding * cloakBlur, cloakRounding, sdf2));\n            " + string + " = linear_fog(" + string + ", vertexDistance, FogStart, FogEnd, FogColor);\n            return;\n        }\n    }\n}\n";
    }

    public static C02055_OP buS() {
        if (!cvi) {
            cvh = new C02055_OP(C02861_aDZ.buT(), C02861_aDZ.buU(), false);
            int n = cvh.getProgram();
            if (n != -1) {
                cvh.enable();
                cvh.dp("texture");
                cvh.dp("lightMap");
                cvh.dp("cloakFX");
                cvh.dp("iTime");
                cvh.dp("FogStart");
                cvh.dp("FogEnd");
                cvh.dp("FogColor");
                GL20.glUniform1i((int)cvh.dq("texture"), (int)0);
                GL20.glUniform1i((int)cvh.dq("lightMap"), (int)1);
                cvh.disable();
            }
            cvi = true;
        }
        return cvh;
    }

    private static String buT() {
        return "#version 120\n\nvarying vec2 outTexCoord;\nvarying vec4 colorModulator;\nvarying vec2 lightCoord;\nvarying float vertexDistance;\n\nvoid main() {\n    gl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;\n    outTexCoord = gl_MultiTexCoord0.xy;\n    colorModulator = gl_Color;\n    lightCoord = gl_MultiTexCoord1.xy;\n    vertexDistance = length((gl_ModelViewMatrix * gl_Vertex).xyz);\n}\n";
    }

    private static String buU() {
        return "#version 120\n\nvarying vec2 outTexCoord;\nvarying vec4 colorModulator;\nvarying vec2 lightCoord;\nvarying float vertexDistance;\n\nuniform sampler2D texture;\nuniform sampler2D lightMap;\nuniform float FogStart;\nuniform float FogEnd;\nuniform vec4 FogColor;\n\n" + C02861_aDZ.bvj() + "\nvec4 linear_fog(vec4 inColor, float vertexDistance, float fogStart, float fogEnd, vec4 fogColor) {\n    if (vertexDistance <= fogStart) {\n        return inColor;\n    }\n    \n    float fogValue = vertexDistance < fogEnd ? smoothstep(fogStart, fogEnd, vertexDistance) : 1.0;\n    return vec4(mix(inColor.rgb, fogColor.rgb, fogValue * fogColor.a), inColor.a);\n}\n\nvoid main() {\n" + C02861_aDZ.hm(true) + "    vec4 color = texture2D(texture, outTexCoord) * colorModulator * texture2D(lightMap, (lightCoord + vec2(8.0)) / 256.0);\n    gl_FragColor = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);\n}\n";
    }

    public void buQ() {
        this.deleted = true;
        GL15.glDeleteBuffers((int)this.amN);
        GL15.glDeleteBuffers((int)this.cwI);
    }

    public float bvk() {
        return this.cwQ;
    }

    public float bvl() {
        return this.cwP;
    }

    public float bvm() {
        return this.cwN;
    }

    public float bvn() {
        return this.cwM;
    }

    public float bvo() {
        return this.cwL;
    }

    public Vector3f bvp() {
        return this.cwO;
    }

    public C03254_aKv<Vector3f> bvq() {
        return new C02915_aEa(this, (this.pm - 2) * 3, 1, 0, this.amO);
    }

    public C03254_aKv<Vector2f> bvr() {
        return new C02916_aEb(this, (this.pm - 2) * 3, 1, 0, this.cwK);
    }

    public C03254_aKv<Vector3f> bvs() {
        return new C02917_aEc(this, (this.pm - 2) * 3, 1, 0, this.amO);
    }

    static {
        startTime = System.currentTimeMillis();
        cwG = 0L;
        cwH = 0L;
    }
}

