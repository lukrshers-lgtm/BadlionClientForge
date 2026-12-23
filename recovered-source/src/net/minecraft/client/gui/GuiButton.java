/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.badlion.a.C01350_B;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C05125_db;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.ResourceLocation;

public class GuiButton
extends Gui {
    protected static final ResourceLocation buttonTextures = new ResourceLocation("textures/gui/widgets.png");
    public static final ResourceLocation earthIcon = new ResourceLocation("blc/textures/menu/home/earth-icon.svg_large.png");
    public static final ResourceLocation newButton = new ResourceLocation("blc/textures/menu/home/regular-button.svg_large.png");
    public static final ResourceLocation newButtonHover = new ResourceLocation("blc/textures/menu/home/hoverstate-button.svg_large.png");
    public static final ResourceLocation disconnectButton = new ResourceLocation("blc/textures/menu/esc/disconnect-button.svg_large.png");
    public static final ResourceLocation backToGameButton = new ResourceLocation("blc/textures/menu/esc/back-to-game-button.svg_large.png");
    public static final ResourceLocation singleplayerIcon = new ResourceLocation("blc/textures/menu/home/singleplayer-icon.svg_large.png");
    public static final ResourceLocation multiplayerIcon = new ResourceLocation("blc/textures/menu/home/multiplayer-icon.svg_large.png");
    protected int width = 200;
    protected int height = 20;
    public int xPosition;
    public int yPosition;
    public String displayString;
    public int id;
    public boolean enabled = true;
    public boolean visible = true;
    protected boolean hovered;
    private C01350_B buttonType = C01350_B.NORMAL;
    private C03563_aQm iconTexture = null;
    private int iconWidth;
    private int iconHeight;
    protected Gui parentGui;

    public GuiButton(int n, int n2, int n3, int n4, int n5, String string, C01350_B c01350_B, ResourceLocation resourceLocation, int n6, int n7) {
        this(n, n2, n3, n4, n5, string);
        this.buttonType = c01350_B;
        this.iconTexture = new C03563_aQm(resourceLocation);
        this.iconWidth = n6;
        this.iconHeight = n7;
    }

    public GuiButton(int n, int n2, int n3, int n4, int n5, String string, C01350_B c01350_B) {
        this(n, n2, n3, n4, n5, string);
        this.buttonType = c01350_B;
    }

    public GuiButton(int n, int n2, int n3, String string) {
        this(n, n2, n3, 200, 20, string);
    }

    public GuiButton(int n, int n2, int n3, int n4, int n5, String string) {
        this.id = n;
        this.xPosition = n2;
        this.yPosition = n3;
        this.width = n4;
        this.height = n5;
        this.displayString = string;
    }

    protected int getHoverState(boolean bl) {
        int n = 1;
        if (!this.enabled) {
            n = 0;
        } else if (bl) {
            n = 2;
        }
        return n;
    }

    public void drawButton(Minecraft minecraft, int n, int n2) {
        if (this.visible) {
            int n3;
            FontRenderer fontRenderer = minecraft.fontRendererObj;
            minecraft.getTextureManager().bindTexture(buttonTextures);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            boolean bl = this.hovered = n >= this.xPosition && n2 >= this.yPosition && n < this.xPosition + this.width && n2 < this.yPosition + this.height;
            if (this.parentGui != null) {
                this.hovered &= !this.parentGui.isButtonOccludedByOtherGui(n, n2);
            }
            int n4 = this.getHoverState(this.hovered);
            GlStateManager.enableBlend();
            OpenGlHelper.glBlendFunc(770, 771, 1, 0);
            GlStateManager.blendFunc(770, 771);
            this.drawTexturedModalRect(this.xPosition, this.yPosition, 0, 46 + n4 * 20, this.width / 2, this.height);
            this.drawTexturedModalRect(this.xPosition + this.width / 2, this.yPosition, 200 - this.width / 2, 46 + n4 * 20, this.width / 2, this.height);
            this.mouseDragged(minecraft, n, n2);
            int n5 = 0xE0E0E0;
            if (!this.enabled) {
                n5 = 0xA0A0A0;
            } else if (this.hovered) {
                n5 = 0xFFFFA0;
            }
            int n6 = 14;
            int n7 = n3 = fontRenderer.getStringWidth(this.displayString);
            int n8 = 0;
            if (this.iconTexture != null) {
                int n9 = 2;
                n8 = this.iconWidth + n9;
                C05125_db.jl.a(this.iconTexture);
                Gui.drawModalRectWithCustomSizedTexture(this.xPosition + this.width / 2 - (n7 += this.iconWidth + n9) / 2, this.yPosition + (this.height - 14) / 2 + 3, 0.0f, 0.0f, this.iconWidth, this.iconHeight, this.iconWidth, this.iconHeight);
            }
            this.drawString(fontRenderer, this.displayString, this.xPosition + this.width / 2 - n7 / 2 + n8, this.yPosition + (this.height - 8) / 2, n5);
        }
    }

    protected void mouseDragged(Minecraft minecraft, int n, int n2) {
    }

    public void mouseReleased(int n, int n2) {
    }

    public boolean mousePressed(Minecraft minecraft, int n, int n2) {
        return !this.isButtonOccludedByOtherGui(n, n2) && this.enabled && this.visible && n >= this.xPosition && n2 >= this.yPosition && n < this.xPosition + this.width && n2 < this.yPosition + this.height;
    }

    public boolean isMouseOver() {
        return this.hovered;
    }

    public void drawButtonForegroundLayer(int n, int n2) {
    }

    public void playPressSound(SoundHandler soundHandler) {
        soundHandler.playSound(PositionedSoundRecord.create(new ResourceLocation("gui.button.press"), 1.0f));
    }

    public int getButtonWidth() {
        return this.width;
    }

    public void setWidth(int n) {
        this.width = n;
    }

    public void setParentGui(Gui gui) {
        this.parentGui = gui;
    }
}

