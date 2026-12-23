/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02470_WG;
import net.badlion.a.C03202_aJw;
import net.badlion.a.C03253_aKu;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05156_eF;
import net.badlion.a.C05190_en;
import net.badlion.a.C05191_eo;
import net.badlion.a.C05192_ep;
import net.badlion.a.C05193_eq;
import net.badlion.a.C05194_er;
import net.badlion.clientcommon.hooks.C06403_k;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class C05189_em {
    private static C05194_er pa;
    public String name;
    private final C05156_eF.N06508_c pb;
    public C05151_eA pc;
    private FloatBuffer pd;
    private FloatBuffer pe;
    private FloatBuffer pf;
    protected FloatBuffer pg;
    private IntBuffer ph;
    private FloatBuffer pi;
    private int lG;
    private int pj;
    private long pk;
    private int pl;
    private final int pm;

    public C05189_em(String string, C05156_eF.N06508_c n06508_c) {
        this.name = string;
        this.pb = n06508_c;
        this.pc = this.pb.kp();
        this.pc.kf();
        this.pm = this.pb.ko().length;
    }

    private void jW() {
        if (pa == null) {
            pa = new C05194_er();
        }
        this.pd = BufferUtils.createFloatBuffer((int)this.pb.kj().length);
        this.pd.put(this.pb.kj()).flip();
        this.pe = BufferUtils.createFloatBuffer((int)this.pb.kl().length);
        this.pe.put(this.pb.kl()).flip();
        this.pf = BufferUtils.createFloatBuffer((int)this.pb.kk().length);
        this.pf.put(this.pb.kk()).flip();
        IntBuffer intBuffer = BufferUtils.createIntBuffer((int)this.pb.ko().length);
        intBuffer.put(this.pb.ko()).flip();
        this.pg = BufferUtils.createFloatBuffer((int)320);
        this.ph = BufferUtils.createIntBuffer((int)this.pb.kn().length);
        this.ph.put(this.pb.kn()).flip();
        this.pi = BufferUtils.createFloatBuffer((int)this.pb.km().length);
        this.pi.put(this.pb.km()).flip();
        this.lG = C03253_aKu.bDZ();
        C03253_aKu.iO(this.lG);
        this.pj = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.pj);
        GL15.glBufferData((int)34962, (long)((long)this.pd.remaining() * 4L + (long)this.pe.remaining() * 4L + (long)this.pf.remaining() * 4L + (long)this.ph.remaining() * 4L + (long)this.pi.remaining() * 4L), (int)35044);
        long l = 0L;
        GL20.glEnableVertexAttribArray((int)0);
        GL20.glVertexAttribPointer((int)0, (int)4, (int)5126, (boolean)false, (int)16, (long)0L);
        GL15.glBufferSubData((int)34962, (long)l, (FloatBuffer)this.pd);
        GL20.glEnableVertexAttribArray((int)1);
        GL20.glVertexAttribPointer((int)1, (int)3, (int)5126, (boolean)false, (int)12, (long)(l += (long)this.pd.remaining() * 4L));
        GL15.glBufferSubData((int)34962, (long)l, (FloatBuffer)this.pe);
        GL20.glEnableVertexAttribArray((int)2);
        GL20.glVertexAttribPointer((int)2, (int)2, (int)5126, (boolean)false, (int)8, (long)(l += (long)this.pe.remaining() * 4L));
        this.pk = l;
        GL15.glBufferSubData((int)34962, (long)this.pk, (FloatBuffer)this.pf);
        GL20.glEnableVertexAttribArray((int)3);
        GL20.glVertexAttribPointer((int)3, (int)4, (int)5124, (boolean)false, (int)16, (long)(l += (long)this.pf.remaining() * 4L));
        GL15.glBufferSubData((int)34962, (long)l, (IntBuffer)this.ph);
        GL20.glEnableVertexAttribArray((int)4);
        GL20.glVertexAttribPointer((int)4, (int)4, (int)5126, (boolean)false, (int)16, (long)(l += (long)this.ph.remaining() * 4L));
        GL15.glBufferSubData((int)34962, (long)l, (FloatBuffer)this.pi);
        this.pl = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34963, (int)this.pl);
        GL15.glBufferData((int)34963, (IntBuffer)intBuffer, (int)35044);
        C03253_aKu.iO(C05125_db.iW.aeJ());
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
        this.pb.free();
    }

    public void delete() {
        GL15.glDeleteBuffers((int)this.pj);
        GL15.glDeleteBuffers((int)this.pl);
        this.pd = null;
        this.pe = null;
        this.pf = null;
        this.ph = null;
        this.pi = null;
        C03253_aKu.iO(C05125_db.iW.aeJ());
        C03253_aKu.iP(this.lG);
    }

    public void jX() {
        if (C05125_db.getInstance().fr().legacyGL() ? !C02470_WG.aig() : C06403_k.KV() <= 0) {
            return;
        }
        if (this.pd == null) {
            this.jW();
        }
        Vector4f vector4f = C07002_bi.bBU();
        Vector4f vector4f2 = C07002_bi.G(0.0f, 0.0f, 0.0f, 0.0f);
        Vector3f vector3f = C07002_bi.bBR();
        Vector3f vector3f2 = C07002_bi.N(0.0f, 0.0f, 0.0f);
        float[] fArray = this.pb.kj();
        float[] fArray2 = new float[fArray.length];
        float[] fArray3 = this.pb.kl();
        float[] fArray4 = new float[fArray3.length];
        Matrix4f[] matrix4fArray = this.pc.pH;
        int n = fArray2.length / 4;
        for (int i = 0; i < n; ++i) {
            int n2 = 0;
            for (int j = 0; j < 4; ++j) {
                float f2 = this.pi.get(i * 4 + j);
                if (!(f2 > 0.0f)) continue;
                int n3 = this.ph.get(i * 4 + j);
                vector4f.set(fArray[i * 4], fArray[i * 4 + 1], fArray[i * 4 + 2], 1.0f);
                matrix4fArray[n3].transform(vector4f);
                vector4f2.add((Vector4fc)vector4f.mul(f2));
                vector3f.set(fArray3[i * 3], fArray3[i * 3 + 1], fArray3[i * 3 + 2]);
                matrix4fArray[n3].transformDirection(vector3f);
                vector3f2.add((Vector3fc)vector3f.mul(f2));
                ++n2;
            }
            if (n2 == 0) {
                vector4f2.set(fArray[i * 4], fArray[i * 4 + 1], fArray[i * 4 + 2], 1.0f);
                vector3f2.set(fArray3[i * 3], fArray3[i * 3 + 1], fArray3[i * 3 + 2]);
            }
            fArray2[i * 4] = vector4f2.x;
            fArray2[i * 4 + 1] = vector4f2.y;
            fArray2[i * 4 + 2] = vector4f2.z;
            fArray2[i * 4 + 3] = vector4f2.w;
            fArray4[i * 3] = vector3f2.x;
            fArray4[i * 3 + 1] = vector3f2.y;
            fArray4[i * 3 + 2] = vector3f2.z;
            vector4f2.set(0.0f, 0.0f, 0.0f, 0.0f);
            vector3f2.set(0.0f, 0.0f, 0.0f);
        }
        this.b(fArray2);
        this.c(fArray4);
    }

    private void b(float[] fArray) {
        this.pd.clear();
        this.pd.put(fArray).flip();
    }

    private void c(float[] fArray) {
        this.pe.clear();
        this.pe.put(fArray).flip();
    }

    public void a(C05193_eq c05193_eq) {
        this.a(c05193_eq, null, null);
    }

    public void a(C05193_eq c05193_eq, String string, C02367_UJ c02367_UJ) {
        if (c05193_eq == null || !c05193_eq.visible) {
            return;
        }
        if (this.pd == null) {
            this.jW();
        }
        if (C05125_db.getInstance().fr().legacyGL() && C02470_WG.aig()) {
            this.b(c05193_eq);
            return;
        }
        c05193_eq.ka();
        if (C06403_k.KV() > 0) {
            this.b(c05193_eq, string, c02367_UJ);
            return;
        }
        this.e(c05193_eq);
    }

    private void b(C05193_eq c05193_eq, String string, C02367_UJ c02367_UJ) {
        Runnable runnable = () -> {
            GL15.glBindBuffer((int)34963, (int)this.pl);
            GL11.glDrawElements((int)4, (int)this.pm, (int)5125, (long)0L);
            GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
        };
        Object object = c05193_eq.po == null || string == null || c02367_UJ == null ? null : c05193_eq.po.getResourceLocation();
        C06403_k.N07824_b<Vector4f> n07824_b = new C06403_k.N07824_b<Vector4f>(new C05190_en(this, this.pm, 4, 0, this.pd), new C05191_eo(this, this.pm, 2, 0, this.pf), new C05192_ep(this, this.pm, 3, 0, this.pe), runnable, true, null);
        n07824_b.apa = object;
        n07824_b.apb = string;
        n07824_b.qw = c02367_UJ;
        C06403_k.aoS.renderAsEntity(n07824_b);
    }

    private void b(C05193_eq c05193_eq) {
        if (c05193_eq == null) {
            this.jY();
            return;
        }
        this.c(c05193_eq);
        this.jY();
        if (c05193_eq.po != null) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.minecraft.UN().q(c05193_eq.po);
            this.jY();
        }
        this.d(c05193_eq);
    }

    private void jY() {
        GL11.glVertexPointer((int)4, (int)5126, (int)16, (long)C03202_aJw.getAddress(this.pd));
        GL11.glNormalPointer((int)5126, (int)12, (long)C03202_aJw.getAddress(this.pe));
        GL15.glBindBuffer((int)34962, (int)this.pj);
        GL11.glTexCoordPointer((int)2, (int)5126, (int)8, (long)this.pk);
        GL11.glEnableClientState((int)32884);
        GL11.glEnableClientState((int)32885);
        GL11.glEnableClientState((int)32888);
        GL15.glBindBuffer((int)34963, (int)this.pl);
        GL11.glDrawElements((int)4, (int)this.pm, (int)5125, (long)0L);
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
        GL11.glDisableClientState((int)32884);
        GL11.glDisableClientState((int)32885);
        GL11.glDisableClientState((int)32888);
    }

    private void c(C05193_eq c05193_eq) {
        if (c05193_eq == null || !c05193_eq.visible) {
            return;
        }
        c05193_eq.ka();
        int n = c05193_eq.color;
        float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n & 0xFF) / 255.0f;
        C05125_db.iW.color(f2, f3, f4, c05193_eq.alpha);
        if (c05193_eq.smooth) {
            C05125_db.iW.dg(7425);
        }
    }

    private void d(C05193_eq c05193_eq) {
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (c05193_eq == null) {
            return;
        }
        if (c05193_eq.smooth) {
            C05125_db.iW.dg(7424);
        }
    }

    private void e(C05193_eq c05193_eq) {
        C05125_db.iW.dh(33985);
        C06920_aF.bindLightmap();
        c05193_eq.kb();
        C05125_db.iW.dh(33984);
        C02055_OP c02055_OP = pa.getShaderProgram();
        c02055_OP.enable();
        pa.a(c05193_eq, this);
        C05125_db.iW.aea();
        C05125_db.iW.adZ();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C03253_aKu.iO(this.lG);
        GL11.glDrawElements((int)4, (int)this.pm, (int)5125, (long)0L);
        C03253_aKu.iO(C05125_db.iW.aeJ());
        c02055_OP.disable();
    }
}

