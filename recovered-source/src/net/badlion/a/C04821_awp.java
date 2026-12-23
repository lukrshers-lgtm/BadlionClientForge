/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.badlion.a.C04820_awo;
import net.badlion.a.C04822_awq;
import org.lwjgl.opengl.GL11;

public class C04821_awp
implements C04820_awo {
    private static final ByteBuffer ckj = ByteBuffer.allocateDirect(9216);
    private final C04822_awq ckk;
    private final int aaS;

    C04821_awp(C04822_awq c04822_awq) {
        this.ckk = c04822_awq;
        this.aaS = GL11.glGenTextures();
        int n = 768;
        GL11.glBindTexture((int)3553, (int)this.aaS);
        GL11.glTexImage2D((int)3553, (int)0, (int)6408, (int)n, (int)n, (int)0, (int)6408, (int)5121, (IntBuffer)null);
        GL11.glTexParameteri((int)3553, (int)10241, (int)9728);
        GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
        GL11.glTexParameteri((int)3553, (int)10242, (int)33069);
        GL11.glTexParameteri((int)3553, (int)10243, (int)33069);
        GL11.glBindTexture((int)3553, (int)0);
    }

    public void b(int n, int n2, int[] nArray) {
        ckj.clear();
        ckj.asIntBuffer().put(nArray);
        ckj.rewind();
        GL11.glPixelStorei((int)3314, (int)48);
        GL11.glPixelStorei((int)3317, (int)4);
        GL11.glPixelStorei((int)3316, (int)0);
        GL11.glPixelStorei((int)3315, (int)0);
        GL11.glBindTexture((int)3553, (int)this.aaS);
        GL11.glTexSubImage2D((int)3553, (int)0, (int)(n * 48), (int)(n2 * 48), (int)48, (int)48, (int)6408, (int)5121, (ByteBuffer)ckj);
        GL11.glPixelStorei((int)3314, (int)0);
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public int Da() {
        return this.aaS;
    }

    @Override
    public void cleanUp() {
        GL11.glDeleteTextures((int)this.aaS);
    }

    @Override
    public void recycle() {
        this.ckk.a(this);
    }
}

