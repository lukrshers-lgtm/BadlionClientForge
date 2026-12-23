/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C02065_OZ {
    private final int width;
    private final int height;
    private final int Wf;
    private final int aEO;

    public C02065_OZ(int n, int n2, int n3, int n4) {
        this.width = n3;
        this.height = n4;
        this.Wf = n2;
        this.aEO = this.cp(n);
    }

    public void cleanUp() {
        GL30.glDeleteFramebuffers((int)this.aEO);
    }

    public void Sc() {
        GL30.glBindFramebuffer((int)36160, (int)this.aEO);
        GL11.glClear((int)16640);
        GL11.glViewport((int)0, (int)0, (int)this.width, (int)this.height);
        GL20.glDrawBuffers((int)0);
    }

    public void Sd() {
        int n = C05125_db.minecraft.Vw().getId();
        GL30.glBindFramebuffer((int)36160, (int)(n == -1 ? 0 : n));
        if (n != -1 && n != 0) {
            GL11.glViewport((int)0, (int)0, (int)C05125_db.minecraft.Vw().getWidth(), (int)C05125_db.minecraft.Vw().getHeight());
        }
        GL20.glDrawBuffers((int)36064);
    }

    private int cp(int n) {
        int n2 = GL30.glGenFramebuffers();
        GL30.glBindFramebuffer((int)36160, (int)n2);
        GL30.glFramebufferTextureLayer((int)36160, (int)36096, (int)n, (int)0, (int)this.Wf);
        GL20.glDrawBuffers((int)0);
        GL30.glBindFramebuffer((int)36160, (int)C05125_db.minecraft.VZ());
        return n2;
    }
}

