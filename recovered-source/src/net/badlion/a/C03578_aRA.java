/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.optifine.player.CapeImageBuffer
 */
package net.badlion.a;

import net.minecraft.client.renderer.IImageBuffer;
import net.optifine.player.CapeImageBuffer;

final class C03578_aRA
implements Runnable {
    final /* synthetic */ IImageBuffer a;

    C03578_aRA(IImageBuffer iImageBuffer) {
        this.a = iImageBuffer;
    }

    @Override
    public void run() {
        this.a.skinAvailable();
        if (this.a instanceof CapeImageBuffer) {
            ((CapeImageBuffer)this.a).cleanup();
        }
    }
}

