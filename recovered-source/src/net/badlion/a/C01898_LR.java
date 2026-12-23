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
import net.badlion.a.C03184_aJe;

@C02744_aBO
public class C01898_LR
extends C03184_aJe {
    private UUID messageId;

    public C01898_LR(String string, JsonObject jsonObject) {
        super(string, jsonObject);
    }

    public UUID MO() {
        return this.messageId;
    }
}

