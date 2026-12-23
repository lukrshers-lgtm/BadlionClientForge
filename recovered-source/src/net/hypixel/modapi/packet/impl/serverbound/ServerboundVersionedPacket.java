/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package net.hypixel.modapi.packet.impl.serverbound;

import net.hypixel.modapi.packet.HypixelPacket;
import net.hypixel.modapi.packet.impl.VersionedPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus;

public abstract class ServerboundVersionedPacket
extends VersionedPacket
implements HypixelPacket {
    @ApiStatus.Internal
    public ServerboundVersionedPacket(int n) {
        super(n);
    }

    @ApiStatus.Internal
    public ServerboundVersionedPacket(PacketSerializer packetSerializer) {
        super(packetSerializer);
    }

    @Override
    protected boolean read(PacketSerializer packetSerializer) {
        this.version = packetSerializer.readVarInt();
        return true;
    }

    @Override
    public void write(PacketSerializer packetSerializer) {
        packetSerializer.writeVarInt(this.version);
    }
}

