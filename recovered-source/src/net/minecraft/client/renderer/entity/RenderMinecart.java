/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelMinecart;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;

public class RenderMinecart<T extends EntityMinecart>
extends Render<T> {
    private static final ResourceLocation minecartTextures = new ResourceLocation("textures/entity/minecart.png");
    protected ModelBase modelMinecart = new ModelMinecart();

    public RenderMinecart(RenderManager renderManager) {
        super(renderManager);
        this.shadowSize = 0.5f;
    }

    @Override
    public void doRender(T t2, double d22, double d3, double d4, float f22, float f3) {
        T t2;
        double d22;
        GlStateManager.pushMatrix();
        this.bindEntityTexture(t2);
        long l = (long)((Entity)t2).getEntityId() * 493286711L;
        l = l * l * 4392167121L + l * 98761L;
        float \u26032 = (((float)(l >> 16 & 7L) + 0.5f) / 8.0f - 0.5f) * 0.004f;
        float \u26033 = (((float)(l >> 20 & 7L) + 0.5f) / 8.0f - 0.5f) * 0.004f;
        float \u26034 = (((float)(l >> 24 & 7L) + 0.5f) / 8.0f - 0.5f) * 0.004f;
        GlStateManager.translate(\u26032, \u26033, \u26034);
        double \u26035 = ((EntityMinecart)t2).lastTickPosX + (((EntityMinecart)t2).posX - ((EntityMinecart)t2).lastTickPosX) * (double)f3;
        double \u26036 = ((EntityMinecart)t2).lastTickPosY + (((EntityMinecart)t2).posY - ((EntityMinecart)t2).lastTickPosY) * (double)f3;
        double \u26037 = ((EntityMinecart)t2).lastTickPosZ + (((EntityMinecart)t2).posZ - ((EntityMinecart)t2).lastTickPosZ) * (double)f3;
        double \u26038 = 0.3f;
        Vec3 \u26039 = ((EntityMinecart)t2).func_70489_a(\u26035, \u26036, \u26037);
        float \u260310 = ((EntityMinecart)t2).prevRotationPitch + (((EntityMinecart)t2).rotationPitch - ((EntityMinecart)t2).prevRotationPitch) * f3;
        if (\u26039 != null) {
            Vec3 vec3 = ((EntityMinecart)t2).func_70495_a(\u26035, \u26036, \u26037, \u26038);
            \u2603 = ((EntityMinecart)t2).func_70495_a(\u26035, \u26036, \u26037, -\u26038);
            if (vec3 == null) {
                vec3 = \u26039;
            }
            if (\u2603 == null) {
                \u2603 = \u26039;
            }
            d22 += \u26039.xCoord - \u26035;
            d3 += (vec3.yCoord + \u2603.yCoord) / 2.0 - \u26036;
            d4 += \u26039.zCoord - \u26037;
            \u2603 = \u2603.addVector(-vec3.xCoord, -vec3.yCoord, -vec3.zCoord);
            if (\u2603.lengthVector() != 0.0) {
                \u2603 = \u2603.normalize();
                float f22 = (float)(Math.atan2(\u2603.zCoord, \u2603.xCoord) * 180.0 / Math.PI);
                \u260310 = (float)(Math.atan(\u2603.yCoord) * 73.0);
            }
        }
        GlStateManager.translate((float)d22, (float)d3 + 0.375f, (float)d4);
        GlStateManager.rotate(180.0f - f22, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(-\u260310, 0.0f, 0.0f, 1.0f);
        float \u260311 = (float)((EntityMinecart)t2).getRollingAmplitude() - f3;
        float \u260312 = ((EntityMinecart)t2).getDamage() - f3;
        if (\u260312 < 0.0f) {
            \u260312 = 0.0f;
        }
        if (\u260311 > 0.0f) {
            GlStateManager.rotate(MathHelper.sin(\u260311) * \u260311 * \u260312 / 10.0f * (float)((EntityMinecart)t2).getRollingDirection(), 1.0f, 0.0f, 0.0f);
        }
        int \u260313 = ((EntityMinecart)t2).getDisplayTileOffset();
        IBlockState \u260314 = ((EntityMinecart)t2).getDisplayTile();
        if (\u260314.getBlock().getRenderType() != -1) {
            GlStateManager.pushMatrix();
            this.bindTexture(TextureMap.locationBlocksTexture);
            float f4 = 0.75f;
            GlStateManager.scale(f4, f4, f4);
            GlStateManager.translate(-0.5f, (float)(\u260313 - 8) / 16.0f, 0.5f);
            this.func_180560_a(t2, f3, \u260314);
            GlStateManager.popMatrix();
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.bindEntityTexture(t2);
        }
        GlStateManager.scale(-1.0f, -1.0f, 1.0f);
        this.modelMinecart.render((Entity)t2, 0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
        GlStateManager.popMatrix();
        super.doRender(t2, d22, d3, d4, f22, f3);
    }

    @Override
    protected ResourceLocation getEntityTexture(T t) {
        return minecartTextures;
    }

    protected void func_180560_a(T t, float f2, IBlockState iBlockState) {
        GlStateManager.pushMatrix();
        Minecraft.getMinecraft().getBlockRendererDispatcher().renderBlockBrightness(iBlockState, ((Entity)t).getBrightness(f2));
        GlStateManager.popMatrix();
    }
}

