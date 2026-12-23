/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.badlion.a.C05612_ml;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.IProgressUpdate;

public class GuiScreenWorking
extends GuiScreen
implements IProgressUpdate {
    private String field_146591_a = "";
    private String field_146589_f = "";
    private int progress;
    private boolean doneWorking;

    @Override
    public void displaySavingString(String string) {
        this.resetProgressAndMessage(string);
    }

    @Override
    public void resetProgressAndMessage(String string) {
        this.field_146591_a = string;
        this.displayLoadingString("Working...");
    }

    @Override
    public void displayLoadingString(String string) {
        this.field_146589_f = string;
        this.setLoadingProgress(0);
    }

    @Override
    public void setLoadingProgress(int n) {
        this.progress = n;
    }

    @Override
    public void setDoneWorking() {
        this.doneWorking = true;
    }

    @Override
    public void drawScreen(int n, int n2, float f2) {
        if (this.doneWorking) {
            if (!this.mc.isConnectedToRealms()) {
                this.mc.displayGuiScreen(null);
            }
        } else {
            Minecraft.getMinecraft().getLoadingScreenManager().a(this, this.field_146591_a, C05612_ml.GAME_INIT);
            super.drawScreen(n, n2, f2);
        }
    }
}

