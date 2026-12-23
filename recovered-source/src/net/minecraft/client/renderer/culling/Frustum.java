/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.culling;

import net.minecraft.client.renderer.culling.ClippingHelper;
import net.minecraft.client.renderer.culling.ClippingHelperImpl;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.util.AxisAlignedBB;

public class Frustum
implements ICamera {
    private ClippingHelper clippingHelper;
    private double xPosition;
    private double yPosition;
    private double zPosition;

    public Frustum() {
        this(ClippingHelperImpl.getInstance());
    }

    public Frustum(ClippingHelper clippingHelper) {
        this.clippingHelper = clippingHelper;
    }

    @Override
    public void setPosition(double d2, double d3, double d4) {
        this.xPosition = d2;
        this.yPosition = d3;
        this.zPosition = d4;
    }

    public boolean isBoxInFrustum(double d2, double d3, double d4, double d5, double d6, double d7) {
        return this.clippingHelper.isBoxInFrustum(d2 - this.xPosition, d3 - this.yPosition, d4 - this.zPosition, d5 - this.xPosition, d6 - this.yPosition, d7 - this.zPosition);
    }

    @Override
    public boolean isBoundingBoxInFrustum(AxisAlignedBB axisAlignedBB) {
        return this.isBoxInFrustum(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ, axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.maxZ);
    }
}

