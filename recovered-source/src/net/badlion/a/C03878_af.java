/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import java.util.concurrent.Phaser;
import net.badlion.a.C03772_ad;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;

final class C03878_af
implements Runnable {
    final /* synthetic */ Map er;
    final /* synthetic */ ResourceLocation es;
    final /* synthetic */ ModelBakery et;
    final /* synthetic */ ModelResourceLocation eu;
    final /* synthetic */ Phaser ek;

    C03878_af(Map map, ResourceLocation resourceLocation, ModelBakery modelBakery, ModelResourceLocation modelResourceLocation, Phaser phaser) {
        this.er = map;
        this.es = resourceLocation;
        this.et = modelBakery;
        this.eu = modelResourceLocation;
        this.ek = phaser;
    }

    @Override
    public void run() {
        try {
            this.er.put(this.es, this.et.loadModel(this.es));
        }
        catch (Exception exception) {
            C03772_ad.access$000().warn("Unable to load block model: '" + this.es + "' for variant: '" + this.eu + "'", (Throwable)exception);
        }
        finally {
            this.ek.arriveAndDeregister();
        }
    }
}

