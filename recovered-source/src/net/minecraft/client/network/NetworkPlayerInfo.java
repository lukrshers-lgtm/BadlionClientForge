/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Objects
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture$Type
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.minecraft.client.network;

import com.google.common.base.Objects;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import net.badlion.a.C03919_afo;
import net.badlion.a.C05055_cK;
import net.badlion.a.C05125_db;
import net.badlion.a.EntityVisibilityHooks;
import net.badlion.clientcommon.util.C06954_an;
import net.badlion.clientcommon.util.C06955_ao;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldSettings;
import org.apache.commons.lang3.mutable.MutableInt;

public class NetworkPlayerInfo {
    private final GameProfile gameProfile;
    private WorldSettings.GameType gameType;
    private int responseTime;
    private boolean playerTexturesLoaded = false;
    private ResourceLocation locationSkin;
    private ResourceLocation locationCape;
    private String skinType;
    private IChatComponent displayName;
    private int field_178873_i = 0;
    private int field_178870_j = 0;
    private long field_178871_k = 0L;
    private long field_178868_l = 0L;
    private long field_178869_m = 0L;
    public final MutableInt renderStringId = new MutableInt(-1);
    public final MutableInt renderStringIdPing = new MutableInt(-1);
    private final C06954_an displayNameCache = new C06954_an();
    private final C06955_ao<IChatComponent> cache = C05055_cK.eP();
    private String rawName;

    public NetworkPlayerInfo(GameProfile gameProfile) {
        this.gameProfile = gameProfile;
    }

    public NetworkPlayerInfo(S38PacketPlayerListItem.AddPlayerData addPlayerData) {
        this.gameProfile = addPlayerData.getProfile();
        this.gameType = addPlayerData.getGameMode();
        this.responseTime = addPlayerData.getPing();
        this.displayName = addPlayerData.getDisplayName();
        this.cache.set(this.displayName);
    }

    public GameProfile getGameProfile() {
        return this.gameProfile;
    }

    public WorldSettings.GameType getGameType() {
        return this.gameType;
    }

    public int getResponseTime() {
        return this.responseTime;
    }

    protected void setGameType(WorldSettings.GameType gameType) {
        this.gameType = gameType;
    }

    protected void setResponseTime(int n) {
        this.responseTime = n;
    }

    public boolean hasLocationSkin() {
        return this.locationSkin != null;
    }

    public String getSkinType() {
        String string = EntityVisibilityHooks.getPlayerSkinType(this.gameProfile.getId());
        if (string != null) {
            return string;
        }
        return this.skinType == null ? DefaultPlayerSkin.getSkinType(this.gameProfile.getId()) : this.skinType;
    }

    public ResourceLocation getLocationSkin() {
        this.loadPlayerTextures();
        ResourceLocation resourceLocation = EntityVisibilityHooks.getPlayerSkin(this.gameProfile.getId());
        if (resourceLocation != null) {
            return resourceLocation;
        }
        return (ResourceLocation)Objects.firstNonNull((Object)this.locationSkin, (Object)DefaultPlayerSkin.getDefaultSkin(this.gameProfile.getId()));
    }

    public ResourceLocation getLocationCape() {
        ResourceLocation resourceLocation = EntityVisibilityHooks.getPlayerLocationCape(this.gameProfile.getId());
        if (resourceLocation != null) {
            return resourceLocation;
        }
        if (this.locationCape == null) {
            this.loadPlayerTextures();
        }
        return this.locationCape;
    }

    public ScorePlayerTeam getPlayerTeam() {
        return Minecraft.getMinecraft().theWorld.getScoreboard().getPlayersTeam(this.getGameProfile().getName());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void loadPlayerTextures() {
        NetworkPlayerInfo networkPlayerInfo = this;
        synchronized (networkPlayerInfo) {
            if (!this.playerTexturesLoaded) {
                this.playerTexturesLoaded = true;
                C05125_db.getInstance().eY().J(this.gameProfile.getId());
                Minecraft.getMinecraft().getSkinManager().loadProfileTextures(this.gameProfile, new SkinManager.SkinAvailableCallback(){

                    @Override
                    public void skinAvailable(MinecraftProfileTexture.Type type, ResourceLocation resourceLocation, MinecraftProfileTexture minecraftProfileTexture) {
                        switch (type) {
                            case SKIN: {
                                NetworkPlayerInfo.this.locationSkin = resourceLocation;
                                NetworkPlayerInfo.this.skinType = minecraftProfileTexture.getMetadata("model");
                                if (NetworkPlayerInfo.this.skinType != null) break;
                                NetworkPlayerInfo.this.skinType = "default";
                                break;
                            }
                            case CAPE: {
                                NetworkPlayerInfo.this.locationCape = resourceLocation;
                            }
                        }
                    }
                }, true);
            }
        }
    }

    public void setDisplayName(IChatComponent iChatComponent) {
        this.displayName = iChatComponent;
        this.cache.set(iChatComponent);
    }

    public IChatComponent getDisplayName() {
        return this.displayName;
    }

    public int func_178835_l() {
        return this.field_178873_i;
    }

    public void func_178836_b(int n) {
        this.field_178873_i = n;
    }

    public int func_178860_m() {
        return this.field_178870_j;
    }

    public void func_178857_c(int n) {
        this.field_178870_j = n;
    }

    public long func_178847_n() {
        return this.field_178871_k;
    }

    public void func_178846_a(long l) {
        this.field_178871_k = l;
    }

    public long func_178858_o() {
        return this.field_178868_l;
    }

    public void func_178844_b(long l) {
        this.field_178868_l = l;
    }

    public long func_178855_p() {
        return this.field_178869_m;
    }

    public void func_178843_c(long l) {
        this.field_178869_m = l;
    }

    public String getPlayerName() {
        String string;
        String string2;
        IChatComponent iChatComponent;
        C06955_ao<IChatComponent> c06955_ao = this.cache;
        if (c06955_ao.bBj()) {
            this.displayNameCache.invalidate();
        }
        if ((iChatComponent = c06955_ao.bBh()) != null) {
            return c06955_ao.bBl();
        }
        C06954_an c06954_an = this.displayNameCache;
        ScorePlayerTeam scorePlayerTeam = this.getPlayerTeam();
        if (scorePlayerTeam == null) {
            string2 = null;
            string = null;
        } else {
            string2 = scorePlayerTeam.getColorPrefix();
            string = scorePlayerTeam.getColorSuffix();
        }
        if (c06954_an.a(scorePlayerTeam, string2, string)) {
            this.rawName = C03919_afo.nickManager.apply(ScorePlayerTeam.formatPlayerName(scorePlayerTeam, this.getGameProfile().getName()));
        }
        return this.rawName;
    }
}

