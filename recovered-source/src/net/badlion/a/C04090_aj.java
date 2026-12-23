/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import java.util.concurrent.CountDownLatch;
import net.badlion.a.C03772_ad;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.resources.model.BuiltInModel;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.util.RegistrySimple;
import net.minecraft.util.ResourceLocation;

final class C04090_aj
implements Runnable {
    final /* synthetic */ Map.Entry em;
    final /* synthetic */ ModelBakery ev;
    final /* synthetic */ RegistrySimple ey;
    final /* synthetic */ CountDownLatch eq;

    C04090_aj(Map.Entry entry, ModelBakery modelBakery, RegistrySimple registrySimple, CountDownLatch countDownLatch) {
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
        block13: {
            ResourceLocation resourceLocation = (ResourceLocation)this.em.getValue();
            try {
                ModelResourceLocation modelResourceLocation = new ModelResourceLocation((String)this.em.getKey(), "inventory");
                ModelBlock modelBlock = this.ev.models.get(resourceLocation);
                if (modelBlock != null && modelBlock.isResolved()) {
                    if (this.ev.isCustomRenderer(modelBlock)) {
                        RegistrySimple registrySimple = this.ey;
                        synchronized (registrySimple) {
                            this.ey.putObject(modelResourceLocation, new BuiltInModel(modelBlock.getAllTransforms()));
                            break block13;
                        }
                    }
                    IBakedModel iBakedModel = this.ev.bakeModel(modelBlock, ModelRotation.X0_Y0, false);
                    RegistrySimple registrySimple = this.ey;
                    synchronized (registrySimple) {
                        this.ey.putObject(modelResourceLocation, iBakedModel);
                        break block13;
                    }
                }
                C03772_ad.access$000().warn("Missing model for: " + resourceLocation);
            }
            catch (Exception exception) {
                C03772_ad.access$000().error("Failed to load model {}", (Object)resourceLocation, (Object)exception);
            }
            finally {
                this.eq.countDown();
            }
        }
    }
}

