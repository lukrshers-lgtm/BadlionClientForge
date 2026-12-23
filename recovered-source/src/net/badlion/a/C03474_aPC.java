/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.badlion.a.C02434_VX;
import net.minecraft.client.renderer.GLAllocation;

public class C03474_aPC
implements C02434_VX {
    @Override
    public IntBuffer db(int n) {
        return GLAllocation.createDirectIntBuffer(n);
    }

    @Override
    public FloatBuffer createDirectFloatBuffer(int n) {
        return GLAllocation.createDirectFloatBuffer(n);
    }
}

