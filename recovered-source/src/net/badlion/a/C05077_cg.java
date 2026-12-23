/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05076_cf;
import net.minecraft.world.World;
import net.minecraft.world.chunk.EmptyChunk;

class C05077_cg
extends EmptyChunk {
    final /* synthetic */ C05076_cf gV;

    C05077_cg(C05076_cf c05076_cf, World world, int n, int n2) {
        this.gV = c05076_cf;
        super(world, n, n2);
    }

    @Override
    public boolean isEmpty() {
        return false;
    }
}

