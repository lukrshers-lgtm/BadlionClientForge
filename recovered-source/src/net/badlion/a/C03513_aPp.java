/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02418_VH;
import net.minecraft.network.NetworkManager;

public class C03513_aPp
implements C02418_VH {
    private NetworkManager cVh;

    public C03513_aPp(NetworkManager networkManager) {
        this.cVh = networkManager;
    }

    @Override
    public boolean acW() {
        return this.cVh.isChannelOpen();
    }

    @Override
    public boolean acX() {
        return false;
    }

    @Override
    public Object acY() {
        return this.cVh;
    }
}

