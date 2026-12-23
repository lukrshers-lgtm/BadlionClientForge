/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.ByteToMessageDecoder
 *  net.jpountz.xxhash.XXHashFactory
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.apache.logging.log4j.Marker
 *  org.apache.logging.log4j.MarkerManager
 */
package net.minecraft.util;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.io.IOException;
import java.net.InetAddress;
import java.util.List;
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
import net.minecraft.network.login.server.S01PacketEncryptionRequest;
import net.minecraft.network.login.server.S02PacketLoginSuccess;
import net.minecraft.network.login.server.S03PacketEnableCompression;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.network.play.server.S04PacketEntityEquipment;
import net.minecraft.network.play.server.S05PacketSpawnPosition;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S09PacketHeldItemChange;
import net.minecraft.network.play.server.S0APacketUseBed;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S0DPacketCollectItem;
import net.minecraft.network.play.server.S0EPacketSpawnObject;
import net.minecraft.network.play.server.S0FPacketSpawnMob;
import net.minecraft.network.play.server.S10PacketSpawnPainting;
import net.minecraft.network.play.server.S11PacketSpawnExperienceOrb;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityHeadLook;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S1EPacketRemoveEntityEffect;
import net.minecraft.network.play.server.S1FPacketSetExperience;
import net.minecraft.network.play.server.S20PacketEntityProperties;
import net.minecraft.network.play.server.S21PacketChunkData;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S24PacketBlockAction;
import net.minecraft.network.play.server.S25PacketBlockBreakAnim;
import net.minecraft.network.play.server.S26PacketMapChunkBulk;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S28PacketEffect;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.network.play.server.S2APacketParticles;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.network.play.server.S2CPacketSpawnGlobalEntity;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import net.minecraft.network.play.server.S2EPacketCloseWindow;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.network.play.server.S30PacketWindowItems;
import net.minecraft.network.play.server.S31PacketWindowProperty;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.network.play.server.S33PacketUpdateSign;
import net.minecraft.network.play.server.S34PacketMaps;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.network.play.server.S36PacketSignEditorOpen;
import net.minecraft.network.play.server.S37PacketStatistics;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.network.play.server.S39PacketPlayerAbilities;
import net.minecraft.network.play.server.S3APacketTabComplete;
import net.minecraft.network.play.server.S3BPacketScoreboardObjective;
import net.minecraft.network.play.server.S3CPacketUpdateScore;
import net.minecraft.network.play.server.S3DPacketDisplayScoreboard;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.network.play.server.S41PacketServerDifficulty;
import net.minecraft.network.play.server.S42PacketCombatEvent;
import net.minecraft.network.play.server.S43PacketCamera;
import net.minecraft.network.play.server.S44PacketWorldBorder;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.network.play.server.S47PacketPlayerListHeaderFooter;
import net.minecraft.network.play.server.S48PacketResourcePackSend;
import net.minecraft.network.play.server.S49PacketUpdateEntityNBT;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class MessageDeserializer
extends ByteToMessageDecoder {
    private static final Logger logger = LogManager.getLogger();
    private static final Marker RECEIVED_PACKET_MARKER = MarkerManager.getMarker((String)"PACKET_RECEIVED", (Marker)NetworkManager.logMarkerPackets);
    private final EnumPacketDirection direction;
    private final StringBuilder packetHash = new StringBuilder();
    private int packet;
    private final XXHashFactory factory = XXHashFactory.fastestInstance();
    private int currentIndex;

    public MessageDeserializer(EnumPacketDirection enumPacketDirection) {
        this.direction = enumPacketDirection;
    }

    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        if (byteBuf.readableBytes() != 0) {
            Object object;
            int n;
            PacketBuffer packetBuffer = new PacketBuffer(byteBuf);
            boolean bl = true;
            C03897_afS c03897_afS = C05125_db.getInstance().fC();
            boolean bl2 = bl && Wrapper.getInstance().currentPremiumConnection != null && Wrapper.getInstance().isPremium();
            boolean bl3 = c03897_afS.isRecording();
            boolean bl4 = bl2 || bl3;
            ByteBuf byteBuf2 = null;
            if (bl4) {
                byteBuf2 = byteBuf.slice();
            }
            String string = "";
            if (bl2) {
                n = this.factory.hash32().hash(byteBuf2.nioBuffer(), 0);
                string = String.valueOf(n);
            }
            n = packetBuffer.readVarIntFromBuffer();
            Packet packet = ((EnumConnectionState)((Object)channelHandlerContext.channel().attr(NetworkManager.attrKeyConnectionState).get())).getPacket(this.direction, n);
            if (bl && Wrapper.getInstance().currentPremiumConnection != null && Wrapper.getInstance().isPremium()) {
                object = InetAddress.getByName(Wrapper.getInstance().currentPremiumConnection.split(":")[0]).getHostAddress() + ":" + Wrapper.getInstance().currentPremiumConnection.split(":")[1];
                if (channelHandlerContext.channel().remoteAddress().toString().split("/")[1].equalsIgnoreCase((String)object) && this.isPlayPacket(packet)) {
                    this.packetHash.append(string);
                    if (++this.packet >= 2000) {
                        this.packet = 0;
                        Wrapper.getInstance().sendServerToClient(this.packetHash.toString(), this.currentIndex);
                        ++this.currentIndex;
                        this.packetHash.setLength(0);
                    }
                }
            }
            if (packet == null) {
                throw new IOException("Bad packet id " + n);
            }
            packet.readPacketData(packetBuffer);
            if (packetBuffer.readableBytes() > 0) {
                throw new IOException("Packet " + ((EnumConnectionState)((Object)channelHandlerContext.channel().attr(NetworkManager.attrKeyConnectionState).get())).getId() + "/" + n + " (" + packet.getClass().getSimpleName() + ") was larger than I expected, found " + packetBuffer.readableBytes() + " bytes extra whilst reading packet " + n);
            }
            list.add(packet);
            if (logger.isDebugEnabled()) {
                logger.debug(RECEIVED_PACKET_MARKER, " IN: [{}:{}] {}", new Object[]{channelHandlerContext.channel().attr(NetworkManager.attrKeyConnectionState).get(), n, packet.getClass().getName()});
            }
            if (bl3 && (this.isPlayPacket(packet) || this.isLoginPacket(packet))) {
                object = new byte[byteBuf2.readableBytes()];
                byteBuf2.readBytes(object);
                c03897_afS.b(new C03365_aN(packet), (byte[])object);
            }
        }
    }

    public boolean isPlayPacket(Packet packet) {
        return packet instanceof S00PacketKeepAlive || packet instanceof S01PacketJoinGame || packet instanceof S02PacketChat || packet instanceof S03PacketTimeUpdate || packet instanceof S04PacketEntityEquipment || packet instanceof S05PacketSpawnPosition || packet instanceof S06PacketUpdateHealth || packet instanceof S07PacketRespawn || packet instanceof S08PacketPlayerPosLook || packet instanceof S09PacketHeldItemChange || packet instanceof S0APacketUseBed || packet instanceof S0BPacketAnimation || packet instanceof S0CPacketSpawnPlayer || packet instanceof S0DPacketCollectItem || packet instanceof S0EPacketSpawnObject || packet instanceof S0FPacketSpawnMob || packet instanceof S10PacketSpawnPainting || packet instanceof S11PacketSpawnExperienceOrb || packet instanceof S12PacketEntityVelocity || packet instanceof S13PacketDestroyEntities || packet instanceof S14PacketEntity || packet instanceof S18PacketEntityTeleport || packet instanceof S19PacketEntityHeadLook || packet instanceof S19PacketEntityStatus || packet instanceof S1BPacketEntityAttach || packet instanceof S1CPacketEntityMetadata || packet instanceof S1DPacketEntityEffect || packet instanceof S1EPacketRemoveEntityEffect || packet instanceof S1FPacketSetExperience || packet instanceof S20PacketEntityProperties || packet instanceof S21PacketChunkData || packet instanceof S22PacketMultiBlockChange || packet instanceof S23PacketBlockChange || packet instanceof S24PacketBlockAction || packet instanceof S25PacketBlockBreakAnim || packet instanceof S26PacketMapChunkBulk || packet instanceof S27PacketExplosion || packet instanceof S28PacketEffect || packet instanceof S29PacketSoundEffect || packet instanceof S2APacketParticles || packet instanceof S2BPacketChangeGameState || packet instanceof S2CPacketSpawnGlobalEntity || packet instanceof S2DPacketOpenWindow || packet instanceof S2EPacketCloseWindow || packet instanceof S2FPacketSetSlot || packet instanceof S30PacketWindowItems || packet instanceof S31PacketWindowProperty || packet instanceof S32PacketConfirmTransaction || packet instanceof S33PacketUpdateSign || packet instanceof S34PacketMaps || packet instanceof S35PacketUpdateTileEntity || packet instanceof S36PacketSignEditorOpen || packet instanceof S37PacketStatistics || packet instanceof S38PacketPlayerListItem || packet instanceof S39PacketPlayerAbilities || packet instanceof S3APacketTabComplete || packet instanceof S3BPacketScoreboardObjective || packet instanceof S3CPacketUpdateScore || packet instanceof S3DPacketDisplayScoreboard || packet instanceof S3EPacketTeams || packet instanceof S3FPacketCustomPayload || packet instanceof S40PacketDisconnect || packet instanceof S41PacketServerDifficulty || packet instanceof S42PacketCombatEvent || packet instanceof S43PacketCamera || packet instanceof S44PacketWorldBorder || packet instanceof S45PacketTitle || packet instanceof S47PacketPlayerListHeaderFooter || packet instanceof S48PacketResourcePackSend || packet instanceof S49PacketUpdateEntityNBT;
    }

    public boolean isLoginPacket(Packet packet) {
        return packet instanceof S00PacketKeepAlive || packet instanceof S01PacketEncryptionRequest || packet instanceof S02PacketLoginSuccess || packet instanceof S03PacketEnableCompression;
    }
}

