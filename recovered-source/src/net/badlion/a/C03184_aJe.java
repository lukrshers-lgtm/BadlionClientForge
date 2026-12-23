/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C03184_aJe {
    private String type;
    private JsonObject data;

    public C03184_aJe(String string, JsonObject jsonObject) {
        this.type = string;
        this.data = jsonObject;
    }

    public String getType() {
        return this.type;
    }

    public JsonObject bqJ() {
        return this.data;
    }
}

