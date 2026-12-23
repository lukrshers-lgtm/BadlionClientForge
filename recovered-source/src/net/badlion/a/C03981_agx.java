/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import net.badlion.a.C03979_agv;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3fc;

public class C03981_agx {
    public static final C03981_agx bdI = new C03981_agx(0.0, 0.0, 0.0, 0.0f, 0.0f);
    public Vector3d bdJ = new Vector3d(0.0, 0.0, 0.0);
    public C03979_agv bdK = new C03979_agv(0.0f, 0.0f);

    public C03981_agx() {
    }

    public C03981_agx(Vector3d vector3d, C03979_agv c03979_agv) {
        this.bdJ = vector3d;
        this.bdK = c03979_agv;
    }

    public C03981_agx(double d2, double d3, double d4, float f2, float f3) {
        this.bdJ.set(d2, d3, d4);
        this.bdK.set(f2, f3);
    }

    public C03981_agx(double d2, double d3, double d4, float f2, float f3, float f4) {
        this.bdJ.set(d2, d3, d4);
        this.bdK.set(f2, f3, f4);
    }

    public void a(C03981_agx c03981_agx) {
        this.bdJ.set((Vector3dc)c03981_agx.bdJ);
        this.bdK.set((Vector3fc)c03981_agx.bdK);
    }

    public void b(C03981_agx c03981_agx) {
        this.bdJ.set(c03981_agx.bdJ.x, c03981_agx.bdJ.y, c03981_agx.bdJ.z);
        this.bdK.set(c03981_agx.bdK.aAd(), c03981_agx.bdK.aAe(), c03981_agx.bdK.aAf());
    }
}

