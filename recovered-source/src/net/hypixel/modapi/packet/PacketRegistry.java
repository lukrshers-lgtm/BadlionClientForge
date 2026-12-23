/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package net.hypixel.modapi.packet;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.hypixel.modapi.packet.ClientboundHypixelPacket;
import net.hypixel.modapi.packet.HypixelPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public class PacketRegistry {
    private final Map<String, Registration> registrations = new ConcurrentHashMap<String, Registration>();
    private final Map<Class<? extends HypixelPacket>, String> classToIdentifier = new ConcurrentHashMap<Class<? extends HypixelPacket>, String>();

    private void register(String string, int n, Class<? extends ClientboundHypixelPacket> clazz, Function<PacketSerializer, ? extends ClientboundHypixelPacket> function, Class<? extends HypixelPacket> clazz2, Function<PacketSerializer, ? extends HypixelPacket> function2) {
        this.registrations.put(string, new Registration(n, clazz, function, clazz2, function2));
        if (clazz != null) {
            this.classToIdentifier.put(clazz, string);
        }
        if (clazz2 != null) {
            this.classToIdentifier.put(clazz2, string);
        }
    }

    public RegistrationBuilder define(String string) {
        return new RegistrationBuilder(this, string);
    }

    private Registration getRegistration(String string) {
        Registration registration = this.registrations.get(string);
        if (registration == null) {
            throw new IllegalArgumentException("Unknown packet identifier: " + string);
        }
        return registration;
    }

    Collection<Registration> getRegistrations() {
        return this.registrations.values();
    }

    public ClientboundHypixelPacket createClientboundPacket(String string, PacketSerializer packetSerializer) {
        return (ClientboundHypixelPacket)this.getRegistration(string).clientPacketFactory.apply(packetSerializer);
    }

    public HypixelPacket createServerboundPacket(String string, PacketSerializer packetSerializer) {
        return (HypixelPacket)this.getRegistration(string).serverPacketFactory.apply(packetSerializer);
    }

    public boolean isRegistered(String string) {
        return this.registrations.containsKey(string);
    }

    public String getIdentifier(Class<? extends HypixelPacket> clazz) {
        return this.classToIdentifier.get(clazz);
    }

    public Set<String> getIdentifiers() {
        return Collections.unmodifiableSet(this.registrations.keySet());
    }

    public Set<String> getClientboundIdentifiers() {
        return Collections.unmodifiableSet(this.registrations.values().stream().filter(registration -> registration.getClientboundClazz() != null).map(registration -> this.classToIdentifier.get(registration.getClientboundClazz())).collect(Collectors.toSet()));
    }

    public Set<String> getServerboundIdentifiers() {
        return Collections.unmodifiableSet(this.registrations.values().stream().filter(registration -> registration.getServerboundClazz() != null).map(registration -> this.classToIdentifier.get(registration.getServerboundClazz())).collect(Collectors.toSet()));
    }

    public Map<String, Integer> getEventVersions(Set<String> set) {
        return set.stream().filter(this::isRegistered).filter(string -> this.getRegistration((String)string).getVersion() > 0).collect(Collectors.toMap(Function.identity(), string -> this.getRegistration((String)string).getVersion()));
    }

    static final class Registration {
        private final int version;
        private final Class<? extends ClientboundHypixelPacket> clientboundClazz;
        private final Function<PacketSerializer, ? extends ClientboundHypixelPacket> clientPacketFactory;
        private final Class<? extends HypixelPacket> serverboundClazz;
        private final Function<PacketSerializer, ? extends HypixelPacket> serverPacketFactory;

        public Registration(int n, Class<? extends ClientboundHypixelPacket> clazz, Function<PacketSerializer, ? extends ClientboundHypixelPacket> function, Class<? extends HypixelPacket> clazz2, Function<PacketSerializer, ? extends HypixelPacket> function2) {
            this.version = n;
            this.clientboundClazz = clazz;
            this.clientPacketFactory = function;
            this.serverboundClazz = clazz2;
            this.serverPacketFactory = function2;
        }

        int getVersion() {
            return this.version;
        }

        Class<? extends ClientboundHypixelPacket> getClientboundClazz() {
            return this.clientboundClazz;
        }

        Class<? extends HypixelPacket> getServerboundClazz() {
            return this.serverboundClazz;
        }

        public String toString() {
            return "Registration{clientboundClazz=" + this.clientboundClazz + ", serverboundClazz=" + this.serverboundClazz + '}';
        }
    }

    public static final class RegistrationBuilder {
        private final PacketRegistry registry;
        private final String identifier;
        private Class<? extends ClientboundHypixelPacket> clientboundClazz;
        private Function<PacketSerializer, ? extends ClientboundHypixelPacket> clientPacketFactory;
        private Class<? extends HypixelPacket> serverboundClazz;
        private Function<PacketSerializer, ? extends HypixelPacket> serverPacketFactory;
        private int version = 0;

        RegistrationBuilder(PacketRegistry packetRegistry, String string) {
            this.registry = packetRegistry;
            this.identifier = string;
        }

        public <T extends ClientboundHypixelPacket> RegistrationBuilder clientBoundEvent(int n, Class<T> clazz, Function<PacketSerializer, T> function) {
            this.version = n;
            this.clientboundClazz = clazz;
            this.clientPacketFactory = function;
            return this;
        }

        public <T extends ClientboundHypixelPacket> RegistrationBuilder clientbound(Class<T> clazz, Function<PacketSerializer, T> function) {
            this.clientboundClazz = clazz;
            this.clientPacketFactory = function;
            return this;
        }

        public <T extends HypixelPacket> RegistrationBuilder serverbound(Class<T> clazz, Function<PacketSerializer, T> function) {
            this.serverboundClazz = clazz;
            this.serverPacketFactory = function;
            return this;
        }

        public void register() {
            this.registry.register(this.identifier, this.version, this.clientboundClazz, this.clientPacketFactory, this.serverboundClazz, this.serverPacketFactory);
        }
    }
}

