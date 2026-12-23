/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.UUID;
import net.badlion.a.C02744_aBO;
import org.jetbrains.annotations.Nullable;

@C02744_aBO
public class C03181_aJb {
    private UUID uuid;
    private String service;
    private JsonObject data;
    private UUID streamsMessageId;

    public UUID getUuid() {
        return this.uuid;
    }

    public String bzE() {
        return this.service;
    }

    public JsonObject bqJ() {
        return this.data;
    }

    @Nullable
    public UUID bzF() {
        return this.streamsMessageId;
    }
}

