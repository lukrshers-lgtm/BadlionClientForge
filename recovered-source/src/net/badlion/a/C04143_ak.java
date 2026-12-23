/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.minecraft.client.resources.model.ModelManager;

final class C04143_ak
implements Runnable {
    final /* synthetic */ ModelManager ez;

    C04143_ak(ModelManager modelManager) {
        this.ez = modelManager;
    }

    @Override
    public void run() {
        this.ez.getBlockModelShapes().getBlockStateMapper().putAllStateModelLocations();
    }
}

