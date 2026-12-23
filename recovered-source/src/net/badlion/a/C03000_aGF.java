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
public class C03000_aGF {
    private boolean disabled;
    private JsonObject extraData;

    public C03000_aGF(boolean bl) {
        this.disabled = bl;
    }

    public void s(JsonObject jsonObject) {
        this.extraData = jsonObject;
    }

    public JsonObject bwY() {
        return this.extraData;
    }

    public boolean Tx() {
        return this.disabled;
    }
}

