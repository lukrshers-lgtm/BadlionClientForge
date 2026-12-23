/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.Unpooled
 */
package net.badlion.a;

import io.netty.buffer.Unpooled;
import net.badlion.a.C05019_bb;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityCommandBlock;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class C05020_bc
extends C05019_bb {
    @Override
    public boolean a(EntityPlayer entityPlayer, World world, BlockPos blockPos, World world2, BlockPos blockPos2) {
        TileEntity tileEntity = world.getTileEntity(blockPos);
        TileEntity tileEntity2 = world2.getTileEntity(blockPos2);
        if (tileEntity instanceof TileEntityCommandBlock && tileEntity2 instanceof TileEntityCommandBlock) {
            CommandBlockLogic commandBlockLogic = ((TileEntityCommandBlock)tileEntity).getCommandBlockLogic();
            CommandBlockLogic commandBlockLogic2 = ((TileEntityCommandBlock)tileEntity2).getCommandBlockLogic();
            if (!commandBlockLogic.getCommand().equals(commandBlockLogic2.getCommand())) {
                PacketBuffer packetBuffer = new PacketBuffer(Unpooled.buffer());
                packetBuffer.writeByte(commandBlockLogic2.func_145751_f());
                commandBlockLogic2.func_145757_a(packetBuffer);
                packetBuffer.writeString(commandBlockLogic.getCommand());
                packetBuffer.writeBoolean(commandBlockLogic2.shouldTrackOutput());
                return this.c(new C17PacketCustomPayload("MC|AdvCmd", packetBuffer));
            }
        }
        return false;
    }
}

