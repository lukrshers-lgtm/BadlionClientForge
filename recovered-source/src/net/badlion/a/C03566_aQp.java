/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02477_WN;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class C03566_aQp
implements C02477_WN {
    public TextureAtlasSprite cXf;

    public C03566_aQp(String string) {
        this.cXf = Minecraft.getMinecraft().getTextureMapBlocks().getAtlasSprite(string);
    }

    @Override
    public float aiD() {
        return this.cXf.getMinU();
    }

    @Override
    public float aiE() {
        return this.cXf.getMaxU();
    }

    @Override
    public float aiF() {
        return this.cXf.getMinV();
    }

    @Override
    public float aiG() {
        return this.cXf.getMaxV();
    }

    @Override
    public float getWidth() {
        return this.cXf.getIconWidth();
    }
}

