/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02471_WH;
import net.minecraft.client.renderer.texture.DynamicTexture;

public class C03561_aQk
implements C02471_WH {
    private DynamicTexture cXa;

    public C03561_aQk(DynamicTexture dynamicTexture) {
        this.cXa = dynamicTexture;
    }

    @Override
    public int[] aip() {
        return this.cXa.getTextureData();
    }

    @Override
    public void aiq() {
        this.cXa.updateDynamicTexture();
    }

    @Override
    public int Da() {
        return this.cXa.getGlTextureId();
    }

    public DynamicTexture bJD() {
        return this.cXa;
    }
}

