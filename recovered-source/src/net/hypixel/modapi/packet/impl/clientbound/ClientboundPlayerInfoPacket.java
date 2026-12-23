/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.Nullable
 */
package net.hypixel.modapi.packet.impl.clientbound;

import java.util.Optional;
import net.hypixel.data.rank.MonthlyPackageRank;
import net.hypixel.data.rank.PackageRank;
import net.hypixel.data.rank.PlayerRank;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundVersionedPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

public class ClientboundPlayerInfoPacket
extends ClientboundVersionedPacket {
    private static final int CURRENT_VERSION = 1;
    private PlayerRank playerRank;
    private PackageRank packageRank;
    private MonthlyPackageRank monthlyPackageRank;
    @Nullable
    private String prefix;

    @ApiStatus.Internal
    public ClientboundPlayerInfoPacket(PlayerRank playerRank, PackageRank packageRank, MonthlyPackageRank monthlyPackageRank, @Nullable String string) {
        super(1);
        this.playerRank = playerRank;
        this.packageRank = packageRank;
        this.monthlyPackageRank = monthlyPackageRank;
        this.prefix = string;
    }

    @ApiStatus.Internal
    public ClientboundPlayerInfoPacket(PacketSerializer packetSerializer) {
        super(packetSerializer);
    }

    @Override
    protected boolean read(PacketSerializer packetSerializer) {
        if (!super.read(packetSerializer)) {
            return false;
        }
        this.playerRank = PlayerRank.getById(packetSerializer.readVarInt()).orElseThrow(() -> new IllegalArgumentException("Invalid player rank ID"));
        this.packageRank = PackageRank.getById(packetSerializer.readVarInt()).orElseThrow(() -> new IllegalArgumentException("Invalid package rank ID"));
        this.monthlyPackageRank = MonthlyPackageRank.getById(packetSerializer.readVarInt()).orElseThrow(() -> new IllegalArgumentException("Invalid monthly package rank ID"));
        this.prefix = packetSerializer.readOptionally(PacketSerializer::readString);
        return true;
    }

    @Override
    public void write(PacketSerializer packetSerializer) {
        super.write(packetSerializer);
        packetSerializer.writeVarInt(this.playerRank.getId());
        packetSerializer.writeVarInt(this.packageRank.getId());
        packetSerializer.writeVarInt(this.monthlyPackageRank.getId());
        packetSerializer.writeOptionally(this.prefix, PacketSerializer::writeString);
    }

    @Override
    protected int getLatestVersion() {
        return 1;
    }

    public PlayerRank getPlayerRank() {
        return this.playerRank;
    }

    public PackageRank getPackageRank() {
        return this.packageRank;
    }

    public MonthlyPackageRank getMonthlyPackageRank() {
        return this.monthlyPackageRank;
    }

    public Optional<String> getPrefix() {
        return Optional.ofNullable(this.prefix);
    }

    @Override
    public String toString() {
        return "ClientboundPlayerInfoPacket{playerRank=" + (Object)((Object)this.playerRank) + ", packageRank=" + (Object)((Object)this.packageRank) + ", monthlyPackageRank=" + (Object)((Object)this.monthlyPackageRank) + ", prefix='" + this.prefix + '\'' + "} " + super.toString();
    }
}

