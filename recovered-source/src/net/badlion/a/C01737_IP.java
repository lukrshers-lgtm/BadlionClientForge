/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import org.lwjgl.opengl.GL11;

public class C01737_IP {
    private int alI = GL11.glGenTextures();
    private int width;
    private int height;

    public C01737_IP() {
        C05125_db.iW.cw(this.alI);
        GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
        GL11.glTexParameteri((int)3553, (int)10241, (int)9728);
        C05125_db.iW.cw(0);
    }

    public void setWidth(int n) {
        this.width = n;
    }

    public void setHeight(int n) {
        this.height = n;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public int Da() {
        return this.alI;
    }

    public void free() {
        if (C05125_db.minecraft.isMainThread()) {
            GL11.glDeleteTextures((int)this.alI);
        } else {
            C05125_db.minecraft.q(() -> GL11.glDeleteTextures((int)this.alI));
        }
        this.alI = -1;
    }
}

