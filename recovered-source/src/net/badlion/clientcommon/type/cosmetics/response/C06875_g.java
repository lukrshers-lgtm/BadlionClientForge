/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.type.cosmetics.response;

import com.google.gson.JsonObject;
import java.util.UUID;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03374_aNI;

@C02744_aBO
public class C06875_g {
    private UUID uuid;
    private C03374_aNI cosmeticType;
    private Integer cosmeticId;
    private JsonObject extraData;
    private Boolean resendAllPlayers;
    private Float tickOffset;

    public C06875_g(UUID uUID, C03374_aNI c03374_aNI, int n) {
        this.cosmeticType = c03374_aNI;
        this.uuid = uUID;
        this.cosmeticId = n;
    }

    public C06875_g(boolean bl) {
        this.resendAllPlayers = bl;
    }

    public Boolean bwW() {
        return this.resendAllPlayers;
    }

    public C03374_aNI brw() {
        return this.cosmeticType;
    }

    public Integer bwX() {
        return this.cosmeticId;
    }

    public JsonObject bwY() {
        return this.extraData;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public Float bwZ() {
        return this.tickOffset;
    }

    public C06875_g f(Float f2) {
        this.tickOffset = f2;
        return this;
    }

    public C06875_g r(JsonObject jsonObject) {
        this.extraData = jsonObject;
        return this;
    }

    public boolean isInfinite() {
        if (this.cosmeticType != C03374_aNI.EMOTE) {
            return false;
        }
        if (this.extraData == null || !this.extraData.has("infinite")) {
            return false;
        }
        return this.extraData.get("infinite").getAsBoolean();
    }

    public boolean isRunning() {
        if (this.cosmeticType != C03374_aNI.EMOTE) {
            return false;
        }
        if (this.extraData == null || !this.extraData.has("running")) {
            return false;
        }
        return this.extraData.get("running").getAsBoolean();
    }

    public int bxa() {
        if (this.extraData == null || !this.extraData.has("keepAlive")) {
            return 0;
        }
        return this.extraData.get("keepAlive").getAsInt();
    }
}

