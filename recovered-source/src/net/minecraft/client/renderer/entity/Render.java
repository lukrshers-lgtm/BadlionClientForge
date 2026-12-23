/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.entity;

import net.badlion.a.C01888_LH;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02897_aEI;
import net.badlion.a.C03906_afb;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04408_ap;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.C06405_m;
import net.badlion.clientcommon.util.C06955_ao;
import net.badlion.clientcommon.util.C06986_bS;
import net.badlion.clientcommon.util.C07056_h;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

public abstract class Render<T extends Entity> {
    private static final ResourceLocation shadowTextures = new ResourceLocation("textures/misc/shadow.png");
    protected final RenderManager renderManager;
    public float shadowSize;
    public float shadowOpaque = 1.0f;

    protected Render(RenderManager renderManager) {
        this.renderManager = renderManager;
    }

    public boolean shouldRender(T t, ICamera iCamera, double d2, double d3, double d4) {
        if (!((Entity)t).isInRangeToRender3d(d2, d3, d4)) {
            return false;
        }
        if (((Entity)t).ignoreFrustumCheck) {
            return true;
        }
        AxisAlignedBB axisAlignedBB = ((Entity)t).getEntityBoundingBox();
        if (axisAlignedBB.hasNaN() || axisAlignedBB.getAverageEdgeLength() == 0.0) {
            axisAlignedBB = ((Entity)t).getRawBoundingBoxMirror().set(((Entity)t).posX - 2.0, ((Entity)t).posY - 2.0, ((Entity)t).posZ - 2.0, ((Entity)t).posX + 2.0, ((Entity)t).posY + 2.0, ((Entity)t).posZ + 2.0);
        }
        return iCamera.isBoundingBoxInFrustum(axisAlignedBB);
    }

    public void doRender(T t, double d2, double d3, double d4, float f2, float f3) {
        this.renderName(t, d2, d3, d4);
    }

    protected void renderName(T t, double d2, double d3, double d4) {
        if (this.canRenderName(t)) {
            this.renderLivingLabel(t, ((Entity)t).getCachedFormattedName(), d2, d3, d4, 64);
        }
    }

    protected boolean canRenderName(T t) {
        return ((Entity)t).getAlwaysRenderNameTagForRender() && ((Entity)t).hasCustomName();
    }

    protected void renderOffsetLivingLabel(T t, double d2, double d3, double d4, String string, float f2, double d5) {
        this.renderLivingLabel(t, string, d2, d3, d4, 64);
    }

    protected abstract ResourceLocation getEntityTexture(T var1);

    protected boolean bindEntityTexture(T t) {
        ResourceLocation resourceLocation = this.getEntityTexture(t);
        if (resourceLocation == null) {
            return false;
        }
        this.bindTexture(resourceLocation);
        return true;
    }

    public void bindTexture(ResourceLocation resourceLocation) {
        this.renderManager.renderEngine.bindTexture(resourceLocation);
    }

