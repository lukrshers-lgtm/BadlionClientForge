/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 */
package net.badlion.a;

import net.badlion.a.C01995_NI;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C02000_NN;
import net.badlion.a.C02105_PM;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public abstract class C01994_NH {
    private static final Vector4f aCh = new Vector4f(0.0f, 0.0f, 0.125f, 0.125f);
    protected final Vector3f position = new Vector3f();
    protected final Vector3f aCi = new Vector3f();
    protected final Vector3f aCj = new Vector3f();
    protected int aCk = 0;
    protected int aCl = 40;
    protected float aCm = 0.0f;
    protected float Vh = 0.0f;
    protected float size = 0.1f;
    protected final Vector4f aCn = new Vector4f();
    protected final Vector4f aCo = new Vector4f(1.0f, 1.0f, 1.0f, 1.0f);
    protected int aCp;
    protected final boolean hasGlow;
    private final Vector3f aCq = new Vector3f();
    protected Vector3f aCr = new Vector3f(0.0f, 0.0f, 1.0f);
    private Vector3f aCs = new Vector3f();
    private Quaternionf aCt = new Quaternionf();
    protected boolean aCu = true;
    private float aCv;
    private float aCw;

    public C01994_NH(boolean bl) {
        this.aCp = C02839_aDD.cvy ? 0xF000F0 : C06920_aF.cGe.y << 16 | C06920_aF.cGe.x & 0xFFFF;
        this.hasGlow = bl;
    }

    public final void d(float f2, boolean bl) {
        Vector4f vector4f;
        C02366_UI c02366_UI;
        float f3 = this.size;
        Vector3f vector3f = C07002_bi.N(f3 / 2.0f, f3 / 2.0f, 0.0f);
        Vector3f vector3f2 = C07002_bi.N(f3 / 2.0f, -f3 / 2.0f, 0.0f);
        Vector3f vector3f3 = C07002_bi.N(-f3 / 2.0f, -f3 / 2.0f, 0.0f);
        Vector3f vector3f4 = C07002_bi.N(-f3 / 2.0f, f3 / 2.0f, 0.0f);
        Vector3f vector3f5 = this.bM(f2);
        float f4 = 0.0f;
        float f5 = (float)Math.toRadians(-90.0);
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        if (C05125_db.minecraft.kA() != null) {
            f4 = (float)Math.toRadians(-c02460_Vx.getPlayerViewY());
            f5 = (float)Math.toRadians(c02460_Vx.getPlayerViewX());
        }
        Quaternionf quaternionf = C07002_bi.a(C07002_bi.H(f4, 0.0f, 1.0f, 0.0f));
        Quaternionf quaternionf2 = C07002_bi.a(C07002_bi.H(f5, 1.0f, 0.0f, 0.0f));
        float f6 = (float)c02460_Vx.act();
        float f7 = (float)c02460_Vx.acu();
        float f8 = (float)c02460_Vx.acv();
        Vector3f vector3f6 = C07002_bi.N(f6, f7, f8);
        Quaternionf quaternionf3 = C07002_bi.a(C07002_bi.H(this.bN(f2), this.aCr.x(), this.aCr.y(), this.aCr.z()));
        vector3f.rotate((Quaternionfc)quaternionf3).rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f5);
        vector3f2.rotate((Quaternionfc)quaternionf3).rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f5);
        vector3f3.rotate((Quaternionfc)quaternionf3).rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f5);
        vector3f4.rotate((Quaternionfc)quaternionf3).rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f5);
        if (this instanceof C02000_NN && (c02366_UI = ((C02000_NN)this).Rc()) != null && C04083_ait.s(c02366_UI)) {
            float f9 = C04083_ait.t(c02366_UI);
            vector4f = new Vector3f((float)c02366_UI.bV(f2), (float)c02366_UI.bW(f2), (float)c02366_UI.bX(f2));
            vector3f.sub((Vector3fc)vector4f).mul(f9).add((Vector3fc)vector4f);
            vector3f2.sub((Vector3fc)vector4f).mul(f9).add((Vector3fc)vector4f);
            vector3f3.sub((Vector3fc)vector4f).mul(f9).add((Vector3fc)vector4f);
            vector3f4.sub((Vector3fc)vector4f).mul(f9).add((Vector3fc)vector4f);
        }
        vector3f.sub((Vector3fc)vector3f6);
        vector3f2.sub((Vector3fc)vector3f6);
        vector3f3.sub((Vector3fc)vector3f6);
        vector3f4.sub((Vector3fc)vector3f6);
        c02366_UI = this.aCo;
        int n = this.aCp;
        vector4f = this.aCn;
        C05125_db.ja.A(vector3f.x, vector3f.y, vector3f.z).b(vector4f.x, vector4f.y).B(((Vector4f)c02366_UI).x, ((Vector4f)c02366_UI).y, ((Vector4f)c02366_UI).z, ((Vector4f)c02366_UI).w);
        if (bl) {
            C05125_db.ja.dk(n);
        }
        C05125_db.ja.endVertex();
        C05125_db.ja.A(vector3f2.x, vector3f2.y, vector3f2.z).b(vector4f.x, vector4f.w).B(((Vector4f)c02366_UI).x, ((Vector4f)c02366_UI).y, ((Vector4f)c02366_UI).z, ((Vector4f)c02366_UI).w);
        if (bl) {
            C05125_db.ja.dk(n);
        }
        C05125_db.ja.endVertex();
        C05125_db.ja.A(vector3f3.x, vector3f3.y, vector3f3.z).b(vector4f.z, vector4f.w).B(((Vector4f)c02366_UI).x, ((Vector4f)c02366_UI).y, ((Vector4f)c02366_UI).z, ((Vector4f)c02366_UI).w);
        if (bl) {
            C05125_db.ja.dk(n);
        }
        C05125_db.ja.endVertex();
        C05125_db.ja.A(vector3f4.x, vector3f4.y, vector3f4.z).b(vector4f.z, vector4f.y).B(((Vector4f)c02366_UI).x, ((Vector4f)c02366_UI).y, ((Vector4f)c02366_UI).z, ((Vector4f)c02366_UI).w);
        if (bl) {
            C05125_db.ja.dk(n);
        }
        C05125_db.ja.endVertex();
    }

    public void e(float f2, boolean bl) {
        float f3 = this.size;
        Vector3f vector3f = C07002_bi.N(f3 / 2.0f, f3 / 2.0f, 0.0f);
        Vector3f vector3f2 = C07002_bi.N(f3 / 2.0f, -f3 / 2.0f, 0.0f);
        Vector3f vector3f3 = C07002_bi.N(-f3 / 2.0f, -f3 / 2.0f, 0.0f);
        Vector3f vector3f4 = C07002_bi.N(-f3 / 2.0f, f3 / 2.0f, 0.0f);
        float f4 = this.bM(f2).x();
        float f5 = this.bM(f2).y();
        float f6 = this.bM(f2).z() + 0.1f;
        Quaternionf quaternionf = C07002_bi.a(C07002_bi.H(this.bN(f2), 0.0f, 0.0f, 1.0f));
        vector3f.rotate((Quaternionfc)quaternionf).add(f4, f5, f6);
        vector3f2.rotate((Quaternionfc)quaternionf).add(f4, f5, f6);
        vector3f3.rotate((Quaternionfc)quaternionf).add(f4, f5, f6);
        vector3f4.rotate((Quaternionfc)quaternionf).add(f4, f5, f6);
        Vector4f vector4f = this.aCo;
        Vector4f vector4f2 = this.aCn;
        int n = this.aCp;
        C05125_db.ja.A(vector3f.x, vector3f.y, vector3f.z).b(vector4f2.x, vector4f2.y).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w);
        if (bl) {
            C05125_db.ja.dk(n);
        }
        C05125_db.ja.endVertex();
        C05125_db.ja.A(vector3f2.x, vector3f2.y, vector3f2.z).b(vector4f2.x, vector4f2.w).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w);
        if (bl) {
            C05125_db.ja.dk(n);
        }
        C05125_db.ja.endVertex();
        C05125_db.ja.A(vector3f3.x, vector3f3.y, vector3f3.z).b(vector4f2.z, vector4f2.w).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w);
        if (bl) {
            C05125_db.ja.dk(n);
        }
        C05125_db.ja.endVertex();
        C05125_db.ja.A(vector3f4.x, vector3f4.y, vector3f4.z).b(vector4f2.z, vector4f2.y).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w);
        if (bl) {
            C05125_db.ja.dk(n);
        }
        C05125_db.ja.endVertex();
    }

    public abstract void a(Vector3fc var1);

    public void bL(float f2) {
    }

    public void tick() {
        this.aCi.set((Vector3fc)this.position);
        this.aCm = this.Vh;
        this.position.add((Vector3fc)this.aCj);
        ++this.aCk;
    }

    public void f(float f2, boolean bl) {
        this.a(f2, bl, false);
    }

    public void a(float f2, boolean bl, boolean bl2) {
        if (!this.QS() || !C01995_NI.QX().isSupported()) {
            return;
        }
        Vector4f vector4f = C07002_bi.a((Vector4fc)this.aCn);
        Vector4f vector4f2 = C07002_bi.a((Vector4fc)this.aCo);
        float f3 = this.size;
        C01994_NH.a(C01995_NI.aCx, this.aCn);
        this.a(C01995_NI.aCy);
        this.size *= 1.5f;
        if (bl2) {
            this.d(f2, bl);
        } else {
            this.e(f2, bl);
        }
        this.aCn.set((Vector4fc)vector4f);
        this.a(vector4f2);
        this.size = f3;
    }

    public boolean QK() {
        return false;
    }

    public boolean isDead() {
        return this.aCk >= this.aCl;
    }

    public Vector3f bM(float f2) {
        this.aCi.lerp((Vector3fc)this.position, f2, this.aCq);
        this.aCq.rotate((Quaternionfc)this.aCt);
        return this.aCq.add((Vector3fc)this.aCs);
    }

    public float bN(float f2) {
        return C02524_XH.e(f2, this.aCm, this.Vh);
    }

    public final Vector3f QL() {
        return this.position;
    }

    public final Vector3f QM() {
        return this.aCj;
    }

    public final void QN() {
        this.aCi.set((Vector3fc)this.position);
    }

    public final <T extends C01994_NH> T b(Vector3fc vector3fc) {
        this.aCi.set(vector3fc);
        this.position.set(vector3fc);
        return (T)this;
    }

    public final <T extends C01994_NH> T k(float f2, float f3, float f4) {
        this.aCi.set(f2, f3, f4);
        this.position.set(f2, f3, f4);
        return (T)this;
    }

    public Vector3f getPosition() {
        return this.position;
    }

    public final void b(Vector3f vector3f) {
        this.aCj.set((Vector3fc)vector3f);
    }

    public final void l(float f2, float f3, float f4) {
        this.aCj.set(f2, f3, f4);
    }

    public Vector4f QO() {
        return this.aCo;
    }

    public final void a(Vector4f vector4f) {
        this.aCo.set((Vector4fc)vector4f);
    }

    public int QP() {
        return this.aCk;
    }

    public void cm(int n) {
        this.aCk = n;
    }

    public int QQ() {
        return this.aCk;
    }

    public void cn(int n) {
        this.aCk = n;
    }

    public float getSize() {
        return this.size;
    }

    public void setSize(float f2) {
        this.size = f2;
    }

    public Vector4f QR() {
        return this.aCn;
    }

    public boolean QS() {
        return this.hasGlow;
    }

    public Vector3f QT() {
        return this.aCs;
    }

    public void c(Vector3f vector3f) {
        if (this.aCu) {
            this.aCs = vector3f;
        } else {
            this.b((Vector3fc)this.getPosition().add((Vector3fc)vector3f));
        }
    }

    public Quaternionf QU() {
        return this.aCt;
    }

    public void a(Quaternionf quaternionf) {
        if (this.aCu) {
            this.aCt = quaternionf;
        }
    }

    public float QV() {
        return this.aCv;
    }

    public float QW() {
        return this.aCw;
    }

    public void H(float f2, float f3) {
        this.aCv = f2;
    }

    protected static Vector4f a(C02105_PM c02105_PM, Vector4f vector4f) {
        if (c02105_PM != null) {
            int n = C01996_NJ.QZ().QY().getTextureWidth();
            int n2 = C01996_NJ.QZ().QY().getTextureHeight();
            float f2 = c02105_PM.cs(n);
            float f3 = c02105_PM.cu(n);
            float f4 = c02105_PM.ct(n2);
            float f5 = c02105_PM.cv(n2);
            return vector4f.set(f2, f4, f3, f5);
        }
        return vector4f.set((Vector4fc)aCh);
    }
}

