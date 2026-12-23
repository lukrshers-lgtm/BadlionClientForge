/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.authlib.GameProfile
 *  com.mojang.util.UUIDTypeAdapter
 */
package net.minecraft.util;

import com.google.common.collect.Maps;
import com.mojang.authlib.GameProfile;
import com.mojang.util.UUIDTypeAdapter;
import java.util.Map;
import java.util.UUID;

public class Session {
    private String username;
    private final String playerID;
    private String userId;
    private String token;
    private final Type sessionType;

    public Session(String string, String string2, String string3, String string4) {
        this.username = string;
        this.playerID = string2;
        this.token = string3;
        this.sessionType = Type.setSessionType(string4);
        this.userId = "";
    }

    public Session(String string, String string2, String string3, String string4, String string5) {
        this.username = string;
        this.playerID = string2;
        this.token = string3;
        this.sessionType = Type.setSessionType(string4);
        this.userId = string5;
    }

    public void setToken(String string) {
        this.token = string;
    }

    public String getSessionID() {
        return "token:" + this.token + ":" + this.playerID;
    }

    public String getPlayerID() {
        return this.playerID;
    }

    public UUID getPlayerUUID() {
        return UUID.fromString(this.playerID.replaceFirst("([0-9a-fA-F]{8})([0-9a-fA-F]{4})([0-9a-fA-F]{4})([0-9a-fA-F]{4})([0-9a-fA-F]+)", "$1-$2-$3-$4-$5"));
    }

    public String getUsername() {
        return this.username;
    }

    public String getToken() {
        return this.token;
    }

    public GameProfile getProfile() {
        try {
            UUID uUID = UUIDTypeAdapter.fromString((String)this.getPlayerID());
            return new GameProfile(uUID, this.getUsername());
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return new GameProfile((UUID)null, this.getUsername());
        }
    }

    public Type getSessionType() {
        return this.sessionType;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUsername(String string) {
        this.username = string;
    }

    public static enum Type {
        LEGACY("legacy"),
        MOJANG("mojang");

        private static final Map<String, Type> SESSION_TYPES;
        private final String sessionType;

        private Type(String string2) {
            this.sessionType = string2;
        }

        public static Type setSessionType(String string) {
            return SESSION_TYPES.get(string.toLowerCase());
        }

        static {
            SESSION_TYPES = Maps.newHashMap();
            for (Type type : Type.values()) {
                SESSION_TYPES.put(type.sessionType, type);
            }
        }
    }
}

