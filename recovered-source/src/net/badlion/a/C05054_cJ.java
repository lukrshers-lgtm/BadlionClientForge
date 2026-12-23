/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.util.C07060_l;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.util.ChatComponentStyle;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;

public class C05054_cJ
extends C07060_l {
    private GuiConnecting ir;

    public void a(GuiConnecting guiConnecting, String string, int n) {
        if (this.ip != null) {
            return;
        }
        this.ip = string;
        this.port = n;
        this.cCT = string;
        this.cCU = n;
        this.ir = guiConnecting;
    }

    @Override
    protected void t(String string) {
        this.ir.setMessage(string);
    }

    @Override
    protected void d(String string, boolean bl) {
        ChatComponentStyle chatComponentStyle = bl ? new ChatComponentTranslation("disconnect.genericReason", string) : new ChatComponentText(string);
        chatComponentStyle.getChatStyle().setColor(EnumChatFormatting.RED);
        this.ir.setError(new GuiDisconnected(this.ir.previousGuiScreen, "connect.failed", chatComponentStyle));
    }
}

