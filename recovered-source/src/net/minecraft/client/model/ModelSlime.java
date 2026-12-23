/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.badlion.a.C04083_ait;
import net.badlion.a.C04597_asd;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntitySlime;

public class ModelSlime
extends ModelBase {
    ModelRenderer slimeBodies;
    ModelRenderer slimeRightEye;
    ModelRenderer slimeLeftEye;
    ModelRenderer slimeMouth;

    public ModelSlime(int n) {
        this.slimeBodies = new ModelRenderer(this, 0, n);
        this.slimeBodies.addBox(-4.0f, 16.0f, -4.0f, 8, 8, 8);
        if (n > 0) {
            this.slimeBodies = new ModelRenderer(this, 0, n);
            this.slimeBodies.addBox(-3.0f, 17.0f, -3.0f, 6, 6, 6);
            this.slimeRightEye = new ModelRenderer(this, 32, 0);
            this.slimeRightEye.addBox(-3.25f, 18.0f, -3.5f, 2, 2, 2);
            this.slimeLeftEye = new ModelRenderer(this, 32, 4);
            this.slimeLeftEye.addBox(1.25f, 18.0f, -3.5f, 2, 2, 2);
            this.slimeMouth = new ModelRenderer(this, 32, 8);
            this.slimeMouth.addBox(0.0f, 21.0f, -3.5f, 1, 1, 1);
        }
    }

    @Override
    public void render(Entity entity, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.setRotationAngles(f2, f3, f4, f5, f6, f7, entity);
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        boolean bl = false;
        if (C04617_asx.getCurrentLocation() == C04617_asx.SPIDERS_DEN && c04083_ait.toxicRainSlimeRecolor.isTrue()) {
            C04597_asd c04597_asd = c04083_ait.aDx();
            EntitySlime entitySlime = (EntitySlime)entity;
            boolean bl2 = bl = entitySlime.getSlimeSize() > 8 && c04597_asd.bag().bVX;
            if (bl) {
                GlStateManager.color(1.0f, 0.0f, 1.0f, 0.6f);
            }
        }
        this.slimeBodies.render(f7);
        if (bl) {
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        if (this.slimeRightEye != null) {
            this.slimeRightEye.render(f7);
            this.slimeLeftEye.render(f7);
            this.slimeMouth.render(f7);
        }
    }
}

