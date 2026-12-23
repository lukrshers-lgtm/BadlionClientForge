/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05096_cz;
import net.minecraft.world.chunk.Chunk;

class C05046_cB
implements Runnable {
    final /* synthetic */ Chunk ia;
    final /* synthetic */ boolean ib;
    final /* synthetic */ C05096_cz hZ;

    C05046_cB(C05096_cz c05096_cz, Chunk chunk, boolean bl) {
        this.hZ = c05096_cz;
        this.ia = chunk;
        this.ib = bl;
    }

    @Override
    public void run() {
        this.ia.recheckGapsInternal(this.ib);
    }
}

