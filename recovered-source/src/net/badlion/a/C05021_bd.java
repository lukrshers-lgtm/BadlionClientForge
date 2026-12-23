/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import net.badlion.a.C05019_bb;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.client.C12PacketUpdateSign;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.World;

public class C05021_bd
extends C05019_bb {
    @Override
    public boolean a(EntityPlayer entityPlayer, World world, BlockPos blockPos, World world2, BlockPos blockPos2) {
        Object[] objectArray;
        Object[] objectArray2;
        TileEntity tileEntity = world.getTileEntity(blockPos);
        TileEntity tileEntity2 = world2.getTileEntity(blockPos2);
        if (tileEntity instanceof TileEntitySign && tileEntity2 instanceof TileEntitySign && !Arrays.equals(objectArray2 = ((TileEntitySign)tileEntity).signText, objectArray = ((TileEntitySign)tileEntity2).signText)) {
            return this.c(new C12PacketUpdateSign(blockPos2, (IChatComponent[])objectArray2));
        }
        return false;
    }
}

