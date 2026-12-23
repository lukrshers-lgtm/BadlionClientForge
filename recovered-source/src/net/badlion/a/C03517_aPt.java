/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.ByteBufInputStream
 *  io.netty.buffer.Unpooled
 *  io.netty.handler.codec.base64.Base64
 *  org.apache.commons.lang3.Validate
 *  org.apache.logging.log4j.LogManager
 */
package net.badlion.a;

import com.google.common.base.Charsets;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.base64.Base64;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.C02421_VK;
import net.badlion.a.C02422_VL;
import net.badlion.a.C03516_aPs;
import net.badlion.a.C03518_aPu;
import net.badlion.a.C03519_aPv;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.client.network.LanServerDetector;
import net.minecraft.client.network.OldServerPinger;
import net.minecraft.client.renderer.texture.TextureUtil;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;

public class C03517_aPt
implements C02422_VL {
    private static final ThreadPoolExecutor cVt = new ScheduledThreadPoolExecutor(10, new ThreadFactoryBuilder().setNameFormat("Server Pinger #%d").setDaemon(true).build());
    private final OldServerPinger cTM = new OldServerPinger();
    private ServerList cVu;
    private LanServerDetector.ThreadLanServerFind cVv;
    private LanServerDetector.LanServerList cVw;
    private Map<String, String> cVx = new HashMap<String, String>();
    private Map<String, BufferedImage> cVy = new HashMap<String, BufferedImage>();
    private ServerData cVz;
    private AtomicBoolean cVA = new AtomicBoolean(true);

    @Override
    public void init() {
        this.cVu = new ServerList(Minecraft.getMinecraft());
        this.cVu.loadServerList();
        this.cVw = new LanServerDetector.LanServerList();
        try {
            this.cVv = new LanServerDetector.ThreadLanServerFind(this.cVw);
            this.cVv.start();
        }
        catch (Exception exception) {
            LogManager.getLogger().warn("Unable to start LAN server detection: " + exception.getMessage());
        }
    }

    @Override
    public void cleanUp() {
        if (this.cVv != null) {
            this.cVv.interrupt();
            this.cVv = null;
        }
        for (Runnable runnable : new ArrayList<Runnable>(cVt.getQueue())) {
            cVt.remove(runnable);
        }
        this.cTM.clearPendingNetworks();
        this.cVx.clear();
    }

    @Override
    public void update() {
        for (int i = 0; i < this.cVu.countServers(); ++i) {
            String object;
            ServerData serverData = this.cVu.getServerData(i);
            if (serverData.isOnLAN() && !this.c(serverData)) {
                this.cX(i);
            }
            if (!serverData.field_78841_f) {
                serverData.field_78841_f = true;
                serverData.pingToServer = -2L;
                cVt.submit(new C03518_aPu(this, serverData));
            }
            if ((object = serverData.getBase64EncodedIconData()) == null || object.equals(this.cVx.get(serverData.serverIP))) continue;
            this.cVx.put(serverData.serverIP, object);
            this.a(serverData, object);
        }
        if (this.cVw.getWasUpdated()) {
            List<LanServerDetector.LanServer> list = this.cVw.getLanServers();
            for (LanServerDetector.LanServer lanServer : list) {
                this.cVu.addServerData(new ServerData("LAN Server", lanServer.getServerIpPort(), true));
            }
            this.cVw.setWasNotUpdated();
        }
        this.cTM.pingPendingNetworks();
    }

    @Override
    public void refresh() {
        for (int i = 0; i < this.cVu.countServers(); ++i) {
            ServerData serverData = this.cVu.getServerData(i);
            serverData.field_78841_f = false;
        }
    }

    @Override
    public Collection<C02421_VK> adr() {
        if (this.cVu == null) {
            this.init();
        }
        ArrayList<C02421_VK> arrayList = new ArrayList<C02421_VK>();
        for (int i = 0; i < this.cVu.countServers(); ++i) {
            ServerData serverData = this.cVu.getServerData(i);
            C03516_aPs c03516_aPs = new C03516_aPs(serverData.serverName, serverData.serverIP, serverData.serverMOTD, serverData.version, serverData.gameVersion, this.cVy.get(serverData.serverIP), serverData.populationInfo, serverData.playerList, !serverData.field_78841_f || serverData.pingToServer == -2L, serverData.pingToServer, serverData.bacEnabled, serverData.bacCount, serverData.isOnLAN(), C02421_VK.N03291_a.NORMAL, C02421_VK.N03292_b.valueOf(serverData.getResourceMode().name()));
            arrayList.add(c03516_aPs);
        }
        return arrayList;
    }

    @Override
    public Collection<C02421_VK> ads() {
        ArrayList<C02421_VK> arrayList = new ArrayList<C02421_VK>();
        for (int i = 0; i < this.cVw.getLanServers().size(); ++i) {
            LanServerDetector.LanServer lanServer = this.cVw.getLanServers().get(i);
            ServerData serverData = new ServerData("LAN Server", lanServer.getServerIpPort(), true);
            C03516_aPs c03516_aPs = new C03516_aPs(serverData.serverName, serverData.serverIP, serverData.serverMOTD, serverData.version, serverData.gameVersion, this.cVy.get(serverData.serverIP), serverData.populationInfo, serverData.playerList, !serverData.field_78841_f || serverData.pingToServer == -2L, serverData.pingToServer, serverData.bacEnabled, serverData.bacCount, serverData.isOnLAN(), C02421_VK.N03291_a.NORMAL, C02421_VK.N03292_b.valueOf(serverData.getResourceMode().name()));
            arrayList.add(c03516_aPs);
        }
        return arrayList;
    }

    @Override
    public boolean adt() {
        boolean bl = this.cVA.get();
        this.cVA.set(false);
        return bl;
    }

    @Override
    public void c(C02421_VK c02421_VK) {
        if (this.cVz == null || !this.cVz.serverIP.equals(c02421_VK.Vz())) {
            this.cVz = new ServerData(c02421_VK.getServerName(), c02421_VK.Vz(), false);
        }
        if (!this.cVz.field_78841_f || c02421_VK.adq()) {
            if (!c02421_VK.adq()) {
                this.cVz.pingToServer = -2L;
                this.cVz.field_78841_f = true;
            }
            cVt.submit(new C03519_aPv(this));
        }
        c02421_VK.ee(this.cVz.serverMOTD);
        c02421_VK.o(this.cVz.pingToServer);
        c02421_VK.dH(!this.cVz.field_78841_f || this.cVz.pingToServer == -2L);
        c02421_VK.eg(this.cVz.populationInfo);
        c02421_VK.i(this.cVy.get(this.cVz.serverIP));
        c02421_VK.dI(this.cVz.bacEnabled);
        c02421_VK.cW(this.cVz.bacCount);
        c02421_VK.setVersion(this.cVz.version);
        String string = this.cVz.getBase64EncodedIconData();
        if (string != null && !string.equals(this.cVx.get(this.cVz.serverIP))) {
            this.cVx.put(this.cVz.serverIP, string);
            this.a(this.cVz, string);
        }
    }

    @Override
    public C02421_VK o(String string, String string2) {
        return new C03516_aPs(string, string2, "", 47, "1.8.9", null, "", "", false, -1L, false, 0, false, C02421_VK.N03291_a.NORMAL, C02421_VK.N03292_b.PROMPT);
    }

    @Override
    public void a(C02421_VK c02421_VK, String string, String string2, C02421_VK.N03292_b n03292_b) {
        for (int i = 0; i < this.adr().size(); ++i) {
            ServerData serverData = this.cVu.getServerData(i);
            if (!serverData.serverIP.equals(c02421_VK.Vz())) continue;
            serverData.serverName = string;
            serverData.serverIP = string2;
            serverData.setResourceMode(ServerData.ServerResourceMode.valueOf(n03292_b.name()));
        }
        this.cVu.saveServerList();
    }

    @Override
    public void c(String string, String string2, boolean bl) {
        ServerData serverData = new ServerData(string, string2, bl);
        this.cVu.addServerData(serverData);
        this.cVu.saveServerList();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(ServerData serverData, String string) {
        ByteBuf byteBuf = Unpooled.copiedBuffer((CharSequence)string, (Charset)Charsets.UTF_8);
        BufferedImage bufferedImage = null;
        try {
            ByteBuf byteBuf2 = Base64.decode((ByteBuf)byteBuf);
            try {
                bufferedImage = TextureUtil.readBufferedImage((InputStream)new ByteBufInputStream(byteBuf2));
                Validate.validState((bufferedImage.getWidth() == 64 ? 1 : 0) != 0, (String)"Must be 64 pixels wide", (Object[])new Object[0]);
                Validate.validState((bufferedImage.getHeight() == 64 ? 1 : 0) != 0, (String)"Must be 64 pixels high", (Object[])new Object[0]);
            }
            finally {
                byteBuf2.release();
            }
        }
        catch (Throwable throwable) {
            LogManager.getLogger().error("Invalid icon for server " + serverData.serverName + " (" + serverData.serverIP + ")", throwable);
            serverData.setBase64EncodedIconData(null);
        }
        finally {
            byteBuf.release();
        }
        this.cVy.put(serverData.serverIP, bufferedImage);
    }

    private boolean c(ServerData serverData) {
        for (LanServerDetector.LanServer lanServer : this.cVw.getLanServers()) {
            if (serverData.serverIP != lanServer.getServerIpPort()) continue;
            return true;
        }
        return false;
    }

    @Override
    public void cX(int n) {
        this.cVu.removeServerData(n);
        this.cVu.saveServerList();
    }

    @Override
    public void aT(int n, int n2) {
        this.cVu.swapServers(n, n2);
        this.cVu.saveServerList();
    }

    @Override
    public BufferedImage ei(String string) {
        return this.cVy.get(string);
    }

    static /* synthetic */ OldServerPinger a(C03517_aPt c03517_aPt) {
        return c03517_aPt.cTM;
    }

    static /* synthetic */ AtomicBoolean b(C03517_aPt c03517_aPt) {
        return c03517_aPt.cVA;
    }

    static /* synthetic */ ServerData c(C03517_aPt c03517_aPt) {
        return c03517_aPt.cVz;
    }
}

