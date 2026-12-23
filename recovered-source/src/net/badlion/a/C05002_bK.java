/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.util.EnumWorldBlockLayer;

public class C05002_bK
extends CompiledChunk {
    @Override
    public void setLayerStarted(EnumWorldBlockLayer enumWorldBlockLayer) {
        if (enumWorldBlockLayer == EnumWorldBlockLayer.TRANSLUCENT) {
            super.setLayerStarted(enumWorldBlockLayer);
        }
    }

    @Override
    public void setLayerUsed(EnumWorldBlockLayer enumWorldBlockLayer) {
        if (enumWorldBlockLayer == EnumWorldBlockLayer.TRANSLUCENT) {
            super.setLayerUsed(enumWorldBlockLayer);
        }
    }

    @Override
    public boolean isLayerStarted(EnumWorldBlockLayer enumWorldBlockLayer) {
        return enumWorldBlockLayer == EnumWorldBlockLayer.TRANSLUCENT && super.isLayerStarted(enumWorldBlockLayer);
    }

    @Override
    public boolean isLayerEmpty(EnumWorldBlockLayer enumWorldBlockLayer) {
        return enumWorldBlockLayer == EnumWorldBlockLayer.TRANSLUCENT && super.isLayerEmpty(enumWorldBlockLayer);
    }
}

