/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.GameProfile
 *  io.netty.bootstrap.Bootstrap
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelException
 *  io.netty.channel.ChannelFutureListener
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelInitializer
 *  io.netty.channel.ChannelOption
 *  io.netty.channel.EventLoopGroup
 *  io.netty.channel.SimpleChannelInboundHandler
 *  io.netty.channel.socket.nio.NioSocketChannel
 *  io.netty.util.concurrent.GenericFutureListener
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.network;

import com.google.common.base.Charsets;
import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.InetAddress;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C01668_H;
import net.badlion.a.C02533_XQ;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.ServerStatusResponse;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.status.INetHandlerStatusClient;
import net.minecraft.network.status.client.C00PacketServerQuery;
import net.minecraft.network.status.client.C01PacketPing;
import net.minecraft.network.status.server.S00PacketServerInfo;
import net.minecraft.network.status.server.S01PacketPong;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class OldServerPinger {
    private static final Splitter PING_RESPONSE_SPLITTER = Splitter.on((char)'\u0000').limit(6);
    private static final Logger logger = LogManager.getLogger();
    private final List<NetworkManager> pingDestinations = Collections.synchronizedList(Lists.newArrayList());

    public void ping(final ServerData serverData) {
        ServerAddress serverAddress = ServerAddress.fromString(serverData.serverIP);
        InetAddress inetAddress = InetAddress.getByName(serverAddress.getIP());
        final NetworkManager networkManager = NetworkManager.createNetworkManagerAndConnect(inetAddress, serverAddress.getPort(), false);
        serverData.serverMOTD = "Pinging...";
        serverData.playerList = null;
        networkManager.setNetHandler(new INetHandlerStatusClient(){
            private boolean field_147403_d = false;
            private boolean field_183009_e = false;
            private long field_175092_e = 0L;

            @Override
            public void handleServerInfo(S00PacketServerInfo s00PacketServerInfo) {
                if (this.field_183009_e) {
                    networkManager.closeChannel(new ChatComponentText("Received unrequested status"));
                } else {
                    CharSequence charSequence;
                    this.field_183009_e = true;
                    ServerStatusResponse serverStatusResponse = s00PacketServerInfo.getResponse();
                    serverData.serverMOTD = serverStatusResponse.getServerDescription() != null ? serverStatusResponse.getServerDescription().getFormattedText() : "";
                    if (serverStatusResponse.getProtocolVersionInfo() != null) {
                        serverData.gameVersion = serverStatusResponse.getProtocolVersionInfo().getName();
                        serverData.version = serverStatusResponse.getProtocolVersionInfo().getProtocol();
                    } else {
                        serverData.gameVersion = "Old";
                        serverData.version = 0;
                    }
                    if (serverStatusResponse.getPlayerCountData() != null) {
                        serverData.populationInfo = serverStatusResponse.getPlayerCountData().getOnlinePlayerCount() + "/" + serverStatusResponse.getPlayerCountData().getMaxPlayers();
                        if (ArrayUtils.isNotEmpty((Object[])serverStatusResponse.getPlayerCountData().getPlayers())) {
                            charSequence = new StringBuilder();
                            for (GameProfile gameProfile : serverStatusResponse.getPlayerCountData().getPlayers()) {
                                if (((StringBuilder)charSequence).length() > 0) {
                                    ((StringBuilder)charSequence).append("\n");
                                }
                                ((StringBuilder)charSequence).append(gameProfile.getName());
                            }
                            if (serverStatusResponse.getPlayerCountData().getPlayers().length < serverStatusResponse.getPlayerCountData().getOnlinePlayerCount()) {
                                if (((StringBuilder)charSequence).length() > 0) {
                                    ((StringBuilder)charSequence).append("\n");
                                }
                                ((StringBuilder)charSequence).append("... and ").append(serverStatusResponse.getPlayerCountData().getOnlinePlayerCount() - serverStatusResponse.getPlayerCountData().getPlayers().length).append(" more ...");
                            }
                            serverData.playerList = ((StringBuilder)charSequence).toString();
                        }
                    } else {
                        serverData.populationInfo = (Object)((Object)EnumChatFormatting.DARK_GRAY) + "???";
                    }
                    if (serverStatusResponse.getFavicon() != null) {
                        charSequence = serverStatusResponse.getFavicon();
                        if (((String)charSequence).startsWith("data:image/png;base64,")) {
                            serverData.setBase64EncodedIconData(((String)charSequence).substring("data:image/png;base64,".length()));
                        } else {
                            logger.error("Invalid server icon (unknown format)");
                        }
                    } else {
                        serverData.setBase64EncodedIconData(null);
                    }
                    this.field_175092_e = Minecraft.getSystemTime();
                    networkManager.sendPacket(new C01PacketPing(this.field_175092_e));
                    this.field_147403_d = true;
                }
            }

            @Override
            public void handlePong(S01PacketPong s01PacketPong) {
                long l = this.field_175092_e;
                long l2 = Minecraft.getSystemTime();
                serverData.pingToServer = l2 - l;
                networkManager.closeChannel(new ChatComponentText("Finished"));
            }

            @Override
            public void onDisconnect(IChatComponent iChatComponent) {
                if (!this.field_147403_d) {
                    logger.error("Can't ping " + serverData.serverIP + ": " + iChatComponent.getUnformattedText());
                    serverData.serverMOTD = (Object)((Object)EnumChatFormatting.DARK_RED) + "Can't connect to server.";
                    serverData.populationInfo = "";
                    serverData.pingToServer = -1L;
                    OldServerPinger.this.tryCompatibilityPing(serverData);
                } else if (serverData.pingToServer == -2L) {
                    serverData.pingToServer = -1L;
                }
            }
        });
        this.pingDestinations.add(networkManager);
        try {
            networkManager.sendPacket(new C00Handshake(47, serverAddress.getIP(), serverAddress.getPort(), EnumConnectionState.STATUS));
            networkManager.sendPacket(new C00PacketServerQuery());
        }
        catch (Throwable throwable) {
            logger.error((Object)throwable);
        }
        C02533_XQ.N03411_a n03411_a = C02533_XQ.eQ(serverData.serverIP);
        serverData.bacEnabled = n03411_a.isEnabled();
        serverData.bacName = n03411_a.getServerName();
        C01668_H.a(serverData, n03411_a);
    }

    private void tryCompatibilityPing(final ServerData serverData) {
        final ServerAddress serverAddress = ServerAddress.fromString(serverData.serverIP);
        Bootstrap bootstrap = (Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)NetworkManager.CLIENT_NIO_EVENTLOOP.getValue())).handler((ChannelHandler)new ChannelInitializer<Channel>(){

            protected void initChannel(Channel channel) {
                try {
                    channel.config().setOption(ChannelOption.TCP_NODELAY, (Object)true);
                }
                catch (ChannelException channelException) {
                    // empty catch block
                }
                channel.pipeline().addLast(new ChannelHandler[]{new SimpleChannelInboundHandler<ByteBuf>(){

                    /*
                     * WARNING - Removed try catching itself - possible behaviour change.
                     */
                    public void channelActive(ChannelHandlerContext channelHandlerContext) {
                        super.channelActive(channelHandlerContext);
                        ByteBuf byteBuf = Unpooled.buffer();
                        try {
                            byteBuf.writeByte(254);
                            byteBuf.writeByte(1);
                            byteBuf.writeByte(250);
                            char[] cArray = "MC|PingHost".toCharArray();
                            byteBuf.writeShort(cArray.length);
                            for (char c2 : cArray) {
                                byteBuf.writeChar((int)c2);
                            }
                            byteBuf.writeShort(7 + 2 * serverAddress.getIP().length());
                            byteBuf.writeByte(127);
                            cArray = serverAddress.getIP().toCharArray();
                            byteBuf.writeShort(cArray.length);
                            for (char c2 : cArray) {
                                byteBuf.writeChar((int)c2);
                            }
                            byteBuf.writeInt(serverAddress.getPort());
                            channelHandlerContext.channel().writeAndFlush((Object)byteBuf).addListener((GenericFutureListener)ChannelFutureListener.CLOSE_ON_FAILURE);
                        }
                        finally {
                            byteBuf.release();
                        }
                    }

                    protected void channelRead0(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) {
                        short s = byteBuf.readUnsignedByte();
                        if (s == 255) {
                            String string = new String(byteBuf.readBytes(byteBuf.readShort() * 2).array(), Charsets.UTF_16BE);
                            String[] stringArray = (String[])Iterables.toArray((Iterable)PING_RESPONSE_SPLITTER.split((CharSequence)string), String.class);
                            if ("\u00a71".equals(stringArray[0])) {
                                MathHelper.parseIntWithDefault(stringArray[1], 0);
                                String string2 = stringArray[2];
                                String string3 = stringArray[3];
                                int n = MathHelper.parseIntWithDefault(stringArray[4], -1);
                                int n2 = MathHelper.parseIntWithDefault(stringArray[5], -1);
                                serverData.version = -1;
                                serverData.gameVersion = string2;
                                serverData.serverMOTD = string3;
                                serverData.populationInfo = n + "/" + n2;
                            }
                        }
                        channelHandlerContext.close();
                    }

                    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable throwable) {
                        channelHandlerContext.close();
                    }

                    protected /* synthetic */ void channelRead0(ChannelHandlerContext channelHandlerContext, Object object) {
                        this.channelRead0(channelHandlerContext, (ByteBuf)object);
                    }
                }});
            }
        })).channel(NioSocketChannel.class);
        try {
            bootstrap.connect(serverAddress.getIP(), serverAddress.getPort());
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void pingPendingNetworks() {
        List<NetworkManager> list = this.pingDestinations;
        synchronized (list) {
            Iterator<NetworkManager> iterator = this.pingDestinations.iterator();
            while (iterator.hasNext()) {
                NetworkManager networkManager = iterator.next();
                if (networkManager.isChannelOpen()) {
                    networkManager.processReceivedPackets();
                    continue;
                }
                iterator.remove();
                networkManager.checkDisconnected();
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void clearPendingNetworks() {
        List<NetworkManager> list = this.pingDestinations;
        synchronized (list) {
            Iterator<NetworkManager> iterator = this.pingDestinations.iterator();
            while (iterator.hasNext()) {
                NetworkManager networkManager = iterator.next();
                if (!networkManager.isChannelOpen()) continue;
                iterator.remove();
                networkManager.closeChannel(new ChatComponentText("Cancelled"));
            }
        }
    }
}

