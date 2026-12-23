/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package net.hypixel.modapi;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import net.hypixel.modapi.error.ErrorReason;
import net.hypixel.modapi.handler.ClientboundPacketHandler;
import net.hypixel.modapi.handler.ErrorHandler;
import net.hypixel.modapi.handler.RegisteredHandler;
import net.hypixel.modapi.packet.ClientboundHypixelPacket;
import net.hypixel.modapi.packet.EventPacket;
import net.hypixel.modapi.packet.HypixelPacket;
import net.hypixel.modapi.packet.PacketRegistry;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundHelloPacket;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundPartyInfoPacket;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundPingPacket;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundPlayerInfoPacket;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundVersionedPacket;
import net.hypixel.modapi.packet.impl.clientbound.event.ClientboundLocationPacket;
import net.hypixel.modapi.packet.impl.serverbound.ServerboundPartyInfoPacket;
import net.hypixel.modapi.packet.impl.serverbound.ServerboundPingPacket;
import net.hypixel.modapi.packet.impl.serverbound.ServerboundPlayerInfoPacket;
import net.hypixel.modapi.packet.impl.serverbound.ServerboundRegisterPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus;

public class HypixelModAPI {
    private static final HypixelModAPI INSTANCE = new HypixelModAPI();
    private final PacketRegistry registry = new PacketRegistry();
    private final Map<String, Collection<RegisteredHandlerImpl<?>>> handlers = new ConcurrentHashMap();
    private final Set<String> subscribedEvents = ConcurrentHashMap.newKeySet();
    private Set<String> lastSubscribedEvents = Collections.emptySet();
    private Predicate<HypixelPacket> packetSender = null;

    public static HypixelModAPI getInstance() {
        return INSTANCE;
    }

    private HypixelModAPI() {
        this.registerHypixelPackets();
        this.registerEventPackets();
        this.registerDefaultHandler();
    }

    private void registerHypixelPackets() {
        this.registry.define("hypixel:hello").clientbound(ClientboundHelloPacket.class, ClientboundHelloPacket::new).register();
        this.registry.define("hypixel:ping").clientbound(ClientboundPingPacket.class, ClientboundPingPacket::new).serverbound(ServerboundPingPacket.class, ServerboundPingPacket::new).register();
        this.registry.define("hypixel:party_info").clientbound(ClientboundPartyInfoPacket.class, ClientboundPartyInfoPacket::new).serverbound(ServerboundPartyInfoPacket.class, ServerboundPartyInfoPacket::new).register();
        this.registry.define("hypixel:player_info").clientbound(ClientboundPlayerInfoPacket.class, ClientboundPlayerInfoPacket::new).serverbound(ServerboundPlayerInfoPacket.class, ServerboundPlayerInfoPacket::new).register();
        this.registry.define("hypixel:register").serverbound(ServerboundRegisterPacket.class, ServerboundRegisterPacket::new).register();
    }

    private void registerEventPackets() {
        this.registry.define("hyevent:location").clientBoundEvent(1, ClientboundLocationPacket.class, ClientboundLocationPacket::new).register();
    }

    private void registerDefaultHandler() {
        this.createHandler(ClientboundHelloPacket.class, clientboundHelloPacket -> this.sendRegisterPacket(true));
    }

    private void sendRegisterPacket(boolean bl) {
        if (this.packetSender == null) {
            return;
        }
        if (this.lastSubscribedEvents.equals(this.subscribedEvents) && (!bl || this.subscribedEvents.isEmpty())) {
            return;
        }
        HashSet<String> hashSet = new HashSet<String>(this.subscribedEvents);
        if (this.sendPacket(new ServerboundRegisterPacket(this.registry, hashSet))) {
            this.lastSubscribedEvents = hashSet;
        }
    }

    @ApiStatus.Internal
    public PacketRegistry getRegistry() {
        return this.registry;
    }

