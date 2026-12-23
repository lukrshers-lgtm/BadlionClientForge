/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Matrix4f
 *  org.joml.Vector2i
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.opengl.GL31
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.badlion.a.C01988_NB;
import net.badlion.a.C01992_NF;
import net.badlion.a.C02034_Nv;
import net.badlion.a.C02035_Nw;
import net.badlion.a.C02036_Nx;
import net.badlion.a.C02038_Nz;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02428_VR;
import net.badlion.a.C02433_VW;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02795_aCM;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02897_aEI;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03906_afb;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06398_f;
import net.badlion.clientcommon.mods.render.C06634_aL;
import net.badlion.clientcommon.mods.render.C06792_dg;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06925_aK;
import net.badlion.clientcommon.util.C07000_bg;
import net.badlion.clientcommon.util.C07056_h;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import org.joml.Vector2i;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class C02037_Ny {
    private static final Logger LOGGER = LogManager.getLogger(C02037_Ny.class);
    public static float aAY = 0.0f;
    private final List<C02034_Nv> aqj = new ArrayList<C02034_Nv>();
    private boolean aAZ;
    private boolean aql = false;
    public final C02036_Nx aBa = new C02036_Nx();
    private int amM;
    private final C07000_bg aBb = new C07000_bg(34962, 35048);
    private final C07000_bg aBc = new C07000_bg(34962, 35048);
    private C06925_aK aqg;
    private C06925_aK aBd;
    private int aqh;
    private int aBe;
    private int aBf;
    private int aBg;
    private int aBh;
    private int aBi;
    private int aBj;
    private int aBk;
    private int atT;
    private int auf;
    private int aBl;
    private int aBm;
    private static final Matrix4f aBn = new Matrix4f();
    private final FloatBuffer aBo = C02037_Ny.createDirectFloatBuffer(16);
    private final C02055_OP dS;
    private boolean Za = false;
    Vector2i aBp;
    List<C01988_NB.N02826_c> aBq = new ArrayList<C01988_NB.N02826_c>();
    List<C01988_NB.N02825_b> aBr = new ArrayList<C01988_NB.N02825_b>();
    List<C02035_Nw> aBs = new ArrayList<C02035_Nw>();
    private int aBt = -1;

    public C02037_Ny() {
        if (!C05125_db.iW.aeD()) {
            this.dS = null;
            return;
        }
        this.dS = new C02055_OP(C02038_Nz.getVertexShader(), C02038_Nz.getFragmentShader(), false, false, false);
        if (this.dS.getProgram() == -1) {
            return;
        }
        this.aqh = 0;
        this.aqg = new C06925_aK();
        this.aqg.flip();
        this.aBd = new C06925_aK();
        this.aBd.flip();
        this.amM = GL30.glGenVertexArrays();
        GL30.glBindVertexArray((int)this.amM);
        this.aBb.aWE();
        GL20.glEnableVertexAttribArray((int)0);
        GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)28, (long)0L);
        GL20.glEnableVertexAttribArray((int)1);
        GL30.glVertexAttribIPointer((int)1, (int)1, (int)5125, (int)28, (long)12L);
        GL20.glEnableVertexAttribArray((int)2);
        GL20.glVertexAttribPointer((int)2, (int)2, (int)5126, (boolean)false, (int)28, (long)16L);
        GL20.glEnableVertexAttribArray((int)3);
        GL20.glVertexAttribPointer((int)3, (int)4, (int)5121, (boolean)true, (int)28, (long)24L);
        this.aBt = GL11.glGenTextures();
        GL11.glBindTexture((int)35882, (int)this.aBt);
        GL15.glBindBuffer((int)34962, (int)this.aBc.byL());
        GL31.glTexBuffer((int)35882, (int)34836, (int)this.aBc.byL());
        GL11.glBindTexture((int)35882, (int)0);
        int n = this.dS.getProgram();
        GL20.glBindAttribLocation((int)n, (int)0, (CharSequence)"position");
        GL20.glBindAttribLocation((int)n, (int)1, (CharSequence)"flags");
        GL20.glBindAttribLocation((int)n, (int)2, (CharSequence)"texCoord");
        GL20.glBindAttribLocation((int)n, (int)3, (CharSequence)"vertexColor");
        this.dS.RF();
        this.dS.enable();
        this.aBe = GL20.glGetUniformLocation((int)n, (CharSequence)"projectionMatrix");
        this.aBf = GL20.glGetUniformLocation((int)n, (CharSequence)"modelViewMatrix");
        this.aBg = GL20.glGetUniformLocation((int)n, (CharSequence)"playerRotation");
        this.aBh = GL20.glGetUniformLocation((int)n, (CharSequence)"alphaMod");
        this.aBi = GL20.glGetUniformLocation((int)n, (CharSequence)"time");
        this.aBj = GL20.glGetUniformLocation((int)n, (CharSequence)"fogStart");
        this.aBk = GL20.glGetUniformLocation((int)n, (CharSequence)"fogEnd");
        this.atT = GL20.glGetUniformLocation((int)n, (CharSequence)"fogColor");
        if (!C05125_db.getInstance().fr().is1_17AndUp()) {
            this.auf = GL20.glGetUniformLocation((int)n, (CharSequence)"fogType");
            this.aBl = GL20.glGetUniformLocation((int)n, (CharSequence)"fogDensity");
        } else {
            this.aBm = GL20.glGetUniformLocation((int)n, (CharSequence)"doFog");
        }
        int n2 = GL20.glGetUniformLocation((int)n, (CharSequence)"ourTexture");
        int n3 = GL20.glGetUniformLocation((int)n, (CharSequence)"icons");
        int n4 = GL20.glGetUniformLocation((int)n, (CharSequence)"lightMapTexture");
        int n5 = GL20.glGetUniformLocation((int)n, (CharSequence)"offsetsTexture");
        GL20.glUniform1i((int)n2, (int)0);
        GL20.glUniform1i((int)n4, (int)1);
        GL20.glUniform1i((int)n3, (int)2);
        GL20.glUniform1i((int)n5, (int)3);
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        this.aBb.restore();
        this.dS.disable();
    }

    public void a(UUID uUID, C02034_Nv c02034_Nv, C02555_Xm c02555_Xm, double d2, double d3, double d4, boolean bl) {
        boolean bl2 = C07056_h.cCy;
        C07056_h.cCy = true;
        this.a(uUID, c02034_Nv, c02555_Xm, d2, d3, d4, bl, C05125_db.minecraft.UP().g(c02555_Xm));
        C07056_h.cCy = bl2;
    }

    public void a(UUID uUID, C02034_Nv c02034_Nv, C02555_Xm c02555_Xm, double d2, double d3, double d4, int n, boolean bl) {
        boolean bl2 = C07056_h.cCy;
        C07056_h.cCy = true;
        this.a(uUID, c02034_Nv, c02555_Xm, d2, d3, d4, bl, C05125_db.minecraft.UP().g(c02555_Xm), n);
        C07056_h.cCy = bl2;
    }

    public void a(UUID uUID, C02034_Nv c02034_Nv, C02555_Xm c02555_Xm, double d2, double d3, double d4, int n, boolean bl, boolean bl2) {
        boolean bl3 = C07056_h.cCy;
        C07056_h.cCy = true;
        this.a(uUID, c02034_Nv, c02555_Xm, d2, d3, d4, bl, C05125_db.minecraft.UP().g(c02555_Xm), n, bl2, bl);
        C07056_h.cCy = bl3;
    }

    public void a(UUID uUID, C02034_Nv c02034_Nv, C02555_Xm c02555_Xm, double d2, double d3, double d4, boolean bl, int n) {
        this.a(uUID, c02034_Nv, c02555_Xm, d2, d3, d4, bl, n, 0x20FFFFFF);
    }

    public void a(UUID uUID, C02034_Nv c02034_Nv, C02555_Xm c02555_Xm, double d2, double d3, double d4, boolean bl, int n, boolean bl2) {
        this.a(uUID, c02034_Nv, c02555_Xm, d2, d3, d4, bl, n, 0x20FFFFFF, bl2);
    }

    public void a(UUID uUID, C02034_Nv c02034_Nv, C02555_Xm c02555_Xm, double d2, double d3, double d4, boolean bl, int n, int n2) {
        this.a(uUID, c02034_Nv, c02555_Xm, d2, d3, d4, bl, n, n2, false, false);
    }

    public void a(UUID uUID, C02034_Nv c02034_Nv, C02555_Xm c02555_Xm, double d2, double d3, double d4, boolean bl, int n, int n2, boolean bl2) {
        this.a(uUID, c02034_Nv, c02555_Xm, d2, d3, d4, bl, n, n2, false, bl2);
    }

    public void a(UUID uUID, C02034_Nv c02034_Nv, C02555_Xm c02555_Xm, double d2, double d3, double d4, boolean bl, int n, int n2, boolean bl2, boolean bl3) {
        int n3 = C06920_aF.cGe.y << 16 | C06920_aF.cGe.x;
        this.a(uUID, c02034_Nv, c02555_Xm, d2, d3, d4, bl, n, n2, bl2, bl3, n3);
    }

    public void a(UUID uUID, C02034_Nv c02034_Nv, C02555_Xm c02555_Xm, double d2, double d3, double d4, boolean bl, int n, int n2, boolean bl2, boolean bl3, int n3) {
        int n4;
        boolean bl4;
        boolean bl5;
        int n5;
        if (C05125_db.jA != null && C05125_db.jA.ei()) {
            return;
        }
        C06634_aL c06634_aL = C05125_db.getInstance().getWrapper().getActiveModProfile().getFullbright();
        if (c06634_aL.useFullbright()) {
            n3 = 0xF000F0;
        }
        this.aqj.add(c02034_Nv);
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        d2 += c02460_Vx.act();
        d3 += c02460_Vx.acu();
        d4 += c02460_Vx.acv();
        d3 += (double)aAY;
        C01988_NB c01988_NB = (C01988_NB)c02034_Nv.cIF;
        int n6 = C05125_db.minecraft.US().ake();
        C03906_afb c03906_afb = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        C02797_aCO c02797_aCO = c03906_afb.Ic();
        boolean bl6 = c03906_afb.awI();
        if (C06792_dg.ceQ && C06792_dg.bgv().bgu().isFalse()) {
            n5 = 0;
            bl5 = false;
        } else if (c03906_afb.isEnabled()) {
            if (c02797_aCO.isEnabled()) {
                n5 = c02797_aCO.brd();
                bl5 = c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA;
            } else {
                n5 = 0;
                bl5 = false;
            }
        } else {
            n5 = 0x3F000000;
            bl5 = false;
        }
        C03906_afb c03906_afb2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        boolean bl7 = bl4 = c03906_afb2.isEnabled() && c03906_afb2.awK().isEnabled() && bl && uUID.equals(C03906_afb.awV());
        if (bl4 && !c02555_Xm.ajq().contains(C02489_WZ.stripColorCodesIncludingInvalid(C03906_afb.getSelfName()))) {
            bl4 = false;
        }
        if (c01988_NB == null) {
            c01988_NB = new C01988_NB(c02555_Xm, 0, 0, n, n2, bl6, bl2, d2, d3, d4, n6, bl ? this.k(uUID) : null, n5, bl5, C02897_aEI.b(uUID, bl3), n3, bl4);
            c02034_Nv.cIF = c01988_NB;
        } else {
            n4 = c01988_NB.a(c02555_Xm, 0, 0, n, n2, false, bl6, bl2, d2, d3, d4, n6, bl ? this.k(uUID) : null, n5, bl5, C02897_aEI.b(uUID, bl3), n3, bl4);
            if (n4 != 0) {
                this.aql = true;
            }
        }
        if (c01988_NB.QF() != null && !c01988_NB.QF().isEmpty()) {
            this.aBq.addAll(c01988_NB.QF());
        }
        if (c01988_NB.QG() != null && !c01988_NB.QG().isEmpty()) {
            this.aBr.addAll(c01988_NB.QG());
        }
        if (c01988_NB.aBC != null) {
            this.aBs.add(c01988_NB.aBC);
        }
        if ((n4 = C06398_f.yi()) - 1 != c01988_NB.aBN) {
            this.aql = true;
        }
        c01988_NB.aBN = n4;
    }

    public C02795_aCM k(UUID uUID) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags().awQ()) {
            return null;
        }
        List<C02804_aCV> list = C05125_db.getInstance().eY().a(uUID, C03374_aNI.INSIDER_NAMETAG_BORDER);
        if (list != null && !list.isEmpty()) {
            return list.get(0).brA();
        }
        return null;
    }

    public void render() {
        Object object;
        if (this.dS == null || this.dS.getProgram() == -1 || this.aqj.isEmpty() && !this.aAZ) {
            return;
        }
        if (this.aql || this.aAZ || this.Qw()) {
            this.Qv();
            this.gt();
            this.aql = false;
        }
        this.aAZ = false;
        this.dS.enable();
        this.updateUniforms();
        C05125_db.minecraft.UP().abZ();
        C05125_db.iW.dh(33987);
        C05125_db.iW.aen();
        GL11.glBindTexture((int)35882, (int)this.aBt);
        C05125_db.iW.dh(33986);
        C05125_db.iW.aen();
        GL11.glBindTexture((int)35866, (int)this.aBa.Qs());
        C05125_db.iW.dh(33985);
        C05125_db.iW.aen();
        C06920_aF.bindLightmap();
        C05125_db.iW.dh(33984);
        GL30.glBindVertexArray((int)this.amM);
        C05125_db.iW.aen();
        C05125_db.iW.dM(false);
        C05125_db.iW.adY();
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.dg(7425);
        C05125_db.iW.i(516, 0.0f);
        GL20.glUniform1f((int)this.aBh, (float)0.125f);
        if (C05125_db.getInstance().fr().is1_17AndUp()) {
            GL20.glUniform1i((int)this.aBm, (int)0);
            int n = this.aqh / 4 * 6;
            object = C05125_db.jh.dc(n);
            GL15.glBindBuffer((int)34963, (int)((Pair)object).getA());
            GL11.glDrawElements((int)4, (int)n, (int)((Pair)object).getB(), (long)0L);
            GL20.glUniform1i((int)this.aBm, (int)1);
            C05125_db.iW.adZ();
            C05125_db.iW.dM(true);
            GL20.glUniform1f((int)this.aBh, (float)1.0f);
            GL11.glDrawElements((int)4, (int)n, (int)((Pair)object).getB(), (long)0L);
        } else {
            GL11.glDrawArrays((int)7, (int)0, (int)this.aqh);
            C05125_db.iW.adZ();
            C05125_db.iW.dM(true);
            GL20.glUniform1f((int)this.aBh, (float)1.0f);
            GL11.glDrawArrays((int)7, (int)0, (int)this.aqh);
        }
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        this.dS.disable();
        GL20.glUseProgram((int)C05125_db.iW.aeM());
        this.aAZ = !this.aqj.isEmpty();
        this.aqj.clear();
        C05125_db.iW.i(516, 0.1f);
        C05125_db.iW.dh(33987);
        C05125_db.iW.aeo();
        GL11.glBindTexture((int)35882, (int)0);
        C05125_db.iW.dh(33986);
        C05125_db.iW.aeo();
        C05125_db.iW.dh(33984);
        if (C05125_db.getInstance().fr().is1_16()) {
            C06920_aF.matrixToBuffer(5888);
            C05125_db.iW.c(C06920_aF.getMatrixBuffer(5888));
        }
        List<C01988_NB.N02826_c> list = this.aBq;
        list.forEach(C01988_NB.N02826_c::render);
        list.clear();
        object = this.aBr;
        object.forEach(C01988_NB.N02825_b::render);
        object.clear();
        List<C02035_Nw> list2 = this.aBs;
        list2.forEach(C02035_Nw::render);
        list2.clear();
        if (C05125_db.getInstance().fr().is1_16()) {
            C05125_db.iW.aes();
        }
        C05125_db.iW.dh(33985);
        C05125_db.iW.aeo();
        C05125_db.iW.dh(33984);
    }

    private void Qt() {
        if (!C05125_db.minecraft.getGameSettings().agv() || C05125_db.iX == null) {
            return;
        }
        C02433_VW c02433_VW = C05125_db.iX.afd();
        if (c02433_VW != null) {
            C02433_VW c02433_VW2 = C05125_db.minecraft.Vw();
            C05125_db.iX.a(c02433_VW, c02433_VW2);
        }
    }

    private void gt() {
        if (this.aBp == null) {
            this.Qv();
        }
        this.aqg.clear();
        this.aqh = 0;
        this.aBd.clear();
        int n = 0;
        float[] fArray = new float[32];
        int n2 = 0;
        for (C02034_Nv c02034_Nv : this.aqj) {
            C01988_NB c01988_NB = (C01988_NB)c02034_Nv.cIF;
            C01992_NF c01992_NF = c01988_NB.QD();
            fArray[n2] = (float)(c01992_NF.getX() - (double)(this.aBp.x * 16));
            fArray[n2 + 1] = (float)c01992_NF.getY();
            fArray[n2 + 2] = (float)(c01992_NF.lg() - (double)(this.aBp.y * 16));
            fArray[n2 + 3] = C06910_W.ip(c01988_NB.QB());
            if ((n2 += 4) == 32) {
                this.aBd.d(fArray);
                n2 = 0;
            }
            this.aqg.d(c01988_NB.getData(n));
            this.aqh += c01988_NB.NC() * 4;
            ++n;
        }
        if (n2 != 0) {
            this.aBd.a(fArray, 0, n2);
        }
        this.aBd.flip();
        this.aqg.flip();
        this.aBb.d(this.aqg.bBA());
        this.aBc.d(this.aBd.bBA());
        this.aBb.restore();
    }

    public static ByteBuffer cl(int n) {
        return ByteBuffer.allocateDirect(n).order(ByteOrder.nativeOrder());
    }

    public static FloatBuffer createDirectFloatBuffer(int n) {
        return C02037_Ny.cl(n << 2).asFloatBuffer();
    }

    private void updateUniforms() {
        C06920_aF.matrixToBuffer(5889);
        C05125_db.jh.glUniformMatrix4(this.aBe, false, C06920_aF.getMatrixBuffer(5889));
        C06920_aF.matrixToBuffer(5888);
        C05125_db.jh.glUniformMatrix4(this.aBf, false, C06920_aF.getMatrixBuffer(5888));
        float f2 = (float)Math.toRadians(-C05125_db.minecraft.getRenderManager().acz());
        float f3 = (float)Math.toRadians(C05125_db.minecraft.getRenderManager().getPlayerViewX());
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        double d2 = (double)(this.aBp.x * 16) - c02460_Vx.act();
        double d3 = -c02460_Vx.acu();
        double d4 = (double)(this.aBp.y * 16) - c02460_Vx.acv();
        aBn.identity();
        aBn.translate((float)d2, (float)d3, (float)d4);
        aBn.rotate(f2, 0.0f, 1.0f, 0.0f);
        aBn.rotate(f3, 1.0f, 0.0f, 0.0f);
        this.aBo.position(0);
        C05125_db.jh.glUniformMatrix4(this.aBg, false, aBn.get(this.aBo));
        GL20.glUniform1f((int)this.aBi, (float)((float)(System.currentTimeMillis() % 1000L) / 1000.0f));
        GL20.glUniform4f((int)this.atT, (float)C02428_VR.adE(), (float)C02428_VR.adF(), (float)C02428_VR.adG(), (float)C02428_VR.adH());
        GL20.glUniform1f((int)this.aBj, (float)C05125_db.iW.aef());
        GL20.glUniform1f((int)this.aBk, (float)C05125_db.iW.aeg());
        if (!C05125_db.getInstance().fr().is1_17AndUp()) {
            GL20.glUniform1i((int)this.auf, (int)(!C02428_VR.adD() ? 0 : C05125_db.iW.aee().ordinal()));
            GL20.glUniform1f((int)this.aBl, (float)C05125_db.iW.aeh());
        } else {
            GL20.glUniform1i((int)this.aBm, (int)1);
        }
    }

    public boolean a(C02034_Nv c02034_Nv) {
        if (this.dS == null) {
            return false;
        }
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        return !this.Za && this.dS.getProgram() != -1 && c02608_Ym.getBetterframesConfig().getFpsBoost().booleanValue() && !c02608_Ym.getNameTags().isBadlionFont() && !c02608_Ym.getNameTags().awR() && C05125_db.minecraft.UQ() != null && !C05125_db.minecraft.UQ().a(C05125_db.minecraft.Vf().acq()) && C05125_db.iW.aev() && C05125_db.iW.aeB() && !C02470_WG.aig() && C05125_db.minecraft.UP().ace();
    }

    public boolean Qu() {
        return this.Za;
    }

    public void do(boolean bl) {
        this.Za = bl;
    }

    public void Qv() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null) {
            int n = Math.max(16, C05125_db.minecraft.getGameSettings().agr()) * 16 * 2;
            int n2 = c02374_UQ.Zl() - n;
            int n3 = c02374_UQ.Zm() - n;
            this.aBp = new Vector2i(n2, n3);
        }
    }

    public boolean Qw() {
        if (this.aBp == null) {
            return true;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        int n = Math.max(16, C05125_db.minecraft.getGameSettings().agr()) * 16;
        int n2 = Math.abs(c02374_UQ.Zl() - this.aBp.x);
        int n3 = Math.abs(c02374_UQ.Zm() - this.aBp.y);
        return n2 < n || n3 < n;
    }

    public C02036_Nx Qx() {
        return this.aBa;
    }
}

