/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.exceptions.AuthenticationException
 *  com.mojang.authlib.exceptions.AuthenticationUnavailableException
 *  com.mojang.authlib.exceptions.InvalidCredentialsException
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 *  io.netty.util.concurrent.Future
 *  io.netty.util.concurrent.GenericFutureListener
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.network;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import com.mojang.authlib.exceptions.InvalidCredentialsException;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.math.BigInteger;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import net.badlion.a.C05079_ci;
import net.badlion.a.C05125_db;
import net.badlion.client.Wrapper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.login.INetHandlerLoginClient;
import net.minecraft.network.login.client.C01PacketEncryptionResponse;
import net.minecraft.network.login.server.S00PacketDisconnect;
import net.minecraft.network.login.server.S01PacketEncryptionRequest;
import net.minecraft.network.login.server.S02PacketLoginSuccess;
import net.minecraft.network.login.server.S03PacketEnableCompression;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.CryptManager;
import net.minecraft.util.IChatComponent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NetHandlerLoginClient
implements INetHandlerLoginClient {
    private static final Logger logger = LogManager.getLogger();
    private final Minecraft mc;
    private final GuiScreen previousGuiScreen;
    private final NetworkManager networkManager;
    private GameProfile gameProfile;
    private static int retries = 0;

    public NetHandlerLoginClient(NetworkManager networkManager, Minecraft minecraft, GuiScreen guiScreen) {
        this.networkManager = networkManager;
        this.mc = minecraft;
        this.previousGuiScreen = guiScreen;
    }

    @Override
    public void handleEncryptionRequest(S01PacketEncryptionRequest s01PacketEncryptionRequest) {
        final SecretKey secretKey = CryptManager.createNewSharedKey();
        String string = s01PacketEncryptionRequest.getServerId();
        PublicKey publicKey = s01PacketEncryptionRequest.getPublicKey();
        String string2 = new BigInteger(CryptManager.getServerIdHash(string, publicKey, secretKey)).toString(16);
        if (this.mc.getCurrentServerData() != null && this.mc.getCurrentServerData().isOnLAN()) {
            try {
                this.getSessionService().joinServer(this.mc.getSession().getProfile(), this.mc.getSession().getToken(), string2);
            }
            catch (AuthenticationException authenticationException) {
                logger.warn("Couldn't connect to auth servers but will continue to join LAN");
            }
        } else {
            int n = 0;
            while (++n <= 2) {
                try {
                    this.getSessionService().joinServer(this.mc.getSession().getProfile(), this.mc.getSession().getToken(), string2);
                    break;
                }
                catch (AuthenticationUnavailableException authenticationUnavailableException) {
                    this.networkManager.closeChannel(new ChatComponentTranslation("disconnect.loginFailedInfo", new ChatComponentTranslation("disconnect.loginFailedInfo.serversUnavailable", new Object[0])));
                    return;
                }
                catch (InvalidCredentialsException invalidCredentialsException) {
                    if (n != 2) {
                        Object object;
                        if (this.mc.currentScreen instanceof GuiConnecting) {
                            object = (GuiConnecting)this.mc.currentScreen;
                            ((GuiConnecting)object).setMessage("Refreshing Session");
                        }
                        LogManager.getLogger().info("Login Failed, Invalid session, reloading session...");
                        object = Wrapper.getInstance().refreshProfile(Minecraft.getMinecraft().mcDataDir.getAbsolutePath(), this.mc.getSession().getPlayerID());
                        try {
                            JsonObject jsonObject = (JsonObject)C05125_db.iR.fromJson((String)object, JsonObject.class);
                            object = jsonObject.get("accessToken").getAsString();
                            String string3 = jsonObject.get("displayName").getAsString();
                            String string4 = this.mc.getSession().getUsername();
                            this.mc.getSession().setUsername(string3);
                            if (!string3.equals(string4)) {
                                this.networkManager.closeChannel(new ChatComponentText("~~MAGIC~~RETRY~~"));
                                return;
                            }
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                        this.mc.getSession().setToken((String)object);
                        continue;
                    }
                    C05125_db.getInstance().fo().bzV();
                    return;
                }
                catch (AuthenticationException authenticationException) {
                    this.networkManager.closeChannel(new ChatComponentTranslation("disconnect.loginFailedInfo", authenticationException.getMessage()));
                    return;
                }
            }
        }
        this.networkManager.sendPacket(new C01PacketEncryptionResponse(secretKey, publicKey, s01PacketEncryptionRequest.getVerifyToken()), (GenericFutureListener<? extends Future<? super Void>>)new GenericFutureListener<Future<? super Void>>(){

            public void operationComplete(Future<? super Void> future) {
                NetHandlerLoginClient.this.networkManager.enableEncryption(secretKey);
            }
        }, new GenericFutureListener[0]);
    }

    private MinecraftSessionService getSessionService() {
        return this.mc.getSessionService();
    }

    @Override
    public void handleLoginSuccess(S02PacketLoginSuccess s02PacketLoginSuccess) {
        if (this.mc.currentScreen != null && this.mc.currentScreen instanceof GuiConnecting) {
            GuiConnecting guiConnecting = (GuiConnecting)this.mc.currentScreen;
            if (guiConnecting.cancel) {
                guiConnecting.cancel();
                return;
            }
        }
        retries = 0;
        this.gameProfile = s02PacketLoginSuccess.getProfile();
        if (s02PacketLoginSuccess.getPayload() != null && !s02PacketLoginSuccess.getPayload().isEmpty()) {
            Wrapper.getInstance().verifyLogin(s02PacketLoginSuccess.getPayload());
        }
        this.networkManager.setConnectionState(EnumConnectionState.PLAY);
        this.networkManager.setNetHandler(new NetHandlerPlayClient(this.mc, this.previousGuiScreen, this.networkManager, this.gameProfile));
        C05079_ci.b(this.networkManager);
    }

    @Override
    public void onDisconnect(IChatComponent iChatComponent) {
        if (iChatComponent instanceof ChatComponentText && "~~MAGIC~~RETRY~~".equals(((ChatComponentText)iChatComponent).getChatComponentText_TextValue()) && GuiConnecting.lastServer != null) {
            this.mc.displayGuiScreen(new GuiConnecting(this.previousGuiScreen, this.mc, GuiConnecting.lastServer));
            return;
        }
        this.mc.displayGuiScreen(new GuiDisconnected(this.previousGuiScreen, "connect.failed", iChatComponent));
    }

    @Override
    public void handleDisconnect(S00PacketDisconnect s00PacketDisconnect) {
        if (s00PacketDisconnect.func_149603_c().getUnformattedText().toLowerCase().contains("authenticate") && retries == 0) {
            ++retries;
            LogManager.getLogger().info("Login Failed, Invalid session, reloading session...");
            String string = Wrapper.getInstance().refreshProfile(Minecraft.getMinecraft().mcDataDir.getAbsolutePath(), this.mc.getSession().getPlayerID());
            try {
                JsonObject jsonObject = (JsonObject)C05125_db.iR.fromJson(string, JsonObject.class);
                string = jsonObject.get("accessToken").getAsString();
                String string2 = jsonObject.get("displayName").getAsString();
                this.mc.getSession().setUsername(string2);
            }
            catch (Exception exception) {
                // empty catch block
            }
            this.mc.getSession().setToken(string);
            this.networkManager.closeChannel(new ChatComponentText("~~MAGIC~~RETRY~~"));
            return;
        }
        this.networkManager.closeChannel(s00PacketDisconnect.func_149603_c());
    }

    @Override
    public void handleEnableCompression(S03PacketEnableCompression s03PacketEnableCompression) {
        if (!this.networkManager.isLocalChannel()) {
            this.networkManager.setCompressionTreshold(s03PacketEnableCompression.getCompressionTreshold());
        }
    }
}

