/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02605_Yj;
import net.minecraft.world.ChunkCoordIntPair;

public class C03540_aQP
implements C02605_Yj {
    private ChunkCoordIntPair cXI;

    public C03540_aQP(ChunkCoordIntPair chunkCoordIntPair) {
        this.cXI = chunkCoordIntPair;
    }

    public ChunkCoordIntPair bJQ() {
        return this.cXI;
    }

    @Override
    public int ant() {
        return this.cXI.chunkXPos;
    }

    @Override
    public int anu() {
        return this.cXI.chunkZPos;
    }

    @Override
    public int anv() {
        return this.cXI.getXStart();
    }

    @Override
    public int anw() {
        return this.cXI.getZStart();
    }

    @Override
    public int anx() {
        return this.cXI.getXEnd();
    }

    @Override
    public int any() {
        return this.cXI.getZEnd();
    }
}

