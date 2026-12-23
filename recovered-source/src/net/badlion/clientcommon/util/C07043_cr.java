/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL12
 *  org.lwjgl.opengl.GL43
 */
package net.badlion.clientcommon.util;

import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL43;

public class C07043_cr {
    int aAT;
    int size;
    int width;
    int height;

    public C07043_cr(int n, int n2, int n3) {
        this.size = n;
        this.width = n2;
        this.height = n3;
        this.aAT = GL11.glGenTextures();
        GL11.glBindTexture((int)35866, (int)this.aAT);
        GL11.glTexParameteri((int)35866, (int)10241, (int)9728);
        GL11.glTexParameteri((int)35866, (int)10240, (int)9728);
        GL11.glTexParameterf((int)35866, (int)33082, (float)0.0f);
        GL11.glTexParameterf((int)35866, (int)34049, (float)0.0f);
        GL11.glTexParameteri((int)35866, (int)33085, (int)0);
        GL12.glTexImage3D((int)35866, (int)0, (int)32856, (int)n2, (int)n3, (int)n, (int)0, (int)32993, (int)5121, (ByteBuffer)null);
        GL11.glBindTexture((int)35866, (int)0);
    }

    public void ce(int n, int n2) {
        GL43.glCopyImageSubData((int)n, (int)3553, (int)0, (int)0, (int)0, (int)0, (int)this.aAT, (int)35866, (int)0, (int)0, (int)0, (int)n2, (int)this.width, (int)this.height, (int)1);
    }

    public void bind() {
        GL11.glBindTexture((int)35866, (int)this.aAT);
    }

    public int getSize() {
        return this.size;
    }
}

