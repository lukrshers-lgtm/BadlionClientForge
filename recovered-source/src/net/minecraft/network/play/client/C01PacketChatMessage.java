/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import net.badlion.a.C05125_db;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C01PacketChatMessage
implements Packet<INetHandlerPlayServer> {
    private String message;

    public C01PacketChatMessage() {
    }

    public C01PacketChatMessage(String string) {
        int n = C05125_db.getInstance().getActiveModProfile().getChat().bdJ();
        if (string.length() > n) {
            string = string.substring(0, n);
        }
        this.message = string;
    }

    @Override
    public void readPacketData(PacketBuffer packetBuffer) {
        this.message = packetBuffer.readStringFromBuffer(100);
    }

    @Override
    public void writePacketData(PacketBuffer packetBuffer) {
        packetBuffer.writeString(this.message);
    }

    @Override
    public void processPacket(INetHandlerPlayServer iNetHandlerPlayServer) {
        iNetHandlerPlayServer.processChatMessage(this);
    }

    public String getMessage() {
        return this.message;
    }
}

