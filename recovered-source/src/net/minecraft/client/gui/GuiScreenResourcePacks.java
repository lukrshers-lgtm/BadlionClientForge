/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.Sys
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.client.Wrapper;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiResourcePackAvailable;
import net.minecraft.client.gui.GuiResourcePackSelected;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.ResourcePackListEntry;
import net.minecraft.client.resources.ResourcePackListEntryDefault;
import net.minecraft.client.resources.ResourcePackListEntryFound;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.util.Util;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.Sys;

public class GuiScreenResourcePacks
extends GuiScreen {
    private static final Logger logger = LogManager.getLogger();
    private final GuiScreen parentScreen;
    private List<ResourcePackListEntry> availableResourcePacks;
    private List<ResourcePackListEntry> selectedResourcePacks;
    private GuiResourcePackAvailable availableResourcePacksList;
    private GuiResourcePackSelected selectedResourcePacksList;
    private boolean changed = false;

    public GuiScreenResourcePacks(GuiScreen guiScreen) {
        this.parentScreen = guiScreen;
    }

    @Override
    public void initGui() {
        this.buttonList.add(new GuiOptionButton(2, this.width / 2 - 154, this.height - 48, I18n.format("resourcePack.openFolder", new Object[0])));
        this.buttonList.add(new GuiOptionButton(1, this.width / 2 + 4, this.height - 48, I18n.format("gui.done", new Object[0])));
        if (!this.changed) {
            this.availableResourcePacks = Lists.newArrayList();
            this.selectedResourcePacks = Lists.newArrayList();
            ResourcePackRepository resourcePackRepository = this.mc.getResourcePackRepository();
            resourcePackRepository.updateRepositoryEntriesAll();
            ArrayList arrayList = Lists.newArrayList(resourcePackRepository.getRepositoryEntriesAll());
            arrayList.removeAll(resourcePackRepository.getRepositoryEntries());
            for (ResourcePackRepository.Entry entry : arrayList) {
                this.availableResourcePacks.add(new ResourcePackListEntryFound(this, entry));
            }
            for (ResourcePackRepository.Entry entry : Lists.reverse(resourcePackRepository.getRepositoryEntries())) {
                this.selectedResourcePacks.add(new ResourcePackListEntryFound(this, entry));
            }
            this.selectedResourcePacks.add(new ResourcePackListEntryDefault(this));
        }
        this.availableResourcePacksList = new GuiResourcePackAvailable(this.mc, 200, this.height, this.availableResourcePacks);
        this.availableResourcePacksList.setSlotXBoundsFromLeft(this.width / 2 - 4 - 200);
        this.availableResourcePacksList.registerScrollButtons(7, 8);
        this.selectedResourcePacksList = new GuiResourcePackSelected(this.mc, 200, this.height, this.selectedResourcePacks);
        this.selectedResourcePacksList.setSlotXBoundsFromLeft(this.width / 2 + 4);
        this.selectedResourcePacksList.registerScrollButtons(7, 8);
    }

    @Override
    public void handleMouseInput() {
        super.handleMouseInput();
        this.selectedResourcePacksList.handleMouseInput();
        this.availableResourcePacksList.handleMouseInput();
    }

    public boolean hasResourcePackEntry(ResourcePackListEntry resourcePackListEntry) {
        return this.selectedResourcePacks.contains(resourcePackListEntry);
    }

    public List<ResourcePackListEntry> getListContaining(ResourcePackListEntry resourcePackListEntry) {
        return this.hasResourcePackEntry(resourcePackListEntry) ? this.selectedResourcePacks : this.availableResourcePacks;
    }

    public List<ResourcePackListEntry> getAvailableResourcePacks() {
        return this.availableResourcePacks;
    }

    public List<ResourcePackListEntry> getSelectedResourcePacks() {
        return this.selectedResourcePacks;
    }

    @Override
    protected void actionPerformed(GuiButton guiButton) {
        if (guiButton.enabled) {
            if (guiButton.id == 2) {
                boolean bl;
                File file = this.mc.getResourcePackRepository().getDirResourcepacks();
                String string = file.getAbsolutePath();
                if (Util.getOSType() == Util.EnumOS.OSX) {
                    try {
                        logger.info(string);
                        Runtime.getRuntime().exec(new String[]{"/usr/bin/open", string});
                        return;
                    }
                    catch (IOException iOException) {
                        logger.error("Couldn't open file", (Throwable)iOException);
                    }
                } else if (Util.getOSType() == Util.EnumOS.WINDOWS) {
                    String string2 = String.format("cmd.exe /C start \"Open file\" \"%s\"", string);
                    try {
                        Runtime.getRuntime().exec(string2);
                        return;
                    }
                    catch (IOException iOException) {
                        logger.error("Couldn't open file", (Throwable)iOException);
                    }
                }
                boolean object = false;
                try {
                    Class<?> clazz = Class.forName("java.awt.Desktop");
                    Object object2 = clazz.getMethod("getDesktop", new Class[0]).invoke(null, new Object[0]);
                    clazz.getMethod("browse", URI.class).invoke(object2, file.toURI());
                }
                catch (Throwable throwable) {
                    logger.error("Couldn't open link", throwable);
                    bl = true;
                }
                if (bl) {
                    logger.info("Opening via system class!");
                    Sys.openURL((String)("file://" + string));
                }
            } else if (guiButton.id == 1) {
                if (this.changed) {
                    ArrayList arrayList = Lists.newArrayList();
                    for (ResourcePackListEntry resourcePackListEntry : this.selectedResourcePacks) {
                        if (!(resourcePackListEntry instanceof ResourcePackListEntryFound)) continue;
                        arrayList.add(((ResourcePackListEntryFound)resourcePackListEntry).func_148318_i());
                    }
                    Collections.reverse(arrayList);
                    this.mc.getResourcePackRepository().setRepositories(arrayList);
                    this.mc.gameSettings.resourcePacks.clear();
                    this.mc.gameSettings.incompatibleResourcePacks.clear();
                    for (ResourcePackRepository.Entry entry : arrayList) {
                        this.mc.gameSettings.resourcePacks.add(entry.getResourcePackName());
                        if (entry.func_183027_f() == 1) continue;
                        this.mc.gameSettings.incompatibleResourcePacks.add(entry.getResourcePackName());
                    }
                    Wrapper.getInstance().checkResourcePacks();
                    this.mc.gameSettings.saveOptions();
                    this.mc.refreshResources();
                }
                this.mc.displayGuiScreen(this.parentScreen);
            }
        }
    }

    @Override
    protected void mouseClicked(int n, int n2, int n3) {
        super.mouseClicked(n, n2, n3);
        if (Wrapper.getInstance().hasDisplayedResourcePackWarning()) {
            Wrapper.getInstance().hideResourcePackWarning();
        }
        this.availableResourcePacksList.mouseClicked(n, n2, n3);
        this.selectedResourcePacksList.mouseClicked(n, n2, n3);
    }

    @Override
    protected void mouseReleased(int n, int n2, int n3) {
        super.mouseReleased(n, n2, n3);
    }

    @Override
    public void drawScreen(int n, int n2, float f2) {
        this.drawBackground(0);
        this.availableResourcePacksList.drawScreen(n, n2, f2);
        this.selectedResourcePacksList.drawScreen(n, n2, f2);
        this.drawCenteredString(this.fontRendererObj, I18n.format("resourcePack.title", new Object[0]), this.width / 2, 16, 0xFFFFFF);
        this.drawCenteredString(this.fontRendererObj, I18n.format("resourcePack.folderInfo", new Object[0]), this.width / 2 - 77, this.height - 26, 0x808080);
        if (Wrapper.getInstance().shouldDisplayResourcePackWarning()) {
            ScaledResolution scaledResolution = new ScaledResolution(this.mc);
            int n3 = scaledResolution.getScaledWidth() / 2 - 70;
            int n4 = scaledResolution.getScaledHeight() / 2 - 45;
            Gui.drawRect(0, 0, scaledResolution.getScaledWidth(), scaledResolution.getScaledHeight(), -2013265920);
            Gui.drawRect(n3, n4, n3 + 140, n4 + 85, -13092808);
            double d2 = 1.25;
            GlStateManager.scale(d2, d2, 1.0);
            this.fontRendererObj.drawString("Notice", (int)((double)(n3 + 52) / d2), (int)((double)(n4 + 5) / d2), -1);
            GlStateManager.scale(1.0 / d2, 1.0 / d2, 1.0);
            Gui.drawRect(n3 + 1, n4 + 18, n3 + 139, n4 + 19, -14540254);
            double d3 = 0.73;
            GlStateManager.scale(d3, d3, 1.0);
            this.fontRendererObj.drawString("Some of your packs have been", (int)((double)(n3 + 12) / d3), (int)((double)(n4 + 24) / d3), -1);
            this.fontRendererObj.drawString("disabled due to an unfair advantage", (int)((double)(n3 + 4) / d3), (int)((double)(n4 + 33) / d3), -1);
            double d4 = 0.85;
            GlStateManager.scale(d4, d4, 1.0);
            this.fontRendererObj.drawString("Please report this", (int)((double)(n3 + 14) / d3 / d4), (int)((double)(n4 + 53) / d3 / d4), -1);
            this.fontRendererObj.drawString("if you believe this is ", (int)((double)(n3 + 74) / d3 / d4), (int)((double)(n4 + 61) / d3 / d4), -1);
            this.fontRendererObj.drawString("in error!", (int)((double)(n3 + 55) / d3 / d4), (int)((double)(n4 + 69) / d3 / d4), -1);
            this.fontRendererObj.drawString(" (along with the", (int)((double)(n3 + 73) / d3 / d4), (int)((double)(n4 + 53) / d3 / d4), -11755587);
            this.fontRendererObj.drawString("resource pack name)", (int)((double)(n3 + 4) / d3 / d4), (int)((double)(n4 + 61) / d3 / d4), -11755587);
            GlStateManager.scale(1.0 / d4, 1.0 / d4, 1.0);
            GlStateManager.scale(1.0 / d3, 1.0 / d3, 1.0);
            Gui.drawRect(n3, n4 + 83, n3 + 100, n4 + 85, -11755587);
            Gui.drawRect(n3 + 100, n4 + 83, n3 + 110, n4 + 85, -1);
            Gui.drawRect(n3 + 110, n4 + 83, n3 + 140, n4 + 85, -80570);
            Wrapper.getInstance().setDisplayedResourcePackWarning(true);
        }
        super.drawScreen(n, n2, f2);
    }

    public void markChanged() {
        this.changed = true;
    }
}

