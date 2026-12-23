/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.Executor;
import net.badlion.a.C02603_Yh;
import net.badlion.a.C02604_Yi;
import net.badlion.a.C02605_Yj;
import net.badlion.a.C03540_aQP;
import net.badlion.a.C03866_aeo;
import net.minecraft.world.chunk.Chunk;

public class C03539_aQO
implements C02603_Yh {
    private Chunk cXH;

    public C03539_aQO(Chunk chunk) {
        this.cXH = chunk;
    }

    public Chunk bJP() {
        return this.cXH;
    }

    @Override
    public boolean isLoaded() {
        return this.cXH.isLoaded();
    }

    @Override
    public C02605_Yj anr() {
        return new C03540_aQP(this.cXH.getChunkCoordIntPair());
    }

    @Override
    public void a(C03866_aeo.N04971_a n04971_a, Executor executor) {
    }

    @Override
    public C02604_Yi ans() {
        return null;
    }
}

