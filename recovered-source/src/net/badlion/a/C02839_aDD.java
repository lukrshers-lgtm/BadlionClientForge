/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL13
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02428_VR;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02840_aDE;
import net.badlion.a.C02841_aDF;
import net.badlion.a.C02893_aEE;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06398_f;
import net.badlion.clientcommon.hooks.C06403_k;
import net.badlion.clientcommon.mods.render.C06634_aL;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07002_bi;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C02839_aDD {
    private static final Logger LOGGER = LogManager.getLogger(C02839_aDD.class);
    public static final Vector3f cvf = new Vector3f();
    private static boolean cvg;
    private static C02055_OP dS;
    private static C02055_OP cvh;
    private static boolean cvi;
    private static int amQ;
    private static int cre;
    private static int cvj;
    private static int cvk;
    private static int crg;
    private static int crh;
    private static int cvl;
    private static int cvm;
    private static int cvn;
    private static int cvo;
    private static int cvp;
    private static int aBj;
    private static int aBk;
    private static int atT;
    private static int cvq;
    private static int color;
    private static int time;
    private static int cvr;
    private static int cvs;
    private static int cvt;
    private static int cvu;
    private static int cvv;
    private static long startTime;
    public static boolean cvw;
    public static float cH;
    public static float cI;
    public static int cvx;
    public static boolean cvy;
    public static boolean cvz;
    public static Vector4f cvA;
    private static final ExecutorService cvB;
    private final C02474_WK WC;
    private final boolean flipUVs;
    private C02893_aEE cvC;
    private Integer cvD;
    private Integer cvE;
    private Future<C02893_aEE> cvF;
    private ByteBuffer cvG;

    public C02839_aDD(C02474_WK c02474_WK) {
        this(c02474_WK, false);
    }

    public C02839_aDD(C02474_WK c02474_WK, boolean bl) {
        this.WC = c02474_WK;
        this.flipUVs = bl;
    }

    public static boolean buO() {
        if (!cvg && C05125_db.iW.aeD()) {
            boolean bl = !C05125_db.getInstance().fr().is1_17AndUp();
            dS = new C02055_OP(C02839_aDD.C(bl), C02839_aDD.D(bl), false, false);
            if (dS.getProgram() == -1) {
                dS = null;
            } else {
                GL20.glBindAttribLocation((int)dS.getProgram(), (int)0, (CharSequence)"position");
                GL20.glBindAttribLocation((int)dS.getProgram(), (int)1, (CharSequence)"normal");
                GL20.glBindAttribLocation((int)dS.getProgram(), (int)2, (CharSequence)"texCoord");
                dS.RF();
                if (dS.getProgram() == -1) {
                    dS = null;
                } else {
                    dS.enable();
                    amQ = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"projectionMatrix");
                    cre = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"modelViewMatrix");
                    cvj = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"textureSampler");
                    cvk = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"lightSampler");
                    crg = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"lightDirection0");
                    crh = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"lightDirection1");
                    cvl = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"lightMapCoords");
                    cvn = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"enchantOverlay");
                    cvo = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"enchantOffsets");
                    cvp = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"enchantColor");
                    aBj = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"FogStart");
                    aBk = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"FogEnd");
                    atT = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"FogColor");
                    cvm = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"previewMode");
                    cvq = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"colorize");
                    color = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"color");
                    time = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"time");
                    cvr = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"saturation");
                    cvs = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"entityPosition");
                    cvt = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"shieldFX");
                    cvv = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"bandanaFX");
                    cvu = GL20.glGetUniformLocation((int)dS.getProgram(), (CharSequence)"iTime");
                    dS.disable();
                }
            }
            cvg = true;
        }
        return dS != null;
    }

    public boolean buP() {
        if (this.isLoaded()) {
            return true;
        }
        if (this.cvF != null && this.cvF.isDone()) {
            try {
                C02893_aEE c02893_aEE = this.cvF.get();
                if (c02893_aEE == null) {
                    LOGGER.error("Failed to load model");
                    this.cvD = -1;
                    return false;
                }
                this.cvC = c02893_aEE;
            }
            catch (Exception exception) {
                throw new RuntimeException(exception);
            }
            this.cvD = GL15.glGenBuffers();
            boolean bl = C02839_aDD.buO();
            if (bl) {
                this.cvE = GL30.glGenVertexArrays();
                GL30.glBindVertexArray((int)this.cvE);
                GL15.glBindBuffer((int)34962, (int)this.cvD);
                GL20.glEnableVertexAttribArray((int)0);
                GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)32, (long)0L);
                GL20.glEnableVertexAttribArray((int)2);
                GL20.glVertexAttribPointer((int)2, (int)2, (int)5126, (boolean)false, (int)32, (long)12L);
                GL20.glEnableVertexAttribArray((int)1);
                GL20.glVertexAttribPointer((int)1, (int)3, (int)5126, (boolean)false, (int)32, (long)20L);
                GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
            } else if (C05125_db.iW.aeB()) {
                this.cvE = GL30.glGenVertexArrays();
                GL30.glBindVertexArray((int)this.cvE);
                GL15.glBindBuffer((int)34962, (int)this.cvD);
                GL11.glEnableClientState((int)32884);
                GL11.glEnableClientState((int)32888);
                GL11.glEnableClientState((int)32885);
                GL11.glVertexPointer((int)3, (int)5126, (int)32, (long)0L);
                GL11.glTexCoordPointer((int)2, (int)5126, (int)32, (long)12L);
                GL11.glNormalPointer((int)5126, (int)32, (long)20L);
                GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
            } else {
                GL15.glBindBuffer((int)34962, (int)this.cvD);
            }
            GL15.glBufferData((int)34962, (FloatBuffer)this.cvC.bvZ(), (int)35044);
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            return true;
        }
        if (this.cvC == null && this.cvF == null) {
            this.cvF = cvB.submit(() -> {
                C02893_aEE c02893_aEE = C02841_aDF.e(this.WC, this.flipUVs);
                if (c02893_aEE == null) {
                    LOGGER.warn("Null loaded model! {}", (Object)this.WC.ait());
                    return null;
                }
                return c02893_aEE;
            });
        }
        return false;
    }

    public void aj(C02804_aCV c02804_aCV) {
        this.b(c02804_aCV, null);
    }

    public void b(C02804_aCV c02804_aCV, C02797_aCO c02797_aCO) {
        if (!this.isLoaded()) {
            this.buP();
        } else if (this.cvD != -1) {
            if (c02804_aCV != null && c02804_aCV.getModColor() != null) {
                c02797_aCO = c02804_aCV.getModColor();
            }
            if (C06403_k.KV() > 0) {
                C06403_k.aoS.renderAsEntity(new C06403_k.N07824_b<Vector3f>(this.cvC.bvq(), this.cvC.bwb(), this.cvC.bvs(), null, false, c02797_aCO));
            } else {
                boolean bl;
                boolean bl2;
                boolean bl3 = bl2 = !C05125_db.getInstance().fr().is1_17AndUp() && C02470_WG.aig();
                if (!bl2) {
                    if (dS != null) {
                        dS.enable();
                        C05125_db.iW.dh(33985);
                        C06920_aF.bindLightmap();
                        C05125_db.iW.dh(33984);
                        this.c(c02804_aCV, c02797_aCO);
                        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                        GL30.glBindVertexArray((int)this.cvE);
                        GL11.glDrawArrays((int)4, (int)0, (int)this.cvC.bwa());
                        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
                        dS.disable();
                        return;
                    }
                    if (C05125_db.iW.aeB()) {
                        if (cvA != null) {
                            C05125_db.iW.color(C02839_aDD.cvA.x, C02839_aDD.cvA.y, C02839_aDD.cvA.z, C02839_aDD.cvA.w);
                        }
                        GL13.glMultiTexCoord2f((int)33985, (float)C06920_aF.cGe.x, (float)C06920_aF.cGe.y);
                        GL30.glBindVertexArray((int)this.cvE);
                        GL11.glDrawArrays((int)4, (int)0, (int)this.cvC.bwa());
                        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
                        return;
                    }
                }
                C02055_OP c02055_OP = null;
                if (c02804_aCV != null && (c02804_aCV.brv() == 250 && c02804_aCV.brw() == C03374_aNI.SHIELD || c02804_aCV.brv() == 345 && c02804_aCV.brw() == C03374_aNI.BANDANA)) {
                    c02055_OP = C02839_aDD.buS();
                }
                if (c02055_OP != null) {
                    c02055_OP.enable();
                    GL20.glUniform1f((int)c02055_OP.dq("iTime"), (float)((float)(System.currentTimeMillis() - startTime) / 1000.0f));
                    GL20.glUniform1i((int)c02055_OP.dq("shieldFX"), (int)(c02804_aCV.brv() == 250 && c02804_aCV.brw() == C03374_aNI.SHIELD ? 1 : 0));
                    GL20.glUniform1i((int)c02055_OP.dq("bandanaFX"), (int)(c02804_aCV.brv() == 345 && c02804_aCV.brw() == C03374_aNI.BANDANA ? 1 : 0));
                    GL20.glUniform1f((int)c02055_OP.dq("FogStart"), (float)(C02055_OP.aEl ? 20000.0f : C05125_db.iW.aef()));
                    GL20.glUniform1f((int)c02055_OP.dq("FogEnd"), (float)C05125_db.iW.aeg());
                    GL20.glUniform4f((int)c02055_OP.dq("FogColor"), (float)C02428_VR.adE(), (float)C02428_VR.adF(), (float)C02428_VR.adG(), (float)C02428_VR.adH());
                }
                if (bl = this.M(c02797_aCO)) {
                    GL11.glShadeModel((int)7425);
                }
                if (cvA != null) {
                    C05125_db.iW.color(C02839_aDD.cvA.x, C02839_aDD.cvA.y, C02839_aDD.cvA.z, C02839_aDD.cvA.w);
                }
                C06634_aL c06634_aL = null;
                boolean bl4 = false;
                if (C05125_db.minecraft.kA() == null && !(c06634_aL = C05125_db.getInstance().getActiveModProfile().getFullbright()).isEnabled()) {
                    c06634_aL.setEnabled(true);
                    bl4 = true;
                }
                int n = 240;
                int n2 = 240;
                if (!cvy) {
                    n = C06920_aF.cGe.x;
                    n2 = C06920_aF.cGe.y;
                }
                C05125_db.iW.dh(33985);
                C06920_aF.bindLightmap();
                C05125_db.iW.dh(33984);
                GL13.glMultiTexCoord2f((int)33985, (float)n, (float)n2);
                if (bl4) {
                    c06634_aL.setEnabled(false);
                }
                GL15.glBindBuffer((int)34962, (int)this.cvD);
                GL11.glVertexPointer((int)3, (int)5126, (int)32, (long)0L);
                GL11.glEnableClientState((int)32884);
                GL11.glTexCoordPointer((int)2, (int)5126, (int)32, (long)12L);
                GL11.glEnableClientState((int)32888);
                GL11.glNormalPointer((int)5126, (int)32, (long)20L);
                GL11.glEnableClientState((int)32885);
                GL13.glMultiTexCoord2f((int)33985, (float)C06920_aF.cGe.x, (float)C06920_aF.cGe.y);
                GL11.glDrawArrays((int)4, (int)0, (int)this.cvC.bwa());
                GL11.glDisableClientState((int)32884);
                GL11.glDisableClientState((int)32888);
                GL11.glDisableClientState((int)32885);
                if (bl) {
                    GL11.glDisableClientState((int)32886);
                    GL11.glShadeModel((int)7424);
                }
                GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
                if (c02055_OP != null) {
                    c02055_OP.disable();
                }
            }
        }
    }

    private boolean M(C02797_aCO c02797_aCO) {
        if (!cvz) {
            return false;
        }
        if (c02797_aCO == null) {
            return false;
        }
        if (c02797_aCO.brk()) {
            ByteBuffer byteBuffer = this.cvG;
            if (byteBuffer == null) {
                this.cvG = byteBuffer = BufferUtils.createByteBuffer((int)(this.cvC.bwa() * 4));
            }
            FloatBuffer floatBuffer = this.cvC.bvZ();
            int n = this.cvC.bwa();
            byteBuffer.clear();
            Vector3f vector3f = C07002_bi.bBR();
            float f2 = (0.99f - c02797_aCO.bre()) * 200.0f;
            float f3 = (float)C06398_f.KQ() % f2 / f2;
            float f4 = C06910_W.O(c02797_aCO);
            Matrix4f matrix4f = C06920_aF.getMatrix(5888);
            Matrix4f matrix4f2 = C06920_aF.getMatrix(5889);
            Matrix4f matrix4f3 = matrix4f.mul((Matrix4fc)matrix4f2, C07002_bi.bBX());
            Vector4f vector4f = C07002_bi.bBU();
            for (int i = 0; i < n; ++i) {
                int n2 = i * 8;
                float f5 = floatBuffer.get(n2);
                float f6 = floatBuffer.get(n2 + 1);
                float f7 = floatBuffer.get(n2 + 2);
                vector4f.set(f5, f6, f7, 1.0f);
                matrix4f3.transform(vector4f);
                vector4f.normalize();
                vector3f.x = C02524_XH.N(vector4f.x + vector4f.y + f3, 1.0f);
                vector3f.y = f4;
                vector3f.z = 1.0f;
                C06910_W.g(vector3f);
                int n3 = (int)(vector3f.x * 255.0f);
                int n4 = (int)(vector3f.y * 255.0f);
                int n5 = (int)(vector3f.z * 255.0f);
                int n6 = byteBuffer.order() == ByteOrder.LITTLE_ENDIAN ? 0xFF000000 | n5 << 16 | n4 << 8 | n3 : n3 << 24 | n4 << 16 | n5 << 8 | 0xFF;
                byteBuffer.putInt(n6);
            }
            byteBuffer.flip();
            GL11.glColorPointer((int)4, (int)5121, (int)4, (ByteBuffer)byteBuffer);
            GL11.glEnableClientState((int)32886);
            return true;
        }
        return false;
    }

    public void buQ() {
        if (this.cvF != null) {
            if (this.cvF.isDone() && this.cvD != null && this.cvD != -1) {
                GL15.glDeleteBuffers((int)this.cvD);
                if (this.cvE != null) {
                    GL30.glDeleteVertexArrays((int)this.cvE);
                }
            } else {
                this.cvF.cancel(true);
            }
        }
        this.cvD = null;
        this.cvC = null;
        this.cvF = null;
    }

    private void c(C02804_aCV c02804_aCV, C02797_aCO c02797_aCO) {
        float f2;
        float f3;
        C06920_aF.matrixToBuffer(5889);
        C05125_db.jh.glUniformMatrix4(amQ, false, C06920_aF.getMatrixBuffer(5889));
        C06920_aF.matrixToBuffer(5888);
        C05125_db.jh.glUniformMatrix4(cre, false, C06920_aF.getMatrixBuffer(5888));
        GL20.glUniform1i((int)cvj, (int)0);
        GL20.glUniform1i((int)cvk, (int)1);
        GL20.glUniform3f((int)crg, (float)C06920_aF.cGa.x, (float)C06920_aF.cGa.y, (float)C06920_aF.cGa.z);
        GL20.glUniform3f((int)crh, (float)C06920_aF.cGb.x, (float)C06920_aF.cGb.y, (float)C06920_aF.cGb.z);
        GL20.glUniform2i((int)cvl, (int)C06920_aF.cGe.x, (int)C06920_aF.cGe.y);
        GL20.glUniform1i((int)cvm, (int)(cvy ? 1 : 0));
        GL20.glUniform1f((int)aBj, (float)(C02055_OP.aEl ? 20000.0f : C05125_db.iW.aef()));
        GL20.glUniform1f((int)aBk, (float)C05125_db.iW.aeg());
        GL20.glUniform4f((int)atT, (float)C02428_VR.adE(), (float)C02428_VR.adF(), (float)C02428_VR.adG(), (float)C02428_VR.adH());
        if (c02797_aCO != null) {
            C06908_U c06908_U = c02797_aCO.Ay();
            f3 = (float)c06908_U.getAlpha() / 255.0f;
            GL20.glUniform1i((int)cvq, (int)1);
            if (cvz) {
                if (c02797_aCO.brk()) {
                    f2 = (0.99f - c02797_aCO.bre()) * 200.0f;
                    float f4 = (float)C06398_f.KQ() % f2 / f2;
                    GL20.glUniform1f((int)time, (float)f4);
                    float f5 = C06910_W.O(c02797_aCO);
                    GL20.glUniform1f((int)cvr, (float)f5);
                    GL20.glUniform4f((int)color, (float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                } else {
                    GL20.glUniform4f((int)color, (float)((float)c06908_U.getRed() / 255.0f), (float)((float)c06908_U.getGreen() / 255.0f), (float)((float)c06908_U.getBlue() / 255.0f), (float)f3);
                    GL20.glUniform1f((int)cvr, (float)-1.0f);
                }
            } else {
                GL20.glUniform4f((int)color, (float)1.0f, (float)1.0f, (float)1.0f, (float)f3);
                GL20.glUniform1f((int)cvr, (float)-1.0f);
            }
        } else {
            GL20.glUniform1i((int)cvq, (int)0);
            GL20.glUniform4f((int)color, (float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            GL20.glUniform1f((int)cvr, (float)-1.0f);
        }
        if (cvA != null) {
            GL20.glUniform1i((int)cvq, (int)1);
            GL20.glUniform4f((int)color, (float)C02839_aDD.cvA.x, (float)C02839_aDD.cvA.y, (float)C02839_aDD.cvA.z, (float)C02839_aDD.cvA.w);
            GL20.glUniform1f((int)cvr, (float)-1.0f);
        }
        float f6 = (float)(cvx >> 16 & 0xFF) / 255.0f;
        f3 = (float)(cvx >> 8 & 0xFF) / 255.0f;
        f2 = (float)(cvx & 0xFF) / 255.0f;
        GL20.glUniform4f((int)cvp, (float)f6, (float)f3, (float)f2, (float)1.0f);
        GL20.glUniform1i((int)cvn, (int)(cvw ? 1 : 0));
        GL20.glUniform2f((int)cvo, (float)cH, (float)cI);
        GL20.glUniform3f((int)cvs, (float)C02839_aDD.cvf.x, (float)C02839_aDD.cvf.y, (float)C02839_aDD.cvf.z);
        GL20.glUniform1f((int)cvu, (float)((float)(System.currentTimeMillis() - startTime) / 1000.0f));
        GL20.glUniform1i((int)cvt, (int)(c02804_aCV != null && c02804_aCV.brv() == 250 && c02804_aCV.brw() == C03374_aNI.SHIELD ? 1 : 0));
        GL20.glUniform1i((int)cvv, (int)(c02804_aCV != null && c02804_aCV.brv() == 345 && c02804_aCV.brw() == C03374_aNI.BANDANA ? 1 : 0));
    }

    private static String buR() {
        return "\nuniform float iTime;\nuniform bool shieldFX;\n\n#define PI 3.1415926538\n#define blur 0.99\n#define timeMul 2.0\n#define boxCount 10.0\n#define height 1.0\n#define verticalStretch 20.0\n\nuniform bool bandanaFX;\n\n#define bandanaRounding 0.05\n#define bandanaBlur 0.95\n#define bandanaTimeMul 2.0\n#define bandanaHeight 1.0\n#define bandanaBoxCount 5.0\n#define bandanaVerticalStretch 5.0\n\nfloat atan2(vec2 vector) {\n    float theta = atan(vector.y / vector.x);\n    if (vector.x > 0.0) {\n        return theta;\n    }\n    if (vector.y >= 0.0) {\n        return theta + PI;\n    }\n     return theta - PI;\n    \n    return atan(vector.y / vector.x);\n}\n\nfloat sdfRoundedBox(vec2 uv, vec2 mid, vec2 dimensions, float rounding) {\n    vec2 offset = abs(mid - uv);\n    dimensions -= rounding * 2.0;\n    vec2 dif = offset - (dimensions * 0.5);\n    return length(max(dif, 0.0));\n}\n";
    }

    private static String hl(boolean bl) {
        String string = bl ? "gl_FragColor" : "fragColor";
        return "    if (shieldFX) {\n        vec2 uv = outTexCoord;\n        uv.y *= 0.5;\n        vec2 mid = vec2(0.25, 0.25);\n        vec2 vec = mid - uv;\n        float theta = atan2(vec);\n        float x = ((theta + PI) * 0.5) / PI;\n        float y = (0.25 - length(vec)) * 4.0;\n        float inverseX = abs(vec.x);\n        \n        if (y > 0.0) {\n            float rounding = 0.1;\n            vec2 uv2 = vec2(x,y);\n            uv2 *= vec2(boxCount, verticalStretch);\n            uv2.x = fract(uv2.x);\n            if (uv2.y < height) {\n                uv2.y = fract(uv2.y);\n            }\n            \n            float time = fract(iTime * timeMul);\n            \n            float y = min(time * 2.0, 1.0) / 2.0;\n            float x = max(time * 2.0 - 1.0, 0.0) / 2.0;\n            \n            float sdf1 = sdfRoundedBox(uv2, vec2(0.25 + x, 0.25 + y), vec2(0.5), rounding);\n            float sdf2 = sdfRoundedBox(uv2, vec2(0.75 - x, 0.75 - y), vec2(0.5), rounding);\n            \n            if (sdf1 <= rounding) {\n                " + string + " = vec4(vec3(1.0, 0.0, 0.0), 1.0) * (1.0 - smoothstep(rounding * blur, rounding, sdf1));\n                " + string + " = linear_fog(" + string + ", vertexDistance, FogStart, FogEnd, FogColor);\n                return;\n            }\n            if (sdf2 <= rounding) {\n                " + string + " = vec4(vec3(1.0, 0.0, 0.0), 1.0) * (1.0 - smoothstep(rounding * blur, rounding, sdf2));\n                " + string + " = linear_fog(" + string + ", vertexDistance, FogStart, FogEnd, FogColor);\n                return;\n            }\n        }\n    }\n    if (bandanaFX) {\n        vec2 uv = outTexCoord;\n        \n        float dif = min(0.6, uv.y);\n        float units = min(floor(dif / 0.15), 3.0);\n        \n        vec2 mid = vec2(0.5, 0.075 + units * 0.15);\n        vec2 dimensions = vec2(1.0 / 3.0, 0.15);\n        float halfHeight = dimensions.y / 2.0;\n        float bot = mid.y - halfHeight;\n        float right = mid.x + dimensions.x / 2.0;\n        \n        float sdf = sdfRoundedBox(uv, mid, dimensions, 0.0);\n        \n        if (sdf <= 0.0) {\n            float yDif = (halfHeight - abs(mid.y - uv.y)) / halfHeight;\n            float xDif = (right - uv.x) / dimensions.x;\n            \n            vec2 uv2 = vec2(xDif, yDif);\n            \n            uv2 *= vec2(bandanaBoxCount, bandanaVerticalStretch);\n            uv2.x = fract(uv2.x);\n            if (uv2.y < bandanaHeight) {\n                uv2.y = fract(uv2.y);\n            }\n            \n            float time = fract(iTime * bandanaTimeMul);\n            \n            float y = min(time * 2.0, 1.0) / 2.0;\n            float x = max(time * 2.0 - 1.0, 0.0) / 2.0;\n            \n            float sdf1 = sdfRoundedBox(uv2, vec2(0.25 + x, 0.25 + y), vec2(0.5), bandanaRounding);\n            float sdf2 = sdfRoundedBox(uv2, vec2(0.75 - x, 0.75 - y), vec2(0.5), bandanaRounding);\n            \n            if (sdf1 <= bandanaRounding) {\n                " + string + " = vec4(vec3(1.0, 0.0, 0.0), 1.0) * (1.0 - smoothstep(bandanaRounding * bandanaBlur, bandanaRounding, sdf1));\n                " + string + " = linear_fog(" + string + ", vertexDistance, FogStart, FogEnd, FogColor);\n                return;\n            }\n            if (sdf2 <= bandanaRounding) {\n                " + string + " = vec4(vec3(1.0, 0.0, 0.0), 1.0) * (1.0 - smoothstep(bandanaRounding * bandanaBlur, bandanaRounding, sdf2));\n                " + string + " = linear_fog(" + string + ", vertexDistance, FogStart, FogEnd, FogColor);\n                return;\n            }\n        }\n    }\n";
    }

    private static String C(boolean bl) {
        return "#version 150" + (bl ? " compatibility\n" : "\n") + "\nin vec3 position;\nin vec3 normal;\nin vec2 texCoord;\n\nout vec3 outNormal;\nout vec2 outTexCoord;\nout float vertexDistance;\nout vec4 chroma;\n\nuniform mat4 projectionMatrix;\nuniform mat4 modelViewMatrix;\nuniform float time;\nuniform float saturation;\nuniform vec3 entityPosition;\n\nvec3 hsv2rgb(vec3 c)\n{\n    vec4 K = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);\n    vec3 p = abs(fract(c.xxx + K.xyz) * 6.0 - K.www);\n    return c.z * mix(K.xxx, clamp(p - K.xxx, 0.0, 1.0), c.y);\n}\nvec3 rgb2hsv(vec3 c)\n{\n    vec4 K = vec4(0.0, -1.0 / 3.0, 2.0 / 3.0, -1.0);\n    vec4 p = mix(vec4(c.bg, K.wz), vec4(c.gb, K.xy), step(c.b, c.g));\n    vec4 q = mix(vec4(p.xyw, c.r), vec4(c.r, p.yzx), step(p.x, c.r));\n\n    float d = q.x - min(q.w, q.y);\n    float e = 1.0e-10;\n    return vec3(abs(q.z + (q.w - q.y) / (6.0 * d + e)), d / (q.x + e), q.x);\n}\n\nvoid main()\n{\n    outNormal = normal;\n    outTexCoord = texCoord;\n    vec3 srcPosition = position;\n" + (bl ? "    vec4 vertexVec = gl_ModelViewMatrix * vec4(position, 1.0);\n    vertexDistance = length((gl_ModelViewMatrix * vec4(position, 1.0)).xyz);\n    gl_Position = gl_ProjectionMatrix * gl_ModelViewMatrix * vec4(position.x, position.y, position.z, 1.0);\n" : "    vec4 vertexVec = modelViewMatrix * vec4(position, 1.0);\n    vertexDistance = length((modelViewMatrix * vec4(position, 1.0)).xyz);\n    gl_Position = projectionMatrix * modelViewMatrix * vec4(position.x, position.y, position.z, 1.0);\n") + "    if (saturation != -1.0) {\n        float distance = length(entityPosition - srcPosition);\n        float red = mod(srcPosition.x, 8.0) / 8.0;\n        float green = mod(srcPosition.y, 8.0) / 8.0;\n        float blue = mod(srcPosition.z, 8.0) / 8.0;\n        if (srcPosition.x > 8) {\n            red = 1 - red;        }\n        if (srcPosition.y > 8) {\n            green = 1 - green;        }\n        if (srcPosition.z > 8) {\n            blue = 1 - blue;        }\n        vec3 hsv = rgb2hsv(vec3(red, green, blue));\n        hsv.x = mod(hsv.x + time, 1.0);\n        hsv.y = saturation;\n        hsv.z = min(1.0, distance);\n        vec3 rgb = hsv2rgb(hsv);\n        chroma = vec4(rgb, 1.0);\n    } else {        chroma = vec4(1.0, 1.0, 1.0, 1.0);\n    }\n}\n";
    }

    private static String D(boolean bl) {
        return "#version 150" + (bl ? " compatibility\n" : "\n") + "\n#define MINECRAFT_LIGHT_POWER   (0.2)\n#define MINECRAFT_AMBIENT_LIGHT (0.8)\n\nin vec3 outNormal;\nin vec2 outTexCoord;\nin float vertexDistance;\nin vec4 chroma;\n\nout vec4 fragColor;\n\nuniform sampler2D textureSampler;\nuniform sampler2D lightSampler;\nuniform vec3 lightDirection0;\nuniform vec3 lightDirection1;\nuniform ivec2 lightMapCoords;\nuniform bool enchantOverlay;\nuniform vec2 enchantOffsets;\nuniform vec4 enchantColor;\nuniform bool previewMode;\nuniform bool colorize;\nuniform vec4 color;\nuniform float FogStart;\nuniform float FogEnd;\nuniform vec4 FogColor;\n" + C02839_aDD.buR() + "\nvec4 linear_fog(vec4 inColor, float vertexDistance, float fogStart, float fogEnd, vec4 fogColor) {\n    if (vertexDistance <= fogStart) {\n        return inColor;\n    }\n\n    float fogValue = vertexDistance < fogEnd ? smoothstep(fogStart, fogEnd, vertexDistance) : 1.0;\n    return vec4(mix(inColor.rgb, fogColor.rgb, fogValue * fogColor.a), inColor.a);\n}\n\nvec4 minecraft_sample_lightmap(sampler2D lightMap, ivec2 uv) {\n    return texture(lightMap, clamp(uv / 256.0, vec2(0.5 / 16.0), vec2(15.5 / 16.0)));\n}\n\nvec4 minecraft_mix_light(vec3 lightDir0, vec3 lightDir1, vec3 normal, vec4 color) {\n    lightDir0 = normalize(lightDir0);\n    lightDir1 = normalize(lightDir1);\n    float light0 = max(0.0, dot(lightDir0, normal));\n    float light1 = max(0.0, dot(lightDir1, normal));\n    float lightAccum = min(1.0, (light0 + light1) * MINECRAFT_LIGHT_POWER + MINECRAFT_AMBIENT_LIGHT);\n    return vec4(color.rgb * lightAccum, color.a);\n}\n\nvoid main() {\n" + C02839_aDD.hl(false) + "    vec4 c = enchantOverlay ? texture(textureSampler, (outTexCoord + enchantOffsets)) : texture(textureSampler, outTexCoord);\n    \n    if (c.a < 0.00390625) {\n        discard;\n    }\n    \n    if (enchantOverlay) {\n        vec4 color = c * enchantColor;\n        fragColor = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);\n    } else {\n        if (colorize) {\n            c *= color;\n        }\n    \n        if (!previewMode) {\n            vec4 lightMapColor = minecraft_sample_lightmap(lightSampler, lightMapCoords);\n            vec4 color = lightMapColor * minecraft_mix_light(lightDirection0, lightDirection1, outNormal, c);\n            fragColor = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);\n        } else {\n            fragColor = minecraft_mix_light(vec3(-1, -1, -1), vec3(1, -1, 1), outNormal, c);\n        }\n    }\n    if (colorize) {\n       fragColor = fragColor * chroma;\n    }\n}";
    }

    private static C02055_OP buS() {
        if (!cvi) {
            cvh = new C02055_OP(C02839_aDD.buT(), C02839_aDD.buU(), false);
            int n = cvh.getProgram();
            if (n != -1) {
                cvh.enable();
                cvh.dp("texture");
                cvh.dp("lightMap");
                cvh.dp("shieldFX");
                cvh.dp("bandanaFX");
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
        return "#version 120\n\nvarying vec2 outTexCoord;\nvarying vec4 colorModulator;\nvarying vec2 lightCoord;\nvarying float vertexDistance;\n\nuniform sampler2D texture;\nuniform sampler2D lightMap;\nuniform float FogStart;\nuniform float FogEnd;\nuniform vec4 FogColor;\n\n" + C02839_aDD.buR() + "\nvec4 linear_fog(vec4 inColor, float vertexDistance, float fogStart, float fogEnd, vec4 fogColor) {\n    if (vertexDistance <= fogStart) {\n        return inColor;\n    }\n    \n    float fogValue = vertexDistance < fogEnd ? smoothstep(fogStart, fogEnd, vertexDistance) : 1.0;\n    return vec4(mix(inColor.rgb, fogColor.rgb, fogValue * fogColor.a), inColor.a);\n}\n\nvoid main() {\n" + C02839_aDD.hl(true) + "    vec4 color = texture2D(texture, outTexCoord) * colorModulator * texture2D(lightMap, (lightCoord + vec2(8.0)) / 256.0);\n    gl_FragColor = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);\n}\n";
    }

    private boolean isLoaded() {
        return this.cvD != null;
    }

    static {
        startTime = System.currentTimeMillis();
        cvw = false;
        cvy = false;
        cvB = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Model Buffer Thread").build());
        cvB.execute(new C02840_aDE());
    }
}

