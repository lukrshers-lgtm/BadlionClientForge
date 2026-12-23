/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.badlion.a.C05612_ml;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.resources.I18n;
import net.minecraft.network.play.client.C00PacketKeepAlive;

public class GuiDownloadTerrain
extends GuiScreen {
    private NetHandlerPlayClient netHandlerPlayClient;
    private int progress;

    public GuiDownloadTerrain(NetHandlerPlayClient netHandlerPlayClient) {
        this.netHandlerPlayClient = netHandlerPlayClient;
    }

    @Override
    protected void keyTyped(char c2, int n) {
    }

    @Override
    public void initGui() {
        this.buttonList.clear();
    }

    @Override
    public void updateScreen() {
        ++this.progress;
        if (this.progress % 20 == 0) {
            this.netHandlerPlayClient.addToSendQueue(new C00PacketKeepAlive());
        }
    }

    @Override
    public void drawScreen(int n, int n2, float f2) {
        Minecraft.getMinecraft().getLoadingScreenManager().a(this, I18n.format("multiplayer.downloadingTerrain", new Object[0]), C05612_ml.SINGLEPLAYER_JOIN);
        super.drawScreen(n, n2, f2);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}

