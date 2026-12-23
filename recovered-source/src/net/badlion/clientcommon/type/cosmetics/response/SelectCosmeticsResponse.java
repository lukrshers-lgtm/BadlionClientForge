/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.response;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03374_aNI;

@C02746_aBQ
@C02744_aBO
public class SelectCosmeticsResponse {
    private final boolean success;
    private final String errorMessage;
    private final C03374_aNI cosmeticType;
    private final int cosmeticId;

    public SelectCosmeticsResponse(boolean bl, String string, C03374_aNI c03374_aNI, int n) {
        this.success = bl;
        this.errorMessage = string;
        this.cosmeticType = c03374_aNI;
        this.cosmeticId = n;
    }

    public boolean success() {
        return this.success;
    }

    public String errorMessage() {
        return this.errorMessage;
    }

    public String userFacingError() {
        switch (this.errorMessage) {
            case "NO_USER_COSMETICS": {
                return C01883_LC.b("Failed to retrieve your Cosmetics", new Object[0]);
            }
            case "ALREADY_SELECTED": {
                return C01883_LC.b("A cloak has already been selected for this month", new Object[0]);
            }
            case "INVALID_COSMETIC_TYPE": {
                return C01883_LC.b("Tried to select anything other than a cloak (type CAPE)", new Object[0]);
            }
            case "NOT_ROTATION_COSMETIC": {
                return C01883_LC.b("Tried to select a cosmetic which is not a part of the rotation cosmetics", new Object[0]);
            }
            case "LOCKED_CLOAK_MISSING": {
                return C01883_LC.b("The cosmetic selected does not exist in their cached cosmetics", new Object[0]);
            }
            case "FAILED_SELECT_CLOAK": {
                return C01883_LC.b("Failed to select the cloak, database error", new Object[0]);
            }
            case "FAILED_INVALIDATE_CACHE": {
                return C01883_LC.b("Failed to invalidate the user's cosmetic cache", new Object[0]);
            }
        }
        return C01883_LC.b("Unknown error", new Object[0]);
    }

    public C03374_aNI cosmeticType() {
        return this.cosmeticType;
    }

    public int cosmeticId() {
        return this.cosmeticId;
    }
}

