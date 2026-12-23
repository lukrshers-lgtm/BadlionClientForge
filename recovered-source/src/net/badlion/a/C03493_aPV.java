/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02465_WB;
import net.badlion.a.C02511_Wv;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;

public final class C03493_aPV
implements C02511_Wv {
    private final IScoreObjectiveCriteria cWf;

    public C03493_aPV(IScoreObjectiveCriteria iScoreObjectiveCriteria) {
        this.cWf = iScoreObjectiveCriteria;
    }

    @Override
    public String getName() {
        return this.cWf.getName();
    }

    @Override
    public C02465_WB agb() {
        return C02465_WB.fromMinecraftEnum(this.cWf.getRenderType());
    }

    public IScoreObjectiveCriteria bJA() {
        return this.cWf;
    }

    @Override
    public /* synthetic */ Object agc() {
        return this.bJA();
    }
}

