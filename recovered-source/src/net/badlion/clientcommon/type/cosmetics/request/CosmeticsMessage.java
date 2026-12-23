/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.type.cosmetics.request;

import com.google.gson.JsonObject;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;

@C02746_aBQ
@C02744_aBO
public class CosmeticsMessage {
    private final String type;
    private final JsonObject data;

    public CosmeticsMessage(String string, JsonObject jsonObject) {
        this.type = string;
        this.data = jsonObject;
    }

    public String type() {
        return this.type;
    }

    public JsonObject data() {
        return this.data;
    }
}

