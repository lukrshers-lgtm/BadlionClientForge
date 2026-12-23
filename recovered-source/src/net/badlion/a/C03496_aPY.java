/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02514_Wy;
import net.badlion.a.C02555_Xm;
import net.badlion.clientcommon.util.C06942_ab;
import net.minecraft.scoreboard.ScoreObjective;

public class C03496_aPY
implements C02514_Wy {
    private final ScoreObjective cWm;

    public C03496_aPY(ScoreObjective scoreObjective) {
        this.cWm = scoreObjective;
    }

    @Override
    public String getDisplayName() {
        return this.cWm.getDisplayName();
    }

    @Override
    public C02555_Xm agj() {
        return C06942_ab.mr(this.getDisplayName());
    }

    ScoreObjective bJB() {
        return this.cWm;
    }
}

