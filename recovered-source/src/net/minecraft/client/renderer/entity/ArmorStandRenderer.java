/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.minecraft.client.model.ModelArmorStand;
import net.minecraft.client.model.ModelArmorStandArmor;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class ArmorStandRenderer
extends RendererLivingEntity<EntityArmorStand> {
    public static final ResourceLocation TEXTURE_ARMOR_STAND = new ResourceLocation("textures/entity/armorstand/wood.png");
    public LayerHeldItem heldItem;
    public LayerCustomHead getHead;

    public ArmorStandRenderer(RenderManager renderManager) {
        super(renderManager, new ModelArmorStand(), 0.0f);
        LayerBipedArmor layerBipedArmor = new LayerBipedArmor(this){

            @Override
            protected void initArmor() {
                this.modelLeggings = new ModelArmorStandArmor(0.5f);
                this.modelArmor = new ModelArmorStandArmor(1.0f);
            }
        };
        this.addLayer(layerBipedArmor);
        this.heldItem = new LayerHeldItem(this);
        this.addLayer(this.heldItem);
        this.getHead = new LayerCustomHead(this.getMainModel().bipedHead);
        this.addLayer(this.getHead);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityArmorStand entityArmorStand) {
        return TEXTURE_ARMOR_STAND;
    }

    @Override
    public ModelArmorStand getMainModel() {
        return (ModelArmorStand)super.getMainModel();
    }

    @Override
    protected void rotateCorpse(EntityArmorStand entityArmorStand, float f2, float f3, float f4) {
        GlStateManager.rotate(180.0f - f3, 0.0f, 1.0f, 0.0f);
    }

    @Override
    protected boolean canRenderName(EntityArmorStand entityArmorStand) {
        if (C04083_ait.bho.aGB() && (entityArmorStand.getCustomNameTag().startsWith("\u00a7cThis location isn't perfect! :(") || entityArmorStand.getCustomNameTag().startsWith("\u00a7c/!\\"))) {
            return false;
        }
        return entityArmorStand.getAlwaysRenderNameTag();
    }

    @Override
    public void doRender(EntityArmorStand entityArmorStand, double d2, double d3, double d4, float f2, float f3) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideArmorStands().isTrue()) {
            if (C06920_aF.cFS) {
                return;
            }
            this.renderName(entityArmorStand, d2, d3, d4);
            return;
        }
        if (entityArmorStand.isInvisible()) {
            for (ItemStack itemStack : entityArmorStand.getInventory()) {
                if (itemStack == null) continue;
                super.doRender(entityArmorStand, d2, d3, d4, f2, f3);
                return;
            }
            if (!C06920_aF.cFS) {
                this.renderName(entityArmorStand, d2, d3, d4);
            }
        } else {
            super.doRender(entityArmorStand, d2, d3, d4, f2, f3);
        }
    }

    @Override
    protected /* synthetic */ boolean canRenderName(EntityLivingBase entityLivingBase) {
        return this.canRenderName((EntityArmorStand)entityLivingBase);
    }

    @Override
    public /* synthetic */ void doRender(EntityLivingBase entityLivingBase, double d2, double d3, double d4, float f2, float f3) {
        this.doRender((EntityArmorStand)entityLivingBase, d2, d3, d4, f2, f3);
    }

    @Override
    public /* synthetic */ ModelBase getMainModel() {
        return this.getMainModel();
    }

    @Override
    public /* synthetic */ void doRender(Entity entity, double d2, double d3, double d4, float f2, float f3) {
        this.doRender((EntityArmorStand)entity, d2, d3, d4, f2, f3);
    }
}

