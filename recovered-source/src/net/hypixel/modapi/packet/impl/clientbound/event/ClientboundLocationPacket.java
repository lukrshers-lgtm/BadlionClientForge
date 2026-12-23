/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.Nullable
 */
package net.hypixel.modapi.packet.impl.clientbound.event;

import java.util.Optional;
import net.hypixel.data.type.ServerType;
import net.hypixel.modapi.packet.EventPacket;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundVersionedPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

public class ClientboundLocationPacket
extends ClientboundVersionedPacket
implements EventPacket {
    public static final int CURRENT_VERSION = 1;
    private String serverName;
    @Nullable
    private ServerType serverType;
    @Nullable
    private String lobbyName;
    @Nullable
    private String mode;
    @Nullable
    private String map;

    @ApiStatus.Internal
    public ClientboundLocationPacket(String string, @Nullable ServerType serverType, @Nullable String string2, @Nullable String string3, @Nullable String string4) {
        super(1);
        this.serverName = string;
        this.serverType = serverType;
        this.lobbyName = string2;
        this.mode = string3;
        this.map = string4;
    }

    @ApiStatus.Internal
    public ClientboundLocationPacket(PacketSerializer packetSerializer) {
        super(packetSerializer);
    }

    @Override
    protected boolean read(PacketSerializer packetSerializer) {
        if (!super.read(packetSerializer)) {
            return false;
        }
        this.serverName = packetSerializer.readString();
        this.serverType = packetSerializer.readOptional(PacketSerializer::readString).flatMap(ServerType::valueOf).orElse(null);
        this.lobbyName = packetSerializer.readOptionally(PacketSerializer::readString);
        this.mode = packetSerializer.readOptionally(PacketSerializer::readString);
        this.map = packetSerializer.readOptionally(PacketSerializer::readString);
        return true;
    }

    @Override
    public void write(PacketSerializer packetSerializer2) {
        super.write(packetSerializer2);
        packetSerializer2.writeString(this.serverName);
        packetSerializer2.writeOptionally(this.serverType, (packetSerializer, serverType) -> packetSerializer.writeString(serverType.name()));
        packetSerializer2.writeOptionally(this.lobbyName, PacketSerializer::writeString);
        packetSerializer2.writeOptionally(this.mode, PacketSerializer::writeString);
        packetSerializer2.writeOptionally(this.map, PacketSerializer::writeString);
    }

    @Override
    protected int getLatestVersion() {
        return 1;
    }

    public String getServerName() {
        return this.serverName;
    }

    public Optional<ServerType> getServerType() {
        return Optional.ofNullable(this.serverType);
    }

    public Optional<String> getLobbyName() {
        return Optional.ofNullable(this.lobbyName);
    }

    public Optional<String> getMode() {
        return Optional.ofNullable(this.mode);
    }

    public Optional<String> getMap() {
        return Optional.ofNullable(this.map);
    }

    @Override
    public String toString() {
        return "ClientboundLocationPacket{serverName='" + this.serverName + '\'' + ", serverType='" + this.serverType + '\'' + ", lobbyName='" + this.lobbyName + '\'' + ", mode='" + this.mode + '\'' + ", map='" + this.map + '\'' + "} " + super.toString();
    }
}

