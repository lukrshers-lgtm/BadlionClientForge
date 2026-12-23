/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package net.hypixel.modapi.packet.impl.clientbound;

import net.hypixel.modapi.packet.ClientboundHypixelPacket;
import net.hypixel.modapi.packet.impl.VersionedPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus;

public abstract class ClientboundVersionedPacket
extends VersionedPacket
implements ClientboundHypixelPacket {
    @ApiStatus.Internal
    public ClientboundVersionedPacket(int n) {
        super(n);
    }

    @ApiStatus.Internal
    public ClientboundVersionedPacket(PacketSerializer packetSerializer) {
        super(packetSerializer);
    }

    @Override
    protected boolean read(PacketSerializer packetSerializer) {
        this.version = packetSerializer.readVarInt();
        return this.isExpectedVersion();
    }

    @Override
    public void write(PacketSerializer packetSerializer) {
        packetSerializer.writeVarInt(this.version);
    }

    protected abstract int getLatestVersion();

    @ApiStatus.Internal
    public boolean isExpectedVersion() {
        return this.getVersion() == this.getLatestVersion();
    }
}

