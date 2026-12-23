/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.Phaser;
import net.badlion.a.C03772_ad;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;

final class C04249_am
implements Runnable {
    final /* synthetic */ ModelBakery et;
    final /* synthetic */ Item eB;
    final /* synthetic */ Phaser ek;

    C04249_am(ModelBakery modelBakery, Item item, Phaser phaser) {
        this.et = modelBakery;
        this.eB = item;
        this.ek = phaser;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        try {
            for (String string : this.et.getVariantNames(this.eB)) {
                ResourceLocation resourceLocation;
                if (this.et.itemLocations.put(string, resourceLocation = this.et.getItemLocation(string)) != null) continue;
                try {
                    ModelBlock modelBlock = this.et.loadModel(resourceLocation);
                    this.et.models.put(resourceLocation, modelBlock);
                }
                catch (Exception exception) {
                    C03772_ad.access$000().warn("Unable to load item model: '" + resourceLocation + "' for item: '" + Item.itemRegistry.getNameForObject(this.eB) + "'", (Throwable)exception);
                }
            }
        }
        finally {
            this.ek.arriveAndDeregister();
        }
    }
}

