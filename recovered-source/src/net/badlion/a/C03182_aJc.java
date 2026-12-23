/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.google.gson.annotations.SerializedName
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.UUID;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C03182_aJc {
    @SerializedName(value="mc_uuid")
    private final UUID mcUuid;
    private final String service;
    private final JsonObject data;
    private final UUID streamsMessageId = UUID.randomUUID();

    public C03182_aJc(UUID uUID, String string, JsonObject jsonObject) {
        this.mcUuid = uUID;
        this.service = string;
        this.data = jsonObject;
    }

    public UUID bnE() {
        return this.mcUuid;
    }

    public String bzE() {
        return this.service;
    }

    public JsonObject bqJ() {
        return this.data;
    }

    public UUID bzF() {
        return this.streamsMessageId;
    }
}

