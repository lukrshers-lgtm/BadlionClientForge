/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import java.util.List;
import java.util.Random;
import net.badlion.a.C02872_aDk;
import net.badlion.a.C05125_db;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.MathHelper;

public class LayerArrow
implements LayerRenderer<EntityLivingBase> {
    private final RendererLivingEntity field_177168_a;

    public LayerArrow(RendererLivingEntity rendererLivingEntity) {
        this.field_177168_a = rendererLivingEntity;
    }

    @Override
    public void doRenderLayer(EntityLivingBase entityLivingBase, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideStuckArrows().isTrue()) {
            return;
        }
        int n = entityLivingBase.getArrowCountInEntity();
        if (n > 0) {
            EntityArrow entityArrow = new EntityArrow(entityLivingBase.worldObj, entityLivingBase.posX, entityLivingBase.posY, entityLivingBase.posZ);
            List<C02872_aDk.N03810_a> list = entityLivingBase.getCosmeticRenderData().buh();
            int n2 = 0;
            int n3 = 0;
            Random random = new Random(entityLivingBase.getEntityId());
            RenderHelper.disableStandardItemLighting();
            for (int i = 0; i < n; ++i) {
                Object object;
                if (n3 < list.size()) {
                    object = list.get(n3);
                    entityArrow.customCosmetic = ((C02872_aDk.N03810_a)object).CH();
                    if (++n2 == ((C02872_aDk.N03810_a)object).getCount()) {
                        ++n3;
                    }
                } else {
                    entityArrow.customCosmetic = null;
                }
                GlStateManager.pushMatrix();
                object = this.field_177168_a.getMainModel().getRandomModelBox(random);
                ModelBox modelBox = ((ModelRenderer)object).cubeList.get(random.nextInt(((ModelRenderer)object).cubeList.size()));
                ((ModelRenderer)object).postRender(0.0625f);
                float f9 = random.nextFloat();
                float f10 = random.nextFloat();
                float f11 = random.nextFloat();
                float f12 = (modelBox.posX1 + (modelBox.posX2 - modelBox.posX1) * f9) / 16.0f;
                float f13 = (modelBox.posY1 + (modelBox.posY2 - modelBox.posY1) * f10) / 16.0f;
                float f14 = (modelBox.posZ1 + (modelBox.posZ2 - modelBox.posZ1) * f11) / 16.0f;
                GlStateManager.translate(f12, f13, f14);
                f9 = f9 * 2.0f - 1.0f;
                f10 = f10 * 2.0f - 1.0f;
                f11 = f11 * 2.0f - 1.0f;
                float f15 = MathHelper.sqrt_float((f9 *= -1.0f) * f9 + (f11 *= -1.0f) * f11);
                entityArrow.prevRotationYaw = entityArrow.rotationYaw = (float)(Math.atan2(f9, f11) * 180.0 / Math.PI);
                entityArrow.prevRotationPitch = entityArrow.rotationPitch = (float)(Math.atan2(f10 *= -1.0f, f15) * 180.0 / Math.PI);
                double d2 = 0.0;
                double d3 = 0.0;
                double d4 = 0.0;
                this.field_177168_a.getRenderManager().renderEntityWithPosYaw(entityArrow, d2, d3, d4, 0.0f, f4);
                GlStateManager.popMatrix();
            }
            RenderHelper.enableStandardItemLighting();
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }
}

