/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector4f
 */
package net.badlion.a;

import net.badlion.a.C02120_Pb;
import net.badlion.a.C04861_axc;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public class C02121_Pc {
    private final Vector3f aEW;
    private final C02120_Pb aEX;
    private final float aEY;
    private final float aEZ;
    private Vector4f aFa;
    private float minX;
    private float minY;
    private float minZ;
    private float maxX;
    private float maxY;
    private float maxZ;
    private Matrix4f aFb;
    private Matrix4f aFc;

    public C02121_Pc(Vector3f vector3f, C02120_Pb c02120_Pb, float f2, float f3) {
        this.aEW = vector3f;
        this.aEX = c02120_Pb;
        this.aEY = f2;
        this.aEZ = f3;
        this.So();
    }

    private void So() {
        Vector4f[] vector4fArray;
        Matrix4f matrix4f = this.Sr();
        Vector4f vector4f = matrix4f.transform(this.Ss());
        this.c(vector4f);
        for (Vector4f vector4f2 : vector4fArray = this.aEX.I(this.aEY, this.aEZ)) {
            matrix4f.transform(vector4f2);
            this.d(vector4f2);
        }
        this.Sp();
        this.Sq();
    }

    private void Sp() {
        float f2 = this.minX - this.aFa.x;
        float f3 = this.maxX - this.aFa.x;
        float f4 = this.minY - this.aFa.y;
        float f5 = this.maxY - this.aFa.y;
        C04861_axc c04861_axc = C05125_db.getInstance().getWrapper().getActiveModProfile().getShaders();
        double d2 = c04861_axc.bkS();
        float f6 = 16.0f * (float)d2;
        float f7 = this.maxZ - this.minZ;
        f7 = Math.min(f7, f6);
        f7 = Math.max(f7, 384.0f);
        this.aFb = C07002_bi.bBX().ortho(f2, f3, f4, f5, 0.05f, f7);
    }

    private void Sq() {
        Vector4f vector4f = this.Ss();
        Vector3f vector3f = C07002_bi.N(vector4f.x, vector4f.y, vector4f.z);
        Vector3f vector3f2 = this.aEW.add((Vector3fc)vector3f, C07002_bi.bBR());
        Vector3f vector3f3 = C07002_bi.N(0.0f, 1.0f, 0.0f);
        this.aFc = C07002_bi.bBX().lookAt((Vector3fc)vector3f2, (Vector3fc)vector3f, (Vector3fc)vector3f3);
    }

    private Matrix4f Sr() {
        Vector3f vector3f = C07002_bi.N(0.0f, 0.0f, 0.0f);
        Vector3f vector3f2 = C07002_bi.N(0.0f, 1.0f, 0.0f);
        return C07002_bi.bBX().lookAt((Vector3fc)this.aEW, (Vector3fc)vector3f, (Vector3fc)vector3f2);
    }

    private void c(Vector4f vector4f) {
        this.aFa = vector4f;
        this.minX = vector4f.x;
        this.minY = vector4f.y;
        this.minZ = vector4f.z;
        this.maxX = vector4f.x;
        this.maxY = vector4f.y;
        this.maxZ = vector4f.z;
    }

    private void d(Vector4f vector4f) {
        this.minX = Math.min(vector4f.x, this.minX);
        this.minY = Math.min(vector4f.y, this.minY);
        this.minZ = Math.min(vector4f.z, this.minZ);
        this.maxX = Math.max(vector4f.x, this.maxX);
        this.maxY = Math.max(vector4f.y, this.maxY);
        this.maxZ = Math.max(vector4f.z, this.maxZ);
    }

    public Vector4f Ss() {
        return this.aEX.bP(this.aEY + (this.aEZ - this.aEY) / 2.0f);
    }

    public Matrix4f St() {
        return this.aFb;
    }

    public Matrix4f Su() {
        return this.aFc;
    }
}

