/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import java.util.Random;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C04083_ait;
import net.minecraft.block.material.Material;
import net.minecraft.client.model.ModelEnderman;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerEndermanEyes;
import net.minecraft.client.renderer.entity.layers.LayerHeldBlock;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.util.ResourceLocation;

public class RenderEnderman
extends RenderLiving<EntityEnderman> {
    private static final ResourceLocation endermanTextures = new ResourceLocation("textures/entity/enderman/enderman.png");
    private ModelEnderman endermanModel;
    private Random rnd = new Random();

    public RenderEnderman(RenderManager renderManager) {
        super(renderManager, new ModelEnderman(0.0f), 0.5f);
        this.endermanModel = (ModelEnderman)this.mainModel;
        this.addLayer(new LayerEndermanEyes(this));
        this.addLayer(new LayerHeldBlock(this));
    }

    @Override
    public void doRender(EntityEnderman entityEnderman, double d2, double d3, double d4, float f2, float f3) {
        this.endermanModel.isCarrying = entityEnderman.getHeldBlockState().getBlock().getMaterial() != Material.air;
        this.endermanModel.isAttacking = entityEnderman.isScreaming();
        if (entityEnderman.isScreaming()) {
            double d5 = 0.02;
            d2 += this.rnd.nextGaussian() * d5;
            d4 += this.rnd.nextGaussian() * d5;
        }
        super.doRender(entityEnderman, d2, d3, d4, f2, f3);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityEnderman entityEnderman) {
        if (C04083_ait.bho.aGt()) {
            return ((C03563_aQm)C04083_ait.bho.aGu()).getResourceLocation();
        }
        return endermanTextures;
    }

    @Override
    protected /* synthetic */ boolean canRenderName(EntityLivingBase entityLivingBase) {
        return super.canRenderName((EntityEnderman)entityLivingBase);
    }
}

