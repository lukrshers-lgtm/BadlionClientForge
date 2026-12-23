/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package net.hypixel.modapi.packet.impl.clientbound;

import net.hypixel.data.region.Environment;
import net.hypixel.modapi.packet.ClientboundHypixelPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus;

public class ClientboundHelloPacket
implements ClientboundHypixelPacket {
    private final Environment environment;

    @ApiStatus.Internal
    public ClientboundHelloPacket(Environment environment) {
        this.environment = environment;
    }

    @ApiStatus.Internal
    public ClientboundHelloPacket(PacketSerializer packetSerializer) {
        this.environment = Environment.getById(packetSerializer.readVarInt()).orElseThrow(() -> new IllegalArgumentException("Invalid environment ID"));
        packetSerializer.discardRemaining();
    }

    @Override
    public void write(PacketSerializer packetSerializer) {
        packetSerializer.writeVarInt(this.environment.getId());
    }

    public Environment getEnvironment() {
        return this.environment;
    }

    public String toString() {
        return "ClientboundHelloPacket{environment=" + (Object)((Object)this.environment) + '}';
    }
}