    @ApiStatus.Internal
    public void handle(String string, PacketSerializer packetSerializer) {
        if (this.handlers.isEmpty()) {
            return;
        }
        if (!this.registry.isRegistered(string)) {
            return;
        }
        if (!packetSerializer.readBoolean()) {
            ErrorReason errorReason = ErrorReason.getById(packetSerializer.readVarInt());
            this.handleError(string, errorReason);
            return;
        }
        ClientboundHypixelPacket clientboundHypixelPacket = this.registry.createClientboundPacket(string, packetSerializer);
        if (clientboundHypixelPacket instanceof ClientboundVersionedPacket && !((ClientboundVersionedPacket)clientboundHypixelPacket).isExpectedVersion()) {
            return;
        }
        this.handle(clientboundHypixelPacket);
    }

    @ApiStatus.Internal
    public void handle(ClientboundHypixelPacket clientboundHypixelPacket) {
        Collection<RegisteredHandlerImpl<?>> collection = this.handlers.get(clientboundHypixelPacket.getIdentifier());
        if (collection == null) {
            return;
        }
        for (RegisteredHandlerImpl<?> registeredHandlerImpl : collection) {
            registeredHandlerImpl.handle(clientboundHypixelPacket);
        }
    }

    @ApiStatus.Internal
    public void handleError(String string, ErrorReason errorReason) {
        Collection<RegisteredHandlerImpl<?>> collection = this.handlers.get(string);
        if (collection == null) {
            return;
        }
        for (RegisteredHandlerImpl<?> registeredHandlerImpl : collection) {
            registeredHandlerImpl.handleError(errorReason);
        }
    }

    @ApiStatus.Internal
    public void setPacketSender(Predicate<HypixelPacket> predicate) {
        if (this.packetSender != null) {
            throw new IllegalArgumentException("Packet sender already set");
        }
        this.packetSender = predicate;
    }

    @Deprecated
    public <T extends ClientboundHypixelPacket> void registerHandler(Class<T> clazz, ClientboundPacketHandler<T> clientboundPacketHandler) {
        this.createHandler(clazz, clientboundPacketHandler);
    }

    public <T extends ClientboundHypixelPacket> RegisteredHandler<T> createHandler(Class<T> clazz, ClientboundPacketHandler<T> clientboundPacketHandler) {
        if (clazz == null) {
            throw new NullPointerException("packetClass cannot be null");
        }
        if (clientboundPacketHandler == null) {
            throw new NullPointerException("handler cannot be null");
        }
        RegisteredHandlerImpl<T> registeredHandlerImpl = new RegisteredHandlerImpl<T>(clientboundPacketHandler);
        this.handlers.computeIfAbsent(this.getRegistry().getIdentifier(clazz), string -> new CopyOnWriteArrayList()).add(registeredHandlerImpl);
        return registeredHandlerImpl;
    }

    public void subscribeToEventPacket(Class<? extends EventPacket> clazz) {
        if (this.subscribedEvents.add(this.getRegistry().getIdentifier(clazz))) {
            this.sendRegisterPacket(false);
        }
    }

    public boolean sendPacket(HypixelPacket hypixelPacket) {
        if (this.packetSender == null) {
            throw new IllegalStateException("Packet sender not set");
        }
        return this.packetSender.test(hypixelPacket);
    }

    private static class RegisteredHandlerImpl<T extends ClientboundHypixelPacket>
    implements RegisteredHandler<T> {
        private final ClientboundPacketHandler<T> handler;
        private ErrorHandler errorHandler;

        RegisteredHandlerImpl(ClientboundPacketHandler<T> clientboundPacketHandler) {
            this.handler = clientboundPacketHandler;
        }

        @Override
        public void onError(ErrorHandler errorHandler) {
            if (this.errorHandler != null) {
                throw new IllegalStateException("Error handler already set");
            }
            this.errorHandler = errorHandler;
        }

        void handle(ClientboundHypixelPacket clientboundHypixelPacket) {
            this.handler.handle(clientboundHypixelPacket);
        }

        void handleError(ErrorReason errorReason) {
            if (this.errorHandler != null) {
                this.errorHandler.onError(errorReason);
            }
        }
    }
}

