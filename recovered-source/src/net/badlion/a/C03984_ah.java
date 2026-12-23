/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.Phaser;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.util.ResourceLocation;

final class C03984_ah
implements Runnable {
    final /* synthetic */ ModelBakery ev;
    final /* synthetic */ ModelBlock ex;
    final /* synthetic */ ResourceLocation es;
    final /* synthetic */ Phaser ek;

    C03984_ah(ModelBakery modelBakery, ModelBlock modelBlock, ResourceLocation resourceLocation, Phaser phaser) {
        this.ev = modelBakery;
        this.ex = modelBlock;
        this.es = resourceLocation;
        this.ek = phaser;
    }

    @Override
    public void run() {
        try {
            ModelBlock modelBlock = this.ev.makeItemModel(this.ex);
            if (modelBlock != null) {
                modelBlock.name = this.es.toString();
            }
            this.ev.models.put(this.es, modelBlock);
        }
        finally {
            this.ek.arriveAndDeregister();
        }
    }
}

