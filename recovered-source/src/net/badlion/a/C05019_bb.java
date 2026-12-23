/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public abstract class C05019_bb {
    protected final Minecraft minecraft = Minecraft.getMinecraft();

    public abstract boolean a(EntityPlayer var1, World var2, BlockPos var3, World var4, BlockPos var5);

    public final <T extends INetHandler> boolean c(Packet<T> packet) {
        NetHandlerPlayClient netHandlerPlayClient = this.minecraft.getNetHandler();
        if (netHandlerPlayClient == null) {
            return false;
        }
        netHandlerPlayClient.addToSendQueue(packet);
        return true;
    }
}

