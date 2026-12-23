/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import java.util.concurrent.CountDownLatch;
import net.badlion.a.C03772_ad;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.WeightedBakedModel;
import net.minecraft.util.RegistrySimple;

final class C04037_ai
implements Runnable {
    final /* synthetic */ Map.Entry em;
    final /* synthetic */ ModelBakery ev;
    final /* synthetic */ RegistrySimple ey;
    final /* synthetic */ CountDownLatch eq;

    C04037_ai(Map.Entry entry, ModelBakery modelBakery, RegistrySimple registrySimple, CountDownLatch countDownLatch) {
        this.em = entry;
        this.ev = modelBakery;
        this.ey = registrySimple;
        this.eq = countDownLatch;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        block15: {
            ModelResourceLocation modelResourceLocation = (ModelResourceLocation)this.em.getKey();
            try {
                Object object;
                WeightedBakedModel.Builder builder = new WeightedBakedModel.Builder();
                int n = 0;
                for (ModelBlockDefinition.Variant variant : ((ModelBlockDefinition.Variants)this.em.getValue()).getVariants()) {
                    ModelBlock modelBlock = this.ev.models.get(variant.getModelLocation());
                    if (modelBlock != null && modelBlock.isResolved()) {
                        ++n;
                        builder.add(this.ev.bakeModel(modelBlock, variant.getRotation(), variant.isUvLocked()), variant.getWeight());
                        continue;
                    }
                    C03772_ad.access$000().warn("Missing model for: " + modelResourceLocation);
                }
                if (n == 0) {
                    C03772_ad.access$000().warn("No weighted models for: " + modelResourceLocation);
                    break block15;
                }
                if (n == 1) {
                    object = this.ey;
                    synchronized (object) {
                        this.ey.putObject(modelResourceLocation, builder.first());
                        break block15;
                    }
                }
                object = this.ey;
                synchronized (object) {
                    this.ey.putObject(modelResourceLocation, builder.build());
                }
            }
            catch (Exception exception) {
                C03772_ad.access$000().error("Failed to load model {}", (Object)modelResourceLocation, (Object)exception);
            }
            finally {
                this.eq.countDown();
            }
        }
    }
}

