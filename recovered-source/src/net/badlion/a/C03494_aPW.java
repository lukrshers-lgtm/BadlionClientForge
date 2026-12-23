/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02511_Wv;
import net.badlion.a.C02512_Ww;
import net.badlion.a.C03493_aPV;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;

public final class C03494_aPW
implements C02512_Ww {
    private static final C02511_Wv cWg = new C03493_aPV(IScoreObjectiveCriteria.DUMMY);
    private static final C02511_Wv cWh = new C03493_aPV(IScoreObjectiveCriteria.deathCount);
    private static final C02511_Wv cWi = new C03493_aPV(IScoreObjectiveCriteria.playerKillCount);
    private static final C02511_Wv cWj = new C03493_aPV(IScoreObjectiveCriteria.totalKillCount);
    private static final C02511_Wv cWk = new C03493_aPV(IScoreObjectiveCriteria.health);

    @Override
    public C02511_Wv agd() {
        return cWg;
    }

    @Override
    public C02511_Wv age() {
        return cWh;
    }

    @Override
    public C02511_Wv agf() {
        return cWi;
    }

    @Override
    public C02511_Wv agg() {
        return cWj;
    }

    @Override
    public C02511_Wv agh() {
        return cWk;
    }
}

