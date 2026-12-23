/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.embedded.EmbeddedChannel
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import io.netty.channel.ChannelHandler;
import io.netty.channel.embedded.EmbeddedChannel;
import net.badlion.a.C03365_aN;
import net.badlion.a.C03492_aPU;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03958_aga;
import net.badlion.a.C04007_ahW;
import net.badlion.a.C05090_ct;
import net.badlion.a.C06227_yQ;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerLoginClient;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import net.minecraft.network.play.server.S2EPacketCloseWindow;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.network.play.server.S30PacketWindowItems;
import net.minecraft.network.play.server.S31PacketWindowProperty;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03577_aR
extends C04007_ahW {
    private static final Logger LOGGER = LogManager.getLogger(C03577_aR.class);
    private EmbeddedChannel fk;

    public C03577_aR(C03897_afS c03897_afS) {
        this.jC = c03897_afS;
    }

    @Override
    public void dQ() {
        LOGGER.info("Start world called: open: {}", (Object)this.bgb);
        if (this.bgb) {
            return;
        }
        NetworkManager networkManager = new NetworkManager(EnumPacketDirection.CLIENTBOUND);
        networkManager.setNetHandler(new NetHandlerLoginClient(networkManager, Minecraft.getMinecraft(), null));
        this.fk = new EmbeddedChannel(new ChannelHandler[]{networkManager});
        this.fk.pipeline().fireChannelActive();
        this.bgb = true;
        this.bgc = false;
    }

    @Override
    public void dR() {
        LOGGER.info("End world called: open: {}", (Object)this.bgb);
        if (!this.bgb) {
            return;
        }
        this.bgg.clear();
        this.fk.close();
        if (Minecraft.getMinecraft().theWorld != null) {
            Minecraft.getMinecraft().theWorld.sendQuittingDisconnectingPacket();
        }
        Minecraft.getMinecraft().loadWorld(null);
        this.p(1.0f);
        Minecraft.getMinecraft().displayGuiScreen(new C03492_aPU(C06227_yQ.Aj()));
        this.bgb = false;
        LOGGER.info("End world finished");
    }

    @Override
    public void dS() {
        LOGGER.info("restart world called: open: {}", (Object)this.bgb);
        this.fk.close();
        this.bgb = false;
        Minecraft.getMinecraft().setIngameNotInFocus();
        Minecraft.getMinecraft().loadWorld(null);
        Minecraft.getMinecraft().displayGuiScreen(new C05090_ct());
        Minecraft.getMinecraft().clearScheduledTasks();
        this.dQ();
        Minecraft.getMinecraft().getLoadingScreenManager().abK();
    }

    @Override
    public void b(C03958_aga c03958_aga) {
        Packet packet = ((C03365_aN)c03958_aga).dD();
        if (packet instanceof S01PacketJoinGame) {
            S01PacketJoinGame s01PacketJoinGame = (S01PacketJoinGame)packet;
            packet = new S01PacketJoinGame(-100, s01PacketJoinGame.getGameType(), s01PacketJoinGame.isHardcoreMode(), s01PacketJoinGame.getDimension(), s01PacketJoinGame.getDifficulty(), s01PacketJoinGame.getMaxPlayers(), s01PacketJoinGame.getWorldType(), s01PacketJoinGame.isReducedDebugInfo());
        }
        if (packet instanceof S08PacketPlayerPosLook) {
            if (this.bgc) {
                return;
            }
            this.bgc = true;
        }
        if (packet instanceof S07PacketRespawn) {
            this.bgc = false;
        }
        if (packet instanceof S06PacketUpdateHealth) {
            return;
        }
        if (packet instanceof S2DPacketOpenWindow || packet instanceof S32PacketConfirmTransaction || packet instanceof S2EPacketCloseWindow || packet instanceof S2FPacketSetSlot || packet instanceof S30PacketWindowItems || packet instanceof S31PacketWindowProperty) {
            return;
        }
        this.fk.writeInbound(new Object[]{packet});
    }

    @Override
    public void p(float f2) {
        Minecraft.getMinecraft().getTimer().timerSpeed = f2;
    }
}

