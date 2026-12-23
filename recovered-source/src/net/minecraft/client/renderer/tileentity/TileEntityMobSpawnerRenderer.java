/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.tileentity;

import net.badlion.a.C05125_db;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import net.minecraft.tileentity.TileEntityMobSpawner;

public class TileEntityMobSpawnerRenderer
extends TileEntitySpecialRenderer<TileEntityMobSpawner> {
    @Override
    public void renderTileEntityAt(TileEntityMobSpawner tileEntityMobSpawner, double d2, double d3, double d4, float f2, int n) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getDisableMobInSpawner().booleanValue()) {
            return;
        }
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)d2 + 0.5f, (float)d3, (float)d4 + 0.5f);
        TileEntityMobSpawnerRenderer.renderMob(tileEntityMobSpawner.getSpawnerBaseLogic(), d2, d3, d4, f2);
        GlStateManager.popMatrix();
    }

    public static void renderMob(MobSpawnerBaseLogic mobSpawnerBaseLogic, double d2, double d3, double d4, float f2) {
        Entity entity = mobSpawnerBaseLogic.func_180612_a(mobSpawnerBaseLogic.getSpawnerWorld());
        if (entity != null) {
            float f3 = 0.4375f;
            GlStateManager.translate(0.0f, 0.4f, 0.0f);
            GlStateManager.rotate((float)(mobSpawnerBaseLogic.getPrevMobRotation() + (mobSpawnerBaseLogic.getMobRotation() - mobSpawnerBaseLogic.getPrevMobRotation()) * (double)f2) * 10.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.rotate(-30.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.translate(0.0f, -0.4f, 0.0f);
            GlStateManager.scale(f3, f3, f3);
            entity.setLocationAndAngles(d2, d3, d4, 0.0f, 0.0f);
            Minecraft.getMinecraft().getRenderManager().renderEntityWithPosYaw(entity, 0.0, 0.0, 0.0, 0.0f, f2);
        }
    }
}

