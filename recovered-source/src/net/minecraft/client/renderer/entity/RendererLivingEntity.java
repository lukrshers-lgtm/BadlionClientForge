/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.entity;

import com.google.common.collect.Lists;
import java.nio.FloatBuffer;
import java.util.List;
import net.badlion.a.C01888_LH;
import net.badlion.a.C01936_MC;
import net.badlion.a.C03572_aQv;
import net.badlion.a.C03906_afb;
import net.badlion.a.C03919_afo;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.EntityVisibilityHooks;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.C06405_m;
import net.badlion.clientcommon.mods.render.C06678_bC;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C07056_h;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public abstract class RendererLivingEntity<T extends EntityLivingBase>
extends Render<T> {
    private static final Logger logger = LogManager.getLogger();
    private static final DynamicTexture textureBrightness = new DynamicTexture(16, 16);
    protected ModelBase mainModel;
    protected FloatBuffer brightnessBuffer = GLAllocation.createDirectFloatBuffer(4);
    protected List<LayerRenderer<T>> layerRenderers = Lists.newArrayList();
    protected boolean renderOutlines = false;

    public RendererLivingEntity(RenderManager renderManager, ModelBase modelBase, float f2) {
        super(renderManager);
        this.mainModel = modelBase;
        this.shadowSize = f2;
    }

    protected <V extends EntityLivingBase, U extends LayerRenderer<V>> boolean addLayer(U u) {
        return this.layerRenderers.add(u);
    }

    protected <V extends EntityLivingBase, U extends LayerRenderer<V>> boolean removeLayer(U u) {
        return this.layerRenderers.remove(u);
    }

    public ModelBase getMainModel() {
        return this.mainModel;
    }

    protected float interpolateRotation(float f2, float f3, float f4) {
        float f5;
        for (f5 = f3 - f2; f5 < -180.0f; f5 += 360.0f) {
        }
        while (f5 >= 180.0f) {
            f5 -= 360.0f;
        }
        return f2 + f4 * f5;
    }

    public void transformHeldFull3DItemLayer() {
    }

    @Override
    public void doRender(T t, double d2, double d3, double d4, float f2, float f3) {
        boolean bl = !((Entity)t).isInvisible();
        boolean bl2 = !bl && !((Entity)t).isInvisibleToPlayer(Minecraft.getMinecraft().thePlayer);
        boolean bl3 = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isFalse() || bl || bl2;
        bl3 = true;
        if (bl3) {
            float f4;
            C01936_MC c01936_MC = ((EntityLivingBase)t).renderInstance;
            if (c01936_MC != null) {
                c01936_MC.de(bl2);
            }
            GlStateManager.pushMatrix();
            if (C04083_ait.s(((EntityLivingBase)t).getBadlionEntity())) {
                f4 = C04083_ait.t(((EntityLivingBase)t).getBadlionEntity());
                GlStateManager.translate(d2, d3, d4);
                GlStateManager.scale(f4, f4, f4);
                GlStateManager.translate(-d2, -d3, -d4);
            }
            GlStateManager.disableCull();
            this.mainModel.swingProgress = this.getSwingProgress(t, f3);
            this.mainModel.isRiding = ((Entity)t).isRiding();
            this.mainModel.isChild = ((EntityLivingBase)t).isChild();
            try {
                float f5;
                f4 = this.interpolateRotation(((EntityLivingBase)t).prevRenderYawOffset, ((EntityLivingBase)t).renderYawOffset, f3);
                float f6 = this.interpolateRotation(((EntityLivingBase)t).prevRotationYawHead, ((EntityLivingBase)t).rotationYawHead, f3);
                float f7 = f6 - f4;
                if (((Entity)t).isRiding() && ((EntityLivingBase)t).ridingEntity instanceof EntityLivingBase) {
                    EntityLivingBase entityLivingBase = (EntityLivingBase)((EntityLivingBase)t).ridingEntity;
                    f4 = this.interpolateRotation(entityLivingBase.prevRenderYawOffset, entityLivingBase.renderYawOffset, f3);
                    f7 = f6 - f4;
                    f5 = MathHelper.wrapAngleTo180_float(f7);
                    if (f5 < -85.0f) {
                        f5 = -85.0f;
                    }
                    if (f5 >= 85.0f) {
                        f5 = 85.0f;
                    }
                    f4 = f6 - f5;
                    if (f5 * f5 > 2500.0f) {
                        f4 += f5 * 0.2f;
                    }
                }
                float f8 = ((EntityLivingBase)t).prevRotationPitch + (((EntityLivingBase)t).rotationPitch - ((EntityLivingBase)t).prevRotationPitch) * f3;
                this.renderLivingAt(t, d2, d3, d4);
                f5 = this.handleRotationFloat(t, f3);
                this.rotateCorpse(t, f5, f4, f3);
                GlStateManager.enableRescaleNormal();
                GlStateManager.scale(-1.0f, -1.0f, 1.0f);
                this.preRenderCallback(t, f3);
                float f9 = 0.0625f;
                GlStateManager.translate(0.0f, -1.5078125f, 0.0f);
                float f10 = ((EntityLivingBase)t).prevLimbSwingAmount + (((EntityLivingBase)t).limbSwingAmount - ((EntityLivingBase)t).prevLimbSwingAmount) * f3;
                float f11 = ((EntityLivingBase)t).limbSwing - ((EntityLivingBase)t).limbSwingAmount * (1.0f - f3);
                if (((EntityLivingBase)t).isChild()) {
                    f11 *= 3.0f;
                }
                if (f10 > 1.0f) {
                    f10 = 1.0f;
                }
                GlStateManager.enableAlpha();
                this.mainModel.setLivingAnimations((EntityLivingBase)t, f11, f10, f3);
                this.mainModel.setRotationAngles(f11, f10, f5, f7, f8, 0.0625f, (Entity)t);
                if (this.renderOutlines) {
                    boolean bl4 = this.setScoreTeamColor(t);
                    this.renderModel(t, f11, f10, f5, f7, f8, 0.0625f);
                    if (bl4) {
                        this.unsetScoreTeamColor();
                    }
                } else {
                    boolean bl5 = this.setDoRenderBrightness(t, f3);
                    this.renderModel(t, f11, f10, f5, f7, f8, 0.0625f);
                    if (bl5) {
                        this.unsetBrightness();
                    }
                    GlStateManager.depthMask(true);
                    if (!(t instanceof EntityPlayer) || !((EntityPlayer)t).isSpectator()) {
                        this.renderLayers(t, f11, f10, f3, f5, f7, f8, 0.0625f);
                    }
                }
                GlStateManager.disableRescaleNormal();
            }
            catch (Exception exception) {
                logger.error("Couldn't render entity", (Throwable)exception);
            }
            GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
            GlStateManager.enableTexture2D();
            GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
            GlStateManager.enableCull();
            GlStateManager.popMatrix();
        }
        if (!this.renderOutlines) {
            super.doRender(t, d2, d3, d4, f2, f3);
        }
    }

    protected boolean setScoreTeamColor(T t) {
        int n = 0xFFFFFF;
        if (t instanceof EntityPlayer) {
            String string;
            ScorePlayerTeam scorePlayerTeam = (ScorePlayerTeam)((EntityLivingBase)t).getTeam();
            if (scorePlayerTeam != null && (string = FontRenderer.getFormatFromString(scorePlayerTeam.getColorPrefix())).length() >= 2) {
                n = this.getFontRendererFromRenderManager().getColorCode(string.charAt(1));
            }
            n = C04083_ait.bho.a(((EntityPlayer)t).getBadlionEntity(), n);
        }
        float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n & 0xFF) / 255.0f;
        GlStateManager.disableLighting();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.color(f2, f3, f4, 1.0f);
        GlStateManager.disableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GlStateManager.disableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        return true;
    }

    protected void unsetScoreTeamColor() {
        GlStateManager.enableLighting();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.enableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GlStateManager.enableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
    }

    protected void renderModel(T t, float f2, float f3, float f4, float f5, float f6, float f7) {
        boolean bl;
        boolean bl2 = !((Entity)t).isInvisible();
        boolean bl3 = bl = !bl2 && !((Entity)t).isInvisibleToPlayer(Minecraft.getMinecraft().thePlayer);
        if (bl2 || bl) {
            if (!this.bindEntityTexture(t)) {
                return;
            }
            if (bl) {
                GlStateManager.pushMatrix();
                GlStateManager.color(1.0f, 1.0f, 1.0f, 0.15f);
                GlStateManager.depthMask(false);
                GlStateManager.enableBlend();
                GlStateManager.blendFunc(770, 771);
                GlStateManager.alphaFunc(516, 0.003921569f);
            }
            this.mainModel.render((Entity)t, f2, f3, f4, f5, f6, f7);
            if (bl) {
                GlStateManager.disableBlend();
                GlStateManager.alphaFunc(516, 0.1f);
                GlStateManager.popMatrix();
                GlStateManager.depthMask(true);
            }
        }
    }

    protected boolean setDoRenderBrightness(T t, float f2) {
        return this.setBrightness(t, f2, true);
    }

    protected boolean setBrightness(T t, float f2, boolean bl) {
        boolean bl2;
        float f3 = ((Entity)t).getBrightness(f2);
        int n = this.getColorMultiplier(t, f3, f2);
        boolean bl3 = (n >> 24 & 0xFF) > 0;
        boolean bl4 = bl2 = ((EntityLivingBase)t).hurtTime > 0 || ((EntityLivingBase)t).deathTime > 0;
        if (!(bl3 || bl2 || EntityVisibilityHooks.shouldRecolorEntity(t))) {
            return false;
        }
        if (!(bl3 || bl || EntityVisibilityHooks.shouldRecolorEntity(t))) {
            return false;
        }
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.enableTexture2D();
        GL11.glTexEnvi((int)8960, (int)8704, (int)OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMBINE_RGB, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE0_RGB, (int)OpenGlHelper.defaultTexUnit);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE1_RGB, (int)OpenGlHelper.GL_PRIMARY_COLOR);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND0_RGB, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND1_RGB, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMBINE_ALPHA, (int)7681);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE0_ALPHA, (int)OpenGlHelper.defaultTexUnit);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND0_ALPHA, (int)770);
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GlStateManager.enableTexture2D();
        GL11.glTexEnvi((int)8960, (int)8704, (int)OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMBINE_RGB, (int)OpenGlHelper.GL_INTERPOLATE);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE0_RGB, (int)OpenGlHelper.GL_CONSTANT);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE1_RGB, (int)OpenGlHelper.GL_PREVIOUS);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE2_RGB, (int)OpenGlHelper.GL_CONSTANT);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND0_RGB, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND1_RGB, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND2_RGB, (int)770);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMBINE_ALPHA, (int)7681);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE0_ALPHA, (int)OpenGlHelper.GL_PREVIOUS);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND0_ALPHA, (int)770);
        this.brightnessBuffer.position(0);
        if (bl2) {
            C06908_U c06908_U = C05125_db.getInstance().getWrapper().getActiveModProfile().getHitColor().beT();
            float f4 = c06908_U.getRed();
            float f5 = c06908_U.getGreen();
            float f6 = c06908_U.getBlue();
            float f7 = c06908_U.getAlpha();
            if (EntityVisibilityHooks.shouldRecolorEntity(t) && (((EntityLivingBase)t).getBadlionEntity().WU() || ((EntityLivingBase)t).getBadlionEntity().WV() || ((EntityLivingBase)t).getBadlionEntity().WX())) {
                C06908_U c06908_U2 = C04083_ait.bhG.aGU().get(((Entity)t).getEntityId()).Ay();
                f4 = (float)((double)f4 * 0.1 + (double)c06908_U2.getRed() * 0.9);
                f5 = (float)((double)f5 * 0.1 + (double)c06908_U2.getGreen() * 0.9);
                f6 = (float)((double)f6 * 0.1 + (double)c06908_U2.getBlue() * 0.9);
                f7 = (float)((double)f7 * 0.1 + (double)c06908_U2.getAlpha() * 0.9);
            }
            this.brightnessBuffer.put(f4 / 255.0f);
            this.brightnessBuffer.put(f5 / 255.0f);
            this.brightnessBuffer.put(f6 / 255.0f);
            this.brightnessBuffer.put(f7 / 255.0f);
        } else if (EntityVisibilityHooks.shouldRecolorEntity(t)) {
            C06678_bC c06678_bC = C05125_db.getInstance().getActiveModProfile().getReachDisplay();
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (((EntityLivingBase)t).getBadlionEntity().WU() || ((EntityLivingBase)t).getBadlionEntity().WV() || ((EntityLivingBase)t).getBadlionEntity().WX()) {
                EntityVisibilityHooks.setBufferColor(this.brightnessBuffer, C04083_ait.bhG.aGU().get(((Entity)t).getEntityId()).Ay());
            } else if (((EntityLivingBase)t).getBadlionEntity().WY() && c04083_ait.aDf()) {
                EntityVisibilityHooks.setBufferColor(this.brightnessBuffer, c04083_ait.batColor.Ay());
            } else if (c06678_bC.e(((EntityLivingBase)t).getBadlionEntity())) {
                EntityVisibilityHooks.setBufferColor(this.brightnessBuffer, c06678_bC.Ie().Ay());
            }
        } else {
            float f8 = (float)(n >> 24 & 0xFF) / 255.0f;
            float f9 = (float)(n >> 16 & 0xFF) / 255.0f;
            float f10 = (float)(n >> 8 & 0xFF) / 255.0f;
            float f11 = (float)(n & 0xFF) / 255.0f;
            this.brightnessBuffer.put(f9);
            this.brightnessBuffer.put(f10);
            this.brightnessBuffer.put(f11);
            this.brightnessBuffer.put(1.0f - f8);
        }
        this.brightnessBuffer.flip();
        GL11.glTexEnv((int)8960, (int)8705, (FloatBuffer)this.brightnessBuffer);
        GlStateManager.setActiveTexture(OpenGlHelper.GL_TEXTURE2);
        GlStateManager.enableTexture2D();
        GlStateManager.bindTexture(textureBrightness.getGlTextureId());
        GL11.glTexEnvi((int)8960, (int)8704, (int)OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMBINE_RGB, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE0_RGB, (int)OpenGlHelper.GL_PREVIOUS);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE1_RGB, (int)OpenGlHelper.lightmapTexUnit);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND0_RGB, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND1_RGB, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMBINE_ALPHA, (int)7681);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE0_ALPHA, (int)OpenGlHelper.GL_PREVIOUS);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND0_ALPHA, (int)770);
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        return true;
    }

    protected void unsetBrightness() {
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.enableTexture2D();
        GL11.glTexEnvi((int)8960, (int)8704, (int)OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMBINE_RGB, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE0_RGB, (int)OpenGlHelper.defaultTexUnit);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE1_RGB, (int)OpenGlHelper.GL_PRIMARY_COLOR);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND0_RGB, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND1_RGB, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMBINE_ALPHA, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE0_ALPHA, (int)OpenGlHelper.defaultTexUnit);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE1_ALPHA, (int)OpenGlHelper.GL_PRIMARY_COLOR);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND0_ALPHA, (int)770);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND1_ALPHA, (int)770);
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GL11.glTexEnvi((int)8960, (int)8704, (int)OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMBINE_RGB, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND0_RGB, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND1_RGB, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE0_RGB, (int)5890);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE1_RGB, (int)OpenGlHelper.GL_PREVIOUS);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMBINE_ALPHA, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND0_ALPHA, (int)770);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE0_ALPHA, (int)5890);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.setActiveTexture(OpenGlHelper.GL_TEXTURE2);
        GlStateManager.disableTexture2D();
        GlStateManager.bindTexture(0);
        GL11.glTexEnvi((int)8960, (int)8704, (int)OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMBINE_RGB, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND0_RGB, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND1_RGB, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE0_RGB, (int)5890);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE1_RGB, (int)OpenGlHelper.GL_PREVIOUS);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMBINE_ALPHA, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND0_ALPHA, (int)770);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_SOURCE0_ALPHA, (int)5890);
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
    }

    protected void renderLivingAt(T t, double d2, double d3, double d4) {
        GlStateManager.translate((float)d2, (float)d3, (float)d4);
    }

    protected void rotateCorpse(T t, float f2, float f3, float f4) {
        GlStateManager.rotate(180.0f - f3, 0.0f, 1.0f, 0.0f);
        if (((EntityLivingBase)t).deathTime > 0) {
            float f5 = ((float)((EntityLivingBase)t).deathTime + f4 - 1.0f) / 20.0f * 1.6f;
            if ((f5 = MathHelper.sqrt_float(f5)) > 1.0f) {
                f5 = 1.0f;
            }
            GlStateManager.rotate(f5 * this.getDeathMaxRotation(t), 0.0f, 0.0f, 1.0f);
        } else {
            String string = EnumChatFormatting.getTextWithoutFormattingCodes(((Entity)t).getName());
            if (string != null && (string.equals("Dinnerbone") || string.equals("Grumm")) && (!(t instanceof EntityPlayer) || ((EntityPlayer)t).isWearing(EnumPlayerModelParts.CAPE))) {
                GlStateManager.translate(0.0f, ((EntityLivingBase)t).height + 0.1f, 0.0f);
                GlStateManager.rotate(180.0f, 0.0f, 0.0f, 1.0f);
            }
        }
    }

    protected float getSwingProgress(T t, float f2) {
        return ((EntityLivingBase)t).getSwingProgress(f2);
    }

    protected float handleRotationFloat(T t, float f2) {
        return (float)((EntityLivingBase)t).ticksExisted + f2;
    }

    public void renderLayers(T t, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        List<LayerRenderer<T>> list = this.layerRenderers;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            LayerRenderer<T> layerRenderer = list.get(i);
            boolean bl = this.setBrightness(t, f4, layerRenderer.shouldCombineTextures());
            layerRenderer.doRenderLayer(t, f2, f3, f4, f5, f6, f7, f8);
            if (!bl) continue;
            this.unsetBrightness();
        }
    }

    protected float getDeathMaxRotation(T t) {
        return 90.0f;
    }

    protected int getColorMultiplier(T t, float f2, float f3) {
        return 0;
    }

    protected void preRenderCallback(T t, float f2) {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void renderName(T t, double d2, double d3, double d4) {
        C03906_afb c03906_afb = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        if (c03906_afb.o(((EntityLivingBase)t).getBadlionEntity())) {
            return;
        }
        if (t instanceof EntityPlayer && ((EntityPlayer)t).controller.cB() && Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getHideNameTagsInEmotes().getValue().booleanValue()) {
            return;
        }
        float f2 = 1.0f;
        boolean bl = C04083_ait.s(((EntityLivingBase)t).getBadlionEntity());
        if (bl) {
            f2 = C04083_ait.t(((EntityLivingBase)t).getBadlionEntity());
        }
        if (this.canRenderName(t)) {
            float f3;
            double d5 = ((Entity)t).getDistanceSqToEntity(this.renderManager.livingPlayer);
            float f4 = f3 = ((Entity)t).isSneaking() ? 32.0f : 64.0f;
            if (d5 < (double)(f3 * f3)) {
                IChatComponent iChatComponent = ((Entity)t).getDisplayName();
                String string = C03919_afo.nickManager.apply(((Entity)t).getCachedFormattedName());
                float f5 = 0.02666667f;
                GlStateManager.alphaFunc(516, 0.0f);
                if (((Entity)t).isSneaking()) {
                    boolean bl2;
                    int n;
                    FontRenderer fontRenderer = this.getFontRendererFromRenderManager();
                    GlStateManager.pushMatrix();
                    GlStateManager.translate((float)d2, (float)d3 + ((EntityLivingBase)t).height * f2 + 0.5f - (((EntityLivingBase)t).isChild() ? ((EntityLivingBase)t).height * f2 / 2.0f : 0.0f), (float)d4);
                    GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
                    GlStateManager.rotate(-C05125_db.minecraft.getRenderManager().getPlayerViewY(), 0.0f, 1.0f, 0.0f);
                    GlStateManager.rotate(C05125_db.minecraft.getRenderManager().getPlayerViewX(), 1.0f, 0.0f, 0.0f);
                    GlStateManager.scale(-0.02666667f, -0.02666667f, 0.02666667f);
                    GlStateManager.translate(0.0f, 9.374999f, 0.0f);
                    GlStateManager.disableLighting();
                    GlStateManager.depthMask(false);
                    GlStateManager.enableBlend();
                    GlStateManager.disableTexture2D();
                    GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                    if (C06405_m.a(new C03572_aQv(iChatComponent), null, false)) {
                        GlStateManager.popMatrix();
                        return;
                    }
                    int n2 = fontRenderer.getStringWidth(string) / 2;
                    boolean bl3 = C05125_db.kG.a(((EntityLivingBase)t).nameTagHolder.aBu);
                    if (bl3) {
                        n = C07056_h.cCy;
                        try {
                            C07056_h.cCy = true;
                            n2 = fontRenderer.getStringWidth(string) / 2;
                        }
                        finally {
                            C07056_h.cCy = n;
                        }
                    }
                    n = -n2 - 1;
                    int n3 = -1;
                    int n4 = n2 + 1;
                    int n5 = 8;
                    if (t instanceof EntityPlayer) {
                        C01888_LH.bC(0.125f);
                        C01888_LH.a(null, n, n4, n3, n5);
                        C01888_LH.Mo();
                    }
                    if (c03906_afb.isEnabled()) {
                        if (c03906_afb.awR()) {
                            C05265_gI.b((float)n, (float)n3, (float)(n4 - n), (float)(n5 - n3), 1.0f, c03906_afb.Ic());
                        } else {
                            C05125_db.iY.a(n, n3, n4, n5, c03906_afb.Ic());
                        }
                    } else {
                        Tessellator tessellator = Tessellator.getInstance();
                        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
                        worldRenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
                        worldRenderer.pos(n, n3, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex();
                        worldRenderer.pos(n, n5, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex();
                        worldRenderer.pos(n4, n5, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex();
                        worldRenderer.pos(n4, n3, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex();
                        tessellator.draw();
                    }
                    boolean bl4 = c03906_afb.awI();
                    fontRenderer.rendering3D = true;
                    GlStateManager.enableTexture2D();
                    boolean bl5 = bl2 = ((Entity)t).getUniqueID().equals(C03906_afb.awV()) && c03906_afb.awK().isEnabled();
                    if (!bl2 || !C06405_m.a(string, -n2, 0, bl4, c03906_afb.awK().brd(), 0x20FFFFFF, true)) {
                        int n6 = 0x20FFFFFF;
                        if (bl2) {
                            n6 = c03906_afb.awK().brd() & 0xFFFFFF | 0x20000000;
                        }
                        if (bl3) {
                            boolean bl6 = C07056_h.cCy;
                            try {
                                C07056_h.cCy = true;
                                fontRenderer.drawString(string, -n2, 0.0f, n6, bl4);
                            }
                            finally {
                                C07056_h.cCy = bl6;
                            }
                        } else {
                            fontRenderer.drawString(string, -n2, 0.0f, n6, bl4);
                        }
                    }
                    fontRenderer.rendering3D = false;
                    GlStateManager.enableLighting();
                    GlStateManager.disableBlend();
                    GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                    GlStateManager.popMatrix();
                } else {
                    this.renderOffsetLivingLabel(t, d2, d3 - (((EntityLivingBase)t).isChild() ? (double)(((EntityLivingBase)t).height * f2 / 2.0f) : 0.0), d4, string, 0.02666667f, d5);
                }
                GlStateManager.alphaFunc(516, 0.1f);
            }
        }
    }

    @Override
    protected boolean canRenderName(T t) {
        EntityPlayerSP entityPlayerSP = Minecraft.getMinecraft().thePlayer;
        if (t instanceof EntityPlayer && t != entityPlayerSP) {
            Team team = ((EntityLivingBase)t).getTeam();
            Team team2 = entityPlayerSP.getTeam();
            if (team != null) {
                Team.EnumVisible enumVisible = team.getNameTagVisibility();
                switch (enumVisible) {
                    case ALWAYS: {
                        return true;
                    }
                    case NEVER: {
                        return false;
                    }
                    case HIDE_FOR_OTHER_TEAMS: {
                        return team2 == null || team.isSameTeam(team2);
                    }
                    case HIDE_FOR_OWN_TEAM: {
                        return team2 == null || !team.isSameTeam(team2);
                    }
                }
                return true;
            }
        }
        return !C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags().o(((EntityLivingBase)t).getBadlionEntity()) && t != this.renderManager.livingPlayer && !((Entity)t).isInvisibleToPlayer(entityPlayerSP) && ((EntityLivingBase)t).riddenByEntity == null;
    }

    public void setRenderOutlines(boolean bl) {
        this.renderOutlines = bl;
    }

    public List<LayerRenderer<T>> getLayerRenderers() {
        return this.layerRenderers;
    }

    public void superSuperRender(T t, double d2, double d3, double d4, float f2, float f3) {
        if (!this.renderOutlines) {
            super.doRender(t, d2, d3, d4, f2, f3);
        }
    }

    @Override
    protected /* synthetic */ boolean canRenderName(Entity entity) {
        return this.canRenderName((T)((EntityLivingBase)entity));
    }

    @Override
    public /* synthetic */ void renderName(Entity entity, double d2, double d3, double d4) {
        this.renderName((T)((EntityLivingBase)entity), d2, d3, d4);
    }

    static {
        int[] nArray = textureBrightness.getTextureData();
        for (int i = 0; i < 256; ++i) {
            nArray[i] = -1;
        }
        textureBrightness.updateDynamicTexture();
    }
}

