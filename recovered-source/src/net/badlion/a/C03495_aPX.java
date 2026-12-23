/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02513_Wx;
import net.minecraft.scoreboard.Score;

public class C03495_aPX
implements C02513_Wx {
    private final Score cWl;

    public C03495_aPX(Score score) {
        this.cWl = score;
    }

    @Override
    public String getPlayerName() {
        return this.cWl.getPlayerName();
    }

    @Override
    public int getValue() {
        return this.cWl.getScorePoints();
    }

    @Override
    public void setValue(int n) {
        this.cWl.setScorePoints(n);
    }
}

