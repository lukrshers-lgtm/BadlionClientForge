/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.type.cosmetics.request;

import com.google.gson.JsonObject;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03374_aNI;

@C02744_aBO
public class C06864_e {
    private C03374_aNI cosmeticType;
    private int cosmeticId;
    private JsonObject extraData;

    public C06864_e(C03374_aNI c03374_aNI, int n) {
        this.cosmeticType = c03374_aNI;
        this.cosmeticId = n;
    }

    public C06864_e(C03374_aNI c03374_aNI, int n, JsonObject jsonObject) {
        this.cosmeticType = c03374_aNI;
        this.cosmeticId = n;
        this.extraData = jsonObject;
    }
}

