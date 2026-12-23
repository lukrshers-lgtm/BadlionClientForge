/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C02751_aBV {
    private boolean favorite = false;
    private long lastUsed = 0L;

    public boolean isFavorite() {
        return this.favorite;
    }

    public long bpW() {
        return this.lastUsed;
    }

    public void setFavorite(boolean bl) {
        this.favorite = bl;
    }

    public void av(long l) {
        this.lastUsed = l;
    }
}

