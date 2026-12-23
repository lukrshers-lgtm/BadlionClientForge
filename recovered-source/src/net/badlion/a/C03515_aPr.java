/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02420_VJ;
import net.minecraft.client.multiplayer.PlayerControllerMP;

public final class C03515_aPr
implements C02420_VJ {
    private final PlayerControllerMP cVj;

    public C03515_aPr(PlayerControllerMP playerControllerMP) {
        this.cVj = playerControllerMP;
    }

    @Override
    public float adc() {
        return this.cVj.getBlockReachDistance();
    }
}

