/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Vector3f
 */
package net.badlion.a;

import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

public class C05152_eB {
    public int index;
    public String name;
    public String pI;
    public C05152_eB pJ;
    public Vector3f pK;
    public Vector3f pL;
    public float x;
    public float y;
    public float z;
    public float pA;
    public float pB;
    public float pC;
    public float dK = 1.0f;
    public float dL = 1.0f;
    public float dM = 1.0f;
    public Matrix4f pM = new Matrix4f();
    public Matrix4f pN;
    public Matrix4f pO = new Matrix4f();
    public Matrix4f pP = new Matrix4f();

    public C05152_eB(int n, String string, String string2, Vector3f vector3f, Matrix4f matrix4f) {
        this.index = n;
        this.name = string;
        this.pI = string2;
        this.pN = matrix4f;
        this.pK = new Vector3f(matrix4f.m30(), matrix4f.m31(), matrix4f.m32());
        this.pL = vector3f;
        this.pO.set((Matrix4fc)matrix4f).invert();
    }

    public Matrix4f kh() {
        return this.i(0.0f, 0.0f);
    }

    public Matrix4f i(float f2, float f3) {
        Matrix4f matrix4f = this.a(new Matrix4f(), f2, f3);
        this.pM.set((Matrix4fc)matrix4f);
        matrix4f.mul((Matrix4fc)this.pO);
        return matrix4f;
    }

    public Matrix4f a(Matrix4f matrix4f, float f2, float f3) {
        this.pM.set((Matrix4fc)this.pP);
        this.pM.translate(this.x, this.y, this.z);
        this.pM.scale(this.dK, this.dL, this.dM);
        if (this.pC != 0.0f) {
            this.pM.rotateZ(this.pC);
        }
        float f4 = this.pB + f2;
        float f5 = this.pA + f3;
        if (f4 != 0.0f) {
            this.pM.rotateY(f4);
        }
        if (f5 != 0.0f) {
            this.pM.rotateX(f5);
        }
        if (this.pJ != null) {
            matrix4f.set((Matrix4fc)this.pJ.pM);
        }
        return matrix4f.mul((Matrix4fc)this.pM);
    }

    public void reset() {
        this.z = 0.0f;
        this.y = 0.0f;
        this.x = 0.0f;
        this.pC = 0.0f;
        this.pB = 0.0f;
        this.pA = 0.0f;
        this.dM = 1.0f;
        this.dL = 1.0f;
        this.dK = 1.0f;
    }
}

