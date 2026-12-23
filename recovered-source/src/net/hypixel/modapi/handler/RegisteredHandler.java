/*
 * Decompiled with CFR 0.152.
 */
package net.hypixel.modapi.handler;

import net.hypixel.modapi.handler.ErrorHandler;
import net.hypixel.modapi.packet.ClientboundHypixelPacket;

public interface RegisteredHandler<T extends ClientboundHypixelPacket> {
    public void onError(ErrorHandler var1);
}

