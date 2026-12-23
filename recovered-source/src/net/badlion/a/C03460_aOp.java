/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02405_Uv;
import net.badlion.a.C02555_Xm;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.util.IChatComponent;

public class C03460_aOp
implements C02405_Uv {
    private final int id;
    private final C02555_Xm qE;

    public C03460_aOp(int n, C02555_Xm c02555_Xm) {
        this.id = n;
        this.qE = c02555_Xm;
    }

    @Override
    public int getId() {
        return this.id;
    }

    @Override
    public C02555_Xm kE() {
        return this.qE;
    }

    @Override
    public void delete() {
        Minecraft.getMinecraft().ingameGUI.getChatGUI().deleteChatLine(this.id);
    }

    @Override
    public void Wm() {
        GuiIngame guiIngame = Minecraft.getMinecraft().ingameGUI;
        guiIngame.getChatGUI().setChatLine((IChatComponent)this.qE.aju(), this.id, guiIngame.getUpdateCounter(), true);
    }
}

