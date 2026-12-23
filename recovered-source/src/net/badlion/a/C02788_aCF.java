/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.UUID;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C02788_aCF {
    private final String type;
    private final UUID from;
    private final JsonObject data;

    public C02788_aCF(String string, UUID uUID, JsonObject jsonObject) {
        this.type = string;
        this.from = uUID;
        this.data = jsonObject;
    }

    public String getType() {
        return this.type;
    }

    public UUID aQM() {
        return this.from;
    }

    public JsonObject bqJ() {
        return this.data;
    }
}

