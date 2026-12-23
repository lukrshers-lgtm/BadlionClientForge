/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.badlion.a.C05045_cA;
import net.badlion.a.C05046_cB;
import net.badlion.a.C05068_cX;
import net.minecraft.util.BlockPos;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

public class C05096_cz {
    public final ExecutorService hV = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("BLC-Lighting-Thread-%d").build());

    public boolean a(EnumSkyBlock enumSkyBlock, BlockPos blockPos, World world) {
        BlockPos blockPos2 = C05068_cX.J(blockPos);
        this.hV.submit(new C05045_cA(this, world, enumSkyBlock, blockPos2));
        return world.isAreaLoaded(blockPos, 17, false);
    }

    public void a(boolean bl, Chunk chunk) {
        this.hV.submit(new C05046_cB(this, chunk, bl));
    }
}

