/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL15
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C05125_db;
import org.lwjgl.opengl.GL15;

public class C06978_bK {
    private static final int cIy;
    private final int id;
    private final int type = cIy;
    private boolean cIz;
    private boolean cIA;
    private boolean cIB;
    private long cIC;

    protected C06978_bK() {
        this.id = GL15.glGenQueries();
    }

    public void start() {
        GL15.glBeginQuery((int)this.type, (int)this.id);
        this.cIz = true;
    }

    public void end() {
        GL15.glEndQuery((int)this.type);
        this.cIC = System.currentTimeMillis();
    }

    public void delete() {
        GL15.glDeleteQueries((int)this.id);
    }

    private boolean bCJ() {
        return GL15.glGetQueryObjecti((int)this.id, (int)34919) == 1;
    }

    private int getResult() {
        this.cIA = true;
        return GL15.glGetQueryObjecti((int)this.id, (int)34918);
    }

    private void reset() {
        this.cIB = false;
        this.cIA = false;
        this.cIz = false;
    }

    public boolean hD(boolean bl) {
        if (!this.cIA && this.bCJ()) {
            this.cIB = this.getResult() == 0;
            return this.cIB;
        }
        if (this.cIA) {
            long l = System.currentTimeMillis();
            int n = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getOcclusionCulling().getSpeed();
            if (bl || l - this.cIC > (long)n) {
                this.reset();
            }
        }
        return this.cIB;
    }

    public boolean bCK() {
        return this.cIz;
    }

    public static void init() {
    }

    static {
        int n = 35092;
        if (C05125_db.iW.aeE()) {
            n = 35887;
        }
        cIy = n;
    }
}

