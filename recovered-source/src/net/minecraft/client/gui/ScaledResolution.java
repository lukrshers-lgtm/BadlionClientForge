/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;

public class ScaledResolution {
    private final double scaledWidthD;
    private final double scaledHeightD;
    private int scaledWidth;
    private int scaledHeight;
    private int scaleFactor;

    public ScaledResolution(Minecraft minecraft) {
        this(minecraft, minecraft.displayWidth, minecraft.displayHeight, Integer.MIN_VALUE);
    }

    public ScaledResolution(Minecraft minecraft, int n) {
        this(minecraft, minecraft.displayWidth, minecraft.displayHeight, n);
    }

    public ScaledResolution(Minecraft minecraft, int n, int n2, int n3) {
        int n4;
        this.scaledWidth = n;
        this.scaledHeight = n2;
        this.scaleFactor = 1;
        boolean bl = minecraft.isUnicode();
        int n5 = n4 = n3 == Integer.MIN_VALUE ? minecraft.gameSettings.guiScale : n3;
        if (n4 == 0) {
            n4 = 1000;
        }
        while (this.scaleFactor < n4 && this.scaledWidth / (this.scaleFactor + 1) >= 320 && this.scaledHeight / (this.scaleFactor + 1) >= 240) {
            ++this.scaleFactor;
        }
        if (bl && this.scaleFactor % 2 != 0 && this.scaleFactor != 1) {
            --this.scaleFactor;
        }
        this.scaledWidthD = (double)this.scaledWidth / (double)this.scaleFactor;
        this.scaledHeightD = (double)this.scaledHeight / (double)this.scaleFactor;
        this.scaledWidth = MathHelper.ceiling_double_int(this.scaledWidthD);
        this.scaledHeight = MathHelper.ceiling_double_int(this.scaledHeightD);
    }

    public int getScaledWidth() {
        return this.scaledWidth;
    }

    public int getScaledHeight() {
        return this.scaledHeight;
    }

    public double getScaledWidth_double() {
        return this.scaledWidthD;
    }

    public double getScaledHeight_double() {
        return this.scaledHeightD;
    }

    public int getScaleFactor() {
        return this.scaleFactor;
    }
}

