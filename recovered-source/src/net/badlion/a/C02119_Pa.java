/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL12
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02061_OV;
import net.badlion.a.C02122_Pd;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

public class C02119_Pa {
    private final List<C02122_Pd> aEP = new ArrayList<C02122_Pd>();
    private final int aEQ;
    private final FloatBuffer aER;
    private Vector3f aES = new Vector3f();
    private boolean Sb = false;
    private int aET;

    public C02119_Pa(C02061_OV c02061_OV, int n, int n2, double d2) {
        this.aEQ = n;
        this.aET = this.aE(n2, n2);
        for (int i = 0; i < n; ++i) {
            this.aEP.add(new C02122_Pd(c02061_OV, this.aET, i, n2));
        }
        this.aER = BufferUtils.createFloatBuffer((int)(16 * n));
        this.m(d2);
    }

    private int aE(int n, int n2) {
        int n3 = GL11.glGenTextures();
        GL11.glBindTexture((int)35866, (int)n3);
        GL11.glTexParameteri((int)35866, (int)10240, (int)9729);
        GL11.glTexParameteri((int)35866, (int)10241, (int)9729);
        GL11.glTexParameteri((int)35866, (int)10242, (int)33069);
        GL11.glTexParameteri((int)35866, (int)10243, (int)33069);
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer((int)4);
        floatBuffer.put(1.0f).put(1.0f).put(1.0f).put(1.0f).flip();
        C05125_db.jh.a(35866, 4100, floatBuffer);
        GL12.glTexImage3D((int)35866, (int)0, (int)33190, (int)n, (int)n2, (int)this.aEQ, (int)0, (int)6402, (int)5121, (ByteBuffer)null);
        GL11.glBindTexture((int)35866, (int)0);
        return n3;
    }

    public void Se() {
        Vector3f vector3f = C05125_db.jx.RR();
        Vector3f vector3f2 = C07002_bi.N(0.0f, 0.0f, 0.0f);
        this.aES = vector3f2.sub((Vector3fc)vector3f).normalize();
        this.aER.clear();
        for (C02122_Pd c02122_Pd : this.aEP) {
            c02122_Pd.So();
            c02122_Pd.b(this.aER);
        }
        this.aER.rewind();
        C06920_aF.glPushMatrix();
        this.Sb = true;
    }

    public void Sf() {
        C06920_aF.glPopMatrix();
        this.Sb = false;
    }

    public void cq(int n) {
        GL11.glDeleteTextures((int)this.aET);
        this.aET = this.aE(n, n);
        int n2 = 0;
        for (C02122_Pd c02122_Pd : this.aEP) {
            c02122_Pd.H(this.aET, n2, n);
            ++n2;
        }
    }

    public void m(double d2) {
        float[] fArray = new float[]{0.0f, 0.1f, 0.3f, 1.0f};
        int n = 0;
        for (C02122_Pd c02122_Pd : this.aEP) {
            c02122_Pd.J(fArray[n], fArray[n + 1]);
            ++n;
        }
    }

    public FloatBuffer Sg() {
        return this.aER;
    }

    public int Sh() {
        return this.aEQ;
    }

    public List<C02122_Pd> Si() {
        return this.aEP;
    }

    public FloatBuffer Sj() {
        return this.aEP.get(this.aEP.size() - 1).SB();
    }

    public FloatBuffer Sk() {
        return this.aEP.get(this.aEP.size() - 1).SC();
    }

    public Vector3f Sl() {
        return this.aES;
    }

    public int Sm() {
        return this.aET;
    }

    public boolean ei() {
        return this.Sb;
    }
}

