/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.minecraft.client.renderer.IImageBuffer;

final class C04196_al
implements Runnable {
    final /* synthetic */ IImageBuffer eA;

    C04196_al(IImageBuffer iImageBuffer) {
        this.eA = iImageBuffer;
    }

    @Override
    public void run() {
        this.eA.skinAvailable();
    }
}

