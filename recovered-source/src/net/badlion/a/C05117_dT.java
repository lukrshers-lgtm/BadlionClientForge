/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C05117_dT {
    private final int cosmeticId;
    private final String emoteName;

    public C05117_dT(int n, String string) {
        this.cosmeticId = n;
        this.emoteName = string;
    }

    public String jx() {
        return this.emoteName;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C05117_dT c05117_dT = (C05117_dT)object;
        return this.cosmeticId == c05117_dT.cosmeticId && Objects.equals(this.emoteName, c05117_dT.emoteName);
    }

    public int hashCode() {
        return Objects.hash(this.cosmeticId, this.emoteName);
    }
}

