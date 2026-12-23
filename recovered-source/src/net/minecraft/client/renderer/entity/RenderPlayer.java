/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.renderer.entity;

import net.badlion.a.C01883_LC;
import net.badlion.a.C01888_LH;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02870_aDi;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03482_aPK;
import net.badlion.a.C03679_abM;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03964_agg;
import net.badlion.a.C04408_ap;
import net.badlion.a.C05125_db;
import net.badlion.a.C05209_fF;
import net.badlion.a.C05680_o;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.C06393_a;
import net.badlion.clientcommon.util.C06920_aF;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerArrow;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.client.renderer.entity.layers.LayerCape;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerDeadmau5Head;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RenderPlayer
extends RendererLivingEntity<AbstractClientPlayer> {
    private static final Logger LOGGER = LogManager.getLogger(RenderPlayer.class);
    private static boolean sentNotification = false;
    public boolean smallArms;

    public RenderPlayer(RenderManager renderManager) {
        this(renderManager, false);
    }

    public RenderPlayer(RenderManager renderManager, boolean bl) {
        super(renderManager, new ModelPlayer(0.0f, bl), 0.5f);
        this.smallArms = bl;
        this.addLayer(new C03482_aPK(this));
        this.addLayer(new LayerBipedArmor(this));
        this.addLayer(new LayerHeldItem(this));
        this.addLayer(new LayerArrow(this));
        this.addLayer(new LayerDeadmau5Head(this));
        this.addLayer(new LayerCape(this));
        this.addLayer(new LayerCustomHead(this.getMainModel().bipedHead));
    }

    @Override
    public ModelPlayer getMainModel() {
        return (ModelPlayer)super.getMainModel();
    }

    @Override
    public void doRender(AbstractClientPlayer abstractClientPlayer, double d2, double d3, double d4, float f2, float f3) {
        boolean bl = C06920_aF.cFS;
        if (!bl && abstractClientPlayer.controller.a(abstractClientPlayer, this, d2, d3, d4, f3, this.canRenderName(abstractClientPlayer))) {
            return;
        }
        if (!bl) {
            Wrapper.getInstance().getActiveModProfile().passEvent(new C05209_fF(abstractClientPlayer.getBadlionEntity(), d2, d3, d4));
            C04408_ap.d(abstractClientPlayer, f3);
            if (!this.renderOutlines) {
                C05125_db.getInstance().getWrapper().getActiveModProfile().getLevelHead().a(abstractClientPlayer.getBadlionEntity(), f3);
            }
        }
        double d5 = abstractClientPlayer.lastTickPosX + (abstractClientPlayer.posX - abstractClientPlayer.lastTickPosX) * (double)f3;
        double d6 = abstractClientPlayer.lastTickPosY + (abstractClientPlayer.posY - abstractClientPlayer.lastTickPosY) * (double)f3;
        double d7 = abstractClientPlayer.lastTickPosZ + (abstractClientPlayer.posZ - abstractClientPlayer.lastTickPosZ) * (double)f3;
        C05125_db.getInstance().getWrapper().getActiveModProfile().getTeamMarker().a(abstractClientPlayer.getUniqueID(), d5, d6, d7);
        if (!abstractClientPlayer.isUser() || this.renderManager.livingPlayer == abstractClientPlayer) {
            double d8 = d3;
            if (abstractClientPlayer.isSneaking() && !(abstractClientPlayer instanceof EntityPlayerSP)) {
                d8 = d3 - 0.125;
            }
            this.setModelVisibilities(abstractClientPlayer);
            if (!C06920_aF.cFS) {
                GlStateManager.enableBlend();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            }
            int n = C06920_aF.cFX.cBt;
            C01888_LH.f(abstractClientPlayer.getUniqueID());
            super.doRender(abstractClientPlayer, d2, d8, d4, f2, f3);
            this.preventStackPositionCrash(n);
            if (!C06920_aF.cFS) {
                GlStateManager.disableBlend();
            }
            C01888_LH.f(null);
        }
    }

    private void preventStackPositionCrash(int n) {
        if (n != C06920_aF.cFX.cBt) {
            while (n < C06920_aF.cFX.cBt) {
                C06920_aF.glPopMatrix();
            }
            if (!sentNotification) {
                LOGGER.error("GLManager Stack Position is not correct {} {} manually popping, Hypixel Data: {}", (Object)n, (Object)C06920_aF.cFX.cBt, (Object)C05125_db.iS.bEc());
                sentNotification = true;
                C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.ERROR).lM(C01883_LC.b("Advanced FPS Boost", new Object[0])).lN(C01883_LC.b("An error occurred rendering with Advanced FPS Boost, please submit a bug report!", new Object[0])).aC(10000L).byT());
            }
        }
    }

    private void setModelVisibilities(AbstractClientPlayer abstractClientPlayer) {
        ModelPlayer modelPlayer = this.getMainModel();
        if (abstractClientPlayer.isSpectator()) {
            modelPlayer.setInvisible(false);
            modelPlayer.bipedHead.showModel = true;
            modelPlayer.bipedHeadwear.showModel = true;
        } else {
            ItemStack itemStack = abstractClientPlayer.inventory.getCurrentItem();
            modelPlayer.setInvisible(true);
            modelPlayer.bipedHeadwear.showModel = abstractClientPlayer.isWearing(EnumPlayerModelParts.HAT);
            modelPlayer.bipedBodyWear.showModel = abstractClientPlayer.isWearing(EnumPlayerModelParts.JACKET);
            modelPlayer.bipedLeftLegwear.showModel = abstractClientPlayer.isWearing(EnumPlayerModelParts.LEFT_PANTS_LEG);
            modelPlayer.bipedRightLegwear.showModel = abstractClientPlayer.isWearing(EnumPlayerModelParts.RIGHT_PANTS_LEG);
            modelPlayer.bipedLeftArmwear.showModel = abstractClientPlayer.isWearing(EnumPlayerModelParts.LEFT_SLEEVE);
            modelPlayer.bipedRightArmwear.showModel = abstractClientPlayer.isWearing(EnumPlayerModelParts.RIGHT_SLEEVE);
            modelPlayer.heldItemLeft = 0;
            modelPlayer.aimedBow = false;
            modelPlayer.isSneak = abstractClientPlayer.isSneaking();
            if (itemStack == null) {
                modelPlayer.heldItemRight = 0;
            } else {
                modelPlayer.heldItemRight = 1;
                if (abstractClientPlayer.getItemInUseCount() > 0) {
                    EnumAction enumAction = itemStack.getItemUseAction();
                    if (enumAction == EnumAction.BLOCK) {
                        modelPlayer.heldItemRight = 3;
                    } else if (enumAction == EnumAction.BOW) {
                        modelPlayer.aimedBow = true;
                    }
                }
            }
        }
        if (C05680_o.cl == null) {
            C03482_aPK.a(modelPlayer, false);
        }
    }

    public boolean canRenderName(AbstractClientPlayer abstractClientPlayer, boolean bl) {
        if ((C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags().awF() || bl) && abstractClientPlayer == Minecraft.getMinecraft().thePlayer && !abstractClientPlayer.isInvisibleToPlayer(abstractClientPlayer)) {
            C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
            return c02508_Ws == null || !c02508_Ws.afK().isInventoryType();
        }
        return super.canRenderName(abstractClientPlayer);
    }

    @Override
    public boolean canRenderName(AbstractClientPlayer abstractClientPlayer) {
        return this.canRenderName(abstractClientPlayer, false);
    }

    @Override
    protected ResourceLocation getEntityTexture(AbstractClientPlayer abstractClientPlayer) {
        return abstractClientPlayer.getLocationSkin();
    }

    @Override
    public void transformHeldFull3DItemLayer() {
        GlStateManager.translate(0.0f, 0.1875f, 0.0f);
    }

    @Override
    protected void preRenderCallback(AbstractClientPlayer abstractClientPlayer, float f2) {
        float f3 = 0.9375f;
        GlStateManager.scale(f3, f3, f3);
    }

    @Override
    protected void renderOffsetLivingLabel(AbstractClientPlayer abstractClientPlayer, double d2, double d3, double d4, String string, float f2, double d5) {
        Scoreboard scoreboard;
        ScoreObjective scoreObjective;
        if (!C03964_agg.shouldRenderNameTags()) {
            return;
        }
        if (d5 < 100.0 && (scoreObjective = (scoreboard = abstractClientPlayer.getWorldScoreboard()).getObjectiveInDisplaySlot(2)) != null) {
            Score score = scoreboard.getValueFromObjective(abstractClientPlayer.getName(), scoreObjective);
            C05125_db.kG.do(true);
            this.renderLivingLabel(abstractClientPlayer, score.getScorePoints() + " " + scoreObjective.getDisplayName(), d2, d3, d4, 64);
            C05125_db.kG.do(false);
            d3 += (double)((float)this.getFontRendererFromRenderManager().FONT_HEIGHT * 1.15f * f2);
        }
        super.renderOffsetLivingLabel(abstractClientPlayer, d2, d3, d4, string, f2, d5);
    }

    public void renderRightArm(AbstractClientPlayer abstractClientPlayer) {
        float f2 = 1.0f;
        GlStateManager.color(f2, f2, f2);
        ModelPlayer modelPlayer = this.getMainModel();
        this.setModelVisibilities(abstractClientPlayer);
        if (!C06920_aF.cFS) {
            GlStateManager.enableBlend();
        }
        modelPlayer.swingProgress = 0.0f;
        modelPlayer.isSneak = false;
        modelPlayer.isRiding = false;
        modelPlayer.setRotationAngles(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f, abstractClientPlayer);
        modelPlayer.renderRightArm();
        GlStateManager.disableBlend();
        if (C03679_abM.b(abstractClientPlayer.getBadlionEntity())) {
            C03482_aPK.a(modelPlayer, true);
            C05125_db.getInstance().fc().b(this.smallArms, 655360, 0);
        }
        C06393_a.a(abstractClientPlayer.getBadlionEntity(), C02870_aDi.N03807_a.RIGHT);
    }

    public void renderLeftArm(AbstractClientPlayer abstractClientPlayer) {
        float f2 = 1.0f;
        GlStateManager.color(f2, f2, f2);
        ModelPlayer modelPlayer = this.getMainModel();
        this.setModelVisibilities(abstractClientPlayer);
        if (!C06920_aF.cFS) {
            GlStateManager.enableBlend();
        }
        modelPlayer.isSneak = false;
        modelPlayer.swingProgress = 0.0f;
        modelPlayer.setRotationAngles(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f, abstractClientPlayer);
        modelPlayer.renderLeftArm();
        GlStateManager.disableBlend();
        if (C03679_abM.b(abstractClientPlayer.getBadlionEntity())) {
            C03482_aPK.a(modelPlayer, true);
            C05125_db.getInstance().fc().c(this.smallArms, 655360, 0);
        }
        C06393_a.a(abstractClientPlayer.getBadlionEntity(), C02870_aDi.N03807_a.LEFT);
    }

    @Override
    protected void renderLivingAt(AbstractClientPlayer abstractClientPlayer, double d2, double d3, double d4) {
        if (abstractClientPlayer.isEntityAlive() && abstractClientPlayer.isPlayerSleeping()) {
            super.renderLivingAt(abstractClientPlayer, d2 + (double)abstractClientPlayer.renderOffsetX, d3 + (double)abstractClientPlayer.renderOffsetY, d4 + (double)abstractClientPlayer.renderOffsetZ);
        } else {
            super.renderLivingAt(abstractClientPlayer, d2, d3, d4);
        }
    }

    @Override
    protected void rotateCorpse(AbstractClientPlayer abstractClientPlayer, float f2, float f3, float f4) {
        if (abstractClientPlayer.isEntityAlive() && abstractClientPlayer.isPlayerSleeping()) {
            GlStateManager.rotate(abstractClientPlayer.getBedOrientationInDegrees(), 0.0f, 1.0f, 0.0f);
            GlStateManager.rotate(this.getDeathMaxRotation(abstractClientPlayer), 0.0f, 0.0f, 1.0f);
            GlStateManager.rotate(270.0f, 0.0f, 1.0f, 0.0f);
        } else {
            super.rotateCorpse(abstractClientPlayer, f2, f3, f4);
        }
    }

    @Override
    public boolean shouldRender(AbstractClientPlayer abstractClientPlayer, ICamera iCamera, double d2, double d3, double d4) {
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        if (c03897_afS.ayw() && c03897_afS.wr().w(abstractClientPlayer.getUniqueID())) {
            return false;
        }
        return super.shouldRender(abstractClientPlayer, iCamera, d2, d3, d4);
    }

    @Override
    public /* synthetic */ boolean canRenderName(EntityLivingBase entityLivingBase) {
        return this.canRenderName((AbstractClientPlayer)entityLivingBase);
    }

    @Override
    public /* synthetic */ ModelBase getMainModel() {
        return this.getMainModel();
    }

    @Override
    public /* synthetic */ boolean canRenderName(Entity entity) {
        return this.canRenderName((AbstractClientPlayer)entity);
    }

    @Override
    public /* synthetic */ boolean shouldRender(Entity entity, ICamera iCamera, double d2, double d3, double d4) {
        return this.shouldRender((AbstractClientPlayer)entity, iCamera, d2, d3, d4);
    }
}

