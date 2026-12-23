/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL15
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06925_aK;
import org.lwjgl.opengl.GL15;

public class C03252_aKt {
    private final C06925_aK amP;
    private final float[] cJS;
    private final int anx;
    private int cKy = 0;
    private int cKz;

    public C03252_aKt() {
        this(1024, 1024);
    }

    public C03252_aKt(int n, int n2) {
        this.amP = new C06925_aK(n2);
        this.cJS = new float[n];
        this.anx = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.anx);
        GL15.glBufferData((int)34962, (long)this.amP.bBA().capacity(), (int)35048);
        this.cKz = this.amP.bBA().capacity();
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
    }

    public void gJ() {
        this.bDY();
        this.amP.flip();
    }

    public void bind() {
        this.hE(false);
    }

    public void hE(boolean bl) {
        int n = this.amP.bBA().limit();
        GL15.glBindBuffer((int)34962, (int)this.anx);
        if (this.cKz < n || bl && this.cKz != n) {
            GL15.glBufferData((int)34962, (FloatBuffer)this.amP.bBA(), (int)35048);
            this.cKz = n;
        } else {
            GL15.glBufferSubData((int)34962, (long)0L, (FloatBuffer)this.amP.bBA());
        }
    }

    public void My() {
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
    }

    public void clear() {
        this.amP.clear();
    }

    public void ed(float f2) {
        this.cJS[this.cKy++] = f2;
        if (this.cKy >= this.cJS.length) {
            this.bDY();
        }
    }

    public void d(float ... fArray) {
        for (float f2 : fArray) {
            this.ed(f2);
        }
    }

    private void bDY() {
        if (this.cKy > 0) {
            this.amP.a(this.cJS, 0, this.cKy);
            this.cKy = 0;
        }
    }
}

