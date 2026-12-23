/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package net.hypixel.modapi.packet.impl.serverbound;

import net.hypixel.modapi.packet.impl.serverbound.ServerboundVersionedPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus;

public class ServerboundPingPacket
extends ServerboundVersionedPacket {
    private static final int CURRENT_VERSION = 1;

    public ServerboundPingPacket() {
        super(1);
    }

    @ApiStatus.Internal
    public ServerboundPingPacket(PacketSerializer packetSerializer) {
        super(packetSerializer);
    }
}

