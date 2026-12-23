/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package net.hypixel.modapi.packet.impl;

import net.hypixel.modapi.packet.HypixelPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus;

public abstract class VersionedPacket
implements HypixelPacket {
    protected int version;

    @ApiStatus.Internal
    public VersionedPacket(int n) {
        this.version = n;
    }

    @ApiStatus.Internal
    public VersionedPacket(PacketSerializer packetSerializer) {
        this.read(packetSerializer);
    }

    protected abstract boolean read(PacketSerializer var1);

    @Override
    public void write(PacketSerializer packetSerializer) {
        packetSerializer.writeVarInt(this.version);
    }

    public int getVersion() {
        return this.version;
    }

    public String toString() {
        return "VersionedPacket{version=" + this.version + '}';
    }
}

