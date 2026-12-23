/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.clientcommon.util;

import java.nio.FloatBuffer;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06925_aK;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C07024_cD {
    private final FloatBuffer cBv = C06920_aF.createDirectFloatBuffer(16);
    private Boolean cJD;
    private C02055_OP dS;
    private int amQ;
    private int cBe;
    private C06925_aK aqg;
    private C06925_aK cJE;
    private int amN = -1;
    private int cJF = -1;
    private int aqh = 0;

    public void bDm() {
        if (this.cJD == null) {
            this.cJD = C05125_db.iW.aeD();
            if (this.cJD.booleanValue()) {
                this.dS = new C02055_OP("blc/shaders/a/pcv.glsl", "blc/shaders/a/pcf.glsl", true, false);
                if (this.dS.getProgram() == 0) {
                    return;
                }
                GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)0, (CharSequence)"position");
                GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)1, (CharSequence)"color");
                this.dS.RF();
                if (this.dS.getProgram() == -1) {
                    this.cJD = false;
                }
            }
        }
        if (this.aqg != null) {
            this.aqg.clear();
        } else {
            this.aqg = new C06925_aK(49152);
            this.aqg.flip();
            if (this.cJD.booleanValue()) {
                this.cBe = GL30.glGenVertexArrays();
                GL30.glBindVertexArray((int)this.cBe);
            }
            this.amN = GL15.glGenBuffers();
            GL15.glBindBuffer((int)34962, (int)this.amN);
            GL15.glBufferData((int)34962, (FloatBuffer)this.aqg.bBA(), (int)35048);
            if (this.cJD.booleanValue()) {
                GL20.glEnableVertexAttribArray((int)0);
                GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)0, (long)0L);
            }
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            this.aqg.clear();
        }
        if (this.cJE != null) {
            this.cJE.clear();
        } else {
            this.cJE = new C06925_aK(65536);
            this.cJE.flip();
            this.cJF = GL15.glGenBuffers();
            GL15.glBindBuffer((int)34962, (int)this.cJF);
            GL15.glBufferData((int)34962, (FloatBuffer)this.cJE.bBA(), (int)35044);
            if (this.cJD.booleanValue()) {
                GL20.glEnableVertexAttribArray((int)1);
                GL20.glVertexAttribPointer((int)1, (int)4, (int)5126, (boolean)false, (int)0, (long)0L);
                GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
                this.dS.enable();
                this.amQ = GL20.glGetUniformLocation((int)this.dS.getProgram(), (CharSequence)"projectionMatrix");
                this.dS.disable();
            }
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            this.cJE.clear();
        }
        this.aqh = 0;
    }

    public void bDn() {
        this.aqg.flip();
        this.cJE.flip();
        GL15.glBindBuffer((int)34962, (int)this.amN);
        GL15.glBufferData((int)34962, (FloatBuffer)this.aqg.bBA(), (int)35048);
        GL15.glBindBuffer((int)34962, (int)this.cJF);
        GL15.glBufferData((int)34962, (FloatBuffer)this.cJE.bBA(), (int)35048);
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
    }

    public void ee(float f2) {
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        double d2 = C05125_db.minecraft.getRenderManager().act();
        double d3 = C05125_db.minecraft.getRenderManager().acu();
        double d4 = C05125_db.minecraft.getRenderManager().acv();
        C06920_aF.glPushMatrix();
        C06920_aF.glTranslated(-d2, -d3, -d4);
        C05125_db.iW.aeo();
        C05125_db.iW.adY();
        C05125_db.iW.aea();
        if (this.cJD != null && this.cJD.booleanValue()) {
            this.dS.enable();
            Matrix4f matrix4f = C07002_bi.a((Matrix4fc)C06920_aF.getMatrix(5889));
            matrix4f.mul((Matrix4fc)C06920_aF.getMatrix(5888));
            matrix4f.get(this.cBv);
            C05125_db.jh.glUniformMatrix4(this.amQ, false, this.cBv);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            GL30.glBindVertexArray((int)this.cBe);
            GL11.glLineWidth((float)f2);
            GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
            GL11.glDrawArrays((int)1, (int)0, (int)this.aqh);
            GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
            this.dS.disable();
        } else {
            GL15.glBindBuffer((int)34962, (int)this.amN);
            GL11.glVertexPointer((int)3, (int)5126, (int)0, (long)0L);
            GL15.glBindBuffer((int)34962, (int)this.cJF);
            GL11.glColorPointer((int)4, (int)5126, (int)0, (long)0L);
            GL11.glLineWidth((float)f2);
            GL11.glEnableClientState((int)32884);
            GL11.glEnableClientState((int)32886);
            GL11.glDrawArrays((int)1, (int)0, (int)this.aqh);
            GL11.glDisableClientState((int)32886);
            GL11.glDisableClientState((int)32884);
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        }
        C05125_db.iW.aeb();
        C05125_db.iW.adZ();
        C05125_db.iW.aen();
        C06920_aF.glPopMatrix();
        GL11.glLineWidth((float)1.0f);
    }

    public void a(C02525_XI c02525_XI, C02525_XI c02525_XI2, C02797_aCO c02797_aCO) {
        float f2;
        float f3 = Math.min(c02525_XI.getX(), c02525_XI2.getX());
        float f4 = Math.min(c02525_XI.getY(), c02525_XI2.getY());
        float f5 = Math.min(c02525_XI.getZ(), c02525_XI2.getZ());
        float f6 = Math.max(c02525_XI.getX() + 1, c02525_XI2.getX() + 1);
        float f7 = Math.max(c02525_XI.getY() + 1, c02525_XI2.getY() + 1);
        float f8 = Math.max(c02525_XI.getZ() + 1, c02525_XI2.getZ() + 1);
        this.f(f3, f4, f5, f6, f7, f8, c02797_aCO);
        for (f2 = f3 + 1.0f; f2 < f6; f2 += 1.0f) {
            this.f(f2, f4, f5, f2, f7, f5, c02797_aCO);
            this.f(f2, f4, f8, f2, f7, f8, c02797_aCO);
            this.f(f2, f4, f5, f2, f4, f8, c02797_aCO);
            this.f(f2, f7, f5, f2, f7, f8, c02797_aCO);
        }
        for (f2 = f5 + 1.0f; f2 < f8; f2 += 1.0f) {
            this.f(f3, f4, f2, f3, f7, f2, c02797_aCO);
            this.f(f6, f4, f2, f6, f7, f2, c02797_aCO);
            this.f(f3, f4, f2, f6, f4, f2, c02797_aCO);
            this.f(f3, f7, f2, f6, f7, f2, c02797_aCO);
        }
        for (f2 = f4 + 1.0f; f2 < f7; f2 += 1.0f) {
            this.f(f3, f2, f5, f6, f2, f5, c02797_aCO);
            this.f(f3, f2, f8, f6, f2, f8, c02797_aCO);
            this.f(f3, f2, f5, f3, f2, f8, c02797_aCO);
            this.f(f6, f2, f5, f6, f2, f8, c02797_aCO);
        }
    }

    public void a(C02525_XI c02525_XI, C02797_aCO c02797_aCO) {
        this.f(c02525_XI.getX(), c02525_XI.getY(), c02525_XI.getZ(), c02525_XI.getX() + 1, c02525_XI.getY() + 1, c02525_XI.getZ() + 1, c02797_aCO);
    }

    public void f(float f2, float f3, float f4, float f5, float f6, float f7, C02797_aCO c02797_aCO) {
        this.f(f2, f5, f4, f7, f3, c02797_aCO);
        this.f(f2, f5, f4, f7, f6, c02797_aCO);
        this.g(f2, f3, f4, f5, f6, f7, c02797_aCO);
    }

    public void g(float f2, float f3, float f4, float f5, float f6, float f7, C02797_aCO c02797_aCO) {
        this.h(f2, f3, f4, f2, f6, f4, c02797_aCO);
        this.h(f2, f3, f7, f2, f6, f7, c02797_aCO);
        this.h(f5, f3, f4, f5, f6, f4, c02797_aCO);
        this.h(f5, f3, f7, f5, f6, f7, c02797_aCO);
    }

    public void f(float f2, float f3, float f4, float f5, float f6, C02797_aCO c02797_aCO) {
        this.h(f2, f6, f4, f3, f6, f4, c02797_aCO);
        this.h(f2, f6, f4, f2, f6, f5, c02797_aCO);
        this.h(f3, f6, f4, f3, f6, f5, c02797_aCO);
        this.h(f2, f6, f5, f3, f6, f5, c02797_aCO);
    }

    public void h(float f2, float f3, float f4, float f5, float f6, float f7, C02797_aCO c02797_aCO) {
        this.aqg.ed(f2);
        this.aqg.ed(f3);
        this.aqg.ed(f4);
        this.aqg.ed(f5);
        this.aqg.ed(f6);
        this.aqg.ed(f7);
        this.aqh += 2;
        this.R(c02797_aCO);
    }

    private void R(C02797_aCO c02797_aCO) {
        C06908_U c06908_U = c02797_aCO.Ay();
        this.cJE.ed((float)c06908_U.getRed() / 255.0f);
        this.cJE.ed((float)c06908_U.getGreen() / 255.0f);
        this.cJE.ed((float)c06908_U.getBlue() / 255.0f);
        this.cJE.ed((float)c06908_U.getAlpha() / 255.0f);
        this.cJE.ed((float)c06908_U.getRed() / 255.0f);
        this.cJE.ed((float)c06908_U.getGreen() / 255.0f);
        this.cJE.ed((float)c06908_U.getBlue() / 255.0f);
        this.cJE.ed((float)c06908_U.getAlpha() / 255.0f);
    }
}

