/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer;

import net.badlion.a.C01615_G;
import net.badlion.a.C03701_abi;
import net.badlion.a.C03964_agg;
import net.badlion.a.C04007_ahW;
import net.badlion.a.C05125_db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.C06920_aF;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.MapData;
import org.lwjgl.opengl.GL11;

public class ItemRenderer {
    private static final ResourceLocation RES_MAP_BACKGROUND = new ResourceLocation("textures/map/map_background.png");
    private static final ResourceLocation RES_UNDERWATER_OVERLAY = new ResourceLocation("textures/misc/underwater.png");
    private final Minecraft mc;
    private ItemStack itemToRender;
    public float equippedProgress;
    private float prevEquippedProgress;
    private final RenderManager renderManager;
    private final RenderItem itemRenderer;
    private int equippedItemSlot = -1;

    public ItemRenderer(Minecraft minecraft) {
        this.mc = minecraft;
        this.renderManager = minecraft.getRenderManager();
        this.itemRenderer = minecraft.getRenderItem();
    }

    public void renderItem(EntityLivingBase entityLivingBase, ItemStack itemStack, ItemCameraTransforms.TransformType transformType) {
        if (transformType == ItemCameraTransforms.TransformType.FIRST_PERSON && C03964_agg.D(entityLivingBase)) {
            return;
        }
        if (itemStack != null) {
            Item item = itemStack.getItem();
            Block block = Block.getBlockFromItem(item);
            GlStateManager.pushMatrix();
            if (this.itemRenderer.shouldRenderItemIn3D(itemStack)) {
                GlStateManager.scale(2.0f, 2.0f, 2.0f);
                if (this.isBlockTranslucent(block)) {
                    GlStateManager.depthMask(false);
                }
            }
            this.itemRenderer.renderItemModelForEntity(itemStack, entityLivingBase, transformType);
            if (this.isBlockTranslucent(block)) {
                GlStateManager.depthMask(true);
            }
            GlStateManager.popMatrix();
        }
    }

    private boolean isBlockTranslucent(Block block) {
        return block != null && block.getBlockLayer() == EnumWorldBlockLayer.TRANSLUCENT;
    }

    private void rotateArroundXAndY(float f2, float f3) {
        GlStateManager.pushMatrix();
        GlStateManager.rotate(f2, 1.0f, 0.0f, 0.0f);
        GlStateManager.rotate(f3, 0.0f, 1.0f, 0.0f);
        RenderHelper.enableStandardItemLighting();
        GlStateManager.popMatrix();
    }

