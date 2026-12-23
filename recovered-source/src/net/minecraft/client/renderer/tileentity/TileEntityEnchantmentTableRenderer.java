/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.ModelBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntityEnchantmentTable;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class TileEntityEnchantmentTableRenderer
extends TileEntitySpecialRenderer<TileEntityEnchantmentTable> {
    private static final ResourceLocation TEXTURE_BOOK = new ResourceLocation("textures/entity/enchanting_table_book.png");
    private ModelBook field_147541_c = new ModelBook();

    @Override
    public void renderTileEntityAt(TileEntityEnchantmentTable tileEntityEnchantmentTable, double d2, double d3, double d4, float f2, int n) {
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)d2 + 0.5f, (float)d3 + 0.75f, (float)d4 + 0.5f);
        float f3 = (float)tileEntityEnchantmentTable.tickCount + f2;
        GlStateManager.translate(0.0f, 0.1f + MathHelper.sin(f3 * 0.1f) * 0.01f, 0.0f);
        for (\u2603 = tileEntityEnchantmentTable.bookRotation - tileEntityEnchantmentTable.bookRotationPrev; \u2603 >= (float)Math.PI; \u2603 -= (float)Math.PI * 2) {
        }
        while (\u2603 < (float)(-Math.PI)) {
            \u2603 += (float)Math.PI * 2;
        }
        \u2603 = tileEntityEnchantmentTable.bookRotationPrev + \u2603 * f2;
        GlStateManager.rotate(-\u2603 * 180.0f / (float)Math.PI, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(80.0f, 0.0f, 0.0f, 1.0f);
        this.bindTexture(TEXTURE_BOOK);
        \u2603 = tileEntityEnchantmentTable.pageFlipPrev + (tileEntityEnchantmentTable.pageFlip - tileEntityEnchantmentTable.pageFlipPrev) * f2 + 0.25f;
        \u2603 = tileEntityEnchantmentTable.pageFlipPrev + (tileEntityEnchantmentTable.pageFlip - tileEntityEnchantmentTable.pageFlipPrev) * f2 + 0.75f;
        \u2603 = (\u2603 - (float)MathHelper.truncateDoubleToInt(\u2603)) * 1.6f - 0.3f;
        \u2603 = (\u2603 - (float)MathHelper.truncateDoubleToInt(\u2603)) * 1.6f - 0.3f;
        if (\u2603 < 0.0f) {
            \u2603 = 0.0f;
        }
        if (\u2603 < 0.0f) {
            \u2603 = 0.0f;
        }
        if (\u2603 > 1.0f) {
            \u2603 = 1.0f;
        }
        if (\u2603 > 1.0f) {
            \u2603 = 1.0f;
        }
        \u2603 = tileEntityEnchantmentTable.bookSpreadPrev + (tileEntityEnchantmentTable.bookSpread - tileEntityEnchantmentTable.bookSpreadPrev) * f2;
        GlStateManager.enableCull();
        this.field_147541_c.render(null, f3, \u2603, \u2603, \u2603, 0.0f, 0.0625f);
        GlStateManager.popMatrix();
    }
}

