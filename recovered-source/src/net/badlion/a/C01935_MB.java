/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06906_S;
import net.badlion.clientcommon.util.C07043_cr;
import org.lwjgl.opengl.GL11;

public final class C01935_MB {
    private final C06906_S axw;
    private int axx = -1;
    private int axy = -1;

    public C01935_MB() {
        int n;
        while ((n = GL11.glGetError()) != 0) {
            System.out.println("old error: " + n);
        }
        C05125_db.iW.dh(33986);
        this.axw = new C06906_S(new C07043_cr(128, 64, 64));
        C05125_db.iW.dh(33984);
    }

    public void Os() {
        if (this.axx == -1) {
            this.axx = C05125_db.minecraft.UN().b(C05125_db.jd.n("minecraft", "textures/entity/steve.png"), true);
            this.axw.ih(this.axx);
        }
        if (this.axy == -1) {
            this.axy = C05125_db.minecraft.UN().b(C05125_db.jd.n("minecraft", "textures/entity/alex.png"), true);
            this.axw.ih(this.axy);
        }
    }

    public void reset() {
        this.axw.clear();
        if (this.axx != -1) {
            this.axw.ih(this.axx);
        }
        if (this.axy != -1) {
            this.axw.ih(this.axy);
        }
    }

    public boolean isFull() {
        return this.axw.isFull();
    }

    public C07043_cr Ot() {
        return this.axw.Ot();
    }
}

