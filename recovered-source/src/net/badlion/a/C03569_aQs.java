/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03567_aQq;
import net.badlion.a.C03568_aQr;
import net.minecraft.client.model.ModelBed;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;

public class C03569_aQs
extends TileEntitySpecialRenderer<C03568_aQr> {
    private ModelBed cXj = new ModelBed();
    private int version = this.cXj.getModelVersion();

    public void a(C03568_aQr c03568_aQr, double d2, double d3, double d4, float f2, int n) {
        int n2;
        if (this.version != this.cXj.getModelVersion()) {
            this.cXj = new ModelBed();
            this.version = this.cXj.getModelVersion();
        }
        boolean bl = c03568_aQr.getWorld() != null;
        boolean bl2 = !bl || c03568_aQr.bJG();
        EnumDyeColor enumDyeColor = c03568_aQr.bJF();
        int n3 = n2 = bl ? c03568_aQr.getBlockMetadata() & 3 : 0;
        if (n >= 0) {
            this.bindTexture(TileEntitySpecialRenderer.DESTROY_STAGES[n]);
            GlStateManager.matrixMode(5890);
            GlStateManager.pushMatrix();
            GlStateManager.scale(4.0f, 4.0f, 1.0f);
            GlStateManager.translate(0.0625f, 0.0625f, 0.0625f);
            GlStateManager.matrixMode(5888);
        } else {
            ResourceLocation resourceLocation = C03567_aQq.cXg[enumDyeColor.getMetadata()];
            if (resourceLocation != null) {
                this.bindTexture(resourceLocation);
            }
        }
        if (bl) {
            this.a(bl2, d2, d3, d4, n2, f2);
        } else {
            GlStateManager.pushMatrix();
            this.a(true, d2, d3, d4, n2, f2);
            this.a(false, d2, d3, d4 - 1.0, n2, f2);
            GlStateManager.popMatrix();
        }
        if (n >= 0) {
            GlStateManager.matrixMode(5890);
            GlStateManager.popMatrix();
            GlStateManager.matrixMode(5888);
        }
    }

    private void a(boolean bl, double d2, double d3, double d4, int n, float f2) {
        this.cXj.preparePiece(bl);
        GlStateManager.pushMatrix();
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        if (n == EnumFacing.NORTH.getHorizontalIndex()) {
            f3 = 0.0f;
        } else if (n == EnumFacing.SOUTH.getHorizontalIndex()) {
            f3 = 180.0f;
            f4 = 1.0f;
            f5 = 1.0f;
        } else if (n == EnumFacing.WEST.getHorizontalIndex()) {
            f3 = -90.0f;
            f5 = 1.0f;
        } else if (n == EnumFacing.EAST.getHorizontalIndex()) {
            f3 = 90.0f;
            f4 = 1.0f;
        }
        GlStateManager.translate((float)d2 + f4, (float)d3 + 0.5625f, (float)d4 + f5);
        GlStateManager.rotate(90.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.rotate(f3, 0.0f, 0.0f, 1.0f);
        GlStateManager.enableRescaleNormal();
        GlStateManager.pushMatrix();
        this.cXj.render();
        GlStateManager.popMatrix();
        GlStateManager.color(1.0f, 1.0f, 1.0f, f2);
        GlStateManager.popMatrix();
    }

    @Override
    public boolean forceTileEntityRender() {
        return true;
    }
}

