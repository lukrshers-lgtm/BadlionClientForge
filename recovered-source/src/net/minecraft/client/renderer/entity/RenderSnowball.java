/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.C06804_f;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class RenderSnowball<T extends Entity>
extends Render<T> {
    protected final Item field_177084_a;
    private final RenderItem field_177083_e;

    public RenderSnowball(RenderManager renderManager, Item item, RenderItem renderItem) {
        super(renderManager);
        this.field_177084_a = item;
        this.field_177083_e = renderItem;
    }

    @Override
    public void doRender(T t, double d2, double d3, double d4, float f2, float f3) {
        boolean bl;
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)d2, (float)d3, (float)d4);
        GlStateManager.enableRescaleNormal();
        GlStateManager.scale(0.5f, 0.5f, 0.5f);
        C06804_f c06804_f = Wrapper.getInstance().getActiveModProfile().getAnimations();
        boolean bl2 = bl = c06804_f.isEnabled() && c06804_f.bcO().isTrue();
        if (bl) {
            GlStateManager.rotate(180.0f - this.renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
            GlStateManager.rotate(-this.renderManager.playerViewX, 1.0f, 0.0f, 0.0f);
        } else {
            GlStateManager.rotate(-this.renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
            GlStateManager.rotate(this.renderManager.playerViewX, 1.0f, 0.0f, 0.0f);
        }
        this.bindTexture(TextureMap.locationBlocksTexture);
        ItemStack itemStack = this.func_177082_d(t);
        this.field_177083_e.renderItem(itemStack, ItemCameraTransforms.TransformType.GROUND);
        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();
        super.doRender(t, d2, d3, d4, f2, f3);
    }

    public ItemStack func_177082_d(T t) {
        return new ItemStack(this.field_177084_a, 1, 0);
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity entity) {
        return TextureMap.locationBlocksTexture;
    }
}

