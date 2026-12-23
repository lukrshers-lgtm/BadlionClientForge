/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import net.badlion.a.C05125_db;
import net.badlion.a.C05612_ml;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.MinecraftError;

public class LoadingScreenRenderer
implements IProgressUpdate {
    private String message = "";
    private Minecraft mc;
    private String currentlyDisplayedText = "";
    private long systemTime = Minecraft.getSystemTime();
    private boolean loadingSuccess;
    private ScaledResolution scaledResolution;
    private Framebuffer framebuffer;

    public LoadingScreenRenderer(Minecraft minecraft) {
        this.mc = minecraft;
        this.scaledResolution = new ScaledResolution(minecraft);
        this.framebuffer = new Framebuffer(minecraft.displayWidth, minecraft.displayHeight, false);
        this.framebuffer.setFramebufferFilter(9728);
    }

    @Override
    public void resetProgressAndMessage(String string) {
        this.loadingSuccess = false;
        this.displayString(string);
    }

    @Override
    public void displaySavingString(String string) {
        this.loadingSuccess = true;
        this.displayString(string);
    }

    private void displayString(String string) {
        this.currentlyDisplayedText = string;
        if (!this.mc.running) {
            if (!this.loadingSuccess) {
                throw new MinecraftError();
            }
        } else {
            GlStateManager.clear(256);
            GlStateManager.matrixMode(5889);
            GlStateManager.loadIdentity();
            if (OpenGlHelper.isFramebufferEnabled()) {
                int n = this.scaledResolution.getScaleFactor();
                GlStateManager.ortho(0.0, this.scaledResolution.getScaledWidth() * n, this.scaledResolution.getScaledHeight() * n, 0.0, 100.0, 300.0);
            } else {
                ScaledResolution scaledResolution = new ScaledResolution(this.mc);
                GlStateManager.ortho(0.0, scaledResolution.getScaledWidth_double(), scaledResolution.getScaledHeight_double(), 0.0, 100.0, 300.0);
            }
            GlStateManager.matrixMode(5888);
            GlStateManager.loadIdentity();
            GlStateManager.translate(0.0f, 0.0f, -200.0f);
        }
    }

    @Override
    public void displayLoadingString(String string) {
        if (!this.mc.running) {
            if (!this.loadingSuccess) {
                throw new MinecraftError();
            }
        } else {
            this.systemTime = 0L;
            this.message = string;
            this.setLoadingProgress(-1);
            this.systemTime = 0L;
        }
    }

    @Override
    public void setLoadingProgress(int n) {
        if (!this.mc.running) {
            if (!this.loadingSuccess) {
                throw new MinecraftError();
            }
        } else {
            long l = Minecraft.getSystemTime();
            if (l - this.systemTime >= 100L) {
                this.systemTime = l;
                if (this.message.isEmpty() && this.currentlyDisplayedText.isEmpty() && !Minecraft.getMinecraft().isIntegratedServerRunning()) {
                    return;
                }
                this.mc.getLoadingScreenManager().a(null, this.currentlyDisplayedText, C05612_ml.SINGLEPLAYER_JOIN);
                this.mc.getFramebuffer().bindFramebuffer(false);
                GlStateManager.enableBlend();
                GlStateManager.enableAlpha();
                GlStateManager.disableCull();
                C05125_db.getInstance().fI().render();
                this.mc.getFramebuffer().unbindFramebuffer();
                this.mc.getFramebuffer().framebufferRender(this.mc.displayWidth, this.mc.displayHeight);
                GlStateManager.enableAlpha();
                GlStateManager.alphaFunc(516, 0.1f);
                this.mc.updateDisplay();
                try {
                    Thread.yield();
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
    }

    @Override
    public void setDoneWorking() {
    }
}

