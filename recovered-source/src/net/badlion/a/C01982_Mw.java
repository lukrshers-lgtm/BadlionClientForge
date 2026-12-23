/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL31
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01936_MC;
import net.badlion.a.C01937_MD;
import net.badlion.a.C01938_ME;
import net.badlion.a.ModelBatchRenderer;
import net.badlion.clientcommon.util.C06925_aK;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL31;

public class C01982_Mw {
    private final C06925_aK awE = new C06925_aK();
    private int asp;
    private int awF = -1;
    private int asn;
    private int awG = -1;
    private final float[] awH = new float[768];
    private final Matrix4f awI = new Matrix4f().set(new float[16]);
    private ModelBatchRenderer awJ;
    private C01938_ME awK;
    private final int size = 100000;

    public C01982_Mw(int n, int n2, ModelBatchRenderer modelBatchRenderer) {
        this.asp = n;
        this.asn = n2;
        this.awJ = modelBatchRenderer;
        this.awK = new C01938_ME(this.size);
    }

    public void a(C01937_MD c01937_MD) {
        this.Ob();
        this.awE.clear();
        List<C01936_MC> list = c01937_MD.Pd();
        this.z(list);
        this.y(list);
        List<C01936_MC> list2 = c01937_MD.Pe();
        this.z(list2);
        this.y(list2);
        Map<Class<?>, Map<String, List<C01936_MC>>> map = c01937_MD.Pf();
        for (Map<String, List<C01936_MC>> map2 : map.values()) {
            for (List<C01936_MC> list3 : map2.values()) {
                this.z(list3);
                this.y(list3);
            }
        }
        this.Oa();
    }

    private void Oa() {
        GL15.glBindBuffer((int)37074, (int)this.asn);
        if (this.awG == -1) {
            this.getClass();
            GL15.glBufferData((int)37074, (long)100000L, (int)35048);
            this.awG = this.size;
        }
        if (this.awG != this.awK.Pm()) {
            C01982_Mw.Oc();
            int n = GL15.glGenBuffers();
            GL15.glBindBuffer((int)36663, (int)n);
            GL15.glBufferData((int)36663, (long)this.awG, (int)35041);
            GL31.glCopyBufferSubData((int)37074, (int)36663, (long)0L, (long)0L, (long)this.awG);
            GL15.glBindBuffer((int)36663, (int)0);
            GL15.glBindBuffer((int)36662, (int)n);
            GL15.glBufferData((int)37074, (long)this.awK.Pm(), (int)35048);
            GL31.glCopyBufferSubData((int)36662, (int)37074, (long)0L, (long)0L, (long)this.awG);
            GL15.glBindBuffer((int)36662, (int)0);
            GL15.glDeleteBuffers((int)n);
            this.awG = this.awK.Pm();
            C01982_Mw.Oc();
        }
        FloatBuffer floatBuffer = this.awK.ayG.bBA();
        List<C01938_ME.N02749_b> list = this.awK.Pl();
        for (C01938_ME.N02749_b n02749_b : list) {
            floatBuffer.limit(n02749_b.Po());
            floatBuffer.position(n02749_b.ayK);
            GL15.glBufferSubData((int)37074, (long)n02749_b.start, (FloatBuffer)floatBuffer);
        }
        GL15.glBindBuffer((int)37074, (int)0);
        this.awK.ayG.clear();
        this.awK.ayH.clear();
        this.awE.flip();
        GL15.glBindBuffer((int)34962, (int)this.asp);
        int n = this.awE.bBA().remaining();
        if (this.awF == -1 || n > this.awF || n < this.awF / 2) {
            GL15.glBufferData((int)34962, (FloatBuffer)this.awE.bBA(), (int)35048);
            this.awF = n;
        } else {
            GL15.glBufferSubData((int)34962, (long)0L, (FloatBuffer)this.awE.bBA());
        }
        GL15.glBindBuffer((int)34962, (int)0);
    }

    private void y(List<C01936_MC> list) {
        C06925_aK c06925_aK = this.awE;
        c06925_aK.ensureCapacity(list.size() * 24);
        for (C01936_MC c01936_MC : list) {
            c01936_MC.a(c06925_aK);
        }
    }

    private void Ob() {
        this.awJ.Oh().a(this.awK);
    }

    private void z(List<C01936_MC> list) {
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            C01936_MC c01936_MC = list.get(i);
            if (!c01936_MC.OU()) continue;
            long l = c01936_MC.OH();
            int n2 = c01936_MC.On();
            Matrix4f[] matrix4fArray = c01936_MC.OO();
            for (int j = 0; j < n2; ++j) {
                if ((l >>> j & 1L) == 1L) {
                    matrix4fArray[j].get(this.awH, j * 16);
                    continue;
                }
                this.awI.get(this.awH, j * 16);
            }
            C01938_ME.N02748_a n02748_a = this.awK.a(this.awH, n2 * 16, c01936_MC.OV());
            c01936_MC.a(n02748_a);
            c01936_MC.bZ(n02748_a.start / 64);
            c01936_MC.df(false);
            c01936_MC.Ov();
        }
    }

    public static void Oc() {
    }
}

