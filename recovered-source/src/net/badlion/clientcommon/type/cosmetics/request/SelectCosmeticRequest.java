/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.request;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03374_aNI;

@C02746_aBQ
@C02744_aBO
public class SelectCosmeticRequest {
    private final C03374_aNI type;
    private final int cosmeticId;

    public SelectCosmeticRequest(C03374_aNI c03374_aNI, int n) {
        this.type = c03374_aNI;
        this.cosmeticId = n;
    }
}

