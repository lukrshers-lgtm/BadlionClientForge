/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import net.badlion.a.C02524_XH;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C04009_ahY;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C04008_ahX
extends C04006_ahV {
    private static final double bgh = 15.0;
    private static final double bgi = 1.5;
    private static final double bgj = 15.0;
    private Vector3f bgk;
    private Vector3f bgl;
    private double bgm = 0.0;
    private long bgn;

    public C04008_ahX(C04009_ahY c04009_ahY) {
        super(c04009_ahY);
    }

    @Override
    protected void aBC() {
        this.bgk = null;
    }

    @Override
    protected void endUpdate() {
        if (this.bgm == 0.0 || System.currentTimeMillis() - this.bgn > 100L) {
            this.bgn = System.currentTimeMillis();
            if (this.bgk != null) {
                this.bgm += 1.5;
                if (this.bgm > 15.0) {
                    this.bgm = 15.0;
                }
            } else {
                this.bgm -= 15.0;
                if (this.bgm < 0.0) {
                    this.bgm = 0.0;
                }
            }
        }
        if (this.bgk == null) {
            if (this.bgm > 0.0) {
                this.f(this.bgl);
            }
        } else {
            this.bgk.normalize(this.bgk);
            this.f(this.bgk);
            this.bgl = this.bgk;
        }
    }

    @Override
    protected void P(float f2, float f3) {
        this.V(f2, f3);
    }

    @Override
    protected void Q(float f2, float f3) {
        this.V(-f2, f3 - 180.0f);
    }

    @Override
    protected void R(float f2, float f3) {
        this.V(0.0f, f3 + 90.0f);
    }

    @Override
    protected void S(float f2, float f3) {
        this.V(0.0f, f3 - 90.0f);
    }

    @Override
    protected void T(float f2, float f3) {
        this.V(-90.0f, 0.0f);
    }

    @Override
    protected void U(float f2, float f3) {
        this.V(90.0f, 0.0f);
    }

    private void V(float f2, float f3) {
        float f4 = (float)(-C02524_XH.cos((double)(-f2) * 0.017453292));
        float f5 = (float)C02524_XH.sin((double)(-f3) * 0.017453292 - Math.PI);
        float f6 = (float)C02524_XH.sin((double)(-f2) * 0.017453292);
        float f7 = (float)C02524_XH.cos((double)(-f3) * 0.017453292 - Math.PI);
        Vector3f vector3f = new Vector3f(f5 * f4, f6, f7 * f4);
        vector3f.normalize();
        this.e(vector3f);
    }

    private void e(Vector3f vector3f) {
        if (this.bgk == null) {
            this.bgk = vector3f;
        }
        vector3f.add((Vector3fc)this.bgk, this.bgk);
    }

    private void f(Vector3f vector3f) {
        if (vector3f.lengthSquared() == 0.0f) {
            return;
        }
        long l = System.currentTimeMillis() - this.tL;
        double d2 = Math.min(1.0, (double)l / 1000.0);
        double d3 = d2 * this.bgm;
        this.bfY.m((double)vector3f.x * d3, (double)vector3f.y * d3, (double)vector3f.z * d3);
    }
}

