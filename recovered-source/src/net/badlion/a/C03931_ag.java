/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.CountDownLatch;
import net.badlion.a.C03772_ad;
import net.badlion.a.C05095_cy;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;

final class C03931_ag
implements Runnable {
    final /* synthetic */ ModelBakery ev;
    final /* synthetic */ ModelResourceLocation ew;
    final /* synthetic */ CountDownLatch eq;

    C03931_ag(ModelBakery modelBakery, ModelResourceLocation modelResourceLocation, CountDownLatch countDownLatch) {
        this.ev = modelBakery;
        this.ew = modelResourceLocation;
        this.eq = countDownLatch;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        try {
            ModelBlockDefinition modelBlockDefinition = this.ev.getModelBlockDefinition(this.ew);
            try {
                ModelBakery modelBakery = this.ev;
                synchronized (modelBakery) {
                    this.ev.registerVariant(modelBlockDefinition, this.ew);
                    C05095_cy.registerState(this.ew);
                }
            }
            catch (Exception exception) {
                C03772_ad.access$000().warn("Unable to load variant: " + this.ew.getVariant() + " from " + this.ew, (Throwable)exception);
            }
        }
        catch (Exception exception) {
            C03772_ad.access$000().warn("Unable to load definition " + this.ew, (Throwable)exception);
        }
        finally {
            this.eq.countDown();
        }
    }
}

