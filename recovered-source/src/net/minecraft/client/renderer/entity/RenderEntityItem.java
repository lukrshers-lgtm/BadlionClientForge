/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import java.util.Random;
import net.badlion.a.C05125_db;
import net.badlion.client.Wrapper;
import net.badlion.client.mods.render.ItemPhysic;
import net.badlion.clientcommon.mods.render.C06804_f;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderEntityItem
extends Render<EntityItem> {
    private final RenderItem itemRenderer;
    private Random field_177079_e = new Random();

    public RenderEntityItem(RenderManager renderManager, RenderItem renderItem) {
        super(renderManager);
        this.itemRenderer = renderItem;
        this.shadowSize = 0.15f;
        this.shadowOpaque = 0.75f;
    }

    private int func_177077_a(EntityItem entityItem, double d2, double d3, double d4, float f2, IBakedModel iBakedModel) {
        float f3;
        ItemStack itemStack = entityItem.getEntityItem();
        Item item = itemStack.getItem();
        if (item == null) {
            return 0;
        }
        boolean bl = iBakedModel.isGui3d();
        int n = this.func_177078_a(itemStack);
        float f4 = 0.25f;
        float f5 = MathHelper.sin(((float)entityItem.getAge() + f2) / 10.0f + entityItem.hoverStart) * 0.1f + 0.1f;
        float f6 = iBakedModel.getItemCameraTransforms().getTransform((ItemCameraTransforms.TransformType)ItemCameraTransforms.TransformType.GROUND).scale.y;
        GlStateManager.translate((float)d2, (float)d3 + f5 + 0.25f * f6, (float)d4);
        if (bl || this.renderManager.options != null) {
            boolean bl2;
            C06804_f c06804_f = Wrapper.getInstance().getActiveModProfile().getAnimations();
            boolean bl3 = bl2 = c06804_f.isEnabled() && c06804_f.bcO().isTrue();
            if (bl2) {
                GlStateManager.rotate(180.0f - this.renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
                GlStateManager.rotate(-this.renderManager.playerViewX, 1.0f, 0.0f, 0.0f);
            } else {
                f3 = (((float)entityItem.getAge() + f2) / 20.0f + entityItem.hoverStart) * 57.295776f;
                GlStateManager.rotate(f3, 0.0f, 1.0f, 0.0f);
            }
        }
        if (!bl) {
            float f7 = -0.0f * (float)(n - 1) * 0.5f;
            float f8 = -0.0f * (float)(n - 1) * 0.5f;
            f3 = -0.046875f * (float)(n - 1) * 0.5f;
            GlStateManager.translate(f7, f8, f3);
        }
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        return n;
    }

    private int func_177078_a(ItemStack itemStack) {
        int n = 1;
        if (itemStack.stackSize > 48) {
            n = 5;
        } else if (itemStack.stackSize > 32) {
            n = 4;
        } else if (itemStack.stackSize > 16) {
            n = 3;
        } else if (itemStack.stackSize > 1) {
            n = 2;
        }
        return n;
    }

    @Override
    public void doRender(EntityItem entityItem, double d2, double d3, double d4, float f2, float f3) {
        ItemPhysic itemPhysic = (ItemPhysic)Wrapper.getInstance().getActiveModProfile().getItemPhysic();
        if (itemPhysic.isEnabled() && itemPhysic.doRender(this, entityItem, d2, d3, d4)) {
            super.doRender(entityItem, d2, d3, d4, f2, f3);
            return;
        }
        ItemStack itemStack = entityItem.getEntityItem();
        this.field_177079_e.setSeed(187L);
        boolean bl = false;
        if (this.bindEntityTexture(entityItem)) {
            this.renderManager.renderEngine.getTexture(this.getEntityTexture(entityItem)).setBlurMipmap(false, false);
            bl = true;
        }
        GlStateManager.enableRescaleNormal();
        GlStateManager.alphaFunc(516, 0.1f);
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.pushMatrix();
        IBakedModel iBakedModel = this.itemRenderer.getItemModelMesher().getItemModel(itemStack);
        int n = this.func_177077_a(entityItem, d2, d3, d4, f3, iBakedModel);
        for (int i = 0; i < n; ++i) {
            float f4;
            float f5;
            float f6;
            if (iBakedModel.isGui3d()) {
                GlStateManager.pushMatrix();
                if (i > 0) {
                    f6 = (this.field_177079_e.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    f5 = (this.field_177079_e.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    f4 = (this.field_177079_e.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    GlStateManager.translate(f6, f5, f4);
                }
                f5 = (f6 = C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().u(entityItem.getEntityItem().getBadlionItemStack())) == 0.5f ? 0.0f : 0.3f;
                GlStateManager.scale(f6, f6, f6);
                GlStateManager.translate(0.0f, f5, 0.0f);
                iBakedModel.getItemCameraTransforms().applyTransform(ItemCameraTransforms.TransformType.GROUND);
                this.itemRenderer.renderItem(itemStack, iBakedModel);
                GlStateManager.popMatrix();
                continue;
            }
            GlStateManager.pushMatrix();
            f6 = C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().v(entityItem.getEntityItem().getBadlionItemStack());
            f5 = f6 == 1.0f ? 0.0f : 0.2f;
            GlStateManager.scale(f6, f6, f6);
            GlStateManager.translate(0.0f, f5, 0.0f);
            iBakedModel.getItemCameraTransforms().applyTransform(ItemCameraTransforms.TransformType.GROUND);
            this.itemRenderer.renderItem(itemStack, iBakedModel);
            GlStateManager.popMatrix();
            f4 = iBakedModel.getItemCameraTransforms().ground.scale.x;
            float f7 = iBakedModel.getItemCameraTransforms().ground.scale.y;
            float f8 = iBakedModel.getItemCameraTransforms().ground.scale.z;
            GlStateManager.translate(0.0f * f4, 0.0f * f7, 0.046875f * f8);
        }
        GlStateManager.popMatrix();
        GlStateManager.disableRescaleNormal();
        GlStateManager.disableBlend();
        this.bindEntityTexture(entityItem);
        if (bl) {
            this.renderManager.renderEngine.getTexture(this.getEntityTexture(entityItem)).restoreLastBlurMipmap();
        }
        super.doRender(entityItem, d2, d3, d4, f2, f3);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityItem entityItem) {
        return TextureMap.locationBlocksTexture;
    }
}

