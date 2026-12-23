/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.badlion.a.C02399_Up;
import net.badlion.a.C03491_aPT;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiListExtended;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiOptionsRowList;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;

public class GuiVideoSettings
extends GuiScreen {
    private GuiScreen parentGuiScreen;
    protected String screenTitle = "Video Settings";
    private GameSettings guiGameSettings;
    private GuiListExtended optionsRowList;
    private static final GameSettings.Options[] videoOptions = new GameSettings.Options[]{GameSettings.Options.GRAPHICS, GameSettings.Options.RENDER_DISTANCE, GameSettings.Options.AMBIENT_OCCLUSION, GameSettings.Options.FRAMERATE_LIMIT, GameSettings.Options.ANAGLYPH, GameSettings.Options.VIEW_BOBBING, GameSettings.Options.GUI_SCALE, GameSettings.Options.GAMMA, GameSettings.Options.RENDER_CLOUDS, GameSettings.Options.PARTICLES, GameSettings.Options.USE_FULLSCREEN, GameSettings.Options.ENABLE_VSYNC, GameSettings.Options.MIPMAP_LEVELS, GameSettings.Options.BLOCK_ALTERNATIVES, GameSettings.Options.USE_VBO, GameSettings.Options.ENTITY_SHADOWS};
    private GuiButton fullscreenButton = null;
    private final C02399_Up fullscreenTooltip = C02399_Up.dF("This button is disabled on Mac OS due to graphics driver instability.");

    public GuiVideoSettings(GuiScreen guiScreen, GameSettings gameSettings) {
        this.parentGuiScreen = guiScreen;
        this.guiGameSettings = gameSettings;
    }

    @Override
    public void initGui() {
        this.screenTitle = I18n.format("options.videoTitle", new Object[0]);
        this.buttonList.clear();
        this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height - 27, I18n.format("gui.done", new Object[0])));
        if (!OpenGlHelper.vboSupported) {
            GameSettings.Options[] optionsArray = new GameSettings.Options[videoOptions.length - 1];
            int n = 0;
            for (GameSettings.Options options : videoOptions) {
                if (options == GameSettings.Options.USE_VBO) break;
                optionsArray[n] = options;
                ++n;
            }
            this.optionsRowList = new GuiOptionsRowList(this.mc, this.width, this.height, 32, this.height - 32, 25, optionsArray);
        } else {
            this.optionsRowList = new GuiOptionsRowList(this.mc, this.width, this.height, 32, this.height - 32, 25, videoOptions);
        }
        if (Minecraft.isRunningOnMac) {
            for (int i = 0; i < this.optionsRowList.getSize(); ++i) {
                GuiOptionsRowList.Row row = (GuiOptionsRowList.Row)this.optionsRowList.getListEntry(i);
                if (row.field_148323_b instanceof GuiOptionButton && ((GuiOptionButton)row.field_148323_b).returnEnumOptions() == GameSettings.Options.USE_FULLSCREEN) {
                    row.field_148323_b.enabled = false;
                    this.fullscreenButton = row.field_148323_b;
                    continue;
                }
                if (!(row.field_148324_c instanceof GuiOptionButton) || ((GuiOptionButton)row.field_148324_c).returnEnumOptions() != GameSettings.Options.USE_FULLSCREEN) continue;
                row.field_148324_c.enabled = false;
                this.fullscreenButton = row.field_148324_c;
            }
        }
    }

    @Override
    public void handleMouseInput() {
        super.handleMouseInput();
        this.optionsRowList.handleMouseInput();
    }

    @Override
    protected void actionPerformed(GuiButton guiButton) {
        if (guiButton.enabled && guiButton.id == 200) {
            this.mc.gameSettings.saveOptions();
            this.mc.displayGuiScreen(this.parentGuiScreen);
        }
    }

    @Override
    protected void mouseClicked(int n, int n2, int n3) {
        int n4 = this.guiGameSettings.guiScale;
        super.mouseClicked(n, n2, n3);
        this.optionsRowList.mouseClicked(n, n2, n3);
        if (this.guiGameSettings.guiScale != n4) {
            ScaledResolution scaledResolution = new ScaledResolution(this.mc);
            int n5 = scaledResolution.getScaledWidth();
            int n6 = scaledResolution.getScaledHeight();
            this.setWorldAndResolution(this.mc, n5, n6);
        }
    }

    @Override
    protected void mouseReleased(int n, int n2, int n3) {
        int n4 = this.guiGameSettings.guiScale;
        super.mouseReleased(n, n2, n3);
        this.optionsRowList.mouseReleased(n, n2, n3);
        if (this.guiGameSettings.guiScale != n4) {
            ScaledResolution scaledResolution = new ScaledResolution(this.mc);
            int n5 = scaledResolution.getScaledWidth();
            int n6 = scaledResolution.getScaledHeight();
            this.setWorldAndResolution(this.mc, n5, n6);
        }
    }

    @Override
    public void drawScreen(int n, int n2, float f2) {
        this.drawDefaultBackground();
        this.optionsRowList.drawScreen(n, n2, f2);
        this.drawCenteredString(this.fontRendererObj, this.screenTitle, this.width / 2, 5, 0xFFFFFF);
        super.drawScreen(n, n2, f2);
        if (this.fullscreenButton != null && this.fullscreenButton.isMouseOver()) {
            this.fullscreenTooltip.a(new C03491_aPT(this), n, n2);
        }
    }
}

