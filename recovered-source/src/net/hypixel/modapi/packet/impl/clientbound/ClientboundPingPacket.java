/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package net.hypixel.modapi.packet.impl.clientbound;

import net.hypixel.modapi.packet.impl.clientbound.ClientboundVersionedPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus;

public class ClientboundPingPacket
extends ClientboundVersionedPacket {
    private static final int CURRENT_VERSION = 1;
    private String response;

    @ApiStatus.Internal
    public ClientboundPingPacket(String string) {
        super(1);
        this.response = string;
    }

    @ApiStatus.Internal
    public ClientboundPingPacket(PacketSerializer packetSerializer) {
        super(packetSerializer);
    }

    @Override
    protected boolean read(PacketSerializer packetSerializer) {
        if (!super.read(packetSerializer)) {
            return false;
        }
        this.response = packetSerializer.readString();
        return true;
    }

    @Override
    public void write(PacketSerializer packetSerializer) {
        super.write(packetSerializer);
        packetSerializer.writeString(this.response);
    }

    @Override
    protected int getLatestVersion() {
        return 1;
    }

    public String getResponse() {
        return this.response;
    }

    @Override
    public String toString() {
        return "ClientboundPingPacket{response='" + this.response + '\'' + "} " + super.toString();
    }
}

