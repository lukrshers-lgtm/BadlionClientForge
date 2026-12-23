/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import org.lwjgl.opengl.GL11;

public class C03251_aKs {
    private final int unpackSkipPixels = GL11.glGetInteger((int)3316);
    private final int unpackSkipRows = GL11.glGetInteger((int)3315);
    private final int unpackRowLength = GL11.glGetInteger((int)3314);
    private final int unpackAlignment = GL11.glGetInteger((int)3317);
    private final int packAlignment = GL11.glGetInteger((int)3333);

    public void bDW() {
        this.X(this.unpackSkipPixels, this.unpackSkipRows, this.unpackRowLength, this.unpackAlignment);
    }

    public void X(int n, int n2, int n3, int n4) {
        GL11.glPixelStorei((int)3316, (int)n);
        GL11.glPixelStorei((int)3315, (int)n2);
        GL11.glPixelStorei((int)3314, (int)n3);
        GL11.glPixelStorei((int)3317, (int)n4);
    }

    public void bDX() {
        this.iN(this.packAlignment);
    }

    public void iN(int n) {
        GL11.glPixelStorei((int)3333, (int)n);
    }
}

