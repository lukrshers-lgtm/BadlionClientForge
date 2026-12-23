/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C03979_agv
extends Vector3f {
    public C03979_agv() {
    }

    public C03979_agv(Vector3fc vector3fc) {
        super(vector3fc);
    }

    public C03979_agv(float f2, float f3, float f4) {
        super(f2, f3, f4);
    }

    public C03979_agv(float f2, float f3) {
        super(f2, f3, 0.0f);
    }

    public void set(float f2, float f3) {
        this.x = f2;
        this.y = f3;
    }

    public float aAd() {
        return this.x;
    }

    public void cQ(float f2) {
        this.x = f2;
    }

    public float aAe() {
        return this.y;
    }

    public void setPitch(float f2) {
        this.y = f2;
    }

    public float aAf() {
        return this.z;
    }

    public void cR(float f2) {
        this.z = f2;
    }
}

