/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.minecraft.client.gui;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import net.badlion.a.C01297_A;
import net.badlion.a.C01615_G;
import net.badlion.a.C01980_Mu;
import net.badlion.a.C02021_Ni;
import net.badlion.a.C02024_Nl;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02573_YD;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C03637_aaX;
import net.badlion.a.C03919_afo;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04567_as;
import net.badlion.a.C04573_asF;
import net.badlion.a.C04831_awz;
import net.badlion.a.C04839_axG;
import net.badlion.a.C05125_db;
import net.badlion.a.C05208_fE;
import net.badlion.a.C06227_yQ;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.C06405_m;
import net.badlion.clientcommon.mods.render.BedwarsTweaks;
import net.badlion.clientcommon.mods.render.C06665_aq;
import net.badlion.clientcommon.mods.render.C06804_f;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06930_aP;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07056_h;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.gui.GuiOverlayDebug;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.client.gui.GuiSpectator;
import net.minecraft.client.gui.GuiStreamIndicator;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.FoodStats;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StringUtils;
import net.minecraft.world.border.WorldBorder;
import org.apache.commons.lang3.mutable.MutableInt;

public class GuiIngame
extends Gui {
    private static final ResourceLocation vignetteTexPath = new ResourceLocation("textures/misc/vignette.png");
    private static final ResourceLocation widgetsTexPath = new ResourceLocation("textures/gui/widgets.png");
    private static final ResourceLocation pumpkinBlurTexPath = new ResourceLocation("textures/misc/pumpkinblur.png");
    private final Random rand = new Random();
    private final Minecraft mc;
    private final RenderItem itemRenderer;
    private final GuiNewChat persistantChatGUI;
    private final GuiStreamIndicator streamIndicator;
    private int updateCounter;
    private String recordPlaying = "";
    private int recordPlayingUpFor;
    private boolean recordIsPlaying;
    public float prevVignetteBrightness = 1.0f;
    public int remainingHighlightTicks;
    private ItemStack highlightingItemStack;
    private final GuiOverlayDebug overlayDebug;
    private final GuiSpectator spectatorGui;
    private final GuiPlayerTabOverlay overlayPlayerList;
    private int titlesTimer;
    private String displayedTitle = "";
    private String displayedSubTitle = "";
    private int titleFadeIn;
    private int titleDisplayTime;
    private int titleFadeOut;
    private int playerHealth = 0;
    private int lastPlayerHealth = 0;
    private long lastSystemTime = 0L;
    private long healthUpdateCounter = 0L;
    private MutableInt expBar1 = new MutableInt(-1);
    private MutableInt expBar2 = new MutableInt(-1);
    private MutableInt expBar3 = new MutableInt(-1);
    private MutableInt expBar4 = new MutableInt(-1);
    private MutableInt expBar5 = new MutableInt(-1);
    private MutableInt itemStackName = new MutableInt(-1);
    private C02024_Nl hotbarFull = new C02024_Nl(new C03563_aQm(widgetsTexPath), "hotbar_full", true);
    private C02024_Nl hotbarSingle = new C02024_Nl(new C03563_aQm(widgetsTexPath), "hotbar_single", true);
    private Map<String, C02024_Nl> playerStatQuads = new HashMap<String, C02024_Nl>();
    private C02024_Nl expBarQuad1 = new C02024_Nl(new C03563_aQm(icons), "exp_bar_1", true);
    private C02024_Nl expBarQuad2 = new C02024_Nl(new C03563_aQm(icons), "exp_bar_2", true);
    private C02024_Nl horseBar1 = new C02024_Nl(new C03563_aQm(icons), "horse_bar_1", true);
    private C02024_Nl horseBar2 = new C02024_Nl(new C03563_aQm(icons), "horse_bar_2", true);

    public GuiIngame(Minecraft minecraft) {
        this.mc = minecraft;
        this.itemRenderer = minecraft.getRenderItem();
        this.overlayDebug = new GuiOverlayDebug(minecraft);
        this.spectatorGui = new GuiSpectator(minecraft);
        this.persistantChatGUI = new GuiNewChat(minecraft);
        this.streamIndicator = new GuiStreamIndicator(minecraft);
        this.overlayPlayerList = new GuiPlayerTabOverlay(minecraft, this);
        this.setDefaultTitlesTimes();
    }

    public void setDefaultTitlesTimes() {
        this.titleFadeIn = 10;
        this.titleDisplayTime = 70;
        this.titleFadeOut = 20;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void renderGameOverlay(float f2) {
        int n;
        int n2;
        float f3;
        if (C06405_m.GuiIngameRenderGameOverlayPre(f2)) {
            return;
        }
        ScaledResolution scaledResolution = new ScaledResolution(this.mc);
        int n3 = scaledResolution.getScaledWidth();
        int n4 = scaledResolution.getScaledHeight();
        this.mc.entityRenderer.setupOverlayRendering();
        C05125_db.getInstance().getWrapper().getActiveModProfile().passEvent(new C05208_fE());
        GlStateManager.enableBlend();
        if (Minecraft.isFancyGraphicsEnabled()) {
            this.renderVignette(this.mc.thePlayer.getBrightness(f2), scaledResolution);
        } else {
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        }
        ItemStack itemStack = this.mc.thePlayer.inventory.armorItemInSlot(3);
        if (this.mc.gameSettings.thirdPersonView == 0 && itemStack != null && itemStack.getItem() == Item.getItemFromBlock(Blocks.pumpkin)) {
            this.renderPumpkinOverlay(scaledResolution);
        }
        if (!this.mc.thePlayer.isPotionActive(Potion.confusion) && (f3 = this.mc.thePlayer.prevTimeInPortal + (this.mc.thePlayer.timeInPortal - this.mc.thePlayer.prevTimeInPortal) * f2) > 0.0f) {
            this.renderPortal(f3, scaledResolution);
        }
        C05125_db.jo.a(C02021_Ni.N02865_b.GUI_INGAME_OVERLAY);
        C04567_as c04567_as = C04567_as.eF;
        if (c04567_as.NY()) {
            if (this.mc.playerController.isSpectator()) {
                this.spectatorGui.renderTooltip(scaledResolution, f2);
            } else {
                this.renderTooltip(scaledResolution, f2);
            }
        }
        c04567_as.endSection();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        this.mc.getTextureManager().bindTexture(icons);
        GlStateManager.enableBlend();
        if (this.showCrosshair()) {
            GlStateManager.tryBlendFuncSeparate(775, 769, 1, 0);
            GlStateManager.enableAlpha();
            C06665_aq.renderDefaultCrosshair(n3, n4);
        }
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        this.mc.mcProfiler.startSection("bossHealth");
        this.renderBossHealth();
        this.mc.mcProfiler.endSection();
        if (this.mc.playerController.shouldDrawHUD()) {
            this.renderPlayerStats(scaledResolution);
        }
        GlStateManager.disableBlend();
        if (this.mc.thePlayer.getSleepTimer() > 0) {
            this.mc.mcProfiler.startSection("sleep");
            GlStateManager.disableDepth();
            GlStateManager.disableAlpha();
            n2 = this.mc.thePlayer.getSleepTimer();
            float f4 = (float)n2 / 100.0f;
            if (f4 > 1.0f) {
                f4 = 1.0f - (float)(n2 - 100) / 10.0f;
            }
            int n5 = (int)(220.0f * f4) << 24 | 0x101020;
            GuiIngame.drawRect(0, 0, n3, n4, n5);
            GlStateManager.enableAlpha();
            GlStateManager.enableDepth();
            this.mc.mcProfiler.endSection();
        }
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        n2 = n3 / 2 - 91;
        boolean bl = C07056_h.cCy;
        C07056_h.cCy = C05125_db.jn.bBZ();
        try {
            if (this.mc.thePlayer.isRidingHorse()) {
                this.renderHorseJumpBar(scaledResolution, n2);
            } else if (this.mc.playerController.gameIsSurvivalOrAdventure()) {
                this.renderExpBar(scaledResolution, n2);
            }
            if (this.mc.gameSettings.heldItemTooltips && !this.mc.playerController.isSpectator()) {
                this.renderSelectedItem(scaledResolution);
            } else if (this.mc.thePlayer.isSpectator()) {
                this.spectatorGui.renderSelectedItem(scaledResolution);
            }
        }
        finally {
            C07056_h.cCy = bl;
        }
        if (this.mc.isDemo()) {
            this.renderDemo(scaledResolution);
        }
        if (this.mc.gameSettings.showDebugInfo) {
            this.overlayDebug.renderDebugInfo(scaledResolution);
        }
        if (this.recordPlayingUpFor > 0) {
            this.mc.mcProfiler.startSection("overlayMessage");
            float f5 = (float)this.recordPlayingUpFor - f2;
            int n6 = (int)(f5 * 255.0f / 20.0f);
            if (n6 > 255) {
                n6 = 255;
            }
            if (n6 > 8) {
                GlStateManager.pushMatrix();
                GlStateManager.translate(n3 / 2, n4 - 68, 0.0f);
                GlStateManager.enableBlend();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                n = 0xFFFFFF;
                if (this.recordIsPlaying) {
                    n = MathHelper.hsvToRGB(f5 / 50.0f, 0.7f, 0.6f) & 0xFFFFFF;
                }
                this.getFontRenderer().drawString(this.recordPlaying, -this.getFontRenderer().getStringWidth(this.recordPlaying) / 2, -4, n + (n6 << 24 & 0xFF000000));
                GlStateManager.disableBlend();
                GlStateManager.popMatrix();
            }
            this.mc.mcProfiler.endSection();
        }
        C06804_f c06804_f = C05125_db.getInstance().getWrapper().getActiveModProfile().getAnimations();
        BedwarsTweaks bedwarsTweaks = C05125_db.getInstance().getWrapper().getActiveModProfile().getBedwarsUI();
        n = bedwarsTweaks.isMovableTitles();
        if (!c06804_f.isEnabled() || c06804_f.bcV().isFalse()) {
            if (this.titlesTimer > 0) {
                this.mc.mcProfiler.startSection("titleAndSubtitle");
                float f6 = (float)this.titlesTimer - f2;
                int n7 = 255;
                if (this.titlesTimer > this.titleFadeOut + this.titleDisplayTime) {
                    float f7 = (float)(this.titleFadeIn + this.titleDisplayTime + this.titleFadeOut) - f6;
                    n7 = (int)(f7 * 255.0f / (float)this.titleFadeIn);
                }
                if (this.titlesTimer <= this.titleFadeOut) {
                    n7 = (int)(f6 * 255.0f / (float)this.titleFadeOut);
                }
                if ((n7 = MathHelper.clamp_int(n7, 0, 255)) > 8) {
                    if (c06804_f.isMovableTitles() || n != 0) {
                        if (n != 0) {
                            bedwarsTweaks.setTitle(C04839_axG.TITLE_TRAP, this.displayedTitle, n7);
                            bedwarsTweaks.setTitle(C04839_axG.SUBTITLE_TRAP, this.displayedSubTitle, n7);
                        } else {
                            c06804_f.setTitle(C04839_axG.TITLE, this.displayedTitle, n7);
                            c06804_f.setTitle(C04839_axG.SUBTITLE, this.displayedSubTitle, n7);
                        }
                    } else {
                        GlStateManager.pushMatrix();
                        GlStateManager.translate(n3 / 2, n4 / 2, 0.0f);
                        GlStateManager.enableBlend();
                        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                        GlStateManager.pushMatrix();
                        GlStateManager.scale(4.0f, 4.0f, 4.0f);
                        int n8 = n7 << 24 & 0xFF000000;
                        this.getFontRenderer().drawString(this.displayedTitle, -this.getFontRenderer().getStringWidth(this.displayedTitle) / 2, -10.0f, 0xFFFFFF | n8, true);
                        GlStateManager.popMatrix();
                        GlStateManager.pushMatrix();
                        GlStateManager.scale(2.0f, 2.0f, 2.0f);
                        this.getFontRenderer().drawString(this.displayedSubTitle, -this.getFontRenderer().getStringWidth(this.displayedSubTitle) / 2, 5.0f, 0xFFFFFF | n8, true);
                        GlStateManager.popMatrix();
                        GlStateManager.disableBlend();
                        GlStateManager.popMatrix();
                    }
                } else if (n != 0) {
                    bedwarsTweaks.clearTitle(C04839_axG.TITLE_TRAP);
                    bedwarsTweaks.clearTitle(C04839_axG.SUBTITLE_TRAP);
                } else {
                    c06804_f.clearTitle(C04839_axG.TITLE);
                    c06804_f.clearTitle(C04839_axG.SUBTITLE);
                }
                this.mc.mcProfiler.endSection();
            } else if (n != 0) {
                bedwarsTweaks.clearTitle(C04839_axG.TITLE_TRAP);
                bedwarsTweaks.clearTitle(C04839_axG.SUBTITLE_TRAP);
            } else {
                c06804_f.clearTitle(C04839_axG.TITLE);
                c06804_f.clearTitle(C04839_axG.SUBTITLE);
            }
        }
        Scoreboard scoreboard = this.mc.theWorld.getScoreboard();
        C05125_db.getInstance().getWrapper().getActiveModProfile().getScoreboard().bfP();
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.disableAlpha();
        C06920_aF.glPushMatrix();
        C06920_aF.glTranslatef(0.0f, (float)n4 - 48.0f, 0.0f);
        bl = C07056_h.cCy;
        C07056_h.cCy = C05125_db.jn.Mm();
        boolean bl2 = C05125_db.minecraft.UP().acf();
        try {
            this.mc.mcProfiler.startSection("chat");
            C05125_db.minecraft.UP().dF(C05125_db.getInstance().getWrapper().getActiveModProfile().getChat().arL());
            this.persistantChatGUI.drawChat(this.updateCounter);
            this.mc.mcProfiler.endSection();
            C06920_aF.glPopMatrix();
        }
        finally {
            C07056_h.cCy = bl;
            C05125_db.minecraft.UP().dF(bl2);
        }
        this.mc.guiAchievement.updateAchievementWindow();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.disableLighting();
        C02573_YD.callRenderGame();
        GlStateManager.enableAlpha();
        try {
            bl2 = C05125_db.minecraft.UP().acf();
            bl = C07056_h.cCy;
            C07056_h.cCy = C05125_db.jn.Mm();
            ScoreObjective scoreObjective = scoreboard.getObjectiveInDisplaySlot(0);
            C02565_Xw.N03455_a n03455_a = C05125_db.jG.dL(this.mc.gameSettings.keyBindPlayerList.getKeyCode());
            if (!C05125_db.jG.k(n03455_a) || this.mc.isIntegratedServerRunning() && this.mc.thePlayer.sendQueue.getPlayerInfoMap().size() <= 1 && scoreObjective == null) {
                this.overlayPlayerList.updatePlayerList(false);
            } else if (!C06227_yQ.Ai() && Minecraft.getMinecraft().currentScreen == null) {
                C05125_db.minecraft.UP().dF(C05125_db.getInstance().getWrapper().getActiveModProfile().getPlayerList().arL());
                C06920_aF.glPushMatrix();
                C06920_aF.glTranslatef(0.0f, 0.0f, 1000.0f);
                this.overlayPlayerList.updatePlayerList(true);
                this.overlayPlayerList.renderPlayerlist(n3, scoreboard, scoreObjective);
                C06920_aF.glPopMatrix();
            }
        }
        finally {
            C07056_h.cCy = bl;
            C05125_db.minecraft.UP().dF(bl2);
        }
        C05125_db.jn.b(C07004_bk.N08588_b.POST_HUD);
        C06405_m.GuiIngameRenderGameOverlayPost(f2);
    }

    protected void renderTooltip(ScaledResolution scaledResolution, float f2) {
        Object object;
        boolean bl = C03637_aaX.a(C03637_aaX.N04710_c.HOTBAR);
        if (bl) {
            object = Wrapper.getInstance().getActiveModProfile().getGuiMod();
            scaledResolution = new C01297_A(((C03637_aaX)object).aqg(), ((C03637_aaX)object).aqf());
        }
        if (this.mc.getRenderViewEntity() instanceof EntityPlayer) {
            int n;
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            object = (EntityPlayer)this.mc.getRenderViewEntity();
            int n2 = n = scaledResolution.getScaledWidth() / 2;
            int n3 = scaledResolution.getScaledHeight();
            Object object2 = object;
            float f3 = this.zLevel;
            if (!C01980_Mu.awC.isEnabled() && C05125_db.jo.Mm()) {
                C05125_db.jo.a(this.hotbarFull, n2 - 91, n3 - 22, -90, 182, 22, 0, 0, 256, 256);
                C05125_db.jo.a(this.hotbarSingle, n2 - 91 - 1 + ((EntityPlayer)object2).inventory.currentItem * 20, n3 - 22 - 1, -90, 24, 22, 0, 22, 256, 256);
            } else {
                this.mc.getTextureManager().bindTexture(widgetsTexPath);
                this.zLevel = -90.0f;
                this.drawTexturedModalRect(n2 - 91, n3 - 22, 0, 0, 182, 22);
                this.drawTexturedModalRect(n2 - 91 - 1 + ((EntityPlayer)object2).inventory.currentItem * 20, n3 - 22 - 1, 0, 22, 24, 22);
                this.zLevel = f3;
            }
            GlStateManager.enableRescaleNormal();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            RenderHelper.enableGUIStandardItemLighting();
            for (int i = 0; i < 9; ++i) {
                int n4 = scaledResolution.getScaledWidth() / 2 - 90 + i * 20 + 2;
                int n5 = scaledResolution.getScaledHeight() - 16 - 3;
                this.renderHotbarItem(i, n4, n5, f2, (EntityPlayer)object);
            }
            RenderHelper.disableStandardItemLighting();
            GlStateManager.disableRescaleNormal();
            GlStateManager.disableBlend();
        }
        C03637_aaX.eG(bl);
    }

    public void renderHorseJumpBar(ScaledResolution scaledResolution, int n) {
        boolean bl = C03637_aaX.a(C03637_aaX.N04710_c.HOTBAR);
        if (bl) {
            C03637_aaX c03637_aaX = Wrapper.getInstance().getActiveModProfile().getGuiMod();
            scaledResolution = new C01297_A(c03637_aaX.aqg(), c03637_aaX.aqf());
            n = scaledResolution.getScaledWidth() / 2 - 91;
        }
        this.mc.mcProfiler.startSection("jumpBar");
        this.mc.getTextureManager().bindTexture(Gui.icons);
        float f2 = this.mc.thePlayer.getHorseJumpPower();
        int n2 = 182;
        int n3 = (int)(f2 * (float)(n2 + 1));
        int n4 = scaledResolution.getScaledHeight() - 32 + 3;
        int n5 = n;
        int n6 = n4;
        int n7 = n3;
        if (C05125_db.jo.Mm()) {
            C05125_db.jo.a(this.horseBar1, n5, n6, 0, 182, 5, 0, 84, 256, 256);
        } else {
            this.drawTexturedModalRect(n5, n6, 0, 84, 182, 5);
        }
        if (n7 > 0) {
            if (C05125_db.jo.Mm()) {
                C05125_db.jo.a(this.horseBar2, n5, n6, 0, n7, 5, 0, 89, 256, 256);
            } else {
                this.drawTexturedModalRect(n5, n6, 0, 89, n7, 5);
            }
        }
        this.mc.mcProfiler.endSection();
        C03637_aaX.eG(bl);
    }

    public void renderExpBar(ScaledResolution scaledResolution, int n) {
        int n2;
        int n3;
        int n4;
        int n5;
        if (!C04083_ait.bhf.shouldRenderExperienceBar()) {
            return;
        }
        boolean bl = C03637_aaX.a(C03637_aaX.N04710_c.HOTBAR);
        if (bl) {
            C03637_aaX c03637_aaX = Wrapper.getInstance().getActiveModProfile().getGuiMod();
            scaledResolution = new C01297_A(c03637_aaX.aqg(), c03637_aaX.aqf());
            n = scaledResolution.getScaledWidth() / 2 - 91;
        }
        this.mc.mcProfiler.startSection("expBar");
        this.mc.getTextureManager().bindTexture(Gui.icons);
        int n6 = this.mc.thePlayer.xpBarCap();
        if (n6 > 0) {
            n5 = 182;
            int n7 = (int)(this.mc.thePlayer.experience * (float)(n5 + 1));
            n4 = scaledResolution.getScaledHeight() - 32 + 3;
            n3 = n;
            n2 = n4;
            int n8 = n7;
            if (C05125_db.jo.Mm()) {
                C05125_db.jo.a(this.expBarQuad1, n3, n2, 0, 182, 5, 0, 64, 256, 256);
            } else {
                this.drawTexturedModalRect(n3, n2, 0, 64, 182, 5);
            }
            if (n8 > 0) {
                if (C05125_db.jo.Mm()) {
                    C05125_db.jo.a(this.expBarQuad2, n3, n2, 0, n8, 5, 0, 69, 256, 256);
                } else {
                    this.drawTexturedModalRect(n3, n2, 0, 69, n8, 5);
                }
            }
        }
        this.mc.mcProfiler.endSection();
        if (this.mc.thePlayer.experienceLevel > 0) {
            this.mc.mcProfiler.startSection("expLevel");
            n5 = 8453920;
            String string = "" + this.mc.thePlayer.experienceLevel;
            n4 = (scaledResolution.getScaledWidth() - this.getFontRenderer().getStringWidth(string)) / 2;
            n3 = scaledResolution.getScaledHeight() - 31 - 4;
            n2 = 0;
            if (C05125_db.jn.bBZ()) {
                C05125_db.jn.a(this.expBar1, string, n4 + 1, n3, 0, false);
                C05125_db.jn.a(this.expBar2, string, n4 - 1, n3, 0, false);
                C05125_db.jn.a(this.expBar3, string, n4, n3 + 1, 0, false);
                C05125_db.jn.a(this.expBar4, string, n4, n3 - 1, 0, false);
                C05125_db.jn.a(this.expBar5, string, n4, n3, n5, false);
            } else {
                this.getFontRenderer().drawString(string, n4 + 1, n3, 0);
                this.getFontRenderer().drawString(string, n4 - 1, n3, 0);
                this.getFontRenderer().drawString(string, n4, n3 + 1, 0);
                this.getFontRenderer().drawString(string, n4, n3 - 1, 0);
                this.getFontRenderer().drawString(string, n4, n3, n5);
            }
            this.mc.mcProfiler.endSection();
        }
        C03637_aaX.eG(bl);
    }

    public void renderSelectedItem(ScaledResolution scaledResolution) {
        Object object;
        boolean bl = C03637_aaX.a(C03637_aaX.N04710_c.HOTBAR);
        if (bl) {
            object = Wrapper.getInstance().getActiveModProfile().getGuiMod();
            scaledResolution = new C01297_A(((C03637_aaX)object).aqg(), ((C03637_aaX)object).aqf());
        }
        this.mc.mcProfiler.startSection("selectedItemName");
        if (this.remainingHighlightTicks > 0 && this.highlightingItemStack != null) {
            int n;
            object = this.highlightingItemStack.getDisplayName();
            if (this.highlightingItemStack.hasDisplayName()) {
                object = (Object)((Object)EnumChatFormatting.ITALIC) + (String)object;
            }
            int n2 = (scaledResolution.getScaledWidth() - this.getFontRenderer().getStringWidth((String)object)) / 2;
            int n3 = scaledResolution.getScaledHeight() - 59;
            if (!this.mc.playerController.shouldDrawHUD()) {
                n3 += 14;
            }
            if ((n = (int)((float)this.remainingHighlightTicks * 256.0f / 10.0f)) > 255) {
                n = 255;
            }
            if (n > 0) {
                if (C05125_db.jn.bBZ() && this.remainingHighlightTicks > 10) {
                    C05125_db.jn.a(this.itemStackName, (String)object, n2, n3, 0xFFFFFF + (n << 24), true);
                } else {
                    GlStateManager.pushMatrix();
                    GlStateManager.enableBlend();
                    GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                    this.getFontRenderer().drawStringWithShadow((String)object, n2, n3, 0xFFFFFF + (n << 24));
                    GlStateManager.disableBlend();
                    GlStateManager.popMatrix();
                }
            }
        }
        this.mc.mcProfiler.endSection();
        C03637_aaX.eG(bl);
    }

    public void renderDemo(ScaledResolution scaledResolution) {
        this.mc.mcProfiler.startSection("demo");
        String string = "";
        string = this.mc.theWorld.getTotalWorldTime() >= 120500L ? I18n.format("demo.demoExpired", new Object[0]) : I18n.format("demo.remainingTime", StringUtils.ticksToElapsedTime((int)(120500L - this.mc.theWorld.getTotalWorldTime())));
        int n = this.getFontRenderer().getStringWidth(string);
        this.getFontRenderer().drawStringWithShadow(string, scaledResolution.getScaledWidth() - n - 10, 5.0f, 0xFFFFFF);
        this.mc.mcProfiler.endSection();
    }

    protected boolean showCrosshair() {
        if (this.mc.gameSettings.showDebugInfo && !this.mc.thePlayer.hasReducedDebug() && !this.mc.gameSettings.reducedDebugInfo) {
            return false;
        }
        if (this.mc.playerController.isSpectator()) {
            BlockPos blockPos;
            if (this.mc.pointedEntity != null) {
                return true;
            }
            return this.mc.objectMouseOver != null && this.mc.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK && this.mc.theWorld.getTileEntity(blockPos = this.mc.objectMouseOver.getBlockPos()) instanceof IInventory;
        }
        return true;
    }

    public void renderStreamIndicator(ScaledResolution scaledResolution) {
        this.streamIndicator.render(scaledResolution.getScaledWidth() - 10, 10);
    }

    private void renderScoreboard(ScoreObjective scoreObjective, ScaledResolution scaledResolution) {
        C05125_db.getInstance().getWrapper().getActiveModProfile().getScoreboard().bfP();
    }

    private void renderPlayerStats(ScaledResolution scaledResolution) {
        Object object;
        boolean bl = C03637_aaX.a(C03637_aaX.N04710_c.HOTBAR);
        if (bl) {
            object = Wrapper.getInstance().getActiveModProfile().getGuiMod();
            scaledResolution = new C01297_A(((C03637_aaX)object).aqg(), ((C03637_aaX)object).aqf());
        }
        if (this.mc.getRenderViewEntity() instanceof EntityPlayer) {
            Entity entity;
            Object object2;
            int n;
            int n2;
            int n3;
            int n4;
            int n5;
            int n6;
            int n7;
            int n8;
            int n9;
            int n10;
            int n11;
            int n12;
            int n13;
            boolean bl2;
            object = (EntityPlayer)this.mc.getRenderViewEntity();
            int n14 = MathHelper.ceiling_float_int(((EntityLivingBase)object).getHealth());
            boolean bl3 = bl2 = this.healthUpdateCounter > (long)this.updateCounter && (this.healthUpdateCounter - (long)this.updateCounter) / 3L % 2L == 1L;
            if (C01615_G.hasLegacyHeartAnimation() && n14 >= this.lastPlayerHealth) {
                bl2 = false;
            }
            if (n14 < this.playerHealth && ((EntityPlayer)object).hurtResistantTime > 0) {
                this.lastSystemTime = Minecraft.getSystemTime();
                this.healthUpdateCounter = this.updateCounter + 20;
            } else if (n14 > this.playerHealth && ((EntityPlayer)object).hurtResistantTime > 0) {
                this.lastSystemTime = Minecraft.getSystemTime();
                this.healthUpdateCounter = this.updateCounter + 10;
            }
            if (Minecraft.getSystemTime() - this.lastSystemTime > 1000L) {
                this.playerHealth = n14;
                this.lastPlayerHealth = n14;
                this.lastSystemTime = Minecraft.getSystemTime();
            }
            this.playerHealth = n14;
            int n15 = this.lastPlayerHealth;
            this.rand.setSeed(this.updateCounter * 312871);
            boolean bl4 = false;
            FoodStats foodStats = ((EntityPlayer)object).getFoodStats();
            int n16 = foodStats.getFoodLevel();
            int n17 = foodStats.getPrevFoodLevel();
            IAttributeInstance iAttributeInstance = ((EntityLivingBase)object).getEntityAttribute(SharedMonsterAttributes.maxHealth);
            int n18 = scaledResolution.getScaledWidth() / 2 - 91;
            int n19 = scaledResolution.getScaledWidth() / 2 + 91;
            int n20 = scaledResolution.getScaledHeight() - 39;
            float f2 = (float)iAttributeInstance.getAttributeValue();
            float f3 = ((EntityPlayer)object).getAbsorptionAmount();
            int n21 = MathHelper.ceiling_float_int((f2 + f3) / 2.0f / 10.0f);
            int n22 = Math.max(10 - (n21 - 2), 3);
            int n23 = n20 - (n21 - 1) * n22 - 10;
            float f4 = f3;
            int n24 = C04083_ait.bhf.shouldRenderFoodAndArmorBars() ? ((EntityPlayer)object).getTotalArmorValue() : 0;
            int n25 = -1;
            if (((EntityLivingBase)object).isPotionActive(Potion.regeneration)) {
                n25 = this.updateCounter % MathHelper.ceiling_float_int(f2 + 5.0f);
            }
            this.mc.mcProfiler.startSection("armor");
            for (int i = 0; i < 10; ++i) {
                C02024_Nl c02024_Nl;
                String string;
                if (n24 <= 0) continue;
                n13 = n18 + i * 8;
                n12 = i;
                n11 = n13;
                n10 = n23;
                n9 = n24;
                if (n12 * 2 + 1 < n9) {
                    if (C05125_db.jo.Mm()) {
                        string = "armor-" + n12 + "-0";
                        c02024_Nl = this.playerStatQuads.get(string);
                        if (c02024_Nl == null) {
                            c02024_Nl = new C02024_Nl(new C03563_aQm(icons), string, true);
                            this.playerStatQuads.put(string, c02024_Nl);
                        }
                        C05125_db.jo.a(c02024_Nl, n11, n10, 0, 9, 9, 34, 9, 256, 256);
                    } else {
                        this.drawTexturedModalRect(n11, n10, 34, 9, 9, 9);
                    }
                }
                if (n12 * 2 + 1 == n9) {
                    if (C05125_db.jo.Mm()) {
                        string = "armor-" + n12 + "-1";
                        c02024_Nl = this.playerStatQuads.get(string);
                        if (c02024_Nl == null) {
                            c02024_Nl = new C02024_Nl(new C03563_aQm(icons), string, true);
                            this.playerStatQuads.put(string, c02024_Nl);
                        }
                        C05125_db.jo.a(c02024_Nl, n11, n10, 0, 9, 9, 25, 9, 256, 256);
                    } else {
                        this.drawTexturedModalRect(n11, n10, 25, 9, 9, 9);
                    }
                }
                if (n12 * 2 + 1 <= n9) continue;
                if (C05125_db.jo.Mm()) {
                    string = "armor-" + n12 + "-2";
                    c02024_Nl = this.playerStatQuads.get(string);
                    if (c02024_Nl == null) {
                        c02024_Nl = new C02024_Nl(new C03563_aQm(icons), string, true);
                        this.playerStatQuads.put(string, c02024_Nl);
                    }
                    C05125_db.jo.a(c02024_Nl, n11, n10, 0, 9, 9, 16, 9, 256, 256);
                    continue;
                }
                this.drawTexturedModalRect(n11, n10, 16, 9, 9, 9);
            }
            this.mc.mcProfiler.endStartSection("health");
            if (C04083_ait.bhf.shouldRenderHealthBar()) {
                float f5 = f3;
                for (n13 = MathHelper.ceiling_float_int((f2 + f5) / 2.0f) - 1; n13 >= 0; --n13) {
                    String string;
                    n12 = 16;
                    if (((EntityLivingBase)object).isPotionActive(Potion.poison)) {
                        n12 += 36;
                    } else if (((EntityLivingBase)object).isPotionActive(Potion.wither)) {
                        n12 += 72;
                    }
                    n11 = 0;
                    if (bl2) {
                        n11 = 1;
                    }
                    n10 = MathHelper.ceiling_float_int((float)(n13 + 1) / 10.0f) - 1;
                    n9 = n18 + n13 % 10 * 8;
                    int n26 = n20 - n10 * n22;
                    if (n14 <= 4) {
                        n26 += this.rand.nextInt(2);
                    }
                    if (n13 == n25) {
                        n26 -= 2;
                    }
                    int n27 = 0;
                    if (((EntityPlayer)object).worldObj.getWorldInfo().isHardcoreModeEnabled()) {
                        n27 = 5;
                    }
                    n8 = n13;
                    n7 = n9;
                    n6 = n26;
                    n5 = n12;
                    n4 = n11;
                    n3 = n27;
                    n2 = n15;
                    n = n14;
                    float f6 = f3;
                    if (C05125_db.jo.Mm()) {
                        string = "health-" + n8 + "-0";
                        object2 = this.playerStatQuads.get(string);
                        if (object2 == null) {
                            object2 = new C02024_Nl(new C03563_aQm(icons), string, true);
                            this.playerStatQuads.put(string, (C02024_Nl)object2);
                        }
                        C05125_db.jo.a((C02024_Nl)object2, n7, n6, 0, 9, 9, 16 + n4 * 9, 9 * n3, 256, 256);
                    } else {
                        this.drawTexturedModalRect(n7, n6, 16 + n4 * 9, 9 * n3, 9, 9);
                    }
                    if (bl2) {
                        if (C05125_db.jo.Mm()) {
                            string = "health-" + n8 + "-1";
                            object2 = this.playerStatQuads.get(string);
                            if (object2 == null) {
                                object2 = new C02024_Nl(new C03563_aQm(icons), string, true);
                                this.playerStatQuads.put(string, (C02024_Nl)object2);
                            }
                            if (n8 * 2 + 1 < n2) {
                                C05125_db.jo.a((C02024_Nl)object2, n7, n6, 0, 9, 9, n5 + 54, 9 * n3, 256, 256);
                            }
                            if (n8 * 2 + 1 == n2) {
                                C05125_db.jo.a((C02024_Nl)object2, n7, n6, 0, 9, 9, n5 + 63, 9 * n3, 256, 256);
                            }
                        } else {
                            if (n8 * 2 + 1 < n2) {
                                this.drawTexturedModalRect(n7, n6, n5 + 54, 9 * n3, 9, 9);
                            }
                            if (n8 * 2 + 1 == n2) {
                                this.drawTexturedModalRect(n7, n6, n5 + 63, 9 * n3, 9, 9);
                            }
                        }
                    }
                    if (C05125_db.jo.Mm()) {
                        string = "health-" + n8 + "-2";
                        object2 = this.playerStatQuads.get(string);
                        if (object2 == null) {
                            object2 = new C02024_Nl(new C03563_aQm(icons), string, true);
                            this.playerStatQuads.put(string, (C02024_Nl)object2);
                        }
                        if (f5 > 0.0f) {
                            if (f5 == f6 && f6 % 2.0f == 1.0f) {
                                C05125_db.jo.a((C02024_Nl)object2, n7, n6, 0, 9, 9, n5 + 153, 9 * n3, 256, 256);
                            } else {
                                C05125_db.jo.a((C02024_Nl)object2, n7, n6, 0, 9, 9, n5 + 144, 9 * n3, 256, 256);
                            }
                            f5 -= 2.0f;
                            continue;
                        }
                        if (n8 * 2 + 1 < n) {
                            C05125_db.jo.a((C02024_Nl)object2, n7, n6, 0, 9, 9, n5 + 36, 9 * n3, 256, 256);
                        }
                        if (n8 * 2 + 1 != n) continue;
                        C05125_db.jo.a((C02024_Nl)object2, n7, n6, 0, 9, 9, n5 + 45, 9 * n3, 256, 256);
                        continue;
                    }
                    if (f5 > 0.0f) {
                        if (f5 == f6 && f6 % 2.0f == 1.0f) {
                            this.drawTexturedModalRect(n7, n6, n5 + 153, 9 * n3, 9, 9);
                        } else {
                            this.drawTexturedModalRect(n7, n6, n5 + 144, 9 * n3, 9, 9);
                        }
                        f5 -= 2.0f;
                        continue;
                    }
                    if (n8 * 2 + 1 < n) {
                        C06930_aP.b(n7, n6, n5 + 36, 9 * n3, 9, 9, (int)this.zLevel);
                    }
                    if (n8 * 2 + 1 != n) continue;
                    C06930_aP.b(n7, n6, n5 + 45, 9 * n3, 9, 9, (int)this.zLevel);
                }
            }
            if ((entity = ((EntityPlayer)object).ridingEntity) == null && C04083_ait.bhf.shouldRenderFoodAndArmorBars()) {
                this.mc.mcProfiler.endStartSection("food");
                for (n13 = 0; n13 < 10; ++n13) {
                    C02024_Nl c02024_Nl;
                    String string;
                    n12 = n20;
                    n11 = 16;
                    n10 = 0;
                    if (((EntityLivingBase)object).isPotionActive(Potion.hunger)) {
                        n11 += 36;
                        n10 = 13;
                    }
                    if (((EntityPlayer)object).getFoodStats().getSaturationLevel() <= 0.0f && this.updateCounter % (n16 * 3 + 1) == 0) {
                        n12 = n20 + (this.rand.nextInt(3) - 1);
                    }
                    if (bl4) {
                        n10 = 1;
                    }
                    n9 = n19 - n13 * 8 - 9;
                    int n28 = n13;
                    int n29 = n9;
                    n8 = n12;
                    n7 = n10;
                    n6 = n11;
                    n5 = n16;
                    float f7 = C05125_db.minecraft.UQ().Zf();
                    if (C05125_db.jo.Mm() && !C04831_awz.bkK().dC(f7)) {
                        string = "food-" + n28 + "-0";
                        c02024_Nl = this.playerStatQuads.get(string);
                        if (c02024_Nl == null) {
                            c02024_Nl = new C02024_Nl(new C03563_aQm(icons), string, true);
                            this.playerStatQuads.put(string, c02024_Nl);
                        }
                        C05125_db.jo.a(c02024_Nl, n29, n8, 0, 9, 9, 16 + n7 * 9, 27, 256, 256);
                    } else {
                        this.drawTexturedModalRect(n29, n8, 16 + n7 * 9, 27, 9, 9);
                    }
                    if (C04831_awz.bkK().dC(f7)) {
                        C04831_awz.bkK().a(n29, n8, 16 + n7 * 9, 27, 9, 9, this.zLevel, n28, f7);
                    }
                    if (C05125_db.jo.Mm() && !C04831_awz.bkK().dC(f7)) {
                        string = "food-" + n28 + "-2";
                        c02024_Nl = this.playerStatQuads.get(string);
                        if (c02024_Nl == null) {
                            c02024_Nl = new C02024_Nl(new C03563_aQm(icons), string, true);
                            this.playerStatQuads.put(string, c02024_Nl);
                        }
                        if (n28 * 2 + 1 < n5) {
                            C05125_db.jo.a(c02024_Nl, n29, n8, 0, 9, 9, n6 + 36, 27, 256, 256);
                        }
                        if (n28 * 2 + 1 != n5) continue;
                        C05125_db.jo.a(c02024_Nl, n29, n8, 0, 9, 9, n6 + 45, 27, 256, 256);
                        continue;
                    }
                    if (n28 * 2 + 1 < n5) {
                        this.drawTexturedModalRect(n29, n8, n6 + 36, 27, 9, 9);
                    }
                    if (n28 * 2 + 1 != n5) continue;
                    this.drawTexturedModalRect(n29, n8, n6 + 45, 27, 9, 9);
                }
            } else if (entity instanceof EntityLivingBase && C06405_m.shouldRenderMountHealth()) {
                this.mc.mcProfiler.endStartSection("mountHealth");
                EntityLivingBase entityLivingBase = (EntityLivingBase)entity;
                n12 = (int)Math.ceil(entityLivingBase.getHealth());
                float f8 = entityLivingBase.getMaxHealth();
                n10 = (int)(f8 + 0.5f) / 2;
                if (n10 > 30) {
                    n10 = 30;
                }
                n9 = n20;
                int n30 = 0;
                while (n10 > 0) {
                    int n31 = Math.min(n10, 10);
                    n10 -= n31;
                    for (n8 = 0; n8 < n31; ++n8) {
                        C02024_Nl c02024_Nl;
                        n7 = 52;
                        n6 = 0;
                        if (bl4) {
                            n6 = 1;
                        }
                        n4 = n5 = n19 - n8 * 8 - 9;
                        n3 = n9;
                        n2 = n6;
                        n = n8;
                        int n32 = n12;
                        int n33 = n30;
                        if (C05125_db.jo.Mm()) {
                            object2 = "mounthealth-" + n33 + "-" + n + "-0";
                            c02024_Nl = this.playerStatQuads.get(object2);
                            if (c02024_Nl == null) {
                                c02024_Nl = new C02024_Nl(new C03563_aQm(icons), (String)object2, true);
                                this.playerStatQuads.put((String)object2, c02024_Nl);
                            }
                            C05125_db.jo.a(c02024_Nl, n4, n3, 0, 9, 9, 52 + n2 * 9, 9, 256, 256);
                        } else {
                            this.drawTexturedModalRect(n4, n3, 52 + n2 * 9, 9, 9, 9);
                        }
                        if (C05125_db.jo.Mm()) {
                            object2 = "mounthealth-" + n33 + "-" + n + "-1";
                            c02024_Nl = this.playerStatQuads.get(object2);
                            if (c02024_Nl == null) {
                                c02024_Nl = new C02024_Nl(new C03563_aQm(icons), (String)object2, true);
                                this.playerStatQuads.put((String)object2, c02024_Nl);
                            }
                            if (n * 2 + 1 + n33 < n32) {
                                C05125_db.jo.a(c02024_Nl, n4, n3, 0, 9, 9, 88, 9, 256, 256);
                            }
                            if (n * 2 + 1 + n33 != n32) continue;
                            C05125_db.jo.a(c02024_Nl, n4, n3, 0, 9, 9, 97, 9, 256, 256);
                            continue;
                        }
                        if (n * 2 + 1 + n33 < n32) {
                            this.drawTexturedModalRect(n4, n3, 88, 9, 9, 9);
                        }
                        if (n * 2 + 1 + n33 != n32) continue;
                        this.drawTexturedModalRect(n4, n3, 97, 9, 9, 9);
                    }
                    n9 -= 10;
                    n30 += 20;
                }
            }
            this.mc.mcProfiler.endStartSection("air");
            if (((Entity)object).isInsideOfMaterial(Material.water)) {
                int n34 = this.mc.thePlayer.getAir();
                n12 = MathHelper.ceiling_double_int((double)(n34 - 2) * 10.0 / 300.0);
                int n35 = MathHelper.ceiling_double_int((double)n34 * 10.0 / 300.0) - n12;
                for (n10 = 0; n10 < n12 + n35; ++n10) {
                    n9 = n10;
                    int n36 = n19 - n10 * 8 - 9;
                    int n37 = n23;
                    n8 = n12;
                    if (C05125_db.jo.Mm()) {
                        String string = "air-" + n9 + "-0";
                        C02024_Nl c02024_Nl = this.playerStatQuads.get(string);
                        if (c02024_Nl == null) {
                            c02024_Nl = new C02024_Nl(new C03563_aQm(icons), string, true);
                            this.playerStatQuads.put(string, c02024_Nl);
                        }
                        if (n9 < n8) {
                            C05125_db.jo.a(c02024_Nl, n36, n37, 0, 9, 9, 16, 18, 256, 256);
                            continue;
                        }
                        C05125_db.jo.a(c02024_Nl, n36, n37, 0, 9, 9, 25, 18, 256, 256);
                        continue;
                    }
                    if (n9 < n8) {
                        this.drawTexturedModalRect(n36, n37, 16, 18, 9, 9);
                        continue;
                    }
                    this.drawTexturedModalRect(n36, n37, 25, 18, 9, 9);
                }
            }
            this.mc.mcProfiler.endSection();
        }
        C03637_aaX.eG(bl);
    }

    private void renderBossHealth() {
        Wrapper.bossBarRender(this);
    }

    private void renderPumpkinOverlay(ScaledResolution scaledResolution) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arc()) {
            return;
        }
        GlStateManager.disableDepth();
        GlStateManager.depthMask(false);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.disableAlpha();
        this.mc.getTextureManager().bindTexture(pumpkinBlurTexPath);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos(0.0, scaledResolution.getScaledHeight(), -90.0).tex(0.0, 1.0).endVertex();
        worldRenderer.pos(scaledResolution.getScaledWidth(), scaledResolution.getScaledHeight(), -90.0).tex(1.0, 1.0).endVertex();
        worldRenderer.pos(scaledResolution.getScaledWidth(), 0.0, -90.0).tex(1.0, 0.0).endVertex();
        worldRenderer.pos(0.0, 0.0, -90.0).tex(0.0, 0.0).endVertex();
        tessellator.draw();
        GlStateManager.depthMask(true);
        GlStateManager.enableDepth();
        GlStateManager.enableAlpha();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void renderVignette(float f2, ScaledResolution scaledResolution) {
        f2 = 1.0f - f2;
        f2 = MathHelper.clamp_float(f2, 0.0f, 1.0f);
        WorldBorder worldBorder = this.mc.theWorld.getWorldBorder();
        float f3 = (float)worldBorder.getClosestDistance(this.mc.thePlayer);
        double d2 = Math.min(worldBorder.getResizeSpeed() * (double)worldBorder.getWarningTime() * 1000.0, Math.abs(worldBorder.getTargetSize() - worldBorder.getDiameter()));
        double d3 = Math.max((double)worldBorder.getWarningDistance(), d2);
        f3 = (double)f3 < d3 ? 1.0f - (float)((double)f3 / d3) : 0.0f;
        this.prevVignetteBrightness = (float)((double)this.prevVignetteBrightness + (double)(f2 - this.prevVignetteBrightness) * 0.01);
        GlStateManager.disableDepth();
        GlStateManager.depthMask(false);
        GlStateManager.tryBlendFuncSeparate(0, 769, 1, 0);
        if (f3 > 0.0f) {
            GlStateManager.color(0.0f, f3, f3, 1.0f);
        } else {
            GlStateManager.color(this.prevVignetteBrightness, this.prevVignetteBrightness, this.prevVignetteBrightness, 1.0f);
        }
        if (C06405_m.KZ()) {
            GlStateManager.color(0.0f, 1.0f, 1.0f, 1.0f);
        }
        this.mc.getTextureManager().bindTexture(vignetteTexPath);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos(0.0, scaledResolution.getScaledHeight(), -90.0).tex(0.0, 1.0).endVertex();
        worldRenderer.pos(scaledResolution.getScaledWidth(), scaledResolution.getScaledHeight(), -90.0).tex(1.0, 1.0).endVertex();
        worldRenderer.pos(scaledResolution.getScaledWidth(), 0.0, -90.0).tex(1.0, 0.0).endVertex();
        worldRenderer.pos(0.0, 0.0, -90.0).tex(0.0, 0.0).endVertex();
        tessellator.draw();
        GlStateManager.depthMask(true);
        GlStateManager.enableDepth();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
    }

    private void renderPortal(float f2, ScaledResolution scaledResolution) {
        if (f2 < 1.0f) {
            f2 *= f2;
            f2 *= f2;
            f2 = f2 * 0.8f + 0.2f;
        }
        GlStateManager.disableAlpha();
        GlStateManager.disableDepth();
        GlStateManager.depthMask(false);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(1.0f, 1.0f, 1.0f, f2);
        this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
        TextureAtlasSprite textureAtlasSprite = this.mc.getBlockRendererDispatcher().getBlockModelShapes().getTexture(Blocks.portal.getDefaultState());
        float f3 = textureAtlasSprite.getMinU();
        float f4 = textureAtlasSprite.getMinV();
        float f5 = textureAtlasSprite.getMaxU();
        float f6 = textureAtlasSprite.getMaxV();
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos(0.0, scaledResolution.getScaledHeight(), -90.0).tex(f3, f6).endVertex();
        worldRenderer.pos(scaledResolution.getScaledWidth(), scaledResolution.getScaledHeight(), -90.0).tex(f5, f6).endVertex();
        worldRenderer.pos(scaledResolution.getScaledWidth(), 0.0, -90.0).tex(f5, f4).endVertex();
        worldRenderer.pos(0.0, 0.0, -90.0).tex(f3, f4).endVertex();
        tessellator.draw();
        GlStateManager.depthMask(true);
        GlStateManager.enableDepth();
        GlStateManager.enableAlpha();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void renderHotbarItem(int n, int n2, int n3, float f2, EntityPlayer entityPlayer) {
        ItemStack itemStack = entityPlayer.inventory.mainInventory[n];
        if (itemStack != null) {
            C04573_asF.b(n2, n3, itemStack.getBadlionItemStack());
            float f3 = (float)itemStack.animationsToGo - f2;
            if (f3 > 0.0f) {
                GlStateManager.pushMatrix();
                float f4 = 1.0f + f3 / 5.0f;
                GlStateManager.translate(n2 + 8, n3 + 12, 0.0f);
                GlStateManager.scale(1.0f / f4, (f4 + 1.0f) / 2.0f, 1.0f);
                GlStateManager.translate(-(n2 + 8), -(n3 + 12), 0.0f);
            }
            this.itemRenderer.renderItemAndEffectIntoGUI(itemStack, n2, n3);
            if (f3 > 0.0f) {
                GlStateManager.popMatrix();
            }
            this.itemRenderer.renderItemOverlays(this.mc.fontRendererObj, itemStack, n2, n3);
        }
    }

    public void updateTick() {
        if (this.recordPlayingUpFor > 0) {
            --this.recordPlayingUpFor;
        }
        if (this.titlesTimer > 0) {
            --this.titlesTimer;
            if (this.titlesTimer <= 0) {
                this.displayedTitle = "";
                this.displayedSubTitle = "";
            }
        }
        ++this.updateCounter;
        this.streamIndicator.updateStreamAlpha();
        if (this.mc.thePlayer != null) {
            ItemStack itemStack = this.mc.thePlayer.inventory.getCurrentItem();
            if (itemStack == null) {
                this.remainingHighlightTicks = 0;
            } else if (this.highlightingItemStack != null && itemStack.getItem() == this.highlightingItemStack.getItem() && ItemStack.areItemStackTagsEqual(itemStack, this.highlightingItemStack) && (itemStack.isItemStackDamageable() || itemStack.getMetadata() == this.highlightingItemStack.getMetadata())) {
                if (this.remainingHighlightTicks > 0) {
                    --this.remainingHighlightTicks;
                }
            } else {
                this.remainingHighlightTicks = 40;
            }
            this.highlightingItemStack = itemStack;
        }
    }

    public void setRecordPlayingMessage(String string) {
        this.setRecordPlaying(I18n.format("record.nowPlaying", string), true);
    }

    public void setRecordPlaying(String string, boolean bl) {
        this.recordPlaying = string;
        this.recordPlayingUpFor = 60;
        this.recordIsPlaying = bl;
    }

    public void displayTitle(String string, String string2, int n, int n2, int n3) {
        if (string == null && string2 == null && n < 0 && n2 < 0 && n3 < 0) {
            this.displayedTitle = "";
            this.displayedSubTitle = "";
            this.titlesTimer = 0;
        } else if (string != null) {
            this.displayedTitle = C03919_afo.nickManager.apply(string);
            this.titlesTimer = this.titleFadeIn + this.titleDisplayTime + this.titleFadeOut;
        } else if (string2 != null) {
            this.displayedSubTitle = C03919_afo.nickManager.apply(string2);
        } else {
            if (n >= 0) {
                this.titleFadeIn = n;
            }
            if (n2 >= 0) {
                this.titleDisplayTime = n2;
            }
            if (n3 >= 0) {
                this.titleFadeOut = n3;
            }
            if (this.titlesTimer > 0) {
                this.titlesTimer = this.titleFadeIn + this.titleDisplayTime + this.titleFadeOut;
            }
        }
    }

    public void setRecordPlaying(IChatComponent iChatComponent, boolean bl) {
        this.setRecordPlaying(iChatComponent.getUnformattedText(), bl);
    }

    public GuiNewChat getChatGUI() {
        return this.persistantChatGUI;
    }

    public int getUpdateCounter() {
        return this.updateCounter;
    }

    public FontRenderer getFontRenderer() {
        return this.mc.fontRendererObj;
    }

    public GuiSpectator getSpectatorGui() {
        return this.spectatorGui;
    }

    public GuiPlayerTabOverlay getTabList() {
        return this.overlayPlayerList;
    }

    public void resetPlayersOverlayFooterHeader() {
        this.overlayPlayerList.resetFooterHeader();
        if (!this.displayedTitle.isEmpty() || !this.displayedSubTitle.isEmpty()) {
            this.displayedTitle = "";
            this.displayedSubTitle = "";
        }
        this.setDefaultTitlesTimes();
    }
}