    private void setLightMapFromPlayer(AbstractClientPlayer abstractClientPlayer) {
        int n = this.mc.theWorld.getCombinedLight(new BlockPos(abstractClientPlayer.posX, abstractClientPlayer.posY + (double)abstractClientPlayer.getEyeHeight(), abstractClientPlayer.posZ), 0);
        float f2 = n & 0xFFFF;
        float f3 = n >> 16;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, f2, f3);
        C06920_aF.cGe.x = n & 0xFFFF;
        C06920_aF.cGe.y = n >> 16;
    }

    private void rotateWithPlayerRotations(EntityPlayerSP entityPlayerSP, float f2) {
        float f3 = entityPlayerSP.prevRenderArmPitch + (entityPlayerSP.renderArmPitch - entityPlayerSP.prevRenderArmPitch) * f2;
        float f4 = entityPlayerSP.prevRenderArmYaw + (entityPlayerSP.renderArmYaw - entityPlayerSP.prevRenderArmYaw) * f2;
        GlStateManager.rotate((entityPlayerSP.rotationPitch - f3) * 0.1f, 1.0f, 0.0f, 0.0f);
        GlStateManager.rotate((entityPlayerSP.rotationYaw - f4) * 0.1f, 0.0f, 1.0f, 0.0f);
    }

    private float getMapAngleFromPitch(float f2) {
        float f3 = 1.0f - f2 / 45.0f + 0.1f;
        f3 = MathHelper.clamp_float(f3, 0.0f, 1.0f);
        f3 = -MathHelper.cos(f3 * (float)Math.PI) * 0.5f + 0.5f;
        return f3;
    }

    private void renderRightArm(RenderPlayer renderPlayer) {
        GlStateManager.pushMatrix();
        GlStateManager.rotate(54.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(64.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.rotate(-62.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.translate(0.25f, -0.85f, 0.75f);
        renderPlayer.renderRightArm(this.mc.thePlayer);
        GlStateManager.popMatrix();
    }

    private void renderLeftArm(RenderPlayer renderPlayer) {
        GlStateManager.pushMatrix();
        GlStateManager.rotate(92.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(45.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.rotate(41.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.translate(-0.3f, -1.1f, 0.45f);
        renderPlayer.renderLeftArm(this.mc.thePlayer);
        GlStateManager.popMatrix();
    }

    private void renderPlayerArms(AbstractClientPlayer abstractClientPlayer) {
        this.mc.getTextureManager().bindTexture(abstractClientPlayer.getLocationSkin());
        Render render = this.renderManager.getEntityRenderObject(this.mc.thePlayer);
        RenderPlayer renderPlayer = (RenderPlayer)render;
        if (!abstractClientPlayer.isInvisible()) {
            GlStateManager.disableCull();
            this.renderRightArm(renderPlayer);
            this.renderLeftArm(renderPlayer);
            GlStateManager.enableCull();
        }
    }

    private void renderItemMap(AbstractClientPlayer abstractClientPlayer, float f2, float f3, float f4) {
        float f5 = -0.4f * MathHelper.sin(MathHelper.sqrt_float(f4) * (float)Math.PI);
        float f6 = 0.2f * MathHelper.sin(MathHelper.sqrt_float(f4) * (float)Math.PI * 2.0f);
        float f7 = -0.2f * MathHelper.sin(f4 * (float)Math.PI);
        GlStateManager.translate(f5, f6, f7);
        float f8 = this.getMapAngleFromPitch(f2);
        GlStateManager.translate(0.0f, 0.04f, -0.72f);
        GlStateManager.translate(0.0f, f3 * -1.2f, 0.0f);
        GlStateManager.translate(0.0f, f8 * -0.5f, 0.0f);
        GlStateManager.rotate(90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(f8 * -85.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.rotate(0.0f, 1.0f, 0.0f, 0.0f);
        this.renderPlayerArms(abstractClientPlayer);
        float f9 = MathHelper.sin(f4 * f4 * (float)Math.PI);
        float f10 = MathHelper.sin(MathHelper.sqrt_float(f4) * (float)Math.PI);
        GlStateManager.rotate(f9 * -20.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(f10 * -20.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.rotate(f10 * -80.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.scale(0.38f, 0.38f, 0.38f);
        GlStateManager.rotate(90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.rotate(0.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.translate(-1.0f, -1.0f, 0.0f);
        GlStateManager.scale(0.015625f, 0.015625f, 0.015625f);
        this.mc.getTextureManager().bindTexture(RES_MAP_BACKGROUND);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        GL11.glNormal3f((float)0.0f, (float)0.0f, (float)-1.0f);
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos(-7.0, 135.0, 0.0).tex(0.0, 1.0).endVertex();
        worldRenderer.pos(135.0, 135.0, 0.0).tex(1.0, 1.0).endVertex();
        worldRenderer.pos(135.0, -7.0, 0.0).tex(1.0, 0.0).endVertex();
        worldRenderer.pos(-7.0, -7.0, 0.0).tex(0.0, 0.0).endVertex();
        tessellator.draw();
        MapData mapData = Items.filled_map.getMapData(this.itemToRender, this.mc.theWorld);
        if (mapData != null) {
            this.mc.entityRenderer.getMapItemRenderer().renderMap(mapData, false);
        }
    }

    private void renderPlayerArm(AbstractClientPlayer abstractClientPlayer, float f2, float f3) {
        float f4 = -0.3f * MathHelper.sin(MathHelper.sqrt_float(f3) * (float)Math.PI);
        float f5 = 0.4f * MathHelper.sin(MathHelper.sqrt_float(f3) * (float)Math.PI * 2.0f);
        float f6 = -0.4f * MathHelper.sin(f3 * (float)Math.PI);
        GlStateManager.translate(f4, f5, f6);
        GlStateManager.translate(0.64000005f, -0.6f, -0.71999997f);
        GlStateManager.translate(0.0f, f2 * -0.6f, 0.0f);
        GlStateManager.rotate(45.0f, 0.0f, 1.0f, 0.0f);
        float f7 = MathHelper.sin(f3 * f3 * (float)Math.PI);
        float f8 = MathHelper.sin(MathHelper.sqrt_float(f3) * (float)Math.PI);
        GlStateManager.rotate(f8 * 70.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(f7 * -20.0f, 0.0f, 0.0f, 1.0f);
        this.mc.getTextureManager().bindTexture(abstractClientPlayer.getLocationSkin());
        GlStateManager.translate(-1.0f, 3.6f, 3.5f);
        GlStateManager.rotate(120.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.rotate(200.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.rotate(-135.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.scale(1.0f, 1.0f, 1.0f);
        GlStateManager.translate(5.6f, 0.0f, 0.0f);
        Render render = this.renderManager.getEntityRenderObject(abstractClientPlayer);
        GlStateManager.disableCull();
        RenderPlayer renderPlayer = (RenderPlayer)render;
        renderPlayer.renderRightArm(abstractClientPlayer);
        GlStateManager.enableCull();
    }

    private void doItemUsedTransformations(float f2) {
        C01615_G.doItemSwingTransformations(f2);
    }

    private void performDrinking(AbstractClientPlayer abstractClientPlayer, float f2) {
        C01615_G.doEatTransformations();
        float f3 = (float)abstractClientPlayer.getItemInUseCount() - f2 + 1.0f;
        float f4 = f3 / (float)this.itemToRender.getMaxItemUseDuration();
        float f5 = MathHelper.abs(MathHelper.cos(f3 / 4.0f * (float)Math.PI) * 0.1f);
        if (f4 >= 0.8f) {
            f5 = 0.0f;
        }
        GlStateManager.translate(0.0f, f5, 0.0f);
        float f6 = 1.0f - (float)Math.pow(f4, 27.0);
        GlStateManager.translate(f6 * 0.6f, f6 * -0.5f, f6 * 0.0f);
        GlStateManager.rotate(f6 * 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(f6 * 10.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.rotate(f6 * 30.0f, 0.0f, 0.0f, 1.0f);
    }

    private void transformFirstPersonItem(float f2, float f3) {
        C03701_abi c03701_abi = C05125_db.getInstance().getActiveModProfile().getItemSize();
        if (c03701_abi.isEnabled()) {
            c03701_abi.cI(this.equippedProgress);
        }
        C01615_G.doFirstPersonTransformations(this.itemToRender, f2, f3);
    }

    private void doBowTransformations(float f2, AbstractClientPlayer abstractClientPlayer) {
        float f3 = (float)this.itemToRender.getMaxItemUseDuration() - ((float)abstractClientPlayer.getItemInUseCount() - f2 + 1.0f);
        if (!C01615_G.doBowTransformation(f3)) {
            GlStateManager.rotate(-18.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.rotate(-12.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.rotate(-8.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.translate(-0.9f, 0.2f, 0.0f);
            float f4 = f3 / 20.0f;
            f4 = (f4 * f4 + f4 * 2.0f) / 3.0f;
            if (f4 > 1.0f) {
                f4 = 1.0f;
            }
            if (f4 > 0.1f) {
                float f5 = MathHelper.sin((f3 - 0.1f) * 1.3f);
                float f6 = f4 - 0.1f;
                float f7 = f5 * f6;
                GlStateManager.translate(f7 * 0.0f, f7 * 0.01f, f7 * 0.0f);
            }
            GlStateManager.translate(f4 * 0.0f, f4 * 0.0f, f4 * 0.1f);
            GlStateManager.scale(1.0f, 1.0f, 1.0f + f4 * 0.2f);
        }
    }

    private void doBlockTransformations() {
        C01615_G.doBlockTransformations();
    }

    public void renderItemInFirstPerson(float f2) {
        boolean bl = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled() && Wrapper.getInstance().getActiveModProfile().getAnimations().bda().isTrue();
        int n = bl && (this.itemToRender == null || this.itemToRender.getItem() != Items.filled_map) ? -1 : 1;
        float f3 = 1.0f - (this.prevEquippedProgress + (this.equippedProgress - this.prevEquippedProgress) * f2);
        AbstractClientPlayer abstractClientPlayer = this.mc.thePlayer;
        float f4 = abstractClientPlayer.getSwingProgress(f2);
        float f5 = abstractClientPlayer.prevRotationPitch + (abstractClientPlayer.rotationPitch - abstractClientPlayer.prevRotationPitch) * f2;
        float f6 = abstractClientPlayer.prevRotationYaw + (abstractClientPlayer.rotationYaw - abstractClientPlayer.prevRotationYaw) * f2;
        this.rotateArroundXAndY(f5, f6);
        this.setLightMapFromPlayer(abstractClientPlayer);
        this.rotateWithPlayerRotations((EntityPlayerSP)abstractClientPlayer, f2);
        C04007_ahW c04007_ahW = C05125_db.getInstance().fC().wr();
        if (c04007_ahW != null && c04007_ahW.aBP() != null && c04007_ahW.aBP().aBI().dP()) {
            abstractClientPlayer = (AbstractClientPlayer)this.mc.getRenderViewEntity();
        }
        GlStateManager.enableRescaleNormal();
        GlStateManager.pushMatrix();
        GlStateManager.scale(n, 1.0f, 1.0f);
        if (this.itemToRender != null) {
            if (this.itemToRender.getItem() == Items.filled_map) {
                this.renderItemMap(abstractClientPlayer, f5, f3, f4);
            } else if (abstractClientPlayer.getItemInUseCount() > 0) {
                EnumAction enumAction = this.itemToRender.getItemUseAction();
                switch (enumAction) {
                    case NONE: {
                        this.transformFirstPersonItem(f3, 0.0f);
                        break;
                    }
                    case EAT: 
                    case DRINK: {
                        this.performDrinking(abstractClientPlayer, f2);
                        this.transformFirstPersonItem(f3, f4);
                        break;
                    }
                    case BLOCK: {
                        this.transformFirstPersonItem(f3, f4);
                        this.doBlockTransformations();
                        break;
                    }
                    case BOW: {
                        this.transformFirstPersonItem(f3, f4);
                        this.doBowTransformations(f2, abstractClientPlayer);
                    }
                }
            } else {
                this.doItemUsedTransformations(f4);
                this.transformFirstPersonItem(f3, f4);
            }
            if (bl) {
                GlStateManager.disableCull();
                this.renderItem(abstractClientPlayer, this.itemToRender, ItemCameraTransforms.TransformType.FIRST_PERSON);
                GlStateManager.enableCull();
            } else {
                this.renderItem(abstractClientPlayer, this.itemToRender, ItemCameraTransforms.TransformType.FIRST_PERSON);
            }
        } else if (!abstractClientPlayer.isInvisible()) {
            this.renderPlayerArm(abstractClientPlayer, f3, f4);
        }
        GlStateManager.popMatrix();
        GlStateManager.disableRescaleNormal();
        RenderHelper.disableStandardItemLighting();
    }

    public void renderOverlays(float f2) {
        GlStateManager.disableAlpha();
        if (this.mc.thePlayer.isEntityInsideOpaqueBlock()) {
            IBlockState iBlockState = this.mc.theWorld.getBlockState(new BlockPos(this.mc.thePlayer));
            EntityPlayerSP entityPlayerSP = this.mc.thePlayer;
            for (int i = 0; i < 8; ++i) {
                double d2 = entityPlayerSP.posX + (double)(((float)((i >> 0) % 2) - 0.5f) * entityPlayerSP.width * 0.8f);
                double d3 = entityPlayerSP.posY + (double)(((float)((i >> 1) % 2) - 0.5f) * 0.1f);
                double d4 = entityPlayerSP.posZ + (double)(((float)((i >> 2) % 2) - 0.5f) * entityPlayerSP.width * 0.8f);
                BlockPos blockPos = new BlockPos(d2, d3 + (double)entityPlayerSP.getEyeHeight(), d4);
                IBlockState iBlockState2 = this.mc.theWorld.getBlockState(blockPos);
                if (!iBlockState2.getBlock().isVisuallyOpaque()) continue;
                iBlockState = iBlockState2;
            }
            if (iBlockState.getBlock().getRenderType() != -1) {
                this.renderBlockInHand(f2, this.mc.getBlockRendererDispatcher().getBlockModelShapes().getTexture(iBlockState));
            }
        }
        if (!this.mc.thePlayer.isSpectator()) {
            if (this.mc.thePlayer.isInsideOfMaterial(Material.water)) {
                C05125_db.iW.adY();
                this.renderWaterOverlayTexture(f2);
                C05125_db.iW.adZ();
            }
            if (this.mc.thePlayer.isBurning()) {
                this.renderFireInFirstPerson(f2);
            }
        }
        GlStateManager.enableAlpha();
    }

    private void renderBlockInHand(float f2, TextureAtlasSprite textureAtlasSprite) {
        this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        float f3 = 0.1f;
        GlStateManager.color(0.1f, 0.1f, 0.1f, 0.5f);
        GlStateManager.pushMatrix();
        float f4 = -1.0f;
        float f5 = 1.0f;
        float f6 = -1.0f;
        float f7 = 1.0f;
        float f8 = -0.5f;
        float f9 = textureAtlasSprite.getMinU();
        float f10 = textureAtlasSprite.getMaxU();
        float f11 = textureAtlasSprite.getMinV();
        float f12 = textureAtlasSprite.getMaxV();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos(-1.0, -1.0, -0.5).tex(f10, f12).endVertex();
        worldRenderer.pos(1.0, -1.0, -0.5).tex(f9, f12).endVertex();
        worldRenderer.pos(1.0, 1.0, -0.5).tex(f9, f11).endVertex();
        worldRenderer.pos(-1.0, 1.0, -0.5).tex(f10, f11).endVertex();
        tessellator.draw();
        GlStateManager.popMatrix();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void renderWaterOverlayTexture(float f2) {
        this.mc.getTextureManager().bindTexture(RES_UNDERWATER_OVERLAY);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        float f3 = this.mc.thePlayer.getBrightness(f2);
        GlStateManager.color(f3, f3, f3, 0.5f);
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.pushMatrix();
        float f4 = 4.0f;
        float f5 = -1.0f;
        float f6 = 1.0f;
        float f7 = -1.0f;
        float f8 = 1.0f;
        float f9 = -0.5f;
        float f10 = -this.mc.thePlayer.rotationYaw / 64.0f;
        float f11 = this.mc.thePlayer.rotationPitch / 64.0f;
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos(-1.0, -1.0, -0.5).tex(4.0f + f10, 4.0f + f11).endVertex();
        worldRenderer.pos(1.0, -1.0, -0.5).tex(0.0f + f10, 4.0f + f11).endVertex();
        worldRenderer.pos(1.0, 1.0, -0.5).tex(0.0f + f10, 0.0f + f11).endVertex();
        worldRenderer.pos(-1.0, 1.0, -0.5).tex(4.0f + f10, 0.0f + f11).endVertex();
        tessellator.draw();
        GlStateManager.popMatrix();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.disableBlend();
    }

    private void renderFireInFirstPerson(float f2) {
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        GlStateManager.color(1.0f, 1.0f, 1.0f, C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arg());
        GlStateManager.depthFunc(519);
        GlStateManager.depthMask(false);
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        float f3 = 1.0f;
        for (int i = 0; i < 2; ++i) {
            GlStateManager.pushMatrix();
            TextureAtlasSprite textureAtlasSprite = this.mc.getTextureMapBlocks().getAtlasSprite("minecraft:blocks/fire_layer_1");
            this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
            float f4 = textureAtlasSprite.getMinU();
            float f5 = textureAtlasSprite.getMaxU();
            float f6 = textureAtlasSprite.getMinV();
            float f7 = textureAtlasSprite.getMaxV();
            float f8 = (0.0f - f3) / 2.0f;
            float f9 = f8 + f3;
            float f10 = 0.0f - f3 / 2.0f;
            float f11 = f10 + f3;
            float f12 = -0.5f;
            GlStateManager.translate((float)(-(i * 2 - 1)) * 0.24f, C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arf(), 0.0f);
            GlStateManager.rotate((float)(i * 2 - 1) * 10.0f, 0.0f, 1.0f, 0.0f);
            worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
            worldRenderer.pos(f8, f10, f12).tex(f5, f7).endVertex();
            worldRenderer.pos(f9, f10, f12).tex(f4, f7).endVertex();
            worldRenderer.pos(f9, f11, f12).tex(f4, f6).endVertex();
            worldRenderer.pos(f8, f11, f12).tex(f5, f6).endVertex();
            tessellator.draw();
            GlStateManager.popMatrix();
        }
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.disableBlend();
        GlStateManager.depthMask(true);
        GlStateManager.depthFunc(515);
    }

    public void updateEquippedItem() {
        this.prevEquippedProgress = this.equippedProgress;
        EntityPlayerSP entityPlayerSP = this.mc.thePlayer;
        ItemStack itemStack = entityPlayerSP.inventory.getCurrentItem();
        boolean bl = false;
        if (this.itemToRender != null && itemStack != null) {
            if (!this.itemToRender.getIsItemStackEqual(itemStack)) {
                bl = true;
            }
        } else {
            bl = this.itemToRender != null || itemStack != null;
        }
        float f2 = 0.4f;
        float f3 = bl ? 0.0f : 1.0f;
        float f4 = MathHelper.clamp_float(f3 - this.equippedProgress, -f2, f2);
        this.equippedProgress += f4;
        if (this.equippedProgress < 0.1f) {
            this.itemToRender = itemStack;
            this.equippedItemSlot = entityPlayerSP.inventory.currentItem;
        }
    }

    public void resetEquippedProgress() {
        this.equippedProgress = 0.0f;
    }

    public void resetEquippedProgress2() {
        this.equippedProgress = 0.0f;
    }
}

