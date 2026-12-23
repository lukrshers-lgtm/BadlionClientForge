/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionfc
 *  org.joml.Vector2f
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector3i
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL13
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02428_VR;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02858_aDW;
import net.badlion.a.C03087_aHn;
import net.badlion.a.C03089_aHp;
import net.badlion.a.C03090_aHq;
import net.badlion.a.C03092_aHs;
import net.badlion.a.C03094_aHu;
import net.badlion.a.C03095_aHv;
import net.badlion.a.C03249_aKq;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06398_f;
import net.badlion.clientcommon.hooks.C06403_k;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07002_bi;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionfc;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector3i;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public final class C03093_aHt<T extends C03087_aHn> {
    private static final Logger LOGGER = LogManager.getLogger(C03093_aHt.class);
    private final C03092_aHs cAS;
    private final List<C03094_aHu> cAH;
    private float transitionTime;
    private float cAT;
    private List<C03089_aHp> cAU;
    private List<C03089_aHp> cAV;
    private boolean cAW;
    private int cuC;
    private T cAX;
    private final BitSet cAY = new BitSet();

    public C03093_aHt(C03092_aHs c03092_aHs) {
        this.cAS = c03092_aHs;
        List<C03092_aHs.N04060_b> list = c03092_aHs.byo();
        ArrayList<C03094_aHu> arrayList = new ArrayList<C03094_aHu>(list.size());
        for (C03092_aHs.N04060_b n04060_b : list) {
            arrayList.add(new C03094_aHu(n04060_b));
        }
        this.cAH = arrayList;
    }

    public void init(int n) {
        this.cuC = n;
        this.init();
    }

    public void init() {
        List<C03092_aHs.N04059_a> list = this.cAS.byp();
        for (C03094_aHu c03094_aHu : this.cAH) {
            C03092_aHs.a(c03094_aHu, list);
            this.b(c03094_aHu);
            this.c(c03094_aHu);
            this.d(c03094_aHu);
        }
    }

    public void free() {
        for (C03094_aHu c03094_aHu : this.cAH) {
            c03094_aHu.free();
        }
    }

    public void a(T t) {
        this.cAX = t;
        this.dW(1.0E-6f);
    }

    public void a(T t, float f2) {
        if (this.cAX == null) {
            this.a(t);
            return;
        }
        if (this.cAW) {
            this.cAV = this.cAU;
        }
        this.cAW = true;
        this.cAT = 0.0f;
        this.transitionTime = f2;
        this.cAX = t;
    }

    public void b(T t) {
        this.a(t, 0.2f);
    }

    public void cM(float f2) {
        this.d(f2, true);
    }

    public void a(float f2, C02797_aCO c02797_aCO) {
        this.b(f2, true, c02797_aCO);
    }

    public void d(float f2, boolean bl) {
        this.b(f2, bl, C02797_aCO.afV);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void b(float f2, boolean bl, C02797_aCO c02797_aCO) {
        C06920_aF.glPushMatrix();
        try {
            boolean bl2 = true;
            if (this.cAX != null) {
                if (bl) {
                    bl2 = this.dW(f2);
                } else if (this.cAX.bye() != 0.0f) {
                    this.cAX.byc();
                    this.dW(0.0f);
                    for (C03094_aHu c03094_aHu : this.cAH) {
                        this.b(c03094_aHu, this.cAX.byd());
                    }
                } else {
                    bl2 = false;
                }
            }
            for (C03094_aHu c03094_aHu : this.cAH) {
                if (c03094_aHu.byL() == 0) {
                    return;
                }
                if (bl2 || !c03094_aHu.cBf) {
                    c03094_aHu.cBf = true;
                    this.a(c03094_aHu);
                }
                this.a(c03094_aHu, c02797_aCO, null);
                if (this.cAW) continue;
                this.cAV = this.byC();
            }
        }
        catch (Exception exception) {
            LOGGER.error("MD5 animation failed to render", (Throwable)exception);
        }
        finally {
            C06920_aF.glPopMatrix();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(boolean bl, boolean bl2, float f2, C02804_aCV c02804_aCV) {
        C06920_aF.glPushMatrix();
        try {
            Object object;
            Boolean object22;
            boolean bl3 = true;
            if (this.cAX != null && !(bl3 = this.dW(f2)) && Boolean.TRUE.equals(object22 = ((C03094_aHu)(object = this.cAH.get(0))).byP()) && !this.cAS.byq()) {
                bl3 = true;
            }
            for (C03094_aHu c03094_aHu : this.cAH) {
                if (c03094_aHu.aZA == 0) {
                    return;
                }
                if (!bl && this.cAH.indexOf(c03094_aHu) != this.cuC) continue;
                if (this.cAX instanceof C03090_aHq && bl2 && this.cAH.indexOf(c03094_aHu) == this.cuC) {
                    ((C03090_aHq)this.cAX).dX(30.0f);
                }
                if (bl3 || !c03094_aHu.cBf) {
                    c03094_aHu.cBf = true;
                    this.a(c03094_aHu);
                }
                this.a(c03094_aHu, C02797_aCO.afV, c02804_aCV);
                if (!(this.cAX instanceof C03090_aHq) || !bl2 || this.cAH.indexOf(c03094_aHu) != this.cuC) continue;
                ((C03090_aHq)this.cAX).dX(-30.0f);
            }
        }
        catch (Exception exception) {
            LOGGER.error("MD5 cloak animation failed to render", (Throwable)exception);
        }
        finally {
            C06920_aF.glPopMatrix();
        }
    }

    private void a(C03094_aHu c03094_aHu) {
        if (!this.cAS.byq()) {
            List<C03095_aHv> list = c03094_aHu.byt();
            List<Vector3f> list2 = c03094_aHu.byI();
            List<Vector3f> list3 = c03094_aHu.byK();
            List<Vector2f> list4 = c03094_aHu.byJ();
            ByteBuffer byteBuffer = c03094_aHu.buffer;
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                Vector3f vector3f = list2.get(i);
                Vector3f vector3f2 = list3.get(i);
                Vector2f vector2f = list4.get(i);
                byteBuffer.putFloat(vector3f.x);
                byteBuffer.putFloat(vector3f.y);
                byteBuffer.putFloat(vector3f.z);
                byteBuffer.putFloat(vector3f2.x);
                byteBuffer.putFloat(vector3f2.y);
                byteBuffer.putFloat(vector3f2.z);
                byteBuffer.putFloat(vector2f.x);
                byteBuffer.putFloat(vector2f.y);
            }
            byteBuffer.flip();
            GL15.glBindBuffer((int)34962, (int)c03094_aHu.aZA);
            GL15.glBufferSubData((int)34962, (long)0L, (ByteBuffer)byteBuffer);
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        }
    }

    private void a(C03094_aHu c03094_aHu, C02797_aCO c02797_aCO, C02804_aCV c02804_aCV) {
        C05125_db.iW.de(1028);
        if (!c02797_aCO.brk()) {
            C05125_db.iW.color(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha());
        }
        C03092_aHs c03092_aHs = this.cAS;
        boolean bl = c03092_aHs.byq();
        c03094_aHu.a(bl, c03092_aHs.byp());
        if (C06403_k.KV() > 0) {
            Runnable runnable = () -> {
                GL15.glBindBuffer((int)34963, (int)c03094_aHu.axg);
                GL11.glDrawElements((int)4, (int)c03094_aHu.cBd.limit(), (int)5125, (long)0L);
                GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
            };
            C06403_k.aoS.renderAsEntity(new C06403_k.N07824_b<Vector3f>(new C03249_aKq<Vector3f>(c03094_aHu.byI().iterator(), Vector3f::set), new C03249_aKq<Vector2f>(c03094_aHu.byJ().iterator(), Vector2f::set), new C03249_aKq<Vector3f>(c03094_aHu.byK().iterator(), Vector3f::set), runnable, false, c02797_aCO).a(c02804_aCV == null ? null : c02804_aCV.brU()));
        } else if (bl) {
            C03092_aHs.dS.enable();
            C05125_db.iW.dh(33985);
            C06920_aF.bindLightmap();
            C05125_db.iW.dh(33984);
            this.a(c02797_aCO, c03094_aHu);
            C05125_db.iW.aea();
            C05125_db.iW.adZ();
            GL30.glBindVertexArray((int)c03094_aHu.byO());
            GL15.glBindBuffer((int)34963, (int)c03094_aHu.byM());
            GL11.glDrawElements((int)4, (int)c03094_aHu.byN().limit(), (int)5125, (long)0L);
            if (c02804_aCV != null && c02804_aCV.brT()) {
                GL20.glUniform1i((int)C03092_aHs.cvq, (int)1);
                C02858_aDW c02858_aDW = C02858_aDW.bvf();
                c02858_aDW.a(() -> GL11.glDrawElements((int)4, (int)c03094_aHu.byN().limit(), (int)5125, (long)0L), C03092_aHs.cwE, C03092_aHs.color, c02804_aCV.getGlintColor());
            }
            GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
            C03092_aHs.dS.disable();
        } else {
            C05125_db.iW.dh(33986);
            C05125_db.iW.aen();
            C05125_db.iW.dh(33984);
            GL13.glMultiTexCoord2f((int)33986, (float)C06920_aF.cGe.x, (float)C06920_aF.cGe.y);
            GL15.glBindBuffer((int)34962, (int)c03094_aHu.byL());
            GL15.glBindBuffer((int)34963, (int)c03094_aHu.byM());
            GL11.glVertexPointer((int)3, (int)5126, (int)32, (long)0L);
            GL11.glEnableClientState((int)32884);
            GL11.glNormalPointer((int)5126, (int)32, (long)12L);
            GL11.glEnableClientState((int)32885);
            GL11.glTexCoordPointer((int)2, (int)5126, (int)32, (long)24L);
            GL11.glEnableClientState((int)32888);
            GL11.glDrawElements((int)4, (int)c03094_aHu.byN().limit(), (int)5125, (long)0L);
            if (c02804_aCV != null && c02804_aCV.brT()) {
                C02858_aDW c02858_aDW = C02858_aDW.bvf();
                c02858_aDW.a(() -> GL11.glDrawElements((int)4, (int)c03094_aHu.byN().limit(), (int)5125, (long)0L), c02804_aCV.getGlintColor());
            }
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
            GL11.glDisableClientState((int)32884);
            GL11.glDisableClientState((int)32888);
            GL11.glDisableClientState((int)32885);
            C05125_db.iW.dh(33986);
            C05125_db.iW.aeo();
            C05125_db.iW.dh(33984);
        }
        C05125_db.iW.de(1029);
        if (!C05125_db.getInstance().fr().is1_17AndUp()) {
            C05125_db.iW.aek();
        }
    }

    private boolean dW(float f2) {
        if (this.cAW) {
            List<C03089_aHp> list = this.byD();
            List<C03089_aHp> list2 = this.cAX.byd();
            ArrayList<C03089_aHp> arrayList = new ArrayList<C03089_aHp>(list.size());
            float f3 = C02524_XH.w(0.0f, 1.0f, this.cAT / this.transitionTime);
            for (int i = 0; i < list.size(); ++i) {
                C03089_aHp object = list.get(i);
                C03089_aHp c03089_aHp = list2.get(i);
                C03089_aHp c03089_aHp2 = C03089_aHp.a(object, c03089_aHp, f3);
                arrayList.add(c03089_aHp2);
            }
            this.cAU = arrayList;
            if (!this.cAS.byq()) {
                for (C03094_aHu c03094_aHu : this.cAH) {
                    this.b(c03094_aHu, arrayList);
                }
            }
            this.cAT += f2;
            if (this.cAT >= this.transitionTime) {
                this.cAW = false;
            }
            return true;
        }
        if (this.cAX.dW(f2)) {
            if (!this.cAS.byq() || C06403_k.KV() > 0) {
                List<C03089_aHp> list = this.cAX.byd();
                for (C03094_aHu c03094_aHu : this.cAH) {
                    this.b(c03094_aHu, list);
                }
            }
            return true;
        }
        return false;
    }

    private void b(C03094_aHu c03094_aHu, List<C03089_aHp> list) {
        if (!this.cAS.byq() || C06403_k.KV() > 0) {
            C03092_aHs.N04060_b n04060_b = c03094_aHu.byH();
            List<C03095_aHv> list2 = c03094_aHu.byt();
            List<Vector3f> list3 = c03094_aHu.byI();
            List<Vector3f> list4 = c03094_aHu.byK();
            BitSet bitSet = this.cAY;
            Vector3f vector3f = C07002_bi.bBR();
            Vector3f vector3f2 = C07002_bi.bBR();
            int n = list2.size();
            for (int i = 0; i < n; ++i) {
                C03095_aHv c03095_aHv = list2.get(i);
                C03092_aHs.N04062_d n04062_d = c03095_aHv.cBh;
                Vector3f vector3f3 = list3.get(i);
                Vector3f vector3f4 = list4.get(i);
                vector3f3.zero();
                vector3f4.zero();
                int n2 = n04062_d.byz();
                List<C03092_aHs.N04063_e> list5 = n04060_b.byu();
                int n3 = n04062_d.byy();
                for (int j = 0; j < n3; ++j) {
                    C03092_aHs.N04063_e n04063_e = list5.get(n2 + j);
                    int n4 = n04063_e.byA();
                    C03089_aHp c03089_aHp = list.get(n04063_e.byA());
                    n04063_e.getPosition().rotate((Quaternionfc)c03089_aHp.cAw, vector3f.zero());
                    if (!bitSet.get(n4)) {
                        vector3f3.add((Vector3fc)c03089_aHp.cAn.add((Vector3fc)vector3f, vector3f2.zero()).mul(n04063_e.byB()));
                    } else {
                        vector3f3.set(0.0f, 0.0f, 0.0f);
                    }
                    vector3f4.add((Vector3fc)c03095_aHv.awk.rotate((Quaternionfc)c03089_aHp.cAw, vector3f2.zero()).mul(n04063_e.byB()));
                }
            }
        }
    }

    private void a(C02797_aCO c02797_aCO, C03094_aHu c03094_aHu) {
        if (C05125_db.getInstance().fr().is1_17AndUp()) {
            C06920_aF.matrixToBuffer(5889);
            C05125_db.jh.glUniformMatrix4(C03092_aHs.amQ, false, C06920_aF.getMatrixBuffer(5889));
            C06920_aF.matrixToBuffer(5888);
            C05125_db.jh.glUniformMatrix4(C03092_aHs.cre, false, C06920_aF.getMatrixBuffer(5888));
        }
        C06920_aF.matrixToBuffer(5890);
        C05125_db.jh.glUniformMatrix4(C03092_aHs.cwE, false, C06920_aF.getMatrixBuffer(5890));
        GL20.glUniform1i((int)C03092_aHs.cvj, (int)0);
        GL20.glUniform1i((int)C03092_aHs.cvk, (int)1);
        GL20.glUniform3f((int)C03092_aHs.crg, (float)C06920_aF.cGa.x, (float)C06920_aF.cGa.y, (float)C06920_aF.cGa.z);
        GL20.glUniform3f((int)C03092_aHs.crh, (float)C06920_aF.cGb.x, (float)C06920_aF.cGb.y, (float)C06920_aF.cGb.z);
        GL20.glUniform2i((int)C03092_aHs.cvl, (int)C06920_aF.cGe.x, (int)C06920_aF.cGe.y);
        GL20.glUniform1i((int)C03092_aHs.cvm, (int)(C02839_aDD.cvy ? 1 : 0));
        GL20.glUniform1i((int)C03092_aHs.cvq, (int)(c02797_aCO.Ay().equals(C06908_U.cEg) ? 0 : 1));
        if (c02797_aCO.brk()) {
            float f2 = (0.99f - c02797_aCO.bre()) * 2000.0f;
            float f3 = (float)C06398_f.KQ() % f2 / f2;
            float f4 = C06910_W.O(c02797_aCO);
            GL20.glUniform1f((int)C03092_aHs.time, (float)f3);
            GL20.glUniform1f((int)C03092_aHs.cvr, (float)f4);
        } else {
            GL20.glUniform4f((int)C03092_aHs.color, (float)c02797_aCO.bra(), (float)c02797_aCO.brb(), (float)c02797_aCO.brc(), (float)c02797_aCO.getAlpha());
            GL20.glUniform1f((int)C03092_aHs.cvr, (float)-1.0f);
        }
        List<C03089_aHp> list = this.byC();
        if (list.size() > 50) {
            LOGGER.error("skeleton exceeds uniform array size");
        }
        C03092_aHs.cAE.clear();
        float[] fArray = new float[16];
        BitSet bitSet = this.cAY;
        List<Matrix4f> list2 = c03094_aHu.byH().byv();
        Matrix4f matrix4f = C07002_bi.bBX();
        Matrix4f matrix4f2 = C07002_bi.bBX();
        for (int i = 0; i < list.size(); ++i) {
            C03089_aHp c03089_aHp = list.get(i);
            matrix4f.identity().translate((Vector3fc)c03089_aHp.cAn);
            matrix4f2.identity().rotation((Quaternionfc)c03089_aHp.cAw);
            Matrix4f matrix4f3 = matrix4f.mul((Matrix4fc)matrix4f2);
            if (bitSet.get(i)) {
                C07002_bi.cGM.get(fArray);
            } else {
                matrix4f3.mul((Matrix4fc)list2.get(i)).get(fArray);
            }
            C03092_aHs.cAE.d(fArray);
        }
        C03092_aHs.cAE.flip();
        C05125_db.jh.glUniformMatrix4(C03092_aHs.cAD, false, C03092_aHs.cAE.bBA());
        GL20.glUniform1f((int)C03092_aHs.dS.dq("fogStart"), (float)C05125_db.iW.aef());
        GL20.glUniform1f((int)C03092_aHs.dS.dq("fogEnd"), (float)C05125_db.iW.aeg());
        GL20.glUniform4f((int)C03092_aHs.dS.dq("fogColor"), (float)C02428_VR.adE(), (float)C02428_VR.adF(), (float)C02428_VR.adG(), (float)C02428_VR.adH());
        if (!C05125_db.getInstance().fr().is1_17AndUp()) {
            GL20.glUniform1f((int)C03092_aHs.dS.dq("fogDensity"), (float)C05125_db.iW.aeh());
            GL20.glUniform1i((int)C03092_aHs.dS.dq("fogType"), (int)(!C02428_VR.adD() || C02055_OP.aEl ? 0 : C05125_db.iW.aee().ordinal()));
        }
    }

    private void b(C03094_aHu c03094_aHu) {
        Object object;
        Vector3f vector3f;
        c03094_aHu.byK().clear();
        C03092_aHs.N04060_b n04060_b = c03094_aHu.byH();
        List<C03095_aHv> list = c03094_aHu.byt();
        List<Vector3f> list2 = c03094_aHu.byK();
        Vector3f vector3f2 = C07002_bi.bBR();
        Vector3f vector3f3 = C07002_bi.bBR();
        Vector3f vector3f4 = C07002_bi.bBR();
        for (C03092_aHs.N04061_c object22 : n04060_b.byw()) {
            Vector3i vector3i = object22.byx();
            Vector3f vector3f5 = list.get((int)vector3i.x).position;
            vector3f = list.get((int)vector3i.y).position;
            object = list.get((int)vector3i.z).position;
            Vector3f vector3f6 = object.sub((Vector3fc)vector3f5, vector3f2.zero()).cross((Vector3fc)vector3f.sub((Vector3fc)vector3f5, vector3f3.zero()), vector3f4.zero());
            list.get((int)vector3i.x).awk.add((Vector3fc)vector3f6);
            list.get((int)vector3i.y).awk.add((Vector3fc)vector3f6);
            list.get((int)vector3i.z).awk.add((Vector3fc)vector3f6);
        }
        List<C03092_aHs.N04063_e> list3 = n04060_b.byu();
        List<C03092_aHs.N04059_a> list4 = this.cAS.byp();
        for (C03095_aHv c03095_aHv : list) {
            vector3f = c03095_aHv.awk.normalize(new Vector3f());
            list2.add(vector3f);
            c03095_aHv.awk.zero();
            object = c03095_aHv.cBh;
            int n = ((C03092_aHs.N04062_d)object).byz();
            int n2 = ((C03092_aHs.N04062_d)object).byy();
            for (int i = 0; i < n2; ++i) {
                C03092_aHs.N04063_e n04063_e = (C03092_aHs.N04063_e)list3.get(n + i);
                C03092_aHs.N04059_a n04059_a = list4.get(n04063_e.byA());
                c03095_aHv.awk.add((Vector3fc)vector3f.rotate((Quaternionfc)n04059_a.byr(), new Vector3f()).mul(n04063_e.byB()));
            }
        }
    }

    private void c(C03094_aHu c03094_aHu) {
        C03092_aHs.N04060_b n04060_b = c03094_aHu.byH();
        List<C03092_aHs.N04061_c> list = n04060_b.byw();
        c03094_aHu.cBd = BufferUtils.createIntBuffer((int)(list.size() * 3));
        for (C03092_aHs.N04061_c n04061_c : list) {
            Vector3i vector3i = n04061_c.byx();
            c03094_aHu.cBd.put(vector3i.x);
            c03094_aHu.cBd.put(vector3i.y);
            c03094_aHu.cBd.put(vector3i.z);
        }
        c03094_aHu.cBd.flip();
    }

    private void d(C03094_aHu c03094_aHu) {
        C05125_db.minecraft.q(() -> {
            boolean bl = C03092_aHs.buO();
            int n = (bl ? 24 : 8) * 4;
            c03094_aHu.buffer = BufferUtils.createByteBuffer((int)(c03094_aHu.byt().size() * n));
            c03094_aHu.aZA = GL15.glGenBuffers();
            if (!bl) {
                GL15.glBindBuffer((int)34962, (int)c03094_aHu.aZA);
                GL15.glBufferData((int)34962, (long)((long)c03094_aHu.byt().size() * (long)n), (int)35048);
                GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            }
            c03094_aHu.axg = GL15.glGenBuffers();
            GL15.glBindBuffer((int)34963, (int)c03094_aHu.axg);
            GL15.glBufferData((int)34963, (IntBuffer)c03094_aHu.cBd, (int)35044);
            GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
            if (bl) {
                c03094_aHu.cBe = GL30.glGenVertexArrays();
                GL30.glBindVertexArray((int)c03094_aHu.cBe);
                GL15.glBindBuffer((int)34962, (int)c03094_aHu.aZA);
                c03094_aHu.byG();
                c03094_aHu.buffer.flip();
                GL15.glBufferData((int)34962, (ByteBuffer)c03094_aHu.buffer, (int)35044);
                GL20.glEnableVertexAttribArray((int)0);
                GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)n, (long)0L);
                GL20.glEnableVertexAttribArray((int)1);
                GL20.glVertexAttribPointer((int)1, (int)3, (int)5126, (boolean)false, (int)n, (long)12L);
                GL20.glEnableVertexAttribArray((int)2);
                GL20.glVertexAttribPointer((int)2, (int)2, (int)5126, (boolean)false, (int)n, (long)24L);
                GL20.glEnableVertexAttribArray((int)3);
                GL20.glVertexAttribPointer((int)3, (int)4, (int)5126, (boolean)false, (int)n, (long)32L);
                GL20.glEnableVertexAttribArray((int)4);
                GL20.glVertexAttribPointer((int)4, (int)4, (int)5126, (boolean)false, (int)n, (long)48L);
                GL20.glEnableVertexAttribArray((int)5);
                GL30.glVertexAttribIPointer((int)5, (int)4, (int)5124, (int)n, (long)64L);
                GL20.glEnableVertexAttribArray((int)6);
                GL30.glVertexAttribIPointer((int)6, (int)4, (int)5124, (int)n, (long)80L);
                GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
                GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            }
            c03094_aHu.a(bl, null);
        });
    }

    private List<C03089_aHp> byC() {
        return this.cAW ? this.cAU : this.cAX.byd();
    }

    private List<C03089_aHp> byD() {
        return this.cAV != null ? this.cAV : this.cAX.byd();
    }

    public C03092_aHs byE() {
        return this.cAS;
    }

    public List<C03094_aHu> byo() {
        return this.cAH;
    }

    public T byF() {
        return this.cAX;
    }

    public void c(T t) {
        this.cAX = t;
    }

    public void hZ(int n) {
        this.cAY.set(n);
    }

    public void ia(int n) {
        this.cAY.clear(n);
    }
}

