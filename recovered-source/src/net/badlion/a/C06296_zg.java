/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06310_zu;

public class C06296_zg {
    private boolean enabled = false;
    private boolean Vs = false;
    private boolean Vt = false;
    private int x = -1;
    private int y = -1;
    private int width = -1;
    private int height = -1;
    private float radius = 3.0f;
    private C06310_zu<?> Vu = null;
    private boolean Vv;

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isOverlay() {
        return this.Vs;
    }

    public boolean AB() {
        return this.Vt;
    }

    public int getX() {
        if (this.Vu != null) {
            return (int)this.Vu.getX();
        }
        return this.x;
    }

    public int getY() {
        if (this.Vu != null) {
            return (int)this.Vu.getY();
        }
        return this.y;
    }

    public int getWidth() {
        if (this.Vu != null) {
            return (int)this.Vu.getWidth();
        }
        return this.width;
    }

    public int getHeight() {
        if (this.Vu != null) {
            return (int)this.Vu.getHeight();
        }
        return this.height;
    }

    public C06296_zg be(boolean bl) {
        this.enabled = bl;
        return this;
    }

    public C06296_zg bf(boolean bl) {
        this.Vs = bl;
        return this;
    }

    public C06296_zg h(int n, int n2, int n3, int n4) {
        this.Vt = true;
        this.x = n;
        this.y = n2;
        this.width = n3;
        this.height = n4;
        return this;
    }

    public C06296_zg v(C06310_zu<?> c06310_zu) {
        this.Vt = true;
        this.Vu = c06310_zu;
        return this;
    }

    public C06296_zg bg(boolean bl) {
        this.Vt = bl;
        return this;
    }

    public C06296_zg am(float f2) {
        this.radius = f2;
        return this;
    }

    public float getRadius() {
        return this.radius;
    }

    public boolean AC() {
        return this.Vv;
    }

    public C06296_zg bh(boolean bl) {
        this.Vv = bl;
        return this;
    }
}

