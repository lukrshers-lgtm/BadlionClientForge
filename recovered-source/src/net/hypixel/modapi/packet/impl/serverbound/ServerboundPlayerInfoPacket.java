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

public class ServerboundPlayerInfoPacket
extends ServerboundVersionedPacket {
    private static final int CURRENT_VERSION = 1;

    public ServerboundPlayerInfoPacket() {
        super(1);
    }

    @ApiStatus.Internal
    public ServerboundPlayerInfoPacket(PacketSerializer packetSerializer) {
        super(packetSerializer);
    }
}