    private void renderEntityOnFire(Entity entity, double d2, double d3, double d4, float f2) {
        if (C05125_db.getInstance().fC().ayw() && (entity.getEntityId() == -100 || entity.equals(Minecraft.getMinecraft().getRenderViewEntity()))) {
            return;
        }
        GlStateManager.disableLighting();
        TextureMap textureMap = Minecraft.getMinecraft().getTextureMapBlocks();
        TextureAtlasSprite textureAtlasSprite = textureMap.getAtlasSprite("minecraft:blocks/fire_layer_0");
        TextureAtlasSprite textureAtlasSprite2 = textureMap.getAtlasSprite("minecraft:blocks/fire_layer_1");
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)d2, (float)d3, (float)d4);
        float f3 = entity.width * 1.4f;
        GlStateManager.scale(f3, f3, f3);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        float f4 = 0.5f;
        float f5 = 0.0f;
        float f6 = entity.height / f3;
        float f7 = (float)(entity.posY - entity.getEntityBoundingBox().minY);
        GlStateManager.rotate(-this.renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
        GlStateManager.translate(0.0f, 0.0f, -0.3f + (float)((int)f6) * 0.02f);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        float f8 = 0.0f;
        int n = 0;
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        while (f6 > 0.0f) {
            TextureAtlasSprite textureAtlasSprite3 = n % 2 == 0 ? textureAtlasSprite : textureAtlasSprite2;
            this.bindTexture(TextureMap.locationBlocksTexture);
            float f9 = textureAtlasSprite3.getMinU();
            float f10 = textureAtlasSprite3.getMinV();
            float f11 = textureAtlasSprite3.getMaxU();
            float f12 = textureAtlasSprite3.getMaxV();
            if (n / 2 % 2 == 0) {
                float f13 = f11;
                f11 = f9;
                f9 = f13;
            }
            worldRenderer.pos(f4 - f5, 0.0f - f7, f8).tex(f11, f12).endVertex();
            worldRenderer.pos(-f4 - f5, 0.0f - f7, f8).tex(f9, f12).endVertex();
            worldRenderer.pos(-f4 - f5, 1.4f - f7, f8).tex(f9, f10).endVertex();
            worldRenderer.pos(f4 - f5, 1.4f - f7, f8).tex(f11, f10).endVertex();
            f6 -= 0.45f;
            f7 -= 0.45f;
            f4 *= 0.9f;
            f8 += 0.03f;
            ++n;
        }
        tessellator.draw();
        GlStateManager.popMatrix();
        GlStateManager.enableLighting();
    }

    private void renderShadow(Entity entity, double d2, double d3, double d4, float f2, float f3) {
        if (C05125_db.getInstance().fC().ayw() && (entity.getEntityId() == -100 || entity.equals(Minecraft.getMinecraft().getRenderViewEntity()))) {
            return;
        }
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(770, 771);
        this.renderManager.renderEngine.bindTexture(shadowTextures);
        World world = this.getWorldFromRenderManager();
        GlStateManager.depthMask(false);
        float f4 = this.shadowSize;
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
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        for (BlockPos blockPos : BlockPos.getAllInBoxMutable(new BlockPos(n, n3, n5), new BlockPos(n2, n4, n6))) {
            Block block = world.getBlockState(blockPos.getX(), blockPos.getY() - 1, blockPos.getZ()).getBlock();
            if (block.getRenderType() == -1 || world.getLightFromNeighbors(blockPos) <= 3) continue;
            this.renderShadowBlock(block, d2, d3, d4, blockPos, f2, f4, d8, d9, d10);
        }
        tessellator.draw();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.disableBlend();
        GlStateManager.depthMask(true);
    }

    private World getWorldFromRenderManager() {
        return this.renderManager.worldObj;
    }

    private void renderShadowBlock(Block block, double d2, double d3, double d4, BlockPos blockPos, float f2, float f3, double d5, double d6, double d7) {
        if (block.isFullCube()) {
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldRenderer = tessellator.getWorldRenderer();
            double d8 = ((double)f2 - (d3 - ((double)blockPos.getY() + d6)) / 2.0) * 0.5 * (double)this.getWorldFromRenderManager().getLightBrightness(blockPos);
            if (d8 >= 0.0) {
                if (d8 > 1.0) {
                    d8 = 1.0;
                }
                double d9 = (double)blockPos.getX() + block.getBlockBoundsMinX() + d5;
                double d10 = (double)blockPos.getX() + block.getBlockBoundsMaxX() + d5;
                double d11 = (double)blockPos.getY() + block.getBlockBoundsMinY() + d6 + 0.015625;
                double d12 = (double)blockPos.getZ() + block.getBlockBoundsMinZ() + d7;
                double d13 = (double)blockPos.getZ() + block.getBlockBoundsMaxZ() + d7;
                float f4 = (float)((d2 - d9) / 2.0 / (double)f3 + 0.5);
                float f5 = (float)((d2 - d10) / 2.0 / (double)f3 + 0.5);
                float f6 = (float)((d4 - d12) / 2.0 / (double)f3 + 0.5);
                float f7 = (float)((d4 - d13) / 2.0 / (double)f3 + 0.5);
                worldRenderer.pos(d9, d11, d12).tex(f4, f6).color(1.0f, 1.0f, 1.0f, (float)d8).endVertex();
                worldRenderer.pos(d9, d11, d13).tex(f4, f7).color(1.0f, 1.0f, 1.0f, (float)d8).endVertex();
                worldRenderer.pos(d10, d11, d13).tex(f5, f7).color(1.0f, 1.0f, 1.0f, (float)d8).endVertex();
                worldRenderer.pos(d10, d11, d12).tex(f5, f6).color(1.0f, 1.0f, 1.0f, (float)d8).endVertex();
            }
        }
    }

    public static void renderOffsetAABB(AxisAlignedBB axisAlignedBB, double d2, double d3, double d4) {
        GlStateManager.disableTexture2D();
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        worldRenderer.setTranslation(d2, d3, d4);
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_NORMAL);
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.minZ).normal(0.0f, 0.0f, -1.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.minZ).normal(0.0f, 0.0f, -1.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.minZ).normal(0.0f, 0.0f, -1.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ).normal(0.0f, 0.0f, -1.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.maxZ).normal(0.0f, 0.0f, 1.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.maxZ).normal(0.0f, 0.0f, 1.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.maxZ).normal(0.0f, 0.0f, 1.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.maxZ).normal(0.0f, 0.0f, 1.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ).normal(0.0f, -1.0f, 0.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.minZ).normal(0.0f, -1.0f, 0.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.maxZ).normal(0.0f, -1.0f, 0.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.maxZ).normal(0.0f, -1.0f, 0.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.maxZ).normal(0.0f, 1.0f, 0.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.maxZ).normal(0.0f, 1.0f, 0.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.minZ).normal(0.0f, 1.0f, 0.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.minZ).normal(0.0f, 1.0f, 0.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.maxZ).normal(-1.0f, 0.0f, 0.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.maxZ).normal(-1.0f, 0.0f, 0.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.minZ).normal(-1.0f, 0.0f, 0.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ).normal(-1.0f, 0.0f, 0.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.minZ).normal(1.0f, 0.0f, 0.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.minZ).normal(1.0f, 0.0f, 0.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.maxZ).normal(1.0f, 0.0f, 0.0f).endVertex();
        worldRenderer.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.maxZ).normal(1.0f, 0.0f, 0.0f).endVertex();
        tessellator.draw();
        worldRenderer.setTranslation(0.0, 0.0, 0.0);
        GlStateManager.enableTexture2D();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void doRenderShadowAndFire(Entity entity, double d2, double d3, double d4, float f2, float f3) {
        if (this.renderManager.options != null) {
            double d5;
            float f4;
            if (this.renderManager.options.entityShadows && this.shadowSize > 0.0f && !entity.isInvisible() && this.renderManager.isRenderShadow() && (f4 = (float)((1.0 - (d5 = this.renderManager.getDistanceToCamera(entity.posX, entity.posY, entity.posZ)) / 256.0) * (double)this.shadowOpaque)) > 0.0f) {
                this.renderShadow(entity, d2, d3, d4, f4, f3);
            }
            boolean bl = false;
            if (C04083_ait.s(entity.getBadlionEntity())) {
                float f5 = C04083_ait.t(entity.getBadlionEntity());
                GlStateManager.pushMatrix();
                GlStateManager.translate(d2, d3, d4);
                GlStateManager.scale(f5, f5, f5);
                GlStateManager.translate(-d2, -d3, -d4);
                bl = true;
            }
            try {
                if (!(!entity.canRenderOnFire() || entity instanceof EntityPlayer && ((EntityPlayer)entity).isSpectator())) {
                    if (Wrapper.getInstance().getActiveModProfile().getPackTweaks().arv() && entity instanceof EntityCreature) {
                        return;
                    }
                    this.renderEntityOnFire(entity, d2, d3, d4, f3);
                }
            }
            finally {
                if (bl) {
                    GlStateManager.popMatrix();
                }
            }
        }
    }

    public FontRenderer getFontRendererFromRenderManager() {
        return this.renderManager.getFontRenderer();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void renderLivingLabel(T t, String string, double d2, double d3, double d4, int n) {
        boolean bl;
        C03906_afb c03906_afb = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        if (c03906_afb.o(((Entity)t).getBadlionEntity())) {
            return;
        }
        if (t instanceof EntityPlayer && ((EntityPlayer)t).controller.cB() && Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getHideNameTagsInEmotes().getValue().booleanValue()) {
            return;
        }
        float f2 = 1.0f;
        if (C04083_ait.s(((Entity)t).getBadlionEntity())) {
            f2 = C04083_ait.t(((Entity)t).getBadlionEntity());
        }
        if (bl = t instanceof EntityPlayer) {
            String string2 = ((Entity)t).getCachedFormattedName();
            bl = string2 == string || string.contains(string2);
        }
        int n2 = C02897_aEI.getExtraTagWidth(((Entity)t).getBadlionEntity(), c03906_afb.isBadlionFont(), bl);
        boolean bl2 = bl && ((Entity)t).getUniqueID().equals(C03906_afb.awV()) && c03906_afb.awK().isEnabled();
        double d5 = ((Entity)t).getDistanceSqToEntity(this.renderManager.livingPlayer);
        if (d5 <= (double)(n * n)) {
            C06986_bS<IChatComponent> c06986_bS = ((Entity)t).renderNameCache;
            C06955_ao<IChatComponent> c06955_ao = ((Entity)t).rewriteCache;
            boolean bl3 = false;
            if (t instanceof EntityArmorStand && C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().triviaAskerSolver.aVa() && ((Entity)t).hasCustomName() && Minecraft.getMinecraft().thePlayer != null && ((Entity)t).getDistanceSqToEntity(Minecraft.getMinecraft().thePlayer) < 70.0) {
                bl3 = true;
            }
            if (!c03906_afb.isBadlionFont() && C05125_db.kG.a(((Entity)t).nameTagHolder.aBu)) {
                int n3 = -1;
                c06986_bS.t(string, bl3);
                c06955_ao.O(c06986_bS.bBh());
                boolean bl4 = C07056_h.cCy;
                C07056_h.cCy = true;
                int n4 = c06955_ao.getWidth();
                C07056_h.cCy = bl4;
                C05125_db.kG.a(((Entity)t).getUniqueID(), ((Entity)t).nameTagHolder.aBu, c06955_ao.bBi(), d2, d3 + (double)(((Entity)t).height * f2) + 0.5, d4, t instanceof EntityPlayer, n4 + n2 * 2, n3, bl);
            } else {
                int n5;
                FontRenderer fontRenderer = this.getFontRendererFromRenderManager();
                float f3 = 1.6f;
                float f4 = 0.016666668f * f3;
                GlStateManager.pushMatrix();
                GlStateManager.translate((float)d2 + 0.0f, (float)d3 + ((Entity)t).height * f2 + 0.5f, (float)d4);
                GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
                GlStateManager.rotate(-C05125_db.minecraft.getRenderManager().getPlayerViewY(), 0.0f, 1.0f, 0.0f);
                GlStateManager.rotate(C05125_db.minecraft.getRenderManager().getPlayerViewX(), 1.0f, 0.0f, 0.0f);
                GlStateManager.scale(-f4, -f4, f4);
                GlStateManager.disableLighting();
                GlStateManager.depthMask(false);
                GlStateManager.disableDepth();
                GlStateManager.enableBlend();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                GlStateManager.alphaFunc(516, 0.0f);
                Tessellator tessellator = Tessellator.getInstance();
                WorldRenderer worldRenderer = tessellator.getWorldRenderer();
                int n6 = 0;
                if (string.equals("deadmau5")) {
                    n6 = -10;
                }
                c06986_bS.t(string, bl3);
                c06955_ao.O(c06986_bS.bBh());
                C02555_Xm c02555_Xm = c06955_ao.bBi();
                string = c06955_ao.bBl();
                int n7 = fontRenderer.getStringWidth(string) / 2 + n2;
                C01888_LH.f(((Entity)t).getUniqueID());
                try {
                    int n8 = C06405_m.apc = ((Entity)t).nametagTextColor == null ? -1 : ((Entity)t).nametagTextColor.brd();
                    if (t instanceof EntityPlayer) {
                        if (C06405_m.a(((Entity)t).getUniqueID(), c02555_Xm)) {
                            GlStateManager.popMatrix();
                            if (!C05125_db.kG.a(null)) {
                                GlStateManager.disableLighting();
                                C04408_ap.b((EntityPlayer)t, C05125_db.minecraft.US().akf());
                                GlStateManager.enableLighting();
                                C05125_db.minecraft.Vb().dK(true);
                            }
                            return;
                        }
                    } else if (C06405_m.e(c02555_Xm)) {
                        GlStateManager.popMatrix();
                        return;
                    }
                }
                finally {
                    C06405_m.apc = -1;
                }
                int n9 = -n7 - 1;
                int n10 = -1 + n6;
                int n11 = n7 + 1;
                int n12 = 8 + n6;
                if (t instanceof EntityPlayer) {
                    C01888_LH.bC(0.125f);
                    C01888_LH.a(null, n9, n11, n10, n12);
                    C01888_LH.Mo();
                    GlStateManager.enableDepth();
                    GlStateManager.depthMask(true);
                    C01888_LH.a(null, n9, n11, n10, n12);
                    GlStateManager.enableTexture2D();
                    GlStateManager.disableDepth();
                }
                C01888_LH.f(null);
                if (c03906_afb.isEnabled()) {
                    if (c03906_afb.awR()) {
                        C05265_gI.b((float)n9, (float)n10, (float)(n11 - n9), (float)(n12 - n10), 1.0f, c03906_afb.Ic());
                    } else {
                        C05125_db.iY.a(n9, n10, n11, n12, c03906_afb.Ic());
                    }
                } else {
                    GlStateManager.disableTexture2D();
                    worldRenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
                    worldRenderer.pos(n9, n10, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex();
                    worldRenderer.pos(n9, n12, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex();
                    worldRenderer.pos(n11, n12, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex();
                    worldRenderer.pos(n11, n10, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex();
                    tessellator.draw();
                }
                boolean bl5 = c03906_afb.awI();
                int n13 = -1;
                int n14 = 0x20FFFFFF;
                if (bl2) {
                    n13 = c03906_afb.awK().brd();
                    n14 = n13 & 0xFFFFFF | 0x20000000;
                }
                fontRenderer.rendering3D = true;
                GlStateManager.enableTexture2D();
                float f5 = (float)(-fontRenderer.getStringWidth(string)) / 2.0f + (float)n2;
                int n15 = ((Entity)t).nametagTextColor == null ? n13 : ((Entity)t).nametagTextColor.brd();
                int n16 = n5 = ((Entity)t).nametagTextColor == null ? n14 : ((Entity)t).nametagTextColor.brd() & 0xFFFFFF | 0x20000000;
                if (!bl2 || !C06405_m.a(string, f5, n6, bl5, n13, n15, false)) {
                    fontRenderer.drawString(string, f5, n6, n5, bl5);
                    GlStateManager.enableDepth();
                    GlStateManager.depthMask(true);
                    fontRenderer.drawString(string, f5, n6, n15, bl5);
                }
                GlStateManager.enableLighting();
                GlStateManager.disableBlend();
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.popMatrix();
                fontRenderer.rendering3D = false;
                if (bl && !C05125_db.kG.a(null)) {
                    GlStateManager.disableLighting();
                    C04408_ap.b((EntityPlayer)t, C05125_db.minecraft.US().akf());
                    GlStateManager.enableLighting();
                    C05125_db.minecraft.Vb().dK(true);
                }
                GlStateManager.alphaFunc(516, 0.1f);
            }
        }
    }

    public RenderManager getRenderManager() {
        return this.renderManager;
    }
}

