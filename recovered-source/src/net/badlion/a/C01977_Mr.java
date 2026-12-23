/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL31
 *  org.lwjgl.opengl.GL45
 */
package net.badlion.a;

import net.badlion.a.C01975_Mp;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL31;
import org.lwjgl.opengl.GL45;

public class C01977_Mr {
    private final int awo;
    private int alI;
    private int awp;
    private final C01975_Mp awq;
    private final Runnable awr;
    private int size;
    private final int format;

    public C01977_Mr(int n, int n2, int n3, Runnable runnable) {
        this.format = n;
        this.size = n2;
        this.awo = n3;
        this.alI = GL11.glGenTextures();
        this.awp = GL45.glCreateBuffers();
        this.awq = new C01975_Mp(n2);
        this.awr = runnable;
        GL45.glNamedBufferStorage((int)this.awp, (long)n2, (int)256);
        GL11.glBindTexture((int)35882, (int)this.alI);
        GL11.glTexParameteri((int)3553, (int)10241, (int)9728);
        GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
        GL31.glTexBuffer((int)35882, (int)n, (int)this.awp);
        GL11.glBindTexture((int)35882, (int)0);
    }

    public int NT() {
        return this.alI;
    }

    public int NU() {
        return this.awp;
    }

    public int bK(int n) {
        long l = this.awq.l(n);
        if (l == -1L) {
            if (!this.bL(n)) {
                return -1;
            }
            l = this.awq.l(n);
            if (l == -1L) {
                throw new RuntimeException("Failed to grow? " + n);
            }
        }
        return (int)l;
    }

    private boolean bL(int n) {
        int n2 = this.size + (n = Math.max(16384, n));
        if (n2 > this.awo) {
            this.awr.run();
            return false;
        }
        int n3 = GL45.glCreateBuffers();
        GL45.glNamedBufferStorage((int)n3, (long)n2, (int)256);
        this.awq.bJ(n);
        GL45.glCopyNamedBufferSubData((int)this.awp, (int)n3, (long)0L, (long)0L, (long)this.size);
        GL15.glDeleteBuffers((int)this.awp);
        GL11.glBindTexture((int)35882, (int)this.alI);
        GL31.glTexBuffer((int)35882, (int)this.format, (int)n3);
        GL11.glBindTexture((int)35882, (int)0);
        this.awp = n3;
        this.size = n2;
        return true;
    }

    public void bM(int n) {
        this.awq.free(n);
    }

    public void delete() {
        if (this.alI == -1) {
            return;
        }
        GL11.glDeleteTextures((int)this.alI);
        GL15.glDeleteBuffers((int)this.awp);
        this.alI = -1;
        this.awp = -1;
    }
}

