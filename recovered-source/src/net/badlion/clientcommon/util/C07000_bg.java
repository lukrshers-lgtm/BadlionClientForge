/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL15
 */
package net.badlion.clientcommon.util;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.badlion.a.C05125_db;
import org.lwjgl.opengl.GL15;

public class C07000_bg {
    private final N08582_a cGH;
    private final int target;
    private final int anx;
    private final int cGI;
    private final float cGJ;
    private long cGK = -1L;

    public C07000_bg(int n, int n2, int n3, float f2, int n4) {
        this.target = n;
        this.anx = n2;
        this.cGI = n3;
        this.cGJ = f2;
        this.cGK = n4 == 0 ? -1L : (long)n4;
        this.cGH = N08582_a.getBufferObjectType(n);
        if (n != 34962 && n != 34963 && n != 37074) {
            throw new RuntimeException("Unsupported target: " + this.target);
        }
    }

    public C07000_bg(int n, int n2) {
        this(n, n2, 0.75f);
    }

    public C07000_bg(int n, int n2, float f2) {
        this.target = n;
        this.anx = GL15.glGenBuffers();
        this.cGI = n2;
        this.cGJ = f2;
        this.cGH = N08582_a.getBufferObjectType(n);
    }

    public void h(ByteBuffer byteBuffer) {
        GL15.glBindBuffer((int)this.target, (int)this.anx);
        long l = byteBuffer.remaining();
        if (this.aI(l)) {
            GL15.glBufferData((int)this.target, (ByteBuffer)byteBuffer, (int)this.cGI);
            this.cGK = l;
            return;
        }
        GL15.glBufferSubData((int)this.target, (long)0L, (ByteBuffer)byteBuffer);
    }

    public void b(IntBuffer intBuffer) {
        GL15.glBindBuffer((int)this.target, (int)this.anx);
        long l = (long)intBuffer.remaining() * 4L;
        if (this.aI(l)) {
            GL15.glBufferData((int)this.target, (IntBuffer)intBuffer, (int)this.cGI);
            this.cGK = l;
            return;
        }
        GL15.glBufferSubData((int)this.target, (long)0L, (IntBuffer)intBuffer);
    }

    public void d(FloatBuffer floatBuffer) {
        GL15.glBindBuffer((int)this.target, (int)this.anx);
        long l = (long)floatBuffer.remaining() * 4L;
        if (this.aI(l)) {
            GL15.glBufferData((int)this.target, (FloatBuffer)floatBuffer, (int)this.cGI);
            this.cGK = l;
            return;
        }
        GL15.glBufferSubData((int)this.target, (long)0L, (FloatBuffer)floatBuffer);
    }

    public int byL() {
        return this.anx;
    }

    public void delete() {
        GL15.glDeleteBuffers((int)this.anx);
    }

    public void aWE() {
        GL15.glBindBuffer((int)this.target, (int)this.anx);
    }

    public void restore() {
        this.cGH.restore();
    }

    private boolean aI(long l) {
        return this.cGK == -1L || l > this.cGK || (float)((double)l / (double)this.cGK) < this.cGJ;
    }

    private static enum N08582_a {
        VERTEX(34962),
        ELEMENT(34963),
        DRAW_INDIRECT(36671),
        SHADER(37074);

        private static final N08582_a[] VALUES;
        private final int target;

        private N08582_a(int n2) {
            this.target = n2;
        }

        public void restore() {
            switch (this) {
                case VERTEX: {
                    GL15.glBindBuffer((int)this.target, (int)C05125_db.iW.aeK());
                    break;
                }
                case ELEMENT: {
                    GL15.glBindBuffer((int)this.target, (int)C05125_db.iW.aeL());
                }
            }
        }

        public static N08582_a getBufferObjectType(int n) {
            for (N08582_a n08582_a : VALUES) {
                if (n08582_a.target != n) continue;
                return n08582_a;
            }
            throw new RuntimeException("Unsupported buffer target: " + n);
        }

        static {
            VALUES = N08582_a.values();
        }
    }
}

