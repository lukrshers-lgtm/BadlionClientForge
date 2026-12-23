/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.multiplayer;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03418_aO;
import net.badlion.a.C03443_aOY;
import net.badlion.a.C05054_cJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05213_fJ;
import net.badlion.a.C05612_ml;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.Pair;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.network.NetHandlerLoginClient;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.client.C00PacketLoginStart;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiConnecting
extends GuiScreen {
    private static final AtomicInteger CONNECTION_ID = new AtomicInteger(0);
    private static final Logger logger = LogManager.getLogger();
    public NetworkManager networkManager;
    public boolean cancel;
    public final GuiScreen previousGuiScreen;
    public static ServerData lastServer;
    private String message;
    private long guiOpenedAt;
    private boolean error;
    private String ip;
    private int port;
    private boolean connecting;
    private C05054_cJ worker;
    private GuiScreen screenError;

    public GuiConnecting(GuiScreen guiScreen, Minecraft minecraft, ServerData serverData) {
        lastServer = serverData;
        this.mc = minecraft;
        this.previousGuiScreen = guiScreen;
        ServerAddress serverAddress = ServerAddress.fromString(serverData.serverIP.replaceFirst("^(\\.)+", ""));
        if (Minecraft.getMinecraft().theWorld != null) {
            Minecraft.getMinecraft().theWorld.sendQuittingDisconnectingPacket();
        }
        minecraft.loadWorld(null);
        minecraft.setServerData(serverData);
        this.worker = new C05054_cJ();
        new Thread(this.worker).start();
        this.connect(serverAddress.getIP(), serverAddress.getPort());
        this.guiOpenedAt = System.currentTimeMillis();
    }

    public GuiConnecting(GuiScreen guiScreen, Minecraft minecraft, String string, int n) {
        this.mc = minecraft;
        this.previousGuiScreen = guiScreen;
        if (Minecraft.getMinecraft().theWorld != null) {
            Minecraft.getMinecraft().theWorld.sendQuittingDisconnectingPacket();
        }
        minecraft.loadWorld(null);
        this.worker = new C05054_cJ();
        new Thread(this.worker).start();
        this.connect(string.replaceFirst("^(\\.)+", ""), n);
        this.guiOpenedAt = System.currentTimeMillis();
    }

    public void connect(final String string, final int n) {
        C05125_db.jE.reset();
        this.ip = string;
        this.port = n;
        logger.info("Connecting to " + this.ip + ", " + this.port);
        if (this.worker != null) {
            this.worker.a(this, this.ip, this.port);
        }
        if (this.worker == null || !this.worker.isDone()) {
            return;
        }
        C05213_fJ c05213_fJ = new C05213_fJ(string, n);
        C05125_db.getInstance().getActiveModProfile().passEvent(c05213_fJ);
        ServerAddress serverAddress = ServerAddress.fromString(this.worker.vf().replaceFirst("^(\\.)+", "") + ":" + this.worker.getPort());
        final ServerAddress serverAddress2 = ServerAddress.fromString(this.worker.bAh().replaceFirst("^(\\.)+", "") + ":" + this.worker.bAi());
        this.ip = serverAddress.getIP();
        this.port = serverAddress.getPort();
        logger.info("Worker done, connecting to " + this.ip + ", " + this.port);
        this.connecting = true;
        new Thread("Server Connector #" + CONNECTION_ID.incrementAndGet()){

            @Override
            public void run() {
                InetAddress inetAddress = null;
                try {
                    if (GuiConnecting.this.cancel) {
                        return;
                    }
                    inetAddress = InetAddress.getByName(GuiConnecting.this.ip);
                    NetworkManager networkManager = NetworkManager.createNetworkManagerAndConnect(inetAddress, GuiConnecting.this.port, ((GuiConnecting)GuiConnecting.this).mc.gameSettings.isUsingNativeTransport());
                    networkManager.setNetHandler(new NetHandlerLoginClient(networkManager, GuiConnecting.this.mc, GuiConnecting.this.previousGuiScreen));
                    GuiConnecting.this.networkManager = networkManager;
                    ((C03418_aO)C05125_db.getInstance().fC().ays()).a(GuiConnecting.this.networkManager);
                    if (C05125_db.getInstance().getActiveModProfile().getReplay().isEnabled() && C05125_db.getInstance().getActiveModProfile().getReplay().azw().booleanValue()) {
                        C05125_db.getInstance().fC().stopRecording();
                        C05125_db.getInstance().fC().startRecording();
                    }
                    GuiConnecting.this.networkManager.sendPacket(new C00Handshake(47, serverAddress2.getIP(), serverAddress2.getPort(), EnumConnectionState.LOGIN));
                    GuiConnecting.this.networkManager.sendPacket(new C00PacketLoginStart(GuiConnecting.this.mc.getSession().getProfile()));
                    Wrapper.getInstance().setCurrentConnection(inetAddress.getHostAddress() + ":" + GuiConnecting.this.port);
                }
                catch (UnknownHostException unknownHostException) {
                    if (GuiConnecting.this.cancel) {
                        return;
                    }
                    logger.error("Couldn't connect to server", (Throwable)unknownHostException);
                    GuiConnecting.this.setError(new GuiDisconnected(GuiConnecting.this.previousGuiScreen, "connect.failed", new ChatComponentTranslation("disconnect.genericReason", "Unknown host")));
                }
                catch (Exception exception) {
                    if (GuiConnecting.this.cancel) {
                        return;
                    }
                    logger.error("Couldn't connect to server", (Throwable)exception);
                    String string3 = exception.toString();
                    if (inetAddress != null) {
                        String string2 = string + ":" + n;
                        string3 = string3.replaceAll(string2, "");
                    }
                    GuiConnecting.this.setError(new GuiDisconnected(GuiConnecting.this.previousGuiScreen, "connect.failed", new ChatComponentTranslation("disconnect.genericReason", string3)));
                }
            }
        }.start();
    }

    @Override
    public void updateScreen() {
        if (this.networkManager != null) {
            if (this.networkManager.isChannelOpen()) {
                this.networkManager.processReceivedPackets();
            } else {
                this.networkManager.checkDisconnected();
            }
        }
        if (this.screenError != null) {
            Minecraft.getMinecraft().displayGuiScreen(this.screenError);
        }
    }

    @Override
    protected void keyTyped(char c2, int n) {
    }

    @Override
    public void initGui() {
    }

    @Override
    protected void actionPerformed(GuiButton guiButton) {
    }

    public void cancel() {
        if (this.networkManager != null) {
            this.networkManager.closeChannel(new ChatComponentText("Aborted"));
        }
        Wrapper wrapper = Wrapper.getInstance();
        wrapper.premium = false;
        wrapper.currentPremiumConnection = null;
        wrapper.currentIp = null;
        wrapper.updateConnection(false);
        this.mc.displayGuiScreen(this.previousGuiScreen);
    }

    public void setError(GuiDisconnected guiDisconnected) {
        this.message = "Problem when connecting to server";
        this.screenError = guiDisconnected;
    }

    public void setMessage(String string) {
        this.message = string;
    }

    @Override
    public void drawScreen(int n, int n2, float f2) {
        StringBuilder stringBuilder = new StringBuilder();
        int n3 = (int)((System.currentTimeMillis() - this.guiOpenedAt) / 333L % 4L);
        for (int i = 0; i < n3; ++i) {
            stringBuilder.append(".");
        }
        C03443_aOY c03443_aOY = Minecraft.getMinecraft().getLoadingScreenManager();
        String string = this.message != null ? this.message : (this.networkManager == null ? C01883_LC.b("Connecting to server", new Object[0]) : C01883_LC.b("Logging in to server", new Object[0]));
        c03443_aOY.a(this, string + stringBuilder, -1.0f, Pair.of(C01883_LC.b("Cancel", new Object[0]), c03443_aOY.a(this)), C05612_ml.MULTIPLAYER_JOIN);
        super.drawScreen(n, n2, f2);
    }

    public String getIP() {
        return this.ip;
    }

    public int getPort() {
        return this.port;
    }

    public boolean isConnecting() {
        return this.connecting;
    }
}

