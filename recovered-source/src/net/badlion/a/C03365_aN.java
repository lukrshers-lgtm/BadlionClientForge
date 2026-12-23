/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 */
package net.badlion.a;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import net.badlion.a.C03958_aga;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.login.client.C00PacketLoginStart;
import net.minecraft.network.login.client.C01PacketEncryptionResponse;
import net.minecraft.network.login.server.S00PacketDisconnect;
import net.minecraft.network.login.server.S01PacketEncryptionRequest;
import net.minecraft.network.login.server.S02PacketLoginSuccess;
import net.minecraft.network.login.server.S03PacketEnableCompression;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S46PacketSetCompressionLevel;

public class C03365_aN
implements C03958_aga {
    private Packet fd;

    public C03365_aN(Packet packet) {
        this.fd = packet;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public byte[] ds() {
        ByteBuf byteBuf = null;
        try {
            byteBuf = Unpooled.buffer();
            PacketBuffer packetBuffer = new PacketBuffer(byteBuf);
            EnumConnectionState enumConnectionState = EnumConnectionState.getFromPacket(this.fd);
            int n = enumConnectionState.getPacketId(EnumPacketDirection.CLIENTBOUND, this.fd);
            packetBuffer.writeVarIntToBuffer(n);
            this.fd.writePacketData(packetBuffer);
            byteBuf.readerIndex(0);
            byte[] byArray = new byte[byteBuf.readableBytes()];
            byteBuf.readBytes(byArray);
            byte[] byArray2 = byArray;
            return byArray2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            if (byteBuf != null) {
                byteBuf.release();
            }
        }
        return null;
    }

    @Override
    public boolean dt() {
        return this.fd instanceof S46PacketSetCompressionLevel;
    }

    @Override
    public int getCompressionThreshold() {
        if (this.fd instanceof S46PacketSetCompressionLevel) {
            return ((S46PacketSetCompressionLevel)this.fd).getThreshold();
        }
        return 0;
    }

    @Override
    public boolean du() {
        return this.fd instanceof S03PacketEnableCompression;
    }

    @Override
    public boolean dv() {
        return this.fd instanceof S02PacketLoginSuccess;
    }

    @Override
    public boolean dw() {
        return this.fd instanceof S00PacketKeepAlive || this.fd instanceof C00PacketKeepAlive;
    }

    @Override
    public boolean dx() {
        return this.fd instanceof S0CPacketSpawnPlayer;
    }

    @Override
    public String dy() {
        if (this.fd instanceof S0CPacketSpawnPlayer) {
            return ((S0CPacketSpawnPlayer)this.fd).getPlayer().toString();
        }
        return "";
    }

    @Override
    public boolean dz() {
        return this.fd instanceof S00PacketDisconnect || this.fd instanceof S01PacketEncryptionRequest || this.fd instanceof S02PacketLoginSuccess || this.fd instanceof S03PacketEnableCompression || this.fd instanceof C00PacketLoginStart || this.fd instanceof C01PacketEncryptionResponse;
    }

    @Override
    public boolean dA() {
        return this.fd instanceof S08PacketPlayerPosLook;
    }

    @Override
    public boolean dB() {
        return this.fd instanceof S01PacketJoinGame;
    }

    @Override
    public boolean dC() {
        return this.fd instanceof S07PacketRespawn;
    }

    public Packet dD() {
        return this.fd;
    }
}

