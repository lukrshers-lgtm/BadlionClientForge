/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Vector4f
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.opengl.GL31
 *  org.lwjgl.opengl.GL33
 *  org.lwjgl.opengl.GL42
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01936_MC;
import net.badlion.a.C01937_MD;
import net.badlion.a.C01981_Mv;
import net.badlion.a.C01982_Mw;
import net.badlion.a.C01984_My;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02428_VR;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02478_WO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.manager.buffer.C06412_c;
import net.badlion.clientcommon.manager.buffer.C06414_e;
import net.badlion.clientcommon.manager.buffer.C06417_h;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07002_bi;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;
import org.lwjgl.opengl.GL33;
import org.lwjgl.opengl.GL42;

public final class ModelBatchRenderer {
    private static final Logger LOGGER = LogManager.getLogger(ModelBatchRenderer.class);
    private static final Matrix4f awL = new Matrix4f();
    private static final ModelBatchRenderer awM = new ModelBatchRenderer();
    private final ByteBuffer awN = BufferUtils.createByteBuffer((int)576);
    private C06412_c awO;
    private int asp;
    private int asn;
    private final Map<Class<?>, Map<String, N02818_b>> awP = new IdentityHashMap();
    private final Map<Integer, N02818_b> awQ = new HashMap<Integer, N02818_b>();
    private C02055_OP awR;
    private int id = 0;
    private Matrix4f aoU = awL;
    private boolean awS;
    public static String awT;
    public final Matrix4f awU = new Matrix4f();
    private boolean lF = true;
    public double awV = 0.0;
    public double awW = 0.0;
    public double awX = 0.0;
    private C01937_MD awY;
    private C01982_Mw awZ;
    private final boolean axa;

