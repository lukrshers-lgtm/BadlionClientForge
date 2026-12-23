/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03064_aHQ;

@C02744_aBO
public class C03063_aHP {
    private final String type;
    private final JsonObject data;
    private final List<C03064_aHQ> buttons = new ArrayList<C03064_aHQ>();

    public C03063_aHP(String string, JsonObject jsonObject) {
        this.type = string;
        this.data = jsonObject;
    }

    public String getType() {
        return this.type;
    }

    public JsonObject bqJ() {
        return this.data;
    }

    public List<C03064_aHQ> byQ() {
        return this.buttons;
    }
}

