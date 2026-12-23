/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05096_cz;
import net.minecraft.util.BlockPos;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;

class C05045_cA
implements Runnable {
    final /* synthetic */ World hW;
    final /* synthetic */ EnumSkyBlock hX;
    final /* synthetic */ BlockPos hY;
    final /* synthetic */ C05096_cz hZ;

    C05045_cA(C05096_cz c05096_cz, World world, EnumSkyBlock enumSkyBlock, BlockPos blockPos) {
        this.hZ = c05096_cz;
        this.hW = world;
        this.hX = enumSkyBlock;
        this.hY = blockPos;
    }

    @Override
    public void run() {
        this.hW.checkLightForInternal(this.hX, this.hY);
    }
}

