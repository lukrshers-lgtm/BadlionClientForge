/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.entity;

import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06404_l;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public class RenderArrow
extends Render<EntityArrow> {
    private static final ResourceLocation arrowTextures = new ResourceLocation("textures/entity/arrow.png");

    public RenderArrow(RenderManager renderManager) {
        super(renderManager);
    }

    @Override
    public void doRender(EntityArrow entityArrow, double d2, double d3, double d4, float f2, float f3) {
        boolean bl;
        if (entityArrow.inGround && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideGroundArrows().isTrue()) {
            return;
        }
        boolean bl2 = bl = entityArrow.customCosmetic != null && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowItemCosmetics().isTrue();
        if (!bl) {
            this.bindEntityTexture(entityArrow);
        }
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)d2, (float)d3, (float)d4);
        GlStateManager.rotate(entityArrow.prevRotationYaw + (entityArrow.rotationYaw - entityArrow.prevRotationYaw) * f3 - 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(entityArrow.prevRotationPitch + (entityArrow.rotationPitch - entityArrow.prevRotationPitch) * f3, 0.0f, 0.0f, 1.0f);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        int n = 0;
        float f4 = 0.0f;
        float f5 = 0.5f;
        float f6 = (float)(0 + n * 10) / 32.0f;
        float f7 = (float)(5 + n * 10) / 32.0f;
        float f8 = 0.0f;
        float f9 = 0.15625f;
        float f10 = (float)(5 + n * 10) / 32.0f;
        float f11 = (float)(10 + n * 10) / 32.0f;
        float f12 = 0.05625f;
        GlStateManager.enableRescaleNormal();
        float f13 = (float)entityArrow.arrowShake - f3;
        if (f13 > 0.0f) {
            float f14 = -MathHelper.sin(f13 * 3.0f) * f13;
            GlStateManager.rotate(f14, 0.0f, 0.0f, 1.0f);
        }
        GlStateManager.rotate(45.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.scale(f12, f12, f12);
        GlStateManager.translate(-4.0f, 0.0f, 0.0f);
        if (bl) {
            C05125_db.getInstance().eY().bsB().aq(entityArrow.customCosmetic);
        } else {
            GL11.glNormal3f((float)f12, (float)0.0f, (float)0.0f);
            worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
            worldRenderer.pos(-7.0, -2.0, -2.0).tex(f8, f10).endVertex();
            worldRenderer.pos(-7.0, -2.0, 2.0).tex(f9, f10).endVertex();
            worldRenderer.pos(-7.0, 2.0, 2.0).tex(f9, f11).endVertex();
            worldRenderer.pos(-7.0, 2.0, -2.0).tex(f8, f11).endVertex();
            tessellator.draw();
            GL11.glNormal3f((float)(-f12), (float)0.0f, (float)0.0f);
            worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
            worldRenderer.pos(-7.0, 2.0, -2.0).tex(f8, f10).endVertex();
            worldRenderer.pos(-7.0, 2.0, 2.0).tex(f9, f10).endVertex();
            worldRenderer.pos(-7.0, -2.0, 2.0).tex(f9, f11).endVertex();
            worldRenderer.pos(-7.0, -2.0, -2.0).tex(f8, f11).endVertex();
            tessellator.draw();
            for (int i = 0; i < 4; ++i) {
                GlStateManager.rotate(90.0f, 1.0f, 0.0f, 0.0f);
                GL11.glNormal3f((float)0.0f, (float)0.0f, (float)f12);
                worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
                worldRenderer.pos(-8.0, -2.0, 0.0).tex(f4, f6).endVertex();
                worldRenderer.pos(8.0, -2.0, 0.0).tex(f5, f6).endVertex();
                worldRenderer.pos(8.0, 2.0, 0.0).tex(f5, f7).endVertex();
                worldRenderer.pos(-8.0, 2.0, 0.0).tex(f4, f7).endVertex();
                tessellator.draw();
            }
        }
        if (entityArrow.shootingEntity instanceof EntityPlayer) {
            Vec3 vec3 = entityArrow.getPositionEyes(f3);
            C06404_l.a(((EntityPlayer)entityArrow.shootingEntity).getBadlionEntity(), (float)vec3.xCoord, (float)vec3.yCoord, (float)vec3.zCoord);
        }
        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();
        super.doRender(entityArrow, d2, d3, d4, f2, f3);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityArrow entityArrow) {
        return arrowTextures;
    }
}

