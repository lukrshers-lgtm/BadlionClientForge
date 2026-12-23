/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02433_VW;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;

public class C03473_aPB
implements C02433_VW {
    private final Framebuffer cVH;

    public C03473_aPB(Framebuffer framebuffer) {
        this.cVH = framebuffer;
    }

    @Override
    public void aU(int n, int n2) {
        this.cVH.createBindFramebuffer(n, n2);
    }

    @Override
    public void dL(boolean bl) {
        this.cVH.bindFramebuffer(bl);
    }

    @Override
    public void LN() {
        this.cVH.unbindFramebuffer();
    }

    @Override
    public int adP() {
        return this.cVH.framebufferTexture;
    }

    @Override
    public void aV(int n, int n2) {
        this.cVH.framebufferRender(n, n2);
    }

    @Override
    public boolean isSupported() {
        return OpenGlHelper.framebufferSupported;
    }

    @Override
    public boolean isEnabled() {
        return OpenGlHelper.isFramebufferEnabled();
    }

    @Override
    public int getId() {
        return this.cVH.framebufferObject;
    }

    @Override
    public int getWidth() {
        return this.cVH.framebufferWidth;
    }

    @Override
    public int getHeight() {
        return this.cVH.framebufferHeight;
    }

    public Framebuffer bJs() {
        return this.cVH;
    }

    @Override
    public void adQ() {
        this.cVH.deleteFramebuffer();
    }
}

