/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package net.hypixel.modapi.packet.impl.clientbound;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.C02744_aBO;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundVersionedPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus;

public class ClientboundPartyInfoPacket
extends ClientboundVersionedPacket {
    private static final int CURRENT_VERSION = 2;
    private boolean inParty;
    private Map<UUID, PartyMember> memberMap;

    @ApiStatus.Internal
    public ClientboundPartyInfoPacket(int n, boolean bl, Map<UUID, PartyMember> map) {
        super(n);
        if (n > 2) {
            throw new IllegalArgumentException("Version " + n + " is greater than the current version " + 2);
        }
        this.inParty = bl;
        this.memberMap = map;
    }

    @ApiStatus.Internal
    public ClientboundPartyInfoPacket(PacketSerializer packetSerializer) {
        super(packetSerializer);
    }

    @Override
    protected boolean read(PacketSerializer packetSerializer) {
        if (!super.read(packetSerializer)) {
            return false;
        }
        this.inParty = packetSerializer.readBoolean();
        if (!this.inParty) {
            this.memberMap = Collections.emptyMap();
            return true;
        }
        int n = packetSerializer.readVarInt();
        HashMap<UUID, PartyMember> hashMap = new HashMap<UUID, PartyMember>(n);
        for (int i = 0; i < n; ++i) {
            PartyMember partyMember = new PartyMember(packetSerializer);
            hashMap.put(partyMember.getUuid(), partyMember);
        }
        this.memberMap = Collections.unmodifiableMap(hashMap);
        return true;
    }

    @Override
    public void write(PacketSerializer packetSerializer) {
        super.write(packetSerializer);
        if (this.version == 1) {
            Optional<UUID> optional = this.getLeader();
            if (!optional.isPresent()) {
                packetSerializer.writeBoolean(false);
                return;
            }
            packetSerializer.writeBoolean(true);
            packetSerializer.writeUuid(optional.get());
            Set<UUID> set = this.getMembers();
            packetSerializer.writeVarInt(set.size());
            for (UUID uUID : set) {
                packetSerializer.writeUuid(uUID);
            }
            return;
        }
        packetSerializer.writeBoolean(this.inParty);
        if (!this.inParty) {
            return;
        }
        packetSerializer.writeVarInt(this.memberMap.size());
        for (PartyMember partyMember : this.memberMap.values()) {
            partyMember.write(packetSerializer);
        }
    }

    @Override
    protected int getLatestVersion() {
        return 2;
    }

    public boolean isInParty() {
        return this.inParty;
    }

    public Optional<UUID> getLeader() {
        if (!this.inParty) {
            return Optional.empty();
        }
        return this.memberMap.values().stream().filter(partyMember -> partyMember.getRole() == PartyRole.LEADER).map(PartyMember::getUuid).findFirst();
    }

    public Set<UUID> getMembers() {
        return this.memberMap.keySet();
    }

    public Map<UUID, PartyMember> getMemberMap() {
        return this.memberMap;
    }

    @Override
    public String toString() {
        return "ClientboundPartyInfoPacket{inParty=" + this.inParty + ", memberMap=" + this.memberMap + "} " + super.toString();
    }

    @C02744_aBO
    public static enum PartyRole {
        LEADER,
        MOD,
        MEMBER;

        private static final PartyRole[] VALUES;

        static {
            VALUES = PartyRole.values();
        }
    }

    public static class PartyMember {
        private final UUID uuid;
        private final PartyRole role;

        @ApiStatus.Internal
        public PartyMember(UUID uUID, PartyRole partyRole) {
            this.uuid = uUID;
            this.role = partyRole;
        }

        @ApiStatus.Internal
        PartyMember(PacketSerializer packetSerializer) {
            this.uuid = packetSerializer.readUuid();
            this.role = PartyRole.VALUES[packetSerializer.readVarInt()];
        }

        void write(PacketSerializer packetSerializer) {
            packetSerializer.writeUuid(this.uuid);
            packetSerializer.writeVarInt(this.role.ordinal());
        }

        public UUID getUuid() {
            return this.uuid;
        }

        public PartyRole getRole() {
            return this.role;
        }

        public String toString() {
            return "PartyMember{uuid=" + this.uuid + ", role=" + (Object)((Object)this.role) + '}';
        }
    }
}

