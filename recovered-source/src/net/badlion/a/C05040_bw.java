/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05016_bY;
import net.badlion.a.C05026_bi;
import net.badlion.a.C05028_bk;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

class C05040_bw
implements C05026_bi {
    final /* synthetic */ C05028_bk fI;

    C05040_bw(C05028_bk c05028_bk) {
        this.fI = c05028_bk;
    }

    @Override
    public boolean a(IBlockState iBlockState, EntityPlayer entityPlayer, BlockPos blockPos, World world) {
        EnumFacing enumFacing = (EnumFacing)C05016_bY.b(iBlockState, "facing");
        return enumFacing == BlockPistonBase.getFacingFromEntity(world, blockPos, entityPlayer);
    }
}

