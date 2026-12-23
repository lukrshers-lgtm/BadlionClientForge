/*
 * Decompiled with CFR 0.152.
 */
package net.hypixel.modapi.handler;

import net.hypixel.modapi.packet.ClientboundHypixelPacket;

@FunctionalInterface
public interface ClientboundPacketHandler<T extends ClientboundHypixelPacket> {
    public void handle(T var1);
}

