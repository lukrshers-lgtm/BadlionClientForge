/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.MessageToByteEncoder
 *  net.jpountz.xxhash.XXHashFactory
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.apache.logging.log4j.Marker
 *  org.apache.logging.log4j.MarkerManager
 */
package net.minecraft.util;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.io.IOException;
import java.net.InetAddress;
import net.badlion.a.C03365_aN;
import net.badlion.a.C03897_afS;
import net.badlion.a.C05125_db;
import net.badlion.client.Wrapper;
import net.jpountz.xxhash.XXHashFactory;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.login.client.C00PacketLoginStart;
import net.minecraft.network.login.client.C01PacketEncryptionResponse;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import net.minecraft.network.play.client.C11PacketEnchantItem;
import net.minecraft.network.play.client.C12PacketUpdateSign;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.network.play.client.C15PacketClientSettings;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.network.play.client.C18PacketSpectate;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class MessageSerializer
extends MessageToByteEncoder<Packet> {
    private static final Logger logger = LogManager.getLogger();
    private static final Marker RECEIVED_PACKET_MARKER = MarkerManager.getMarker((String)"PACKET_SENT", (Marker)NetworkManager.logMarkerPackets);
    private final EnumPacketDirection direction;
    private int packet = 0;
    private final StringBuilder packetHash = new StringBuilder();
    private final XXHashFactory factory = XXHashFactory.fastestInstance();
    private int currentIndex;

    public MessageSerializer(EnumPacketDirection enumPacketDirection) {
        this.direction = enumPacketDirection;
    }

    protected void encode(ChannelHandlerContext channelHandlerContext, Packet packet, ByteBuf byteBuf) {
        Object object;
        Integer n = ((EnumConnectionState)((Object)channelHandlerContext.channel().attr(NetworkManager.attrKeyConnectionState).get())).getPacketId(this.direction, packet);
        if (logger.isDebugEnabled()) {
            logger.debug(RECEIVED_PACKET_MARKER, "OUT: [{}:{}] {}", new Object[]{channelHandlerContext.channel().attr(NetworkManager.attrKeyConnectionState).get(), n, packet.getClass().getName()});
        }
        if (n == null) {
            throw new IOException("Can't serialize unregistered packet");
        }
        PacketBuffer packetBuffer = new PacketBuffer(byteBuf);
        packetBuffer.writeVarIntToBuffer(n);
        try {
            packet.writePacketData(packetBuffer);
        }
        catch (Throwable throwable) {
            logger.error((Object)throwable);
        }
        try {
            object = C05125_db.getInstance().fC();
            if (((C03897_afS)object).isRecording() && (this.isPlayPacket(packet) || this.isLoginPacket(packet))) {
                ((C03897_afS)object).a(new C03365_aN(packet));
            }
        }
        catch (Exception exception) {
            LogManager.getLogger().catching((Throwable)exception);
        }
        boolean bl = true;
        if (bl && Wrapper.getInstance().currentPremiumConnection != null && Wrapper.getInstance().isPremium()) {
            object = InetAddress.getByName(Wrapper.getInstance().currentPremiumConnection.split(":")[0]).getHostAddress() + ":" + Wrapper.getInstance().currentPremiumConnection.split(":")[1];
            if (channelHandlerContext.channel().remoteAddress().toString().split("/")[1].equalsIgnoreCase((String)object) && this.isPlayPacket(packet)) {
                ByteBuf byteBuf2 = byteBuf;
                int n2 = this.factory.hash32().hash(byteBuf2.nioBuffer(), 0);
                this.packetHash.append(n2);
                if (++this.packet >= 2000) {
                    Wrapper.getInstance().sendClientToServer(this.packetHash.toString(), this.currentIndex);
                    ++this.currentIndex;
                    this.packetHash.setLength(0);
                    this.packet = 0;
                }
            }
        }
    }

    public boolean isPlayPacket(Packet packet) {
        return packet instanceof C00PacketKeepAlive || packet instanceof C01PacketChatMessage || packet instanceof C02PacketUseEntity || packet instanceof C03PacketPlayer || packet instanceof C07PacketPlayerDigging || packet instanceof C08PacketPlayerBlockPlacement || packet instanceof C09PacketHeldItemChange || packet instanceof C0APacketAnimation || packet instanceof C0BPacketEntityAction || packet instanceof C0CPacketInput || packet instanceof C0DPacketCloseWindow || packet instanceof C0EPacketClickWindow || packet instanceof C0FPacketConfirmTransaction || packet instanceof C10PacketCreativeInventoryAction || packet instanceof C11PacketEnchantItem || packet instanceof C12PacketUpdateSign || packet instanceof C13PacketPlayerAbilities || packet instanceof C14PacketTabComplete || packet instanceof C15PacketClientSettings || packet instanceof C16PacketClientStatus || packet instanceof C17PacketCustomPayload || packet instanceof C18PacketSpectate || packet instanceof C19PacketResourcePackStatus;
    }

    public boolean isLoginPacket(Packet packet) {
        return packet instanceof C00PacketLoginStart || packet instanceof C01PacketEncryptionResponse;
    }

    protected /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, Object object, ByteBuf byteBuf) {
        this.encode(channelHandlerContext, (Packet)object, byteBuf);
    }
}

