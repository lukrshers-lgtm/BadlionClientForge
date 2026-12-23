/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02027_No;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;

@C02744_aBO
public class C02029_Nq {
    private final N02874_a type;
    private final String mcVersion;
    private final String serverIp;
    private final String resolvedServerIp;

    public C02029_Nq() {
        String string = C05125_db.minecraft.Vz();
        this.type = N02874_a.resolve(string);
        this.mcVersion = C05125_db.getInstance().fr().toFormattedString();
        if (this.type == N02874_a.MULTIPLAYER_SERVER) {
            this.serverIp = string;
            this.resolvedServerIp = string;
        } else {
            this.resolvedServerIp = null;
            this.serverIp = null;
        }
    }

    public void send() {
        if (this.type == N02874_a.NONE) {
            return;
        }
        C05125_db.getInstance().fn().a(C02027_No.GAME_SESSION, C05125_db.iR.toJsonTree((Object)this).getAsJsonObject());
    }

    @C02744_aBO
    public static enum N02874_a {
        SINGLEPLAYER,
        REALMS,
        MULTIPLAYER_SERVER,
        LAN,
        NONE;


        public static N02874_a resolve(String string) {
            switch (string) {
                case "Realms": {
                    return REALMS;
                }
                case "LAN": {
                    return LAN;
                }
                case "Singleplayer": {
                    return SINGLEPLAYER;
                }
                case "Not Connected": {
                    return NONE;
                }
            }
            return MULTIPLAYER_SERVER;
        }
    }
}

