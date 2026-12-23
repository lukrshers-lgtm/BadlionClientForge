/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02525_XI;
import net.badlion.a.C04785_awF;
import net.badlion.a.C04796_awQ;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.RegionRenderCache;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class C05000_bI
extends RegionRenderCache {
    private final Minecraft minecraft = Minecraft.getMinecraft();

    public C05000_bI(World world, BlockPos blockPos, BlockPos blockPos2, int n) {
        super(world, blockPos, blockPos2, n);
    }

    @Override
    public IBlockState getBlockState(BlockPos blockPos) {
        C04796_awQ c04796_awQ = C04785_awF.ckX;
        if (c04796_awQ == null) {
            return Blocks.air.getDefaultState();
        }
        WorldClient worldClient = this.minecraft.theWorld;
        C02525_XI c02525_XI = c04796_awQ.em();
        BlockPos blockPos2 = blockPos.add(c02525_XI.getX(), c02525_XI.getY(), c02525_XI.getZ());
        if (!worldClient.isAirBlock(blockPos2)) {
            return Blocks.air.getDefaultState();
        }
        return super.getBlockState(blockPos);
    }
}

