/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

class C03611_aY {
    C03611_aY() {
    }

    private static float[] a(Vec3 vec3, EntityPlayerSP entityPlayerSP) {
        Vec3 vec32 = C03611_aY.a(entityPlayerSP);
        double d2 = vec3.xCoord - vec32.xCoord;
        double d3 = vec3.yCoord - vec32.yCoord;
        double d4 = vec3.zCoord - vec32.zCoord;
        double d5 = Math.sqrt(d2 * d2 + d4 * d4);
        float f2 = (float)Math.toDegrees(Math.atan2(d4, d2)) - 90.0f;
        float f3 = (float)(-Math.toDegrees(Math.atan2(d3, d5)));
        return new float[]{entityPlayerSP.rotationYaw + MathHelper.wrapAngleTo180_float(f2 - entityPlayerSP.rotationYaw), entityPlayerSP.rotationPitch + MathHelper.wrapAngleTo180_float(f3 - entityPlayerSP.rotationPitch)};
    }

    public static void b(Vec3 vec3, EntityPlayerSP entityPlayerSP) {
    }

    private static Vec3 a(EntityPlayerSP entityPlayerSP) {
        return new Vec3(entityPlayerSP.posX, entityPlayerSP.posY + (double)entityPlayerSP.getEyeHeight(), entityPlayerSP.posZ);
    }
}

