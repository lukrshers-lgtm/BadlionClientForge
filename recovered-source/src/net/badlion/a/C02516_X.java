/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 */
package net.badlion.a;

import net.badlion.a.C03202_aJw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class C02516_X {
    private static final Matrix4f dv = new Matrix4f();
    private static final Vector3f eb = new Vector3f();
    private static C02516_X ec;
    Tessellator ed = new Tessellator(10000);
    Tessellator ee = new Tessellator(10000);
    RenderManager ef = Minecraft.getMinecraft().getRenderManager();
    int[] eg = new int[24];
    int[] eh = new int[20];

    public C02516_X() {
        this.ed.getWorldRenderer().begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        this.ee.getWorldRenderer().begin(7, DefaultVertexFormats.POSITION_TEX);
    }

    public void a(Entity entity, double d2, double d3, double d4, float f2, Render<?> render) {
        if (this.ef.options != null) {
            double d5;
            float f3;
            if (this.ef.options.entityShadows && render.shadowSize > 0.0f && !entity.isInvisible() && this.ef.isRenderShadow() && (f3 = (float)((1.0 - (d5 = this.ef.getDistanceToCamera(entity.posX, entity.posY, entity.posZ)) / 256.0) * (double)render.shadowOpaque)) > 0.0f) {
                this.a(entity, d2, d3, d4, f3, f2, render);
            }
            if (!(!entity.canRenderOnFire() || entity instanceof EntityPlayer && ((EntityPlayer)entity).isSpectator())) {
                this.b(entity, d2, d3, d4);
            }
        }
    }

    private void a(Entity entity, double d2, double d3, double d4, float f2, float f3, Render<?> render) {
        if (C05125_db.getInstance().fC().ayw() && (entity.getEntityId() == -100 || entity.equals(Minecraft.getMinecraft().getRenderViewEntity()))) {
            return;
        }
        World world = this.ef.worldObj;
        float f4 = render.shadowSize;
        if (entity instanceof EntityLiving) {
            EntityLiving entityLiving = (EntityLiving)entity;
            f4 *= entityLiving.getRenderSizeModifier();
            if (entityLiving.isChild()) {
                f4 *= 0.5f;
            }
        }
        if (C04083_ait.s(entity.getBadlionEntity())) {
            float f5 = C04083_ait.t(entity.getBadlionEntity());
            f4 *= f5;
        }
        double d5 = entity.lastTickPosX + (entity.posX - entity.lastTickPosX) * (double)f3;
        double d6 = entity.lastTickPosY + (entity.posY - entity.lastTickPosY) * (double)f3;
        double d7 = entity.lastTickPosZ + (entity.posZ - entity.lastTickPosZ) * (double)f3;
        int n = MathHelper.floor_double(d5 - (double)f4);
        int n2 = MathHelper.floor_double(d5 + (double)f4);
        int n3 = MathHelper.floor_double(d6 - (double)f4);
        int n4 = MathHelper.floor_double(d6);
        int n5 = MathHelper.floor_double(d7 - (double)f4);
        int n6 = MathHelper.floor_double(d7 + (double)f4);
        double d8 = d2 - d5;
        double d9 = d3 - d6;
        double d10 = d4 - d7;
        for (int i = n5; i <= n6; ++i) {
            for (int j = n3; j <= n4; ++j) {
                for (int k = n; k <= n2; ++k) {
                    int n7;
                    Block block = world.getBlockState(k, j - 1, i).getBlock();
                    if (block.getRenderType() == -1 || (n7 = world.getLightFromNeighbors(k, j, i)) <= 3) continue;
                    this.a(block, d2, d3, d4, k, j, i, f2, f4, d8, d9, d10, n7);
                }
            }
        }
    }

    private void a(Block block, double d2, double d3, double d4, int n, int n2, int n3, float f2, float f3, double d5, double d6, double d7, int n4) {
        float f4;
        double d8;
        if (block.isFullCube() && (d8 = ((double)f2 - (d3 - ((double)n2 + d6)) / 2.0) * 0.5 * (double)(f4 = this.ef.worldObj.provider.getLightBrightnessTable()[n4])) >= 0.0) {
            if (d8 > 1.0) {
                d8 = 1.0;
            }
            WorldRenderer worldRenderer = this.ed.getWorldRenderer();
            double d9 = (double)n + block.getBlockBoundsMinX() + d5;
            double d10 = (double)n + block.getBlockBoundsMaxX() + d5;
            double d11 = (double)n2 + block.getBlockBoundsMinY() + d6 + 0.015625;
            double d12 = (double)n3 + block.getBlockBoundsMinZ() + d7;
            double d13 = (double)n3 + block.getBlockBoundsMaxZ() + d7;
            float f5 = (float)((d2 - d9) / 2.0 / (double)f3 + 0.5);
            float f6 = (float)((d2 - d10) / 2.0 / (double)f3 + 0.5);
            float f7 = (float)((d4 - d12) / 2.0 / (double)f3 + 0.5);
            float f8 = (float)((d4 - d13) / 2.0 / (double)f3 + 0.5);
            int n5 = (int)(d8 * 255.0);
            int n6 = C03202_aJw.cJH ? n5 << 24 | 0xFFFFFF : n5 & 0xFF | 0xFFFFFF00;
            int[] nArray = this.eg;
            nArray[0] = Float.floatToIntBits((float)d9);
            nArray[1] = Float.floatToIntBits((float)d11);
            nArray[2] = Float.floatToIntBits((float)d12);
            nArray[3] = Float.floatToIntBits(f5);
            nArray[4] = Float.floatToIntBits(f7);
            nArray[5] = n6;
            nArray[6] = Float.floatToIntBits((float)d9);
            nArray[7] = Float.floatToIntBits((float)d11);
            nArray[8] = Float.floatToIntBits((float)d13);
            nArray[9] = Float.floatToIntBits(f5);
            nArray[10] = Float.floatToIntBits(f8);
            nArray[11] = n6;
            nArray[12] = Float.floatToIntBits((float)d10);
            nArray[13] = Float.floatToIntBits((float)d11);
            nArray[14] = Float.floatToIntBits((float)d13);
            nArray[15] = Float.floatToIntBits(f6);
            nArray[16] = Float.floatToIntBits(f8);
            nArray[17] = n6;
            nArray[18] = Float.floatToIntBits((float)d10);
            nArray[19] = Float.floatToIntBits((float)d11);
            nArray[20] = Float.floatToIntBits((float)d12);
            nArray[21] = Float.floatToIntBits(f6);
            nArray[22] = Float.floatToIntBits(f7);
            nArray[23] = n6;
            worldRenderer.addVertexData(nArray);
        }
    }

    private void b(Entity entity, double d2, double d3, double d4) {
        float f2;
        if (C05125_db.getInstance().fC().ayw() && (entity.getEntityId() == -100 || entity.equals(Minecraft.getMinecraft().getRenderViewEntity()))) {
            return;
        }
        TextureMap textureMap = Minecraft.getMinecraft().getTextureMapBlocks();
        TextureAtlasSprite textureAtlasSprite = textureMap.getAtlasSprite("minecraft:blocks/fire_layer_0");
        TextureAtlasSprite textureAtlasSprite2 = textureMap.getAtlasSprite("minecraft:blocks/fire_layer_1");
        Matrix4f matrix4f = dv;
        Vector3f vector3f = eb;
        int[] nArray = this.eh;
        matrix4f.identity();
        if (C04083_ait.s(entity.getBadlionEntity())) {
            f2 = C04083_ait.t(entity.getBadlionEntity());
            matrix4f.scale(f2, f2, f2);
        }
        matrix4f.translate((float)d2, (float)d3, (float)d4);
        f2 = entity.width * 1.4f;
        matrix4f.scale(f2, f2, f2);
        WorldRenderer worldRenderer = this.ee.getWorldRenderer();
        float f3 = 0.5f;
        float f4 = 0.0f;
        float f5 = entity.height / f2;
        float f6 = (float)(entity.posY - entity.getEntityBoundingBox().minY);
        matrix4f.rotate((float)Math.toRadians(-this.ef.playerViewY), 0.0f, 1.0f, 0.0f);
        matrix4f.translate(0.0f, 0.0f, -0.3f + (float)((int)f5) * 0.02f);
        float f7 = 0.0f;
        int n = 0;
        while (f5 > 0.0f) {
            TextureAtlasSprite textureAtlasSprite3 = n % 2 == 0 ? textureAtlasSprite : textureAtlasSprite2;
            float f8 = textureAtlasSprite3.getMinU();
            float f9 = textureAtlasSprite3.getMinV();
            float f10 = textureAtlasSprite3.getMaxU();
            float f11 = textureAtlasSprite3.getMaxV();
            if (n / 2 % 2 == 0) {
                float f12 = f10;
                f10 = f8;
                f8 = f12;
            }
            matrix4f.transformPosition(f3 - f4, 0.0f - f6, f7, vector3f);
            nArray[0] = Float.floatToIntBits(vector3f.x);
            nArray[1] = Float.floatToIntBits(vector3f.y);
            nArray[2] = Float.floatToIntBits(vector3f.z);
            nArray[3] = Float.floatToIntBits(f10);
            nArray[4] = Float.floatToIntBits(f11);
            matrix4f.transformPosition(-f3 - f4, 0.0f - f6, f7, vector3f);
            nArray[5] = Float.floatToIntBits(vector3f.x);
            nArray[6] = Float.floatToIntBits(vector3f.y);
            nArray[7] = Float.floatToIntBits(vector3f.z);
            nArray[8] = Float.floatToIntBits(f8);
            nArray[9] = Float.floatToIntBits(f11);
            matrix4f.transformPosition(-f3 - f4, 1.4f - f6, f7, vector3f);
            nArray[10] = Float.floatToIntBits(vector3f.x);
            nArray[11] = Float.floatToIntBits(vector3f.y);
            nArray[12] = Float.floatToIntBits(vector3f.z);
            nArray[13] = Float.floatToIntBits(f8);
            nArray[14] = Float.floatToIntBits(f9);
            matrix4f.transformPosition(f3 - f4, 1.4f - f6, f7, vector3f);
            nArray[15] = Float.floatToIntBits(vector3f.x);
            nArray[16] = Float.floatToIntBits(vector3f.y);
            nArray[17] = Float.floatToIntBits(vector3f.z);
            nArray[18] = Float.floatToIntBits(f10);
            nArray[19] = Float.floatToIntBits(f9);
            worldRenderer.addVertexData(nArray);
            f5 -= 0.45f;
            f6 -= 0.45f;
            f3 *= 0.9f;
            f7 += 0.03f;
            ++n;
        }
    }

    public void finish() {
        if (this.ed.getWorldRenderer().getVertexCount() != 0) {
            this.ef.renderEngine.bindTexture(new ResourceLocation("textures/misc/shadow.png"));
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(770, 771);
            GlStateManager.depthMask(false);
            this.ed.draw();
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.disableBlend();
            GlStateManager.depthMask(true);
            this.ed.getWorldRenderer().begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        }
        if (this.ee.getWorldRenderer().getVertexCount() != 0) {
            this.ef.renderEngine.bindTexture(TextureMap.locationBlocksTexture);
            GlStateManager.disableLighting();
            this.ee.draw();
            GlStateManager.enableLighting();
            this.ee.getWorldRenderer().begin(7, DefaultVertexFormats.POSITION_TEX);
        }
    }

    public static C02516_X cY() {
        if (ec == null) {
            ec = new C02516_X();
        }
        return ec;
    }
}

