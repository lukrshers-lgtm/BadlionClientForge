/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01865_Kl;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;

public abstract class C01863_Kj {
    protected boolean initialized = false;

    public boolean isInitialized() {
        return this.initialized;
    }

    public void invalidate() {
        this.initialized = false;
    }

    public abstract float Ky();

    public void a(C06310_zu<?> c06310_zu, C01863_Kj c01863_Kj, C06310_zu<?> c06310_zu2, N02659_a n02659_a) {
        this.initialized = true;
    }

    public abstract C01865_Kl Kz();

    public abstract String KA();

    public float getScaleFactor() {
        return C05125_db.getInstance().fu().hy().getScaleFactor();
    }

    public C01863_Kj KC() {
        return (C01863_Kj)super.clone();
    }

    public /* synthetic */ Object clone() {
        return this.KC();
    }

    public static enum N02659_a {
        WIDTH,
        HEIGHT;

    }
}

