/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C03374_aNI;

@C02744_aBO
public class C02806_aCX {
    private final int cosmeticId;
    private final C03374_aNI cosmeticType;

    public C02806_aCX(int n, C03374_aNI c03374_aNI) {
        this.cosmeticId = n;
        this.cosmeticType = c03374_aNI;
    }

    public int brv() {
        return this.cosmeticId;
    }

    public C03374_aNI brw() {
        return this.cosmeticType;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C02806_aCX)) {
            return false;
        }
        C02806_aCX c02806_aCX = (C02806_aCX)object;
        return c02806_aCX.cosmeticId == this.cosmeticId && c02806_aCX.cosmeticType == this.cosmeticType;
    }

    public int hashCode() {
        return 31 * this.cosmeticId + this.cosmeticType.hashCode();
    }

    public String toString() {
        return "CosmeticKey{cosmeticId=" + this.cosmeticId + ", cosmeticType=" + (Object)((Object)this.cosmeticType) + '}';
    }
}