    public ModelBatchRenderer() {
        String string = GL11.glGetString((int)7937);
        boolean bl = this.axa = Objects.equals(string, "Intel(R) HD Graphics 4000") || Objects.equals(string, "Intel HD Graphics 4000 OpenGL Engine");
        if (!C05125_db.iW.aeG() || !C05125_db.getInstance().fr().is1_8() || this.axa) {
            this.lF = false;
            return;
        }
        this.awO = new C06412_c("entity-batch-manager", new N02817_a());
        this.awO.bind();
        this.asp = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.asp);
        int n = 24;
        GL20.glEnableVertexAttribArray((int)3);
        GL30.glVertexAttribIPointer((int)3, (int)1, (int)5124, (int)n, (long)0L);
        GL33.glVertexAttribDivisor((int)3, (int)1);
        GL20.glEnableVertexAttribArray((int)4);
        GL20.glVertexAttribPointer((int)4, (int)4, (int)5121, (boolean)false, (int)n, (long)4L);
        GL33.glVertexAttribDivisor((int)4, (int)1);
        GL20.glEnableVertexAttribArray((int)5);
        GL20.glVertexAttribPointer((int)5, (int)1, (int)5126, (boolean)false, (int)n, (long)8L);
        GL33.glVertexAttribDivisor((int)5, (int)1);
        GL20.glEnableVertexAttribArray((int)6);
        GL20.glVertexAttribPointer((int)6, (int)4, (int)5121, (boolean)true, (int)n, (long)12L);
        GL33.glVertexAttribDivisor((int)6, (int)1);
        GL20.glEnableVertexAttribArray((int)7);
        GL20.glVertexAttribPointer((int)7, (int)4, (int)5121, (boolean)true, (int)n, (long)16L);
        GL33.glVertexAttribDivisor((int)7, (int)1);
        GL20.glEnableVertexAttribArray((int)8);
        GL20.glVertexAttribPointer((int)8, (int)1, (int)5126, (boolean)false, (int)n, (long)20L);
        GL33.glVertexAttribDivisor((int)8, (int)1);
        this.asn = GL15.glGenBuffers();
        GL15.glBindBuffer((int)37074, (int)this.asn);
        GL30.glBindBufferBase((int)37074, (int)9, (int)this.asn);
        LOGGER.debug("Max SSBO Block size {}, Max SSBO Bindings {}, SSBO SIZE {}", (Object)GL11.glGetInteger((int)37086), (Object)GL11.glGetInteger((int)37085), (Object)GL11.glGetInteger((int)37077));
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        GL15.glBindBuffer((int)37074, (int)0);
        this.Mj();
        this.awZ = new C01982_Mw(this.asp, this.asn, this);
        this.awY = new C01937_MD(this);
    }

    private void Mj() {
        this.awR = new C02055_OP(C01984_My.Op(), C01984_My.Oq(), false, true, false);
        this.awR.dp("entityTexture");
        this.awR.dp("lightTexture");
        this.awR.dp("first");
        this.awR.dp("useTextureArray");
        this.awR.dp("playerTextures");
        this.awR.dp("projectionMatrix");
        this.awR.dp("viewMatrix");
        this.awR.dp("overlayTexture");
        this.awR.dp("hasOverlay");
        this.awR.dp("glintTexture");
        this.awR.dp("eyesOverlay");
        this.awR.dp("hitColor");
        this.awR.dp("fogStart");
        this.awR.dp("fogEnd");
        this.awR.dp("fogColor");
        this.awR.dp("fogDensity");
        this.awR.dp("fogType");
        this.awR.dp("capeTextures");
        this.awR.dp("capeBoxID");
        this.awR.dp("isSpectating");
        this.awR.dp("lerp");
        this.awR.enable();
        GL20.glUniform1i((int)this.awR.dq("entityTexture"), (int)0);
        GL20.glUniform1i((int)this.awR.dq("lightTexture"), (int)1);
        GL20.glUniform1i((int)this.awR.dq("playerTextures"), (int)2);
        GL20.glUniform1i((int)this.awR.dq("overlayTexture"), (int)3);
        GL20.glUniform1i((int)this.awR.dq("glintTexture"), (int)4);
        GL20.glUniform1i((int)this.awR.dq("capeTextures"), (int)5);
        this.awR.disable();
        this.awR.RG();
        if (this.awR.getProgram() == -1) {
            this.lF = false;
        }
    }

    public int a(ByteBuffer byteBuffer, Class<?> clazz, String string) {
        N02818_b n02818_b;
        byteBuffer.flip();
        C06414_e c06414_e = this.awO.b(byteBuffer);
        Map<String, N02818_b> map = this.awP.get(clazz);
        if (map == null) {
            map = new HashMap<String, N02818_b>();
            this.awP.put(clazz, map);
        }
        if ((n02818_b = map.get(string)) == null) {
            n02818_b = new N02818_b(this.id, c06414_e.asU, clazz);
            this.awQ.put(this.id, n02818_b);
            map.put(string, n02818_b);
        } else {
            n02818_b.a(this.id, c06414_e.asU);
        }
        return this.id++;
    }

    public void a(Class<?> clazz, int n, String string) {
        N02818_b n02818_b = this.awQ.get(n);
        Map<String, N02818_b> map = this.awP.get(clazz);
        map.put(string, n02818_b);
    }

    public N02818_b bN(int n) {
        return this.awQ.get(n);
    }

    public void bO(int n) {
        this.awY.ca(n);
    }

    public void render() {
        if (!this.lF) {
            return;
        }
        if (this.awY.isEmpty()) {
            return;
        }
        this.awZ.a(this.awY);
        this.awR.enable();
        GL20.glUniform1f((int)this.awR.dq("fogStart"), (float)C05125_db.iW.aef());
        GL20.glUniform1f((int)this.awR.dq("fogEnd"), (float)C05125_db.iW.aeg());
        GL20.glUniform4f((int)this.awR.dq("fogColor"), (float)C02428_VR.adE(), (float)C02428_VR.adF(), (float)C02428_VR.adG(), (float)C02428_VR.adH());
        GL20.glUniform1f((int)this.awR.dq("fogDensity"), (float)C05125_db.iW.aeh());
        GL20.glUniform1i((int)this.awR.dq("fogType"), (int)(!C02428_VR.adD() ? 0 : C05125_db.iW.aee().ordinal()));
        GL20.glUniform1i((int)this.awR.dq("isSpectating"), (int)(C05125_db.minecraft.UQ().YW() ? 1 : 0));
        float f2 = C05125_db.minecraft.US().akf();
        GL20.glUniform1f((int)this.awR.dq("lerp"), (float)f2);
        this.Od();
        C05125_db.iW.aek();
        C05125_db.iW.adZ();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.dM(true);
        C05125_db.iW.dh(33988);
        C05125_db.iW.aen();
        C05125_db.minecraft.UN().q(C02478_WO.aMA);
        C05125_db.iW.dh(33984);
        this.awO.bind();
        int n = 0;
        C06908_U c06908_U = C05125_db.getInstance().getWrapper().getActiveModProfile().getHitColor().beT();
        GL20.glUniform4f((int)this.awR.dq("hitColor"), (float)((float)c06908_U.getRed() / 255.0f), (float)((float)c06908_U.getGreen() / 255.0f), (float)((float)c06908_U.getBlue() / 255.0f), (float)((float)c06908_U.getAlpha() / 255.0f));
        List<C01936_MC> list = this.awY.Pd();
        List<C01936_MC> list2 = this.awY.Pe();
        if (!list.isEmpty() || !list2.isEmpty()) {
            Object object;
            C05125_db.iW.aea();
            C05125_db.iW.n(770, 771, 1, 0);
            GL20.glUniform1i((int)this.awR.dq("useTextureArray"), (int)1);
            C05125_db.iW.dh(33986);
            this.awY.Pi();
            C05125_db.iW.dh(33989);
            this.awY.Pj();
            C05125_db.iW.dh(33984);
            if (!list.isEmpty()) {
                object = list.get(0).Oz();
                GL20.glUniform1i((int)this.awR.dq("first"), (int)((N02818_b)object).first);
                GL20.glUniform1i((int)this.awR.dq("capeBoxID"), (int)((N02818_b)object).axh);
                GL15.glBindBuffer((int)34963, (int)((N02818_b)object).axg);
                GL31.glDrawElementsInstanced((int)7, (int)((N02818_b)object).count, (int)5125, (long)0L, (int)list.size());
                n += list.size();
            }
            if (!list2.isEmpty()) {
                object = list2.get(0).Oz();
                GL20.glUniform1i((int)this.awR.dq("first"), (int)((N02818_b)object).first);
                GL20.glUniform1i((int)this.awR.dq("capeBoxID"), (int)((N02818_b)object).axh);
                GL15.glBindBuffer((int)34963, (int)((N02818_b)object).axg);
                GL42.glDrawElementsInstancedBaseInstance((int)7, (int)((N02818_b)object).count, (int)5125, (long)0L, (int)list2.size(), (int)n);
                n += list2.size();
            }
            GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
            GL20.glUniform1i((int)this.awR.dq("useTextureArray"), (int)0);
        }
        for (Map.Entry<Class<?>, Map<String, List<C01936_MC>>> entry : this.awY.Pf().entrySet()) {
            Map<String, List<C01936_MC>> map = entry.getValue();
            for (Map.Entry<String, List<C01936_MC>> entry2 : map.entrySet()) {
                if (entry2.getValue().isEmpty()) continue;
                String string = entry2.getKey();
                boolean bl = string.equals("playerSkulls");
                N02818_b n02818_b = this.awP.get(entry.getKey()).get(string);
                if (bl) {
                    GL20.glUniform1i((int)this.awR.dq("useTextureArray"), (int)1);
                    C05125_db.iW.dh(33986);
                    this.awY.Pk();
                    C05125_db.iW.dh(33984);
                    C05125_db.iW.aea();
                    C05125_db.iW.n(770, 771, 1, 0);
                }
                if (string.contains("::/::slim")) {
                    string = string.substring(0, string.length() - "::/::slim".length());
                }
                GL20.glUniform1i((int)this.awR.dq("first"), (int)n02818_b.first);
                boolean bl2 = string.contains("leather");
                boolean bl3 = string.contains("spider.png");
                boolean bl4 = string.contains("enderman.png");
                boolean bl5 = bl3 || bl4;
                boolean bl6 = bl2 || bl5;
                C02474_WK c02474_WK = C04083_ait.bho.aGu();
                String string2 = "";
                if (bl6) {
                    string2 = bl2 ? string.replace(".png", "_overlay.png") : (bl3 ? (string.contains("cave") ? string.replace("spider/cave_spider", "spider_eyes") : string.replace("spider/spider", "spider_eyes")) : (C04083_ait.bho.aGt() ? string.replace(c02474_WK.ait(), "minecraft:textures/entity/enderman/enderman_eyes.png") : string.replace("enderman.png", "enderman_eyes.png")));
                }
                if (string.equals(c02474_WK.ait())) {
                    string = c02474_WK.toString();
                }
                GL20.glUniform1i((int)this.awR.dq("hasOverlay"), (int)(bl2 ? 1 : 0));
                GL20.glUniform1i((int)this.awR.dq("eyesOverlay"), (int)(bl5 ? 1 : 0));
                if (!string.equals("playerSkulls")) {
                    C05125_db.minecraft.UN().q(C05125_db.jd.dY(string));
                }
                if (bl6) {
                    C05125_db.iW.dh(33987);
                    C05125_db.iW.aen();
                    C05125_db.minecraft.UN().q(C05125_db.jd.dY(string2));
                    C05125_db.iW.dh(33984);
                }
                GL42.glDrawArraysInstancedBaseInstance((int)7, (int)n02818_b.first, (int)n02818_b.count, (int)entry2.getValue().size(), (int)n);
                n += entry2.getValue().size();
                if (bl5) {
                    GL20.glUniform1i((int)this.awR.dq("eyesOverlay"), (int)0);
                }
                if (bl2) {
                    GL20.glUniform1i((int)this.awR.dq("hasOverlay"), (int)0);
                }
                if (!bl) continue;
                GL20.glUniform1i((int)this.awR.dq("useTextureArray"), (int)0);
                C05125_db.iW.aeb();
            }
        }
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        C05125_db.iW.aej();
        C05125_db.iW.dh(33989);
        GL11.glBindTexture((int)35866, (int)0);
        C05125_db.iW.aeo();
        C05125_db.iW.dh(33988);
        C05125_db.iW.cw(0);
        C05125_db.iW.aeo();
        C05125_db.iW.dh(33987);
        C05125_db.iW.cw(0);
        C05125_db.iW.aeo();
        C05125_db.iW.dh(33986);
        GL11.glBindTexture((int)35866, (int)0);
        C05125_db.iW.aeo();
        C05125_db.iW.dh(33984);
        this.awR.disable();
        this.aoU = awL;
        this.awY.reset();
        C05125_db.minecraft.Vb().dK(true);
    }

    public C01936_MC a(Class<?> clazz, C02367_UJ c02367_UJ, String string, Vector4f vector4f, boolean bl, float f2, C01981_Mv c01981_Mv) {
        return this.awY.a(clazz, c02367_UJ, string, c01981_Mv != null, c01981_Mv != null ? c01981_Mv.ordinal() : 0, vector4f, bl, f2);
    }

    public void Od() {
        C06920_aF.matrixToBuffer(5889);
        C05125_db.jh.glUniformMatrix4(this.awR.dq("projectionMatrix"), false, C06920_aF.getMatrixBuffer(5889));
        C06920_aF.matrixToBuffer(5888);
        C05125_db.jh.glUniformMatrix4(this.awR.dq("viewMatrix"), false, C06920_aF.getMatrixBuffer(5888));
    }

    public void Oe() {
        int n = C06920_aF.cFW;
        C06920_aF.matrixMode(5888, false);
        C06920_aF.glPushMatrix(false);
        Matrix4f matrix4f = this.aoU.mul((Matrix4fc)C06920_aF.cFX.bzz().bBz(), awL);
        C06920_aF.cFX.bzz().bBz().set((Matrix4fc)matrix4f);
        C06920_aF.cFX.bzx();
        GL11.glLoadMatrix((FloatBuffer)C06920_aF.cFX.bzy());
        C06920_aF.glPopMatrix(false);
        C06920_aF.matrixMode(n, false);
    }

    public C06920_aF.N08490_b Of() {
        int n = C06920_aF.cFW;
        C06920_aF.matrixMode(5888, false);
        C06920_aF.N08490_b n08490_b = C06920_aF.push(true);
        this.awU.set((Matrix4fc)C06920_aF.cFX.bzz().bBz());
        Matrix4f matrix4f = this.aoU.mul((Matrix4fc)C06920_aF.cFX.bzz().bBz(), C07002_bi.bBX());
        C06920_aF.cFX.bzz().bBz().set((Matrix4fc)matrix4f);
        C06920_aF.cFX.bzx();
        GL11.glLoadMatrix((FloatBuffer)C06920_aF.cFX.bzy());
        C06920_aF.cFX.bzz().bBz().set((Matrix4fc)this.aoU);
        C06920_aF.matrixMode(n, false);
        return n08490_b;
    }

    public boolean Og() {
        return this.lF && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAdvancedFpsBoost().getValue() != false && this.awS && !C02470_WG.aig() && !C05125_db.getInstance().fC().ayw();
    }

    public List<String> Nf() {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAdvancedFpsBoost().getValue().booleanValue() && this.lF && !C02470_WG.aig()) {
            return null;
        }
        if (C05125_db.getInstance().fr().is1_12AndUp()) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        if (!C05125_db.iW.aeG()) {
            arrayList.add(C01883_LC.b("Computer does not support OpenGL 4.3", new Object[0]));
        } else if (this.awR != null && this.awR.getProgram() == -1) {
            arrayList.add(C01883_LC.b("Failed to compiled Shader", new Object[0]));
        }
        if (C02470_WG.aig()) {
            arrayList.add(C01883_LC.b("Optifine Shaders are active", new Object[0]));
        }
        if (this.axa) {
            arrayList.add(C01883_LC.b("Not supported on", new Object[0]) + " Intel(R) HD Graphics 4000");
        }
        return arrayList;
    }

    public boolean b(Class<?> clazz, String string) {
        Map<String, N02818_b> map = this.awP.get(clazz);
        if (map == null) {
            return false;
        }
        N02818_b n02818_b = map.get(string);
        return n02818_b != null;
    }

    public C01937_MD Oh() {
        return this.awY;
    }

    public N02818_b c(Class<?> clazz, String string) {
        return this.awP.get(clazz).get(string);
    }

    public static ByteBuffer Oi() {
        return ModelBatchRenderer.Ok().awN;
    }

    public Matrix4f Oj() {
        return this.aoU;
    }

    public static ModelBatchRenderer Ok() {
        return awM;
    }

    public void bP(int n) {
    }

    public boolean isSupported() {
        return this.lF;
    }

    public void dc(boolean bl) {
        this.awS = bl;
    }

    public void reload() {
        this.awR.delete();
        this.Mj();
    }

    public void q(double d2, double d3, double d4) {
        this.awV = d2;
        this.awW = d3;
        this.awX = d4;
    }

    public Map<Class<?>, Map<String, N02818_b>> Ol() {
        return this.awP;
    }

    static class N02817_a
    implements Runnable {
        N02817_a() {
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
    }

    public static final class N02818_b {
        final int first;
        public final int axb;
        int count;
        Map<Integer, C06417_h> axc = new HashMap<Integer, C06417_h>();
        int[] axd;
        int[] axe;
        IntBuffer axf;
        int axg = -1;
        public int axh = -1;
        Class<?> axi;
        public Pair<Integer, Integer> axj = Pair.of(-1, -1);
        int axk = -1;

        public N02818_b(int n, C06417_h c06417_h, Class<?> clazz) {
            this.first = c06417_h.start / 24;
            this.count = c06417_h.length / 24;
            this.axc.put(n, c06417_h);
            this.axb = n;
            this.axi = clazz;
        }

        public void a(int n, C06417_h c06417_h) {
            this.axc.put(n, c06417_h);
            this.count += c06417_h.length / 24;
        }

        public void f(int[] nArray) {
            int n;
            int n22;
            this.axd = nArray;
            this.axe = new int[this.axc.size() - nArray.length];
            int n3 = 0;
            for (Integer n4 : this.axc.keySet()) {
                int n5 = 0;
                for (int n22 : nArray) {
                    if (n4 != n22) continue;
                    n5 = 1;
                    break;
                }
                if (n5 != 0) continue;
                this.axe[n3] = n4;
                ++n3;
            }
            this.axf = BufferUtils.createIntBuffer((int)this.count);
            for (Object object : (Object)this.axe) {
                C06417_h c06417_h = this.axc.get((int)object);
                n = c06417_h.start / 24;
                for (n22 = 0; n22 < c06417_h.length / 24; ++n22) {
                    this.axf.put(n + n22);
                }
            }
            for (Object object : (Object)this.axd) {
                C06417_h c06417_h = this.axc.get((int)object);
                n = c06417_h.start / 24;
                for (n22 = 0; n22 < c06417_h.length / 24; ++n22) {
                    this.axf.put(n + n22);
                }
            }
            this.axf.flip();
            this.axg = GL15.glGenBuffers();
            GL15.glBindBuffer((int)34963, (int)this.axg);
            GL15.glBufferData((int)34963, (IntBuffer)this.axf, (int)35044);
            GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
        }

        public void bQ(int n) {
            this.axh = n - this.axb;
        }

        public void b(Pair<Integer, Integer> pair) {
            this.axj = Pair.of(pair.getA() - this.axb, pair.getB() - this.axb);
        }

        public void bR(int n) {
            this.axk = n - this.axb;
        }

        public int Om() {
            return this.axk;
        }

        public int On() {
            return this.axc.size();
        }

        public Class<?> Oo() {
            return this.axi;
        }

        public String toString() {
            return "EntityModelData{first=" + this.first + ", baseIndex=" + this.axb + ", count=" + this.count + ", capeBoxIndex=" + this.axh + ", entityType=" + this.axi.getName() + ", headBoxIndex=" + this.axj + ", headArmorBoxIndex=" + this.axk + '}';
        }
    }
}

