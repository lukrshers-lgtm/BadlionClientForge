/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.util.C06908_U;

public class C06294_ze {
    private float x;
    private float y;
    private float Vd;
    private float Ve;
    private float Vf;
    private float Vg;
    private float Vh;
    private float Vi;
    private C06908_U color;

    C06294_ze(float f2, float f3, float f4, C06908_U c06908_U) {
        this.x = f2;
        this.y = f3;
        this.Vf = (float)(Math.random() + (double)0.1f) * 0.5f * 0.75f * f4;
        this.Vg = (float)(Math.random() + (double)0.1f) * 0.5f * 0.75f * f4;
        this.Vd = ((float)Math.random() - 0.5f) * 200.0f;
        this.Ve = 240.0f + ((float)Math.random() - 0.5f) * 200.0f;
        this.Vh = (float)Math.PI * 2 * (float)Math.random();
        this.Vi = (float)Math.PI * 2 * (float)(Math.random() + (double)0.2f) * 10.0f;
        this.color = c06908_U;
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public float At() {
        return this.Vd;
    }

    public float Au() {
        return this.Ve;
    }

    public float Av() {
        return this.Vf;
    }

    public float Aw() {
        return this.Vg;
    }

    public float getRotation() {
        return this.Vh;
    }

    public float Ax() {
        return this.Vi;
    }

    public C06908_U Ay() {
        return this.color;
    }

    public void setX(float f2) {
        this.x = f2;
    }

    public void setY(float f2) {
        this.y = f2;
    }

    public void ag(float f2) {
        this.Vd = f2;
    }

    public void ah(float f2) {
        this.Ve = f2;
    }

    public void ai(float f2) {
        this.Vh = f2;
    }
}

