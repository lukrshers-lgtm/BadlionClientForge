/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.badlion.a.C04408_ap;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public class LayerCape
implements LayerRenderer<AbstractClientPlayer> {
    private final RenderPlayer playerRenderer;

    public LayerCape(RenderPlayer renderPlayer) {
        this.playerRenderer = renderPlayer;
    }

    @Override
    public void doRenderLayer(AbstractClientPlayer abstractClientPlayer, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        C04408_ap.renderCosmetic(this.playerRenderer, abstractClientPlayer, f2, f3, f4, f5, f6, f7, f8);
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }
}

