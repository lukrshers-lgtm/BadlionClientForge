/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

public class C01297_A
extends ScaledResolution {
    double dc;

    public C01297_A(double d2, int n) {
        super(Minecraft.getMinecraft(), n);
        this.dc = d2;
    }

    @Override
    public double getScaledHeight_double() {
        return super.getScaledHeight_double() - super.getScaledHeight_double() * this.dc;
    }

    @Override
    public double getScaledWidth_double() {
        return super.getScaledWidth_double() - super.getScaledWidth_double() * this.dc;
    }

    @Override
    public int getScaledHeight() {
        return super.getScaledHeight() - (int)((double)super.getScaledHeight() * this.dc);
    }

    @Override
    public int getScaledWidth() {
        return super.getScaledWidth() - (int)((double)super.getScaledWidth() * this.dc);
    }
}

