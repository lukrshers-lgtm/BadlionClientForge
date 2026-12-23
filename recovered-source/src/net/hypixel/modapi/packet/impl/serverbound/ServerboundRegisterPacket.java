/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package net.hypixel.modapi.packet.impl.serverbound;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.hypixel.modapi.packet.PacketRegistry;
import net.hypixel.modapi.packet.impl.serverbound.ServerboundVersionedPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public class ServerboundRegisterPacket
extends ServerboundVersionedPacket {
    private static final int MAX_IDENTIFIER_LENGTH = 20;
    private static final int MAX_IDENTIFIERS = 5;
    private static final int CURRENT_VERSION = 1;
    private Map<String, Integer> subscribedEvents;

    public ServerboundRegisterPacket(PacketRegistry packetRegistry, Set<String> set) {
        super(1);
        this.subscribedEvents = packetRegistry.getEventVersions(set);
        if (this.subscribedEvents.size() > 5) {
            throw new IllegalArgumentException("wantedPackets cannot contain more than 5 identifiers");
        }
    }

    public ServerboundRegisterPacket(PacketSerializer packetSerializer) {
        super(packetSerializer);
    }

    @Override
    protected boolean read(PacketSerializer packetSerializer) {
        super.read(packetSerializer);
        int n = packetSerializer.readVarInt();
        if (n > 5) {
            throw new IllegalArgumentException("wantedPackets cannot contain more than 5 identifiers");
        }
        this.subscribedEvents = new HashMap<String, Integer>(n);
        for (int i = 0; i < n; ++i) {
            this.subscribedEvents.put(packetSerializer.readString(20), packetSerializer.readVarInt());
        }
        return true;
    }

    @Override
    public void write(PacketSerializer packetSerializer) {
        super.write(packetSerializer);
        packetSerializer.writeVarInt(this.subscribedEvents.size());
        for (Map.Entry<String, Integer> entry : this.subscribedEvents.entrySet()) {
            packetSerializer.writeString(entry.getKey(), 20);
            packetSerializer.writeVarInt(entry.getValue());
        }
    }

    public Map<String, Integer> getSubscribedEvents() {
        return Collections.unmodifiableMap(this.subscribedEvents);
    }

    @Override
    public String toString() {
        return "ServerboundRegisterPacket{wantedPackets=" + this.subscribedEvents + "} " + super.toString();
    }
}

