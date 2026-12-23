/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public class C05088_cr
extends GuiButton {
    private final ResourceLocation hj;

    public C05088_cr(int n, int n2, int n3, ResourceLocation resourceLocation) {
        this(n, n2, n3, 18, 18, resourceLocation);
    }

    public C05088_cr(int n, int n2, int n3, int n4, int n5, ResourceLocation resourceLocation) {
        super(n, n2, n3, n4, n5, "");
        this.hj = resourceLocation;
    }

    @Override
    public void drawButton(Minecraft minecraft, int n, int n2) {
        if (this.visible) {
            boolean bl;
            minecraft.getTextureManager().bindTexture(this.hj);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            boolean bl2 = bl = n >= this.xPosition && n2 >= this.yPosition && n < this.xPosition + this.width && n2 < this.yPosition + this.height;
            if (this.parentGui != null) {
                bl &= !this.parentGui.isButtonOccludedByOtherGui(n, n2);
            }
            if (bl) {
                GlStateManager.color(0.7f, 0.7f, 0.7f, 1.0f);
            }
            Gui.drawModalRectWithCustomSizedTexture(this.xPosition, this.yPosition, 0.0f, 0.0f, this.width, this.height, this.width, this.height);
        }
    }
}

