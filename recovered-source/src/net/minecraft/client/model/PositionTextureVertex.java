/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.util.Vec3;

public class PositionTextureVertex {
    public Vec3 vector3D;
    public float texturePositionX;
    public float texturePositionY;

    public PositionTextureVertex(float f2, float f3, float f4, float f5, float f6) {
        this(new Vec3(f2, f3, f4), f5, f6);
    }

    public PositionTextureVertex setTexturePosition(float f2, float f3) {
        return new PositionTextureVertex(this, f2, f3);
    }

    public PositionTextureVertex(PositionTextureVertex positionTextureVertex, float f2, float f3) {
        this.vector3D = positionTextureVertex.vector3D;
        this.texturePositionX = f2;
        this.texturePositionY = f3;
    }

    public PositionTextureVertex(Vec3 vec3, float f2, float f3) {
        this.vector3D = vec3;
        this.texturePositionX = f2;
        this.texturePositionY = f3;
    }
}

