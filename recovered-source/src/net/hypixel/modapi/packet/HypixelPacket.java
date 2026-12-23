/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package net.hypixel.modapi.packet;

import net.hypixel.modapi.HypixelModAPI;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus;

public interface HypixelPacket {
    @ApiStatus.Internal
    public void write(PacketSerializer var1);

    @ApiStatus.Internal
    default public String getIdentifier() {
        return HypixelModAPI.getInstance().getRegistry().getIdentifier(this.getClass());
    }
}

