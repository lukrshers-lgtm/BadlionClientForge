/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.Unpooled
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandler$Sharable
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.SimpleChannelInboundHandler
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import net.badlion.a.C03257_aKy;
import net.badlion.a.C05125_db;
import net.badlion.a.C05211_fH;
import net.badlion.a.C05212_fI;
import net.hypixel.modapi.HypixelModAPI;
import net.hypixel.modapi.packet.HypixelPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05058_cN
extends C03257_aKy {
    private static final Logger LOGGER = LogManager.getLogger(C05058_cN.class);
    private NetHandlerPlayClient ix = null;

    @Override
    protected boolean sendPacket(HypixelPacket hypixelPacket) {
        if (this.ix == null || !this.ix.getNetworkManager().isChannelOpen()) {
            LOGGER.warn("Tried to send packet while not connected");
            return false;
        }
        PacketBuffer packetBuffer = new PacketBuffer(Unpooled.buffer());
        hypixelPacket.write(new PacketSerializer(packetBuffer));
        this.ix.addToSendQueue(new C17PacketCustomPayload(hypixelPacket.getIdentifier(), packetBuffer));
        return true;
    }

    @Override
    public void a(C05211_fH c05211_fH) {
        if (C05125_db.getInstance().fC().ayw()) {
            return;
        }
        NetworkManager networkManager = (NetworkManager)((Object)c05211_fH.lz().acY());
        this.ix = (NetHandlerPlayClient)networkManager.getNetHandler();
        networkManager.channel.pipeline().addBefore("packet_handler", "hypixel_mod_api_packet_handler", (ChannelHandler)N06385_a.iy);
    }

    @Override
    public void a(C05212_fI c05212_fI) {
        this.ix = null;
    }

    @ChannelHandler.Sharable
    private static class N06385_a
    extends SimpleChannelInboundHandler<Packet<?>> {
        private static final N06385_a iy = new N06385_a();

        private N06385_a() {
        }

        protected void b(ChannelHandlerContext channelHandlerContext, Packet<?> packet) {
            channelHandlerContext.fireChannelRead(packet);
            if (!(packet instanceof S3FPacketCustomPayload)) {
                return;
            }
            S3FPacketCustomPayload s3FPacketCustomPayload = (S3FPacketCustomPayload)packet;
            String string = s3FPacketCustomPayload.getChannelName();
            if (!HypixelModAPI.getInstance().getRegistry().isRegistered(string)) {
                return;
            }
            PacketBuffer packetBuffer = s3FPacketCustomPayload.getBufferData();
            packetBuffer.retain();
            C05125_db.jp.m(() -> {
                try {
                    HypixelModAPI.getInstance().handle(string, new PacketSerializer(packetBuffer));
                }
                catch (Exception exception) {
                    LOGGER.warn("Failed to handle packet {}", (Object)string, (Object)exception);
                }
                finally {
                    packetBuffer.release();
                }
            });
        }

        protected /* synthetic */ void channelRead0(ChannelHandlerContext channelHandlerContext, Object object) {
            this.b(channelHandlerContext, (Packet)object);
        }
    }
}

