/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.a;

import net.badlion.a.C02124_Pf;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Vec3;
import org.joml.Vector4f;

public class C05085_co
implements C02124_Pf {
    @Override
    public float q(float f2) {
        return Minecraft.getMinecraft().theWorld.getCelestialAngleRadians(f2);
    }

    @Override
    public float r(float f2) {
        return Minecraft.getMinecraft().theWorld.getRainStrength(f2);
    }

    @Override
    public float s(float f2) {
        return Minecraft.getMinecraft().theWorld.getCelestialAngle(f2);
    }

    @Override
    public int eo() {
        return Minecraft.getMinecraft().theWorld.getMoonPhase();
    }

    @Override
    public long ep() {
        return Minecraft.getMinecraft().theWorld.getWorldTime();
    }

    @Override
    public Vector4f t(float f2) {
        Vec3 vec3 = Minecraft.getMinecraft().theWorld.getSkyColor(Minecraft.getMinecraft().getRenderViewEntity(), f2);
        return new Vector4f((float)vec3.xCoord, (float)vec3.yCoord, (float)vec3.zCoord, 1.0f);
    }
}

