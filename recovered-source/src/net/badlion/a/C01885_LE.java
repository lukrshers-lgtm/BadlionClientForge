/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.opengl.GL33
 *  org.lwjgl.opengl.GL42
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01886_LF;
import net.badlion.a.C01887_LG;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02428_VR;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02478_WO;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.manager.buffer.C06412_c;
import net.badlion.clientcommon.manager.buffer.C06414_e;
import net.badlion.clientcommon.manager.buffer.C06417_h;
import net.badlion.clientcommon.mods.render.C06804_f;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06924_aJ;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;
import org.lwjgl.opengl.GL42;

public final class C01885_LE {
    private static boolean lF;
    private C02055_OP dS;
    private C06412_c asg;
    private final Map<Object, N02686_c> ash = new IdentityHashMap<Object, N02686_c>();
    private final List<N02684_a> asi = new ArrayList<N02684_a>();
    private final List<N02684_a> asj = new ArrayList<N02684_a>();
    private C06924_aJ ask = new C06924_aJ();
    private C06924_aJ asl = new C06924_aJ();
    private C06924_aJ asm = new C06924_aJ();
    private int asn;
    private int aso = -1;
    private int asp;
    private int asq = -1;

    public C01885_LE() {
        if (!C05125_db.iW.aeG()) {
            lF = false;
            return;
        }
        this.asg = new C06412_c("item-batch-manager", true, 128000, new N02685_b(null));
        this.asg.bind();
        this.asp = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.asp);
        GL20.glEnableVertexAttribArray((int)3);
        GL20.glVertexAttribPointer((int)3, (int)4, (int)5121, (boolean)false, (int)16, (long)0L);
        GL33.glVertexAttribDivisor((int)3, (int)1);
        GL20.glEnableVertexAttribArray((int)4);
        GL30.glVertexAttribIPointer((int)4, (int)1, (int)5125, (int)16, (long)4L);
        GL33.glVertexAttribDivisor((int)4, (int)1);
        GL20.glEnableVertexAttribArray((int)5);
        GL30.glVertexAttribIPointer((int)5, (int)1, (int)5125, (int)16, (long)8L);
        GL33.glVertexAttribDivisor((int)5, (int)1);
        GL20.glEnableVertexAttribArray((int)6);
        GL30.glVertexAttribIPointer((int)6, (int)1, (int)5125, (int)16, (long)12L);
        GL33.glVertexAttribDivisor((int)6, (int)1);
        this.asn = GL15.glGenBuffers();
        GL15.glBindBuffer((int)37074, (int)this.asn);
        GL30.glBindBufferBase((int)37074, (int)7, (int)this.asn);
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        GL15.glBindBuffer((int)37074, (int)0);
        this.Mj();
    }

    private void Mj() {
        this.dS = new C02055_OP(C01887_LG.getVertexShader(), C01887_LG.getFragmentShader(), false, false);
        if (this.dS.getProgram() == -1) {
            return;
        }
        this.dS.RF();
        lF = true;
        this.dS.enable();
        this.dS.dp("viewMatrix");
        this.dS.dp("modelMatrix");
        this.dS.dp("defaultSampler");
        this.dS.dp("lightmapSampler");
        this.dS.dp("glintTexture");
        this.dS.dp("glintMatrixFirst");
        this.dS.dp("glintMatrixSecond");
        this.dS.dp("fogStart");
        this.dS.dp("fogEnd");
        this.dS.dp("fogColor");
        this.dS.dp("fogDensity");
        this.dS.dp("fogType");
        this.dS.dp("projectionMatrix");
        GL20.glUniform1i((int)this.dS.dq("defaultSampler"), (int)0);
        GL20.glUniform1i((int)this.dS.dq("lightmapSampler"), (int)1);
        GL20.glUniform1i((int)this.dS.dq("glintTexture"), (int)2);
        this.dS.disable();
    }

    public void render() {
        Object object;
        int n;
        if (this.asi.isEmpty()) {
            return;
        }
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.dM(true);
        C05125_db.iW.adZ();
        C05125_db.iW.dh(33986);
        C05125_db.iW.aen();
        C05125_db.minecraft.UN().q(C02478_WO.aMA);
        C05125_db.iW.dh(33984);
        this.dS.enable();
        this.gt();
        this.asg.bind();
        this.updateUniforms();
        C06920_aF.glPushMatrix(false);
        Matrix4f matrix4f = C06920_aF.getMatrix(5888);
        FloatBuffer floatBuffer = C06920_aF.getMatrixBuffer(5888);
        int n2 = this.dS.dq("modelMatrix");
        int n3 = this.asi.size();
        for (n = 0; n < n3; ++n) {
            N02684_a n02684_a = this.asi.get(n);
            object = n02684_a.asu.asw.asU;
            matrix4f.set((Matrix4fc)n02684_a.ast);
            C06920_aF.matrixToBuffer(5888);
            C05125_db.jh.glUniformMatrix4(n2, false, floatBuffer);
            GL42.glDrawArraysInstancedBaseInstance((int)7, (int)(((C06417_h)object).start / 24), (int)(((C06417_h)object).length / 24), (int)1, (int)n);
        }
        int n4 = this.asj.size();
        for (n = 0; n < n4; ++n) {
            object = this.asj.get(n);
            C06417_h c06417_h = ((N02684_a)object).asu.asw.asU;
            matrix4f.set((Matrix4fc)((N02684_a)object).ast);
            C06920_aF.matrixToBuffer(5888);
            C05125_db.jh.glUniformMatrix4(n2, false, floatBuffer);
            GL42.glDrawArraysInstancedBaseInstance((int)7, (int)(c06417_h.start / 24), (int)(c06417_h.length / 24), (int)1, (int)(n + n3));
        }
        C06920_aF.glPopMatrix(false);
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        this.dS.disable();
        C05125_db.iW.aeb();
        C05125_db.iW.dh(33986);
        C05125_db.iW.aeo();
        C05125_db.iW.dh(33984);
        this.asi.clear();
        this.asj.clear();
        this.asm.clear();
    }

    private void gt() {
        try {
            this.asl.clear();
            this.v(this.asi);
            this.v(this.asj);
            this.asl.flip();
            GL15.glBindBuffer((int)34962, (int)this.asp);
            int n = this.asl.getByteBuffer().remaining();
            if (this.asq == -1 || n > this.asq || n < this.asq / 2) {
                GL15.glBufferData((int)34962, (ByteBuffer)this.asl.getByteBuffer(), (int)35048);
                this.asq = n;
            } else {
                GL15.glBufferSubData((int)34962, (long)0L, (ByteBuffer)this.asl.getByteBuffer());
            }
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            this.asm.flip();
            GL15.glBindBuffer((int)37074, (int)this.asn);
            n = this.asm.getByteBuffer().remaining();
            if (this.aso == -1 || n > this.aso || n < this.aso / 2) {
                GL15.glBufferData((int)37074, (ByteBuffer)this.asm.getByteBuffer(), (int)35048);
                this.aso = n;
            } else {
                GL15.glBufferSubData((int)37074, (long)0L, (ByteBuffer)this.asm.getByteBuffer());
            }
            GL15.glBindBuffer((int)37074, (int)0);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public void v(List<N02684_a> list) {
        for (N02684_a n02684_a : list) {
            int n = (n02684_a.asu.asx ? 1 : 0) << 24 | (n02684_a.ass ? 1 : 0) << 16 | n02684_a.asr;
            int n2 = n02684_a.color;
            int n3 = n2 >> 16 & 0xFF;
            int n4 = n2 >> 8 & 0xFF;
            int n5 = n2 & 0xFF;
            n2 = 0xFF000000 | n5 << 16 | n4 << 8 | n3;
            this.asl.putInt(n);
            this.asl.putInt(n02684_a.asu.asx ? n02684_a.asv : n2);
            this.asl.putInt(n02684_a.asu.asw.asU.start / 24);
            C06908_U c06908_U = n02684_a.glintColor.Ay();
            this.asl.putInt(c06908_U.getAlpha() | c06908_U.getBlue() << 16 | c06908_U.getGreen() << 8 | c06908_U.getRed());
        }
    }

    public N02686_c m(Object object) {
        return this.ash.get(object);
    }

    public N02686_c b(Object object, boolean bl) {
        this.ask.flip();
        C06414_e c06414_e = this.asg.b(this.ask.getByteBuffer());
        this.ask.clear();
        N02686_c n02686_c = new N02686_c(c06414_e, bl);
        this.ash.put(object, n02686_c);
        return n02686_c;
    }

    public void a(int n, int n2, boolean bl, C02797_aCO c02797_aCO, boolean bl2, N02686_c n02686_c, Matrix4f matrix4f, int n3) {
        if (bl2) {
            this.asi.add(new N02684_a(n, n2, bl, c02797_aCO, matrix4f, n02686_c, n3));
        } else {
            this.asj.add(new N02684_a(n, n2, bl, c02797_aCO, matrix4f, n02686_c, n3));
        }
    }

    private void updateUniforms() {
        C06920_aF.matrixToBuffer(5888);
        C05125_db.jh.glUniformMatrix4(this.dS.dq("viewMatrix"), false, C06920_aF.getMatrixBuffer(5888));
        C06920_aF.matrixToBuffer(5889);
        C05125_db.jh.glUniformMatrix4(this.dS.dq("projectionMatrix"), false, C06920_aF.getMatrixBuffer(5889));
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        C06804_f c06804_f = c02608_Ym.getAnimations();
        boolean bl = c06804_f.isEnabled() && c06804_f.bcX().isTrue();
        long l = bl ? 2000L : 3000L;
        long l2 = System.currentTimeMillis();
        float f2 = (float)(l2 % 4873L) / 4873.0f / 4.0f;
        float f3 = bl ? f2 : -f2;
        Matrix4f matrix4f = C07002_bi.bBX();
        matrix4f.scale(8.0f);
        matrix4f.translate((float)(l2 % l) / (float)l / 8.0f, 0.0f, 0.0f);
        matrix4f.rotate((float)Math.toRadians(bl ? -120.0 : -50.0), 0.0f, 0.0f, 1.0f);
        Matrix4f matrix4f2 = C07002_bi.bBX();
        matrix4f2.scale(bl ? 4.0f : 8.0f);
        matrix4f2.translate(f3, 0.0f, 0.0f);
        matrix4f2.rotate((float)Math.toRadians(10.0), 0.0f, 0.0f, 1.0f);
        C06920_aF.glPushMatrix(false);
        C06920_aF.getMatrix(5888).set((Matrix4fc)matrix4f);
        C06920_aF.matrixToBuffer(5888);
        C05125_db.jh.glUniformMatrix4(this.dS.dq("glintMatrixFirst"), false, C06920_aF.getMatrixBuffer(5888));
        C06920_aF.getMatrix(5888).set((Matrix4fc)matrix4f2);
        C06920_aF.matrixToBuffer(5888);
        C05125_db.jh.glUniformMatrix4(this.dS.dq("glintMatrixSecond"), false, C06920_aF.getMatrixBuffer(5888));
        C06920_aF.glPopMatrix(false);
        GL20.glUniform1f((int)this.dS.dq("fogStart"), (float)C05125_db.iW.aef());
        GL20.glUniform1f((int)this.dS.dq("fogEnd"), (float)C05125_db.iW.aeg());
        GL20.glUniform4f((int)this.dS.dq("fogColor"), (float)C02428_VR.adE(), (float)C02428_VR.adF(), (float)C02428_VR.adG(), (float)C02428_VR.adH());
        GL20.glUniform1f((int)this.dS.dq("fogDensity"), (float)C05125_db.iW.aeh());
        GL20.glUniform1i((int)this.dS.dq("fogType"), (int)(!C02428_VR.adD() ? 0 : C05125_db.iW.aee().ordinal()));
    }

    public void reload() {
        this.dS.delete();
        this.Mj();
    }

    public C06924_aJ Mk() {
        return this.ask;
    }

    public C06924_aJ Ml() {
        return this.asm;
    }

    public static boolean Mm() {
        return lF && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue() && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAdvancedFpsBoost().booleanValue() && !C02470_WG.aig() && (C05125_db.minecraft.UT() == null || C05125_db.minecraft.UT() != null && !C05125_db.minecraft.UT().afK().isInventoryType());
    }

    private static class N02685_b
    implements Runnable {
        private N02685_b() {
        }

        @Override
        public void run() {
            int n = 24;
            GL20.glEnableVertexAttribArray((int)0);
            GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)n, (long)0L);
            GL20.glEnableVertexAttribArray((int)1);
            GL20.glVertexAttribPointer((int)1, (int)2, (int)5126, (boolean)false, (int)n, (long)12L);
            GL20.glEnableVertexAttribArray((int)2);
            GL20.glVertexAttribPointer((int)2, (int)4, (int)5120, (boolean)true, (int)n, (long)20L);
        }

        /* synthetic */ N02685_b(C01886_LF c01886_LF) {
            this();
        }
    }

    private static class N02684_a {
        int color;
        int asr;
        boolean ass;
        C02797_aCO glintColor;
        Matrix4f ast;
        N02686_c asu;
        int asv;

        public N02684_a(int n, int n2, boolean bl, C02797_aCO c02797_aCO, Matrix4f matrix4f, N02686_c n02686_c, int n3) {
            this.color = n;
            this.asr = n2;
            this.ass = bl;
            this.glintColor = c02797_aCO;
            this.ast = matrix4f;
            this.asu = n02686_c;
            this.asv = n3;
        }
    }

    public static class N02686_c {
        C06414_e asw;
        boolean asx;

        public N02686_c(C06414_e c06414_e, boolean bl) {
            this.asw = c06414_e;
            this.asx = bl;
        }

        public boolean Mn() {
            return this.asx;
        }
    }
}

