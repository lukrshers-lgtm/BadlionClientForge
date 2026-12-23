/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.util.vector.Vector3f
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02251_S;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02717_aAo;
import net.badlion.a.C02745_aBP;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02769_aBn;
import net.badlion.a.C02774_aBs;
import net.badlion.a.C03368_aNC;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C03690_abX;
import net.badlion.a.C03919_afo;
import net.badlion.a.C03934_agC;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04068_aie;
import net.badlion.a.C04080_aiq;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04322_anT;
import net.badlion.a.C04610_asq;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04619_asz;
import net.badlion.a.C05125_db;
import net.badlion.a.C05940_sv;
import net.badlion.client.Wrapper;
import net.badlion.client.mods.misc.EnchantGlint;
import net.badlion.clientcommon.mods.render.C06678_bC;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06930_aP;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockLiquid;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.BlockPart;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MouseFilter;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.biome.BiomeColorHelper;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.util.vector.Vector3f;

@C02745_aBP
public class EntityVisibilityHooks {
    private static C02055_OP dS;
    private static final ResourceLocation dT;
    private static final ResourceLocation dU;
    private static final FaceBakery dV;

    public static void resizeFramebuffer1(Minecraft minecraft) {
        C04068_aie c04068_aie = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azp();
        if (c04068_aie.isRecording() && C05940_sv.No) {
            minecraft.privateResize(c04068_aie.getWidth(), c04068_aie.getHeight());
        }
    }

    public static void resizeFramebuffer2(Minecraft minecraft) {
        C04068_aie c04068_aie = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azp();
        C03934_agC c03934_agC = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
        if (c04068_aie.isRecording() && C05940_sv.No) {
            minecraft.privateResize(c04068_aie.aBX(), c04068_aie.aBY());
            GL11.glViewport((int)0, (int)0, (int)c04068_aie.aBX(), (int)c04068_aie.aBY());
        }
        if (C05940_sv.No) {
            C05125_db.minecraft.Vw().LN();
        }
        C04080_aiq.aCu();
        c03934_agC.render();
    }

    public static void resizeFramebuffer3(Minecraft minecraft) {
        if (!C05940_sv.No) {
            minecraft.getFramebuffer().bindFramebuffer(true);
        }
    }

    public static void removeEntities(List<Entity> list) {
        C04083_ait c04083_ait;
        if (C04617_asx.isOnSkyblock() && (c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled()) {
            Entity entity;
            Iterator<Entity> iterator;
            if (c04083_ait.hidePlayersNearNPCs.isTrue()) {
                iterator = list.iterator();
                while (iterator.hasNext()) {
                    entity = iterator.next();
                    if (!(entity instanceof EntityOtherPlayerMP) || C04619_asz.Z(entity.getBadlionEntity()) || !C04619_asz.Y(entity.getBadlionEntity())) continue;
                    iterator.remove();
                }
            }
            if (c04083_ait.ignoreItemFrameClicks.isTrue() && C04083_ait.bho.aGC() && !C06930_aP.bBF() && C04617_asx.getCurrentLocation() == C04617_asx.ISLAND) {
                iterator = list.iterator();
                while (iterator.hasNext()) {
                    entity = iterator.next();
                    if (!(entity instanceof EntityItemFrame)) continue;
                    iterator.remove();
                }
            }
            if (c04083_ait.easierPresentOpening.isTrue()) {
                iterator = list.iterator();
                while (iterator.hasNext()) {
                    entity = iterator.next();
                    C04322_anT c04322_anT = C04322_anT.H(entity.getBadlionEntity());
                    if (c04322_anT == null || c04322_anT.aQO() && c04322_anT.aQN().equals(entity.getUniqueID())) continue;
                    iterator.remove();
                }
            }
        }
    }

    public static boolean shouldRenderEntity(RenderManager renderManager, Entity entity, ICamera iCamera, double d2, double d3, double d4) {
        Object object;
        if (C05125_db.getInstance().getActiveModProfile().getPackTweaks().arw() && entity instanceof EntityLivingBase && ((EntityLivingBase)entity).deathTime > 0) {
            return false;
        }
        if (entity instanceof EntityItemFrame) {
            object = (EntityItemFrame)entity;
            if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getDisableMapRendering().isTrue() && ((EntityItemFrame)object).getDisplayedItem() != null && ((EntityItemFrame)object).getDisplayedItem().getItem() == Items.filled_map) {
                return false;
            }
        }
        if (C04617_asx.isOnSkyblock() && ((C02615_Yt)(object = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons())).isEnabled()) {
            EntityItem entityItem;
            ItemStack itemStack;
            if (!((C04083_ait)object).aDr().P(entity.getBadlionEntity())) {
                return false;
            }
            if (entity instanceof EntityFishHook && ((C04083_ait)object).hideFishingRods.isTrue() && C04083_ait.bhL.aOj() && !((EntityFishHook)entity).isThePlayerAngler()) {
                return false;
            }
            if ((((C04083_ait)object).hideNonCrits.getValue().booleanValue() || ((C04083_ait)object).formatDamage.getValue().booleanValue()) && entity instanceof EntityArmorStand && entity.hasCustomName() && !((C04083_ait)object).r(entity.getBadlionEntity())) {
                return false;
            }
            if (((C04083_ait)object).hideBones.isTrue() && (itemStack = Minecraft.getMinecraft().thePlayer.getCurrentArmor(3)) != null && "SKELETON_HELMET".equals(C04610_asq.ad(itemStack.getBadlionItemStack())) && entity instanceof EntityItem && entity.ridingEntity instanceof EntityArmorStand && entity.ridingEntity.isInvisible() && (entityItem = (EntityItem)entity).getEntityItem().getItem().equals(Items.bone)) {
                return false;
            }
            if (((C04083_ait)object).hidePlayersNearNPCs.isTrue() && entity instanceof EntityOtherPlayerMP && !C04619_asz.Z(entity.getBadlionEntity()) && C04619_asz.Y(entity.getBadlionEntity())) {
                return false;
            }
            if (C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isInHub()) {
                double d5 = entity.getDistanceSqToEntity(Minecraft.getMinecraft().thePlayer);
                if (((C04083_ait)object).hidePlayersInLobby.isTrue() && (entity instanceof EntityOtherPlayerMP || entity instanceof EntityFX || entity instanceof EntityItemFrame) && !C04619_asz.ab(entity.getBadlionEntity()) && !C04619_asz.Z(entity.getBadlionEntity())) {
                    double d6 = ((C04083_ait)object).hiddenPlayerRadius.doubleValue();
                    d6 *= d6;
                    if (d5 > 49.0 || d5 <= d6) {
                        return false;
                    }
                }
            }
            if (((C04083_ait)object).hideOtherPlayersPresents.isTrue() && C04322_anT.I(entity.getBadlionEntity())) {
                return false;
            }
            if (C04083_ait.bhL.D(entity.getBadlionEntity())) {
                return false;
            }
            if (C04083_ait.bia.x(entity.getBadlionEntity())) {
                return false;
            }
            if (C04083_ait.bis.x(entity.getBadlionEntity())) {
                return false;
            }
            if (C04054_aiQ.getSkyblockAddons().zombieShootout.x(entity.getBadlionEntity())) {
                return false;
            }
        }
        return (object = renderManager.getEntityRenderObject(entity)) != null && ((Render)object).shouldRender(entity, iCamera, d2, d3, d4);
    }

