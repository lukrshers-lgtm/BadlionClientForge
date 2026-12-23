/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 */
package net.minecraft.client.gui.inventory;

import net.badlion.a.C03637_aaX;
import net.badlion.a.C05125_db;
import net.badlion.a.C05680_o;
import net.badlion.clientcommon.util.C07051_cz;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.achievement.GuiAchievements;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.InventoryEffectRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.input.Mouse;

public class GuiInventory
extends InventoryEffectRenderer {
    private float oldMouseX;
    private float oldMouseY;

    public GuiInventory(EntityPlayer entityPlayer) {
        super(entityPlayer.inventoryContainer);
        this.allowUserInput = true;
    }

    @Override
    public void updateScreen() {
        if (this.mc.playerController.isInCreativeMode()) {
            this.mc.displayGuiScreen(new GuiContainerCreative(this.mc.thePlayer));
        }
        this.updateActivePotionEffects();
    }

    @Override
    public void initGui() {
        this.buttonList.clear();
        if (this.mc.playerController.isInCreativeMode()) {
            this.mc.displayGuiScreen(new GuiContainerCreative(this.mc.thePlayer));
        } else {
            super.initGui();
        }
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int n, int n2) {
        this.fontRendererObj.drawString(I18n.format("container.crafting", new Object[0]), 86, 16, 0x404040);
    }

    @Override
    public void drawScreen(int n, int n2, float f2) {
        boolean bl = C03637_aaX.a(C03637_aaX.N04710_c.INVENTORY);
        if (bl) {
            n = Mouse.getX() * this.width / this.mc.displayWidth;
            n2 = this.height - Mouse.getY() * this.height / this.mc.displayHeight - 1;
        }
        super.drawScreen(n, n2, f2);
        this.oldMouseX = n;
        this.oldMouseY = n2;
        C03637_aaX.eG(bl);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float f2, int n, int n2) {
        C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().ark();
        this.mc.getTextureManager().bindTexture(inventoryBackground);
        int n3 = this.guiLeft;
        int n4 = this.guiTop;
        this.drawTexturedModalRect(n3, n4, 0, 0, this.xSize, this.ySize);
        C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arl();
        GuiInventory.drawEntityOnScreen(n3 + 51, n4 + 75, 30, (float)(n3 + 51) - this.oldMouseX, (float)(n4 + 75 - 50) - this.oldMouseY, this.mc.thePlayer);
        C07051_cz.m(n3, n4, this.xSize, this.ySize, this.width, this.height);
    }

    public static void drawEntityOnScreen(int n, int n2, int n3, float f2, float f3, EntityLivingBase entityLivingBase) {
        C05680_o.cl = entityLivingBase;
        GlStateManager.enableColorMaterial();
        GlStateManager.pushMatrix();
        GlStateManager.translate(n, n2, 50.0f);
        GlStateManager.scale(-n3, n3, n3);
        GlStateManager.rotate(180.0f, 0.0f, 0.0f, 1.0f);
        float f4 = entityLivingBase.renderYawOffset;
        float f5 = entityLivingBase.rotationYaw;
        float f6 = entityLivingBase.rotationPitch;
        float f7 = entityLivingBase.prevRotationYawHead;
        float f8 = entityLivingBase.rotationYawHead;
        GlStateManager.rotate(135.0f, 0.0f, 1.0f, 0.0f);
        RenderHelper.enableStandardItemLighting();
        GlStateManager.rotate(-135.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(-((float)Math.atan(f3 / 40.0f)) * 20.0f, 1.0f, 0.0f, 0.0f);
        entityLivingBase.renderYawOffset = (float)Math.atan(f2 / 40.0f) * 20.0f;
        entityLivingBase.rotationYaw = (float)Math.atan(f2 / 40.0f) * 40.0f;
        entityLivingBase.rotationPitch = -((float)Math.atan(f3 / 40.0f)) * 20.0f;
        entityLivingBase.rotationYawHead = entityLivingBase.rotationYaw;
        entityLivingBase.prevRotationYawHead = entityLivingBase.rotationYaw;
        GlStateManager.translate(0.0f, 0.0f, 0.0f);
        RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
        renderManager.setPlayerViewY(180.0f);
        renderManager.setRenderShadow(false);
        renderManager.renderEntityWithPosYaw(entityLivingBase, 0.0, 0.0, 0.0, 0.0f, 1.0f);
        renderManager.setRenderShadow(true);
        entityLivingBase.renderYawOffset = f4;
        entityLivingBase.rotationYaw = f5;
        entityLivingBase.rotationPitch = f6;
        entityLivingBase.prevRotationYawHead = f7;
        entityLivingBase.rotationYawHead = f8;
        GlStateManager.popMatrix();
        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableRescaleNormal();
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GlStateManager.disableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        C05680_o.cl = null;
    }

    @Override
    protected void actionPerformed(GuiButton guiButton) {
        if (guiButton.id == 0) {
            this.mc.displayGuiScreen(new GuiAchievements(this, this.mc.thePlayer.getStatFileWriter()));
        }
        if (guiButton.id == 1) {
            this.mc.displayGuiScreen(new GuiStats(this, this.mc.thePlayer.getStatFileWriter()));
        }
    }
}

