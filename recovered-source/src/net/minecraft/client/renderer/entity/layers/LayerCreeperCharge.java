/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.ModelCreeper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderCreeper;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.util.ResourceLocation;

public class LayerCreeperCharge
implements LayerRenderer<EntityCreeper> {
    private static final ResourceLocation LIGHTNING_TEXTURE = new ResourceLocation("textures/entity/creeper/creeper_armor.png");
    private final RenderCreeper creeperRenderer;
    private final ModelCreeper creeperModel = new ModelCreeper(2.0f);

    public LayerCreeperCharge(RenderCreeper renderCreeper) {
        this.creeperRenderer = renderCreeper;
    }

    @Override
    public void doRenderLayer(EntityCreeper entityCreeper, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        if (!entityCreeper.getPowered()) {
            return;
        }
        boolean bl = entityCreeper.isInvisible();
        GlStateManager.depthMask(!bl);
        this.creeperRenderer.bindTexture(LIGHTNING_TEXTURE);
        GlStateManager.matrixMode(5890);
        GlStateManager.loadIdentity();
        float \u26032 = (float)entityCreeper.ticksExisted + f4;
        GlStateManager.translate(\u26032 * 0.01f, \u26032 * 0.01f, 0.0f);
        GlStateManager.matrixMode(5888);
        GlStateManager.enableBlend();
        float \u26033 = 0.5f;
        GlStateManager.color(\u26033, \u26033, \u26033, 1.0f);
        GlStateManager.disableLighting();
        GlStateManager.blendFunc(1, 1);
        this.creeperModel.setModelAttributes(this.creeperRenderer.getMainModel());
        this.creeperModel.render(entityCreeper, f2, f3, f5, f6, f7, f8);
        GlStateManager.matrixMode(5890);
        GlStateManager.loadIdentity();
        GlStateManager.matrixMode(5888);
        GlStateManager.enableLighting();
        GlStateManager.disableBlend();
        GlStateManager.depthMask(bl);
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }
}

