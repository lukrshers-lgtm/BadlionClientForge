/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.EntityVisibilityHooks;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.IChatComponent;

public class GuiDisconnected
extends GuiScreen {
    private String reason;
    private IChatComponent message;
    private List<String> multilineMessage;
    private final GuiScreen parentScreen;
    private int field_175353_i;
    public final AtomicInteger reconnectCounter = new AtomicInteger();
    public boolean cancelled = false;
    public GuiButton reconnectButton;

    public GuiDisconnected(GuiScreen guiScreen, String string, IChatComponent iChatComponent) {
        this.parentScreen = guiScreen;
        this.reason = I18n.format(string, new Object[0]);
        this.message = iChatComponent;
    }

    @Override
    protected void keyTyped(char c2, int n) {
    }

    @Override
    public void initGui() {
        this.buttonList.clear();
        this.multilineMessage = this.fontRendererObj.listFormattedStringToWidth(this.message.getFormattedText(), this.width - 50);
        this.field_175353_i = this.multilineMessage.size() * this.fontRendererObj.FONT_HEIGHT;
        this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 2 + this.field_175353_i / 2 + this.fontRendererObj.FONT_HEIGHT * 5, I18n.format("gui.toMenu", new Object[0])));
        if (GuiConnecting.lastServer != null) {
            boolean bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasAutoReconnect();
            if (bl) {
                this.reconnectCounter.set(C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAutoReconnectSeconds().intValue());
            }
            this.reconnectButton = new GuiButton(1, this.width / 2 - 100, this.height / 2 + this.field_175353_i / 2 + this.fontRendererObj.FONT_HEIGHT * 2, this.getButtonText());
            this.buttonList.add(this.reconnectButton);
            if (bl) {
                EntityVisibilityHooks.startAutoReconnectTask(this);
            }
        }
    }

    public void reconnect() {
        this.mc.displayGuiScreen(new GuiConnecting(this.parentScreen, this.mc, GuiConnecting.lastServer));
    }

    public String getButtonText() {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasAutoReconnect()) {
            return this.reason.contains("disconnect") ? C01883_LC.b("Reconnect ({0}...)", this.reconnectCounter.get()) : C01883_LC.b("Retry ({0}...)", this.reconnectCounter.get());
        }
        return this.reason.contains("disconnect") ? C01883_LC.b("Reconnect", new Object[0]) : C01883_LC.b("Retry", new Object[0]);
    }

    @Override
    protected void actionPerformed(GuiButton guiButton) {
        if (guiButton.id == 0) {
            this.mc.displayGuiScreen(this.parentScreen);
        } else if (guiButton.id == 1 && GuiConnecting.lastServer != null) {
            this.mc.displayGuiScreen(new GuiConnecting(this.parentScreen, this.mc, GuiConnecting.lastServer));
        }
        this.cancelled = true;
    }

    @Override
    public void drawScreen(int n, int n2, float f2) {
        this.drawDefaultBackground();
        if (this.mc.getCurrentServerData() != null && this.mc.getCurrentServerData().serverIP != null && this.mc.getCurrentServerData().serverIP.contains("badlion.net")) {
            this.drawCenteredString(this.fontRendererObj, "Never forget <3", this.width / 2, this.height / 2 - this.field_175353_i / 2 - this.fontRendererObj.FONT_HEIGHT * 2, 0xAAAAAA);
        } else {
            this.drawCenteredString(this.fontRendererObj, this.reason, this.width / 2, this.height / 2 - this.field_175353_i / 2 - this.fontRendererObj.FONT_HEIGHT * 2, 0xAAAAAA);
        }
        int n3 = this.height / 2 - this.field_175353_i / 2;
        if (this.multilineMessage != null) {
            for (String string : this.multilineMessage) {
                this.drawCenteredString(this.fontRendererObj, string, this.width / 2, n3, 0xFFFFFF);
                n3 += this.fontRendererObj.FONT_HEIGHT;
            }
        }
        super.drawScreen(n, n2, f2);
    }
}

