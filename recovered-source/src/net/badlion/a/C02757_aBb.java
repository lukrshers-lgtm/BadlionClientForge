/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Math
 *  org.joml.Matrix4f
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.util.ArrayDeque;
import java.util.Queue;
import net.badlion.a.C01964_Me;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02358_UA;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02373_UP;
import net.badlion.a.C02428_VR;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02492_Wc;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02682_aAF;
import net.badlion.a.C02685_aAI;
import net.badlion.a.C02686_aAJ;
import net.badlion.a.C02726_aAx;
import net.badlion.a.C02758_aBc;
import net.badlion.a.C02762_aBg;
import net.badlion.a.C02763_aBh;
import net.badlion.a.C03245_aKm;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.manager.buffer.C06412_c;
import net.badlion.clientcommon.manager.buffer.C06414_e;
import net.badlion.clientcommon.manager.buffer.C06417_h;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Math;
import org.joml.Matrix4f;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class C02757_aBb {
    private static final Logger LOGGER = LogManager.getLogger(C02757_aBb.class);
    private final Queue<C02762_aBg> cra = new ArrayDeque<C02762_aBg>();
    private C06412_c crb;
    private boolean crd;
    private C02055_OP awR;
    private int amQ;
    private int cre;
    private int crf;
    private int crg;
    private int crh;
    private int axY;
    private boolean lF = C03245_aKm.cKu;

    public C02757_aBb() {
        if (!this.lF) {
            LOGGER.error("User does not support glCopySubBufferData");
            return;
        }
        boolean bl = !SystemUtils.IS_OS_MAC_OSX || C05125_db.getInstance().fr().is1_17AndUp();
        this.crd = C05125_db.iW.aeD() && bl;
        this.awR = new C02055_OP(C02763_aBh.C(this.crd), C02763_aBh.D(this.crd), false, false);
        C06412_c c06412_c = this.crb = this.crd ? new C06412_c("skin-overlay", new N03672_a(null)) : new C06412_c("skin-overlay", false);
        if (this.awR.getProgram() == -1) {
            LOGGER.error("Quad Renderer Failed to create program");
            return;
        }
        if (this.crd) {
            GL20.glBindAttribLocation((int)this.awR.getProgram(), (int)0, (CharSequence)"position");
            GL20.glBindAttribLocation((int)this.awR.getProgram(), (int)1, (CharSequence)"color");
            GL20.glBindAttribLocation((int)this.awR.getProgram(), (int)2, (CharSequence)"normal");
        }
        this.awR.RF();
        this.awR.enable();
        this.amQ = GL20.glGetUniformLocation((int)this.awR.getProgram(), (CharSequence)"projectionMatrix");
        this.cre = GL20.glGetUniformLocation((int)this.awR.getProgram(), (CharSequence)"modelViewMatrix");
        this.crf = GL20.glGetUniformLocation((int)this.awR.getProgram(), (CharSequence)"lightCoords");
        this.crg = GL20.glGetUniformLocation((int)this.awR.getProgram(), (CharSequence)"lightDirection0");
        this.crh = GL20.glGetUniformLocation((int)this.awR.getProgram(), (CharSequence)"lightDirection1");
        this.axY = GL20.glGetUniformLocation((int)this.awR.getProgram(), (CharSequence)"colorModulator");
        this.awR.dp("fogStart");
        this.awR.dp("fogEnd");
        this.awR.dp("fogColor");
        if (!C05125_db.getInstance().fr().is1_17AndUp()) {
            this.awR.dp("fogDensity");
            this.awR.dp("fogType");
        }
        int n = GL20.glGetUniformLocation((int)this.awR.getProgram(), (CharSequence)"lightTexture");
        GL20.glUniform1i((int)n, (int)1);
        this.awR.disable();
        this.lF = true;
    }

    public void JM() {
        C02762_aBg c02762_aBg;
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.aea();
        C05125_db.iW.aej();
        C05125_db.iW.dM(true);
        C05125_db.iW.adZ();
        C05125_db.iW.aer();
        boolean bl = C05125_db.iW.adV();
        if (!bl) {
            C05125_db.iW.adW();
        }
        C05125_db.iW.aep();
        C05125_db.iW.aeo();
        C05125_db.iW.dh(33985);
        C06920_aF.bindLightmap();
        C05125_db.iW.dh(33984);
        this.awR.enable();
        Pair<Integer, Integer> pair = Pair.of(0, 0);
        if (this.crd) {
            this.crb.bind();
            if (C05125_db.getInstance().fr().is1_17AndUp()) {
                pair = C05125_db.jh.dc(this.crb.asJ / 4 * 6);
                GL15.glBindBuffer((int)34963, (int)pair.getA());
            }
        } else {
            GL15.glBindBuffer((int)34962, (int)this.crb.Mx());
            GL11.glEnableClientState((int)32884);
            GL11.glEnableClientState((int)32886);
            GL11.glEnableClientState((int)32885);
            GL11.glVertexPointer((int)3, (int)5126, (int)20, (long)0L);
            GL11.glColorPointer((int)4, (int)5121, (int)20, (long)12L);
            GL11.glNormalPointer((int)5120, (int)20, (long)16L);
        }
        C05125_db.jh.glUniformMatrix4(this.amQ, false, C06920_aF.getMatrixBuffer(5889));
        GL20.glUniform3f((int)this.crg, (float)C06920_aF.cGa.x, (float)C06920_aF.cGa.y, (float)C06920_aF.cGa.z);
        GL20.glUniform3f((int)this.crh, (float)C06920_aF.cGb.x, (float)C06920_aF.cGb.y, (float)C06920_aF.cGb.z);
        GL20.glUniform1f((int)this.awR.dq("fogStart"), (float)C05125_db.iW.aef());
        GL20.glUniform1f((int)this.awR.dq("fogEnd"), (float)C05125_db.iW.aeg());
        GL20.glUniform4f((int)this.awR.dq("fogColor"), (float)C02428_VR.adE(), (float)C02428_VR.adF(), (float)C02428_VR.adG(), (float)C02428_VR.adH());
        if (!C05125_db.getInstance().fr().is1_17AndUp()) {
            GL20.glUniform1f((int)this.awR.dq("fogDensity"), (float)C05125_db.iW.aeh());
            GL20.glUniform1i((int)this.awR.dq("fogType"), (int)(!C02428_VR.adD() ? 0 : C05125_db.iW.aee().ordinal()));
        }
        while ((c02762_aBg = this.cra.poll()) != null) {
            C06920_aF.glPushMatrix(!this.crd);
            C06920_aF.multMatrix(c02762_aBg.bpI(), !this.crd);
            C06920_aF.matrixToBuffer(5888);
            C05125_db.jh.glUniformMatrix4(this.cre, false, C06920_aF.getMatrixBuffer(5888));
            GL20.glUniform2f((int)this.crf, (float)(c02762_aBg.bpH() & 0xFF), (float)(c02762_aBg.bpH() >> 16 & 0xFF));
            if (c02762_aBg.Rc().YH() > 0 || c02762_aBg.Rc().Ys() > 0) {
                C06908_U c06908_U = C05125_db.getInstance().getWrapper().getActiveModProfile().getHitColor().beT();
                GL20.glUniform4f((int)this.axY, (float)((float)c06908_U.getRed() / 255.0f), (float)((float)c06908_U.getGreen() / 255.0f), (float)((float)c06908_U.getBlue() / 255.0f), (float)((float)c06908_U.getAlpha() / 255.0f));
            } else {
                GL20.glUniform4f((int)this.axY, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f);
            }
            for (C02682_aAF c02682_aAF : C02682_aAF.types()) {
                C02686_aAJ c02686_aAJ = c02762_aBg.bpG().b(c02682_aAF);
                C06414_e c06414_e = c02686_aAJ.bpA();
                if (c06414_e == null) continue;
                C06417_h c06417_h = c06414_e.asU;
                if (C05125_db.getInstance().fr().is1_17AndUp()) {
                    int n = C01964_Me.bH(pair.getB());
                    int n2 = c06417_h.start / 20 * 6 / 4 * n;
                    int n3 = c06417_h.length / 20 * 6 / 4;
                    GL11.glDrawElements((int)4, (int)n3, (int)pair.getB(), (long)n2);
                    continue;
                }
                GL11.glDrawArrays((int)7, (int)(c06417_h.start / 20), (int)(c06417_h.length / 20));
            }
            C06920_aF.glPopMatrix(!this.crd);
        }
        if (this.crd) {
            this.crb.My();
            if (C05125_db.getInstance().fr().is1_17AndUp()) {
                GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
            }
        } else {
            GL11.glDisableClientState((int)32884);
            GL11.glDisableClientState((int)32886);
            GL11.glDisableClientState((int)32885);
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        }
        this.awR.disable();
        if (!bl) {
            C05125_db.iW.adX();
        }
        C05125_db.iW.aen();
        C05125_db.iW.dh(33985);
        C05125_db.iW.cw(0);
        C05125_db.iW.dh(33984);
    }

    public boolean isSupported() {
        return this.lF && !C02470_WG.aig();
    }

    public void bpE() {
        if (!this.lF) {
            return;
        }
        this.cra.clear();
        this.crb.reset();
    }

    public void a(C02762_aBg c02762_aBg) {
        C02685_aAI c02685_aAI = c02762_aBg.bpG();
        if (c02685_aAI == null || !c02685_aAI.isCompleted()) {
            return;
        }
        this.b(c02762_aBg);
        this.cra.add(c02762_aBg);
        c02685_aAI.a(this.crb);
    }

    private void b(C02762_aBg c02762_aBg) {
        float f2;
        float f3;
        Object object;
        float f4;
        boolean bl;
        float f5 = C05125_db.minecraft.Vt() || C05125_db.getInstance().fC().ayw() && C05125_db.getInstance().fC().ayu().isPaused() ? C05125_db.minecraft.VU() : C05125_db.minecraft.US().akf();
        C02366_UI c02366_UI = c02762_aBg.Rc();
        C02726_aAx c02726_aAx = c02762_aBg.bpj();
        float f6 = 0.0625f;
        Matrix4f matrix4f = c02762_aBg.bpI();
        matrix4f.identity();
        float f7 = (float)C05125_db.minecraft.getRenderManager().act();
        float f8 = (float)C05125_db.minecraft.getRenderManager().acu();
        float f9 = (float)C05125_db.minecraft.getRenderManager().acv();
        float f10 = (float)(c02366_UI.WH() + (c02366_UI.lO() - c02366_UI.WH()) * (double)f5);
        float f11 = (float)(c02366_UI.WI() + (c02366_UI.lP() - c02366_UI.WI()) * (double)f5);
        float f12 = (float)(c02366_UI.WJ() + (c02366_UI.lQ() - c02366_UI.WJ()) * (double)f5);
        matrix4f.translate(f10 - f7, f11 - f8, f12 - f9);
        boolean bl2 = bl = C05125_db.minecraft.UQ() != c02366_UI;
        if ((C05125_db.getInstance().fr().is1_12AndUp() || bl) && c02366_UI.lL()) {
            f4 = -0.125f;
            matrix4f.translate(0.0f, f4, 0.0f);
        }
        f4 = C02524_XH.y(f5, c02366_UI.Yr(), c02366_UI.Yq());
        float f13 = C02524_XH.y(f5, c02366_UI.YC(), c02366_UI.YD());
        if (c02366_UI.XQ() && (object = c02366_UI.Xi()) != null && object.WE()) {
            f4 = C02524_XH.y(f5, ((C02373_UP)object).Yr(), ((C02373_UP)object).Yq());
            f3 = f13 - f4;
            f2 = C02524_XH.cz(f3);
            if (f2 < -85.0f) {
                f2 = -85.0f;
            }
            if (f2 >= 85.0f) {
                f2 = 85.0f;
            }
            f4 = f13 - f2;
            if (f2 * f2 > 2500.0f) {
                f4 += f2 * 0.2f;
            }
        }
        if (c02366_UI.YE() && c02366_UI.Yy() && !C05125_db.getInstance().fr().is1_19AndUp()) {
            matrix4f.translate(c02366_UI.YI(), c02366_UI.YJ(), c02366_UI.YK());
        }
        if (c02366_UI.Yy() && C05125_db.getInstance().fr().is1_17AndUp() && (object = c02366_UI.Yz()) != null) {
            f3 = c02366_UI.YA() - 0.1f;
            matrix4f.translate((float)(-((C02358_UA)((Object)object)).getStepX()) * f3, 0.0f, (float)(-((C02358_UA)((Object)object)).getStepZ()) * f3);
        }
        if (c02366_UI.YB()) {
            f4 += (float)(C02524_XH.cos((double)c02366_UI.Xd() * 3.25) * java.lang.Math.PI * (double)0.4f);
        }
        if (C05125_db.getInstance().fr().is1_16AndUp()) {
            if (!c02366_UI.Yy()) {
                matrix4f.rotate(Math.toRadians((float)(180.0f - f4)), 0.0f, 1.0f, 0.0f);
            }
        } else if (c02366_UI.YE() && c02366_UI.Yy()) {
            object = c02366_UI.Yz();
            matrix4f.rotate(Math.toRadians((float)C02358_UA.sleepDirectionToRotation((C02358_UA)((Object)object))), 0.0f, 1.0f, 0.0f);
            matrix4f.rotate(Math.toRadians((float)90.0f), 0.0f, 0.0f, 1.0f);
            matrix4f.rotate(Math.toRadians((float)270.0f), 0.0f, 1.0f, 0.0f);
        } else {
            matrix4f.rotate(Math.toRadians((float)(180.0f - f4)), 0.0f, 1.0f, 0.0f);
        }
        if (c02366_UI.Ys() > 0) {
            float f14 = ((float)c02366_UI.Ys() + f5 - 1.0f) / 20.0f * 1.6f;
            if ((f14 = Math.sqrt((float)f14)) > 1.0f) {
                f14 = 1.0f;
            }
            matrix4f.rotate(Math.toRadians((float)(f14 * 90.0f)), 0.0f, 0.0f, 1.0f);
        } else if (c02366_UI.Yx()) {
            matrix4f.rotateX(Math.toRadians((float)(-90.0f - c02366_UI.WL())));
            matrix4f.rotateY(Math.toRadians((float)(((float)c02366_UI.Xd() + f5) * -75.0f)));
        } else if (c02366_UI.Yy() && C05125_db.getInstance().fr().is1_16AndUp()) {
            object = c02366_UI.Yz();
            f3 = object != null ? C02358_UA.sleepDirectionToRotation((C02358_UA)((Object)object)) : f4;
            matrix4f.rotateY(Math.toRadians((float)f3));
            matrix4f.rotateZ(Math.toRadians((float)c02366_UI.ca(f5)));
            matrix4f.rotateY(Math.toRadians((float)270.0f));
        }
        float f15 = c02366_UI.bZ(f5);
        if (c02366_UI.Yu()) {
            f3 = c02366_UI.Yv() + f5;
            f2 = Math.clamp((float)0.0f, (float)1.0f, (float)(f3 * f3 / 100.0f));
            if (!c02366_UI.Yx()) {
                matrix4f.rotateX(Math.toRadians((float)(f2 * (-90.0f - c02366_UI.WL()))));
            }
            Vector3dc vector3dc = c02366_UI.bY(f5);
            Vector3dc vector3dc2 = c02366_UI.Yt();
            double d2 = C02757_aBb.k(vector3dc2);
            double d3 = C02757_aBb.k(vector3dc);
            if (d2 > 0.0 && d3 > 0.0) {
                double d4 = (vector3dc2.x() * vector3dc.x() + vector3dc2.z() * vector3dc.z()) / Math.sqrt((double)(d2 * d3));
                double d5 = vector3dc2.x() * vector3dc.z() - vector3dc2.z() * vector3dc.x();
                matrix4f.rotateY((float)(C02524_XH.signum(d5) * Math.acos((double)Math.max((double)-1.0, (double)Math.min((double)1.0, (double)d4)))));
            }
        } else if (f15 > 0.0f) {
            f3 = c02366_UI.Xk() ? -90.0f - c02366_UI.WL() : -90.0f;
            f2 = C02524_XH.e(f15, 0.0f, f3);
            matrix4f.rotateX(Math.toRadians((float)f2));
            if (c02366_UI.Yw()) {
                matrix4f.translate(0.0f, -1.0f, 0.3f);
            }
        }
        matrix4f.scale(-1.0f, -1.0f, 1.0f);
        matrix4f.scale(0.9375f, 0.9375f, 0.9375f);
        if (C04083_ait.s(c02366_UI)) {
            f3 = C04083_ait.t(c02366_UI);
            matrix4f.scale(f3);
        }
        f3 = -1.5078125f;
        if (C05125_db.getInstance().fr().is1_15AndUp()) {
            f3 = -1.501f;
        }
        matrix4f.translate(0.0f, f3, 0.0f);
        if (!C05125_db.getInstance().fr().is1_15AndUp() && c02366_UI.lL()) {
            matrix4f.translate(0.0f, 0.2f, 0.0f);
        }
        C02492_Wc c02492_Wc = c02366_UI.Wz().a(c02726_aAx.bpt());
        float f16 = c02492_Wc.afa();
        float f17 = c02492_Wc.afb();
        float f18 = c02492_Wc.afc();
        float f19 = c02492_Wc.aeX();
        float f20 = c02492_Wc.aeY();
        float f21 = c02492_Wc.aeZ();
        matrix4f.translate(f16 * f6, f17 * f6, f18 * f6);
        if (f21 != 0.0f) {
            matrix4f.rotate(f21, 0.0f, 0.0f, 1.0f);
        }
        if (f20 != 0.0f) {
            matrix4f.rotate(f20, 0.0f, 1.0f, 0.0f);
        }
        if (f19 != 0.0f) {
            matrix4f.rotate(f19, 1.0f, 0.0f, 0.0f);
        }
        matrix4f.scale(f6);
        matrix4f.translate(c02726_aAx.bpp(), c02726_aAx.bpq(), c02726_aAx.bpr());
        matrix4f.scale(c02726_aAx.bim(), c02726_aAx.bin(), c02726_aAx.bps());
    }

    private static double k(Vector3dc vector3dc) {
        return vector3dc.x() * vector3dc.x() + vector3dc.z() * vector3dc.z();
    }

    private static class N03672_a
    implements Runnable {
        private N03672_a() {
        }

        @Override
        public void run() {
            GL20.glEnableVertexAttribArray((int)0);
            GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)20, (long)0L);
            GL20.glEnableVertexAttribArray((int)1);
            GL20.glVertexAttribPointer((int)1, (int)4, (int)5121, (boolean)true, (int)20, (long)12L);
            GL20.glEnableVertexAttribArray((int)2);
            GL20.glVertexAttribPointer((int)2, (int)4, (int)5120, (boolean)true, (int)20, (long)16L);
        }

        /* synthetic */ N03672_a(C02758_aBc c02758_aBc) {
            this();
        }
    }
}