    public static ResourceLocation getPlayerSkin(UUID uUID) {
        Object object;
        C03919_afo c03919_afo = C05125_db.getInstance().getWrapper().getActiveModProfile().getNickHider();
        UUID uUID2 = C05125_db.minecraft.lT().getPlayerUUID();
        if (c03919_afo.isEnabled() && c03919_afo.hideSkins.isTrue()) {
            boolean bl;
            object = C05125_db.minecraft.kA().q(uUID);
            boolean bl2 = c03919_afo.hideNpcSkins.getValue();
            boolean bl3 = bl = object != null && C04619_asz.Z((C02367_UJ)object);
            if (uUID.equals(uUID2)) {
                C02474_WK c02474_WK;
                if (c03919_afo.useRealSkinForSelf.isTrue() && (c02474_WK = C03919_afo.skinManager.axr()) != null) {
                    return ((C03563_aQm)c02474_WK).getResourceLocation();
                }
                return DefaultPlayerSkin.getDefaultSkin(uUID);
            }
            if (bl2 && bl) {
                return DefaultPlayerSkin.getDefaultSkin(uUID);
            }
            if (c03919_afo.hideOtherSkins.isTrue()) {
                C02474_WK c02474_WK;
                if (c03919_afo.usePlayerSkinForAll.isTrue() && (c02474_WK = C03919_afo.skinManager.axr()) != null) {
                    return ((C03563_aQm)c02474_WK).getResourceLocation();
                }
                if (!bl) {
                    return DefaultPlayerSkin.getDefaultSkin(uUID);
                }
            }
        }
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowHighDefSkins().getValue().booleanValue() && (object = C05125_db.getInstance().fa().G(uUID)) != null) {
            C03563_aQm c03563_aQm = (C03563_aQm)object;
            return c03563_aQm.getResourceLocation();
        }
        object = C05125_db.getInstance().fb().blw();
        if (object != null && uUID.equals(uUID2)) {
            C03563_aQm c03563_aQm = (C03563_aQm)object;
            return c03563_aQm.getResourceLocation();
        }
        return null;
    }

    public static ResourceLocation getPlayerSkin(NetworkPlayerInfo networkPlayerInfo, UUID uUID) {
        ResourceLocation resourceLocation = EntityVisibilityHooks.getPlayerSkin(uUID);
        ResourceLocation resourceLocation2 = networkPlayerInfo == null ? DefaultPlayerSkin.getDefaultSkin(uUID) : networkPlayerInfo.getLocationSkin();
        return resourceLocation != null ? resourceLocation : resourceLocation2;
    }

    public static String getPlayerSkinType(UUID uUID) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getAnimations().bdb().booleanValue()) {
            return "default";
        }
        C03919_afo c03919_afo = C05125_db.getInstance().getWrapper().getActiveModProfile().getNickHider();
        UUID uUID2 = C05125_db.minecraft.lT().getPlayerUUID();
        if (c03919_afo.isEnabled() && c03919_afo.hideSkins.isTrue() && (uUID.equals(uUID2) ? c03919_afo.useRealSkinForSelf.isTrue() && C03919_afo.skinManager.axr() != null : c03919_afo.hideOtherSkins.isTrue() && c03919_afo.usePlayerSkinForAll.isTrue() && C03919_afo.skinManager.axr() != null)) {
            return C03919_afo.skinManager.axs();
        }
        C02717_aAo.N03624_a n03624_a = C05125_db.getInstance().fb().bpb();
        if (n03624_a != null && uUID.equals(uUID2)) {
            return n03624_a == C02717_aAo.N03624_a.classic ? "default" : "slim";
        }
        return null;
    }

    public static String getPlayerSkinType(NetworkPlayerInfo networkPlayerInfo, UUID uUID) {
        String string = EntityVisibilityHooks.getPlayerSkinType(uUID);
        if (string != null) {
            return string;
        }
        return networkPlayerInfo == null ? DefaultPlayerSkin.getSkinType(uUID) : networkPlayerInfo.getSkinType();
    }

    public static ResourceLocation getPlayerLocationCape(UUID uUID) {
        C02474_WK c02474_WK;
        C03919_afo c03919_afo = C05125_db.getInstance().getWrapper().getActiveModProfile().getNickHider();
        if (c03919_afo.isEnabled() && c03919_afo.hideSkins.isTrue() && c03919_afo.useRealSkinForSelf.isTrue() && uUID.equals(C05125_db.minecraft.lT().getPlayerUUID()) && (c02474_WK = C03919_afo.skinManager.axt()) != null) {
            return ((C03563_aQm)c02474_WK).getResourceLocation();
        }
        return null;
    }

    public static ResourceLocation getPlayerLocationCape(NetworkPlayerInfo networkPlayerInfo, UUID uUID) {
        ResourceLocation resourceLocation = EntityVisibilityHooks.getPlayerLocationCape(uUID);
        if (resourceLocation != null) {
            return resourceLocation;
        }
        return networkPlayerInfo == null ? null : networkPlayerInfo.getLocationCape();
    }

    public static float getZoomModFactor() {
        C03690_abX c03690_abX;
        Minecraft minecraft = Minecraft.getMinecraft();
        C02608_Ym c02608_Ym = Wrapper.getInstance().getActiveModProfile();
        if (c02608_Ym != null && (c03690_abX = c02608_Ym.getZoom()) != null && c03690_abX.isEnabled()) {
            boolean bl = false;
            if (minecraft.currentScreen == null && c03690_abX.isPressed() || c03690_abX.asz()) {
                if (!c03690_abX.asA()) {
                    c03690_abX.eK(minecraft.gameSettings.smoothCamera);
                }
                c03690_abX.eJ(true);
                bl = true;
            }
            if (bl) {
                minecraft.gameSettings.smoothCamera = c03690_abX.asy();
                return c03690_abX.asx() + c03690_abX.asB();
            }
            if (c03690_abX.asA()) {
                minecraft.gameSettings.smoothCamera = c03690_abX.asC();
                c03690_abX.cN(0.0f);
                c03690_abX.eJ(false);
                minecraft.entityRenderer.mouseFilterXAxis = new MouseFilter();
                minecraft.entityRenderer.mouseFilterYAxis = new MouseFilter();
                C05125_db.minecraft.Vl();
            }
        }
        return -1.0f;
    }

    @C02746_aBQ
    public static void setGlintColor() {
        EntityVisibilityHooks.setGlintColor(null);
    }

    @C02746_aBQ
    public static void setGlintColor(ItemStack itemStack) {
        int n = Wrapper.getInstance().getActiveModProfile().getEnchantGlint().getGlintColor(itemStack == null ? null : itemStack.getItem()).brd();
        float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n & 0xFF) / 255.0f;
        GlStateManager.color(f2, f3, f4, 1.0f);
    }

    @C02746_aBQ
    public static boolean renderMinimalEndPortal(double d2, double d3, double d4) {
        BetterFramesConfig betterFramesConfig = Wrapper.getInstance().getActiveModProfile().getBetterframesConfig();
        if (!betterFramesConfig.getDisablePortalTextures().booleanValue()) {
            if (betterFramesConfig.getFpsBoost().getValue().booleanValue()) {
                return EntityVisibilityHooks.renderPortalFast(d2, d3, d4);
            }
            return false;
        }
        C02474_WK c02474_WK = C05125_db.jd.dY("textures/entity/end_portal.png");
        C05125_db.minecraft.UN().q(c02474_WK);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos(d2, d3 + 0.75, d4).tex(0.0, 0.0).endVertex();
        worldRenderer.pos(d2, d3 + 0.75, d4 + 1.0).tex(0.0, 1.0).endVertex();
        worldRenderer.pos(d2 + 1.0, d3 + 0.75, d4 + 1.0).tex(1.0, 1.0).endVertex();
        worldRenderer.pos(d2 + 1.0, d3 + 0.75, d4).tex(1.0, 0.0).endVertex();
        tessellator.draw();
        return true;
    }

    public static boolean renderArmorGlint(EntityLivingBase entityLivingBase, ModelBase modelBase, float f2, float f3, float f4, float f5, float f6, float f7, float f8, ItemStack itemStack, RendererLivingEntity rendererLivingEntity) {
        EnchantGlint enchantGlint = (EnchantGlint)Wrapper.getInstance().getActiveModProfile().getEnchantGlint();
        if (!enchantGlint.stackHasEnabledCustomSetting(itemStack.getItem())) {
            return false;
        }
        ResourceLocation resourceLocation = RenderItem.RES_ITEM_GLINT;
        float f9 = (float)entityLivingBase.ticksExisted + f4;
        rendererLivingEntity.bindTexture(resourceLocation);
        GlStateManager.enableBlend();
        GlStateManager.depthFunc(514);
        GlStateManager.depthMask(false);
        float f10 = 0.5f;
        GlStateManager.color(f10, f10, f10, 1.0f);
        for (int i = 0; i < 2; ++i) {
            GlStateManager.disableLighting();
            GlStateManager.blendFunc(768, 1);
            EntityVisibilityHooks.setGlintColor(itemStack);
            GlStateManager.matrixMode(5890);
            GlStateManager.loadIdentity();
            float f11 = 0.33333334f;
            GlStateManager.scale(f11, f11, f11);
            GlStateManager.rotate(30.0f - (float)i * 60.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.translate(0.0f, f9 * (0.001f + (float)i * 0.003f) * 20.0f, 0.0f);
            GlStateManager.matrixMode(5888);
            modelBase.render(entityLivingBase, f2, f3, f5, f6, f7, f8);
        }
        GlStateManager.matrixMode(5890);
        GlStateManager.loadIdentity();
        GlStateManager.matrixMode(5888);
        GlStateManager.enableLighting();
        GlStateManager.depthMask(true);
        GlStateManager.depthFunc(515);
        GlStateManager.disableBlend();
        return true;
    }

    public static boolean renderEffect(IBakedModel iBakedModel, RenderItem renderItem, ItemStack itemStack) {
        EnchantGlint enchantGlint = (EnchantGlint)Wrapper.getInstance().getActiveModProfile().getEnchantGlint();
        if (!enchantGlint.stackHasEnabledCustomSetting(itemStack.getItem())) {
            return false;
        }
        Wrapper.getInstance().getActiveModProfile().getEnchantGlint().renderEffect(iBakedModel, renderItem, itemStack);
        return true;
    }

    public static void fakeSwingItem(EntityPlayerSP entityPlayerSP) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getAnimations().bcU().isTrue() && (!entityPlayerSP.isSwingInProgress || entityPlayerSP.swingProgressInt >= (entityPlayerSP.isPotionActive(Potion.digSpeed) ? 6 - (1 + entityPlayerSP.getActivePotionEffect(Potion.digSpeed).getAmplifier()) : (entityPlayerSP.isPotionActive(Potion.digSlowdown) ? 6 + (1 + entityPlayerSP.getActivePotionEffect(Potion.digSlowdown).getAmplifier()) * 2 : 6)) / 2 || entityPlayerSP.swingProgressInt < 0)) {
            entityPlayerSP.swingProgressInt = -1;
            entityPlayerSP.isSwingInProgress = true;
        }
    }

    public static boolean shouldRecolorEntity(EntityLivingBase entityLivingBase) {
        if (entityLivingBase instanceof EntityBat && Wrapper.getInstance().getActiveModProfile().getSkyblockAddons().aDf()) {
            return true;
        }
        if ((entityLivingBase instanceof EntityBlaze || entityLivingBase instanceof EntitySkeleton || entityLivingBase instanceof EntityPigZombie) && C04083_ait.bhG.aGV().contains(entityLivingBase.getEntityId()) && Wrapper.getInstance().getActiveModProfile().getSkyblockAddons().aDg() && C04083_ait.bhG.aGU().containsKey(entityLivingBase.getEntityId())) {
            return true;
        }
        if (entityLivingBase instanceof EntityPlayer) {
            C06678_bC c06678_bC = C05125_db.getInstance().getActiveModProfile().getReachDisplay();
            return c06678_bC.e(entityLivingBase.getBadlionEntity());
        }
        return false;
    }

    public static void setBufferColor(FloatBuffer floatBuffer, C06908_U c06908_U) {
        floatBuffer.put((float)c06908_U.getRed() / 255.0f);
        floatBuffer.put((float)c06908_U.getGreen() / 255.0f);
        floatBuffer.put((float)c06908_U.getBlue() / 255.0f);
        floatBuffer.put((float)c06908_U.getAlpha() / 255.0f);
    }

    public static void startAutoReconnectTask(GuiDisconnected guiDisconnected) {
        C05125_db.jp.l(new C02251_S(guiDisconnected));
    }

    public static boolean applyBiomeBlockBlending(Block block, IBlockAccess iBlockAccess, BlockPos blockPos, WorldRenderer worldRenderer, float f2, float f3, float f4, float[] fArray) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().aru()) {
            return true;
        }
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        boolean bl = false;
        if (block == Blocks.grass) {
            n = BiomeColorHelper.getGrassColorAtPos(iBlockAccess, blockPos.add(-1, 0, -1));
            n2 = BiomeColorHelper.getGrassColorAtPos(iBlockAccess, blockPos.add(-1, 0, 1));
            n3 = BiomeColorHelper.getGrassColorAtPos(iBlockAccess, blockPos.add(1, 0, 1));
            n4 = BiomeColorHelper.getGrassColorAtPos(iBlockAccess, blockPos.add(1, 0, -1));
            bl = true;
        }
        if (block instanceof BlockLeaves) {
            n = BiomeColorHelper.getFoliageColorAtPos(iBlockAccess, blockPos.add(-1, 0, -1));
            n2 = BiomeColorHelper.getFoliageColorAtPos(iBlockAccess, blockPos.add(-1, 0, 1));
            n3 = BiomeColorHelper.getFoliageColorAtPos(iBlockAccess, blockPos.add(1, 0, 1));
            n4 = BiomeColorHelper.getFoliageColorAtPos(iBlockAccess, blockPos.add(1, 0, -1));
            bl = true;
        }
        if (bl) {
            float f5 = (float)(n >> 16 & 0xFF) / 255.0f;
            float f6 = (float)(n >> 8 & 0xFF) / 255.0f;
            float f7 = (float)(n & 0xFF) / 255.0f;
            f5 = (f5 + f2) / 2.0f;
            f6 = (f6 + f3) / 2.0f;
            f7 = (f7 + f4) / 2.0f;
            float f8 = (float)(n2 >> 16 & 0xFF) / 255.0f;
            float f9 = (float)(n2 >> 8 & 0xFF) / 255.0f;
            float f10 = (float)(n2 & 0xFF) / 255.0f;
            f8 = (f8 + f2) / 2.0f;
            f9 = (f9 + f3) / 2.0f;
            f10 = (f10 + f4) / 2.0f;
            float f11 = (float)(n3 >> 16 & 0xFF) / 255.0f;
            float f12 = (float)(n3 >> 8 & 0xFF) / 255.0f;
            float f13 = (float)(n3 & 0xFF) / 255.0f;
            f11 = (f11 + f2) / 2.0f;
            f12 = (f12 + f3) / 2.0f;
            f13 = (f13 + f4) / 2.0f;
            float f14 = (float)(n4 >> 16 & 0xFF) / 255.0f;
            float f15 = (float)(n4 >> 8 & 0xFF) / 255.0f;
            float f16 = (float)(n4 & 0xFF) / 255.0f;
            f14 = (f14 + f2) / 2.0f;
            f15 = (f15 + f3) / 2.0f;
            f16 = (f16 + f4) / 2.0f;
            if (fArray == null) {
                worldRenderer.putColorMultiplier(f5, f6, f7, 4);
                worldRenderer.putColorMultiplier(f8, f9, f10, 3);
                worldRenderer.putColorMultiplier(f11, f12, f13, 2);
                worldRenderer.putColorMultiplier(f14, f15, f16, 1);
            } else {
                worldRenderer.putColorMultiplier(fArray[0] * f5, fArray[0] * f6, fArray[0] * f7, 4);
                worldRenderer.putColorMultiplier(fArray[1] * f8, fArray[1] * f9, fArray[1] * f10, 3);
                worldRenderer.putColorMultiplier(fArray[2] * f11, fArray[2] * f12, fArray[2] * f13, 2);
                worldRenderer.putColorMultiplier(fArray[3] * f14, fArray[3] * f15, fArray[3] * f16, 1);
            }
            return false;
        }
        return true;
    }

    public static boolean applyBiomeLiquidBlending(BlockLiquid blockLiquid, IBlockAccess iBlockAccess, BlockPos blockPos, WorldRenderer worldRenderer, float f2, float f3, float f4, double d2, double d3, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, int n, int n2, double d4) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().aru()) {
            return true;
        }
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        boolean bl = false;
        if (blockLiquid == Blocks.water || blockLiquid == Blocks.flowing_water) {
            n3 = BiomeColorHelper.getWaterColorAtPos(iBlockAccess, blockPos.add(-1, 0, -1));
            n4 = BiomeColorHelper.getWaterColorAtPos(iBlockAccess, blockPos.add(-1, 0, 1));
            n5 = BiomeColorHelper.getWaterColorAtPos(iBlockAccess, blockPos.add(1, 0, 1));
            n6 = BiomeColorHelper.getWaterColorAtPos(iBlockAccess, blockPos.add(1, 0, -1));
            bl = true;
        }
        if (bl) {
            float f18 = (float)(n3 >> 16 & 0xFF) / 255.0f;
            float f19 = (float)(n3 >> 8 & 0xFF) / 255.0f;
            float f20 = (float)(n3 & 0xFF) / 255.0f;
            f18 = (f18 + f2) / 2.0f;
            f19 = (f19 + f3) / 2.0f;
            f20 = (f20 + f4) / 2.0f;
            float f21 = (float)(n4 >> 16 & 0xFF) / 255.0f;
            float f22 = (float)(n4 >> 8 & 0xFF) / 255.0f;
            float f23 = (float)(n4 & 0xFF) / 255.0f;
            f21 = (f21 + f2) / 2.0f;
            f22 = (f22 + f3) / 2.0f;
            f23 = (f23 + f4) / 2.0f;
            float f24 = (float)(n5 >> 16 & 0xFF) / 255.0f;
            float f25 = (float)(n5 >> 8 & 0xFF) / 255.0f;
            float f26 = (float)(n5 & 0xFF) / 255.0f;
            f24 = (f24 + f2) / 2.0f;
            f25 = (f25 + f3) / 2.0f;
            f26 = (f26 + f4) / 2.0f;
            float f27 = (float)(n6 >> 16 & 0xFF) / 255.0f;
            float f28 = (float)(n6 >> 8 & 0xFF) / 255.0f;
            float f29 = (float)(n6 & 0xFF) / 255.0f;
            f27 = (f27 + f2) / 2.0f;
            f28 = (f28 + f3) / 2.0f;
            f29 = (f29 + f4) / 2.0f;
            worldRenderer.pos(d2 + 0.0, d3 + (double)f5, d4 + 0.0).color(f18, f19, f20, f9).tex(f10, f14).lightmap(n, n2).endVertex();
            worldRenderer.pos(d2 + 0.0, d3 + (double)f6, d4 + 1.0).color(f21, f22, f23, f9).tex(f11, f15).lightmap(n, n2).endVertex();
            worldRenderer.pos(d2 + 1.0, d3 + (double)f7, d4 + 1.0).color(f24, f25, f26, f9).tex(f12, f16).lightmap(n, n2).endVertex();
            worldRenderer.pos(d2 + 1.0, d3 + (double)f8, d4 + 0.0).color(f27, f28, f29, f9).tex(f13, f17).lightmap(n, n2).endVertex();
            if (blockLiquid.shouldRenderSides(iBlockAccess, blockPos.up())) {
                worldRenderer.pos(d2 + 0.0, d3 + (double)f5, d4 + 0.0).color(f18, f19, f20, f9).tex(f10, f14).lightmap(n, n2).endVertex();
                worldRenderer.pos(d2 + 1.0, d3 + (double)f8, d4 + 0.0).color(f21, f22, f23, f9).tex(f13, f17).lightmap(n, n2).endVertex();
                worldRenderer.pos(d2 + 1.0, d3 + (double)f7, d4 + 1.0).color(f24, f25, f26, f9).tex(f12, f16).lightmap(n, n2).endVertex();
                worldRenderer.pos(d2 + 0.0, d3 + (double)f6, d4 + 1.0).color(f27, f28, f29, f9).tex(f11, f15).lightmap(n, n2).endVertex();
            }
            return false;
        }
        return true;
    }

    public static void unloadTextures() {
        String string;
        Object object;
        Map.Entry<ResourceLocation, ITextureObject> entry;
        Minecraft minecraft = Minecraft.getMinecraft();
        minecraft.entityRenderer.getMapItemRenderer().clearLoadedMaps();
        TextureManager textureManager = minecraft.getTextureManager();
        Iterator<Map.Entry<ResourceLocation, ITextureObject>> iterator = textureManager.mapTextureObjects.entrySet().iterator();
        while (iterator.hasNext()) {
            entry = iterator.next();
            object = entry.getKey();
            string = ((ResourceLocation)object).getResourcePath();
            if (!string.startsWith("dynamic/map/")) continue;
            iterator.remove();
            TextureUtil.deleteTexture(((ITextureObject)entry.getValue()).getGlTextureId());
        }
        entry = textureManager.mapTextureCounters.entrySet().iterator();
        while (entry.hasNext()) {
            object = (Map.Entry)entry.next();
            string = (String)object.getKey();
            if (!string.startsWith("map/")) continue;
            entry.remove();
        }
    }

    private static boolean renderPortalFast(double d2, double d3, double d4) {
        if (WorldRenderer.modifiesChunkRendering()) {
            return false;
        }
        C02055_OP c02055_OP = EntityVisibilityHooks.getShaderProgram();
        if (c02055_OP != null) {
            TileEntityRendererDispatcher tileEntityRendererDispatcher = TileEntityRendererDispatcher.instance;
            TextureManager textureManager = tileEntityRendererDispatcher.renderEngine;
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(770, 771);
            textureManager.bindTexture(dT);
            GlStateManager.setActiveTexture(33986);
            textureManager.bindTexture(dU);
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldRenderer = tessellator.getWorldRenderer();
            worldRenderer.begin(7, DefaultVertexFormats.POSITION);
            worldRenderer.pos(d2, d3 + 0.75, d4).endVertex();
            worldRenderer.pos(d2, d3 + 0.75, d4 + 1.0).endVertex();
            worldRenderer.pos(d2 + 1.0, d3 + 0.75, d4 + 1.0).endVertex();
            worldRenderer.pos(d2 + 1.0, d3 + 0.75, d4).endVertex();
            c02055_OP.enable();
            EntityVisibilityHooks.updateUniforms();
            tessellator.draw();
            c02055_OP.disable();
            GlStateManager.disableBlend();
            GlStateManager.enableLighting();
            GlStateManager.bindTexture(0);
            GlStateManager.setActiveTexture(33984);
            return true;
        }
        return false;
    }

    private static void updateUniforms() {
        C02055_OP c02055_OP = EntityVisibilityHooks.getShaderProgram();
        TileEntityRendererDispatcher tileEntityRendererDispatcher = TileEntityRendererDispatcher.instance;
        Vec3 vec3 = ActiveRenderInfo.getPosition();
        GL20.glUniform3f((int)c02055_OP.dq("entityPosition"), (float)((float)tileEntityRendererDispatcher.entityX), (float)((float)tileEntityRendererDispatcher.entityY), (float)((float)tileEntityRendererDispatcher.entityZ));
        GL20.glUniform3f((int)c02055_OP.dq("activeRenderInfo"), (float)((float)vec3.xCoord), (float)((float)vec3.yCoord), (float)((float)vec3.zCoord));
        float f2 = (float)(Minecraft.getSystemTime() % 700000L) / 700000.0f;
        GL20.glUniform1f((int)c02055_OP.dq("time"), (float)f2);
    }

    private static C02055_OP getShaderProgram() {
        if (dS == null) {
            String string = EntityVisibilityHooks.getVertexShader();
            String string2 = EntityVisibilityHooks.getFragmentShader();
            C02055_OP c02055_OP = dS = new C02055_OP(string, string2, false);
            c02055_OP.enable();
            c02055_OP.dp("time");
            c02055_OP.dp("endSkyTexture");
            c02055_OP.dp("endPortalTexture");
            c02055_OP.dp("entityPosition");
            c02055_OP.dp("activeRenderInfo");
            GL20.glUniform1i((int)c02055_OP.dq("endSkyTexture"), (int)0);
            GL20.glUniform1i((int)c02055_OP.dq("endPortalTexture"), (int)2);
            c02055_OP.disable();
        }
        return dS;
    }

    private static String getVertexShader() {
        return "#version 120\n\n" + C03368_aNC.bHh() + "\n" + C03368_aNC.bHl() + "\nuniform vec3 entityPosition;\nuniform vec3 activeRenderInfo;\nuniform mat4 rotations;\nuniform float time;\nconst float rot[16] = float[](0.0F, 19.999691F, 44.000053F, 72.0011F, 104.00282F, 140.00522F, 179.98732F, -135.99495F, -88.01151F, -36.006405F, 20.02036F, 79.95688F, 143.97101F, -148.04916F, -75.991714F, -0.08046529F);\nuniform sampler2D lightMap;\n\nvarying mat4 texCoords1;\nvarying mat4 texCoords2;\n\nvoid main() {\n    texCoords1 = mat4(0.0);\n    texCoords2 = mat4(0.0);\n    float y = gl_Vertex.y - 0.75;\n    for (int i = 0; i < 16; i++) {\n        float iF = float(i);\n        float f4 = float(16 - i);\n        float f5 = 0.0625;\n        if (i == 0) {\n            f4 = 65.0;\n            f5 = 0.125;\n        }\n    \n        if (i == 1) {\n            f5 = 0.5;\n        }\n    \n        float f7 = -(y + 0.75);\n        float f8 = f7 + activeRenderInfo.y;\n        float f9 = f7 + f4 + activeRenderInfo.y;\n        float f10 = f8 / f9;\n        f10 = y + 0.75 + f10;\n        mat4 eyeLinearMatrix = gl_ModelViewMatrix;\n        " + C03368_aNC.as("eyeLinearMatrix", "vec3(entityPosition.x, f10, entityPosition.z)") + "    \n        mat4 texGenMatrix = mat4(1.0);\n        texGenMatrix = translate(texGenMatrix, 0.0, time, 0.0);\n        " + C03368_aNC.ar("texGenMatrix", "vec3(f5, f5, f5)") + "        texGenMatrix = translate(texGenMatrix, 0.5, 0.5, 0.0);\n        " + C03368_aNC.l("texGenMatrix", "rot[i]", "vec3(0.0, 0.0, 1.0)") + "        texGenMatrix = translate(texGenMatrix, -0.5, -0.5, 0.0);\n        texGenMatrix = translate(texGenMatrix, -entityPosition.x, -entityPosition.z, -entityPosition.y);\n        f8 = f7 + activeRenderInfo.y;\n        texGenMatrix = translate(texGenMatrix, activeRenderInfo.x * f4 / f8, activeRenderInfo.z * f4 / f8, -entityPosition.y);\n    \n        float s = gl_Vertex.x;\n        float t = gl_Vertex.z;\n        vec4 qV = (vec4(0.0, 1.0, 0.0, 0.0) * inverse(eyeLinearMatrix)) * (gl_ModelViewMatrix * gl_Vertex);\n        float q = qV.x + qV.y + qV.z + qV.w;\n        vec4 texCoordsTransformed = texGenMatrix * vec4(s, t, 1.0, q);\n        vec2 texCoords = texCoordsTransformed.xy / texCoordsTransformed.w;\n        int offset = i >= 8 ? i - 8 : i;\n        int column = offset / 2;\n        int remainder = i - (i / 2) * 2;\n        if (remainder == 1) {\n            if (i >= 8) {\n                texCoords2[column].zw = texCoords;\n            } else {\n                texCoords1[column].zw = texCoords;\n            }\n        } else {\n            if (i >= 8) {\n                texCoords2[column].xy = texCoords;\n            } else {\n                texCoords1[column].xy = texCoords;\n            }\n        }\n    }\n    \n    gl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;\n}\n";
    }

    private static String getFragmentShader() {
        return "#version 120\n\nuniform sampler2D endSkyTexture;\nuniform sampler2D endPortalTexture;\n\nconst float reds[16] = float[](0.1F, 0.0063173794F, 0.014739357F, 0.024944939F, 0.03494681F, 0.034537267F, 0.046264093F, 0.053619146F, 0.05897343F, 0.05496822F, 0.076295055F, 0.04083666F, 0.11805946F, 0.029550614F, 0.1364497F, 0.06071605F);\nconst float greens[16] = float[](0.1F, 0.05095978F, 0.05423397F, 0.05886573F, 0.063374594F, 0.047068045F, 0.06108772F, 0.08476583F, 0.07285756F, 0.061980724F, 0.07901611F, 0.14194381F, 0.08573964F, 0.19708616F, 0.26000684F, 0.23611547F);\nconst float blues[16] = float[](0.1F, 0.047539063F, 0.053507045F, 0.06152016F, 0.052332565F, 0.066975F, 0.09075278F, 0.050085224F, 0.10843927F, 0.10531616F, 0.08490379F, 0.13754532F, 0.12881733F, 0.20123142F, 0.2013776F, 0.4961182F);\n\nvarying mat4 texCoords1;\nvarying mat4 texCoords2;\n\nvoid main() {\n    vec4 finalColor = vec4(0.0);\n    for (int i = 0; i < 16; i++) {\n        int offset = i >= 8 ? i - 8 : i;\n        int column = offset / 2;\n        int remainder = i - (i / 2) * 2;\n        vec2 texCoords;\n        if (remainder == 1) {\n            texCoords = i >= 8 ? texCoords2[column].zw : texCoords1[column].zw;\n        } else {\n            texCoords = i >= 8 ? texCoords2[column].xy : texCoords1[column].xy;\n        }\n        vec4 color = i == 0 ? texture2D(endSkyTexture, texCoords) : texture2D(endPortalTexture, texCoords);\n        vec4 colorMod = vec4(reds[i], greens[i], blues[i], 1.0);\n        finalColor += color * colorMod;\n    }\n    gl_FragColor = finalColor;\n}\n";
    }

    public static IBakedModel bakeModel(TextureAtlasSprite textureAtlasSprite) {
        List<List<BakedQuad>> list = Arrays.stream(EnumFacing.VALUES).map(enumFacing -> dV.makeBakedQuad(new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(16.0f, 16.0f, 16.0f), new BlockPartFace((EnumFacing)enumFacing, -1, "#" + enumFacing.getName(), new BlockFaceUV(new float[]{0.0f, 0.0f, 16.0f, 16.0f}, 0)), textureAtlasSprite, (EnumFacing)enumFacing, ModelRotation.X0_Y0, null, false, true)).map(Collections::singletonList).collect(Collectors.toList());
        return new SimpleBakedModel(Collections.emptyList(), list, true, true, textureAtlasSprite, ItemCameraTransforms.DEFAULT);
    }

    public static boolean doItemStitching(TextureMap textureMap, ModelBlock modelBlock, List<BlockPart> list, Map<String, String> map) {
        Object object;
        TextureAtlasSprite textureAtlasSprite;
        Object object2;
        String string;
        if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getItemStitching().getValue().booleanValue()) {
            return false;
        }
        int n = -1;
        int n2 = -1;
        for (String string2 : C02774_aBs.crC) {
            if (!modelBlock.isTexturePresent(string2)) break;
            String string22 = modelBlock.resolveTextureName(string2);
            TextureAtlasSprite object32 = textureMap.getAtlasSprite(new ResourceLocation(string22).toString());
            if (n == -1) {
                n = object32.getIconWidth();
                n2 = object32.getIconHeight();
                continue;
            }
            if (n == object32.getIconWidth() && n2 == object32.getIconHeight()) continue;
            return false;
        }
        if (n == -1 || n2 == -1) {
            return false;
        }
        int n5 = n;
        BitSet[][] bitSetArray = new BitSet[C02774_aBs.crC.length][];
        int n6 = C02774_aBs.crC.length;
        for (int i = 0; i < n6 && modelBlock.isTexturePresent(string = C02774_aBs.crC[i]); ++i) {
            object2 = modelBlock.resolveTextureName(string);
            map.put(string, (String)object2);
            textureAtlasSprite = textureMap.getAtlasSprite(new ResourceLocation((String)object2).toString());
            bitSetArray[i] = new BitSet[textureAtlasSprite.getFrameCount()];
            for (int j = 0; j < textureAtlasSprite.getFrameCount(); ++j) {
                object = new BitSet(textureAtlasSprite.getIconWidth() * textureAtlasSprite.getIconHeight());
                int n7 = j;
                C02774_aBs.N03694_a n03694_a = (n3, n4) -> (textureAtlasSprite.getFrameTextureData(n7)[0][n4 * n5 + n3] & 0xFF000000) == 0;
                C02774_aBs.a(n03694_a, textureAtlasSprite.getIconWidth(), textureAtlasSprite.getIconHeight(), (BitSet)object);
                bitSetArray[i][j] = object;
            }
        }
        EnumFacing[] enumFacingArray = EnumFacing.VALUES;
        for (C02769_aBn c02769_aBn : C02774_aBs.a(bitSetArray, n, n2)) {
            object2 = new HashMap();
            textureAtlasSprite = new Vector3f(c02769_aBn.crx.x, c02769_aBn.crx.y, c02769_aBn.crx.z);
            Vector3f vector3f = new Vector3f(c02769_aBn.cry.x, c02769_aBn.cry.y, c02769_aBn.cry.z);
            object = new BlockPart((Vector3f)textureAtlasSprite, vector3f, (Map<EnumFacing, BlockPartFace>)object2, null, true);
            for (C02769_aBn.N03688_a n03688_a : c02769_aBn.crz) {
                EnumFacing enumFacing = enumFacingArray[n03688_a.aYi.ordinal()];
                object2.put(enumFacing, new BlockPartFace(null, n03688_a.crA, C02774_aBs.crC[n03688_a.crA], new BlockFaceUV(n03688_a.crB, 0)));
            }
            list.add((BlockPart)object);
        }
        return true;
    }

    static {
        dT = new ResourceLocation("textures/environment/end_sky.png");
        dU = new ResourceLocation("textures/entity/end_portal.png");
        dV = new FaceBakery();
    }
}

