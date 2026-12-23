/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.AxisAngle4f
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3d
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector4f
 */
package net.badlion.a;

import net.badlion.a.C02554_Xl;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06908_U;
import org.joml.AxisAngle4f;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public abstract class C03054_aHG {
    @C02746_aBQ
    protected double x;
    @C02746_aBQ
    protected double y;
    @C02746_aBQ
    protected double z;
    @C02746_aBQ
    private C06908_U color;
    protected transient Vector3f topLeft;
    protected transient Vector3f bottomLeft;
    protected transient Vector3f bottomRight;
    protected transient Vector3f topRight;
    protected transient C02554_Xl blockPos;
    protected transient float size = 1.0f;

    public C03054_aHG(double d2, double d3, double d4, C06908_U c06908_U) {
        this.x = d2;
        this.y = d3;
        this.z = d4;
        this.color = c06908_U;
    }

    public C06908_U Ay() {
        return this.color;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double lg() {
        return this.z;
    }

    public float getSize() {
        return this.size;
    }

    public void b(Vector3d vector3d) {
        this.x = vector3d.x;
        this.y = vector3d.y;
        this.z = vector3d.z;
    }

    public void G(double d2, double d3, double d4) {
        this.x = d2;
        this.y = d3;
        this.z = d4;
    }

    public C02554_Xl awo() {
        if (this.blockPos == null) {
            this.blockPos = C05125_db.minecraft.Vs().T((int)this.x, (int)this.y, (int)this.z);
        }
        return this.blockPos;
    }

    public void cO(float f2) {
        this.size = f2;
        this.topLeft = new Vector3f(f2 / 2.0f, f2 / 2.0f, 0.0f);
        this.bottomLeft = new Vector3f(f2 / 2.0f, -f2 / 2.0f, 0.0f);
        this.bottomRight = new Vector3f(-f2 / 2.0f, -f2 / 2.0f, 0.0f);
        this.topRight = new Vector3f(-f2 / 2.0f, f2 / 2.0f, 0.0f);
        float f3 = 0.0f;
        float f4 = (float)Math.toRadians(-90.0);
        if (C05125_db.minecraft.kA() != null) {
            f3 = (float)Math.toRadians(-C05125_db.minecraft.getRenderManager().getPlayerViewY());
            f4 = (float)Math.toRadians(C05125_db.minecraft.getRenderManager().getPlayerViewX());
        }
        Quaternionf quaternionf = new Quaternionf(new AxisAngle4f(f3, 0.0f, 1.0f, 0.0f));
        Quaternionf quaternionf2 = new Quaternionf(new AxisAngle4f(f4, 1.0f, 0.0f, 0.0f));
        float f5 = (float)C05125_db.minecraft.getRenderManager().act();
        float f6 = (float)C05125_db.minecraft.getRenderManager().acu();
        float f7 = (float)C05125_db.minecraft.getRenderManager().acv();
        Vector3f vector3f = new Vector3f(f5, f6, f7);
        Vector3f vector3f2 = new Vector3f((float)this.x, (float)this.y, (float)this.z);
        this.topLeft.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f2).sub((Vector3fc)vector3f);
        this.bottomLeft.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f2).sub((Vector3fc)vector3f);
        this.bottomRight.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f2).sub((Vector3fc)vector3f);
        this.topRight.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f2).sub((Vector3fc)vector3f);
    }

    public void cM(float f2) {
        Vector4f vector4f = new Vector4f((float)this.Ay().getRed() / 255.0f, (float)this.Ay().getGreen() / 255.0f, (float)this.Ay().getBlue() / 255.0f, f2);
        C05125_db.ja.A(this.topLeft.x, this.topLeft.y, this.topLeft.z).b(0.0, 0.0).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
        C05125_db.ja.A(this.bottomLeft.x, this.bottomLeft.y, this.bottomLeft.z).b(0.0, 1.0).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
        C05125_db.ja.A(this.bottomRight.x, this.bottomRight.y, this.bottomRight.z).b(1.0, 1.0).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
        C05125_db.ja.A(this.topRight.x, this.topRight.y, this.topRight.z).b(1.0, 0.0).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
    }

    public abstract String getTexture();
}

