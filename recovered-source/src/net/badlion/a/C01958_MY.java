/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import net.badlion.a.C01957_MX;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;

class C01958_MY
implements Runnable {
    final /* synthetic */ C01957_MX azZ;

    C01958_MY(C01957_MX c01957_MX) {
        this.azZ = c01957_MX;
    }

    @Override
    public void run() {
        GL15.glDeleteBuffers((int)C01957_MX.b(this.azZ));
        if (C01957_MX.c(this.azZ)) {
            GL30.glDeleteVertexArrays((int)C01957_MX.d(this.azZ));
        }
    }
}

