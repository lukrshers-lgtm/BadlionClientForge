/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04678_auE;
import net.badlion.a.C04722_auw;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04677_auD
extends C04722_auw<N05954_a> {
    @C02746_aBQ
    private final MutableBoolean showBowStats = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showBowAccuracy = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showAssists = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showDamageDealt = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showCashEarned = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showMaxStreak = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showTimePlayed = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showRamboKills = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showBounties = new MutableBoolean(true);

    public C04677_auD() {
        super("Pit");
        this.lastGameMode = N05954_a.PIT;
    }

    @Override
    public String[] bir() {
        String[] stringArray = new String[N05955_b.values().length];
        for (N05955_b n05955_b : N05955_b.values()) {
            stringArray[n05955_b.ordinal()] = n05955_b.fieldName;
        }
        return stringArray;
    }

    @Override
    public String[] bis() {
        return new String[]{""};
    }

    @Override
    public void a(C04678_auE c04678_auE, boolean bl, C02797_aCO c02797_aCO) {
        this.chU.a(bl, c02797_aCO);
        this.chU.e(c04678_auE, bl, c02797_aCO);
        int n = c04678_auE.c(N05955_b.ARROWHIT);
        int n2 = c04678_auE.c(N05955_b.ARROWFIRED);
        if (this.showBowStats.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(n, n2, C01883_LC.b("Bow Hits", new Object[0]) + ": ", C01883_LC.b("Shots", new Object[0]) + ": ", c02797_aCO, true);
        }
        if (this.showBowAccuracy.getValue().booleanValue()) {
            this.acc += 12;
            float f2 = (float)n / (float)n2;
            this.chU.a(2, C01883_LC.b("Bow Accuracy", new Object[0]) + ": ", c02797_aCO, this.chU.dx(f2 * 100.0f) + "%");
        }
        if (this.showAssists.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(2, C01883_LC.b("Assists", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N05955_b.ASSISTS));
        }
        if (this.showDamageDealt.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(2, C01883_LC.b("Damage Dealt", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N05955_b.DAMAGEDEALTH));
        }
        if (this.showCashEarned.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(2, C01883_LC.b("Cash Earned", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N05955_b.CASHEARNED));
        }
        if (this.showMaxStreak.getValue().booleanValue() && !bl) {
            this.acc += 12;
            this.chU.a(2, C01883_LC.b("Max Streak", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N05955_b.MAXSTREAK));
        }
        if (this.showTimePlayed.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(2, C01883_LC.b("Time Played Minutes", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N05955_b.PLAYMINUTES));
        }
        if (this.showRamboKills.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(2, C01883_LC.b("Rambo Kills", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N05955_b.RAMBOKILLS));
        }
        if (this.showBounties.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(2, C01883_LC.b("500g Bounties", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N05955_b.BOUNTIES500));
        }
    }

    @Override
    public void ahV() {
        this.showBowStats.setValue(true);
        this.showBowAccuracy.setValue(true);
        this.showAssists.setValue(true);
        this.showDamageDealt.setValue(true);
        this.showCashEarned.setValue(true);
        this.showMaxStreak.setValue(true);
        this.showTimePlayed.setValue(true);
        this.showRamboKills.setValue(true);
        this.showBounties.setValue(true);
        this.lastGameMode = N05954_a.PIT;
    }

    @Override
    public void b(C02587_YR c02587_YR) {
        c02587_YR.a(new C02657_Zi(C01883_LC.b("Show Bow Stats", new Object[0]), this.showBowStats), new C02657_Zi(C01883_LC.b("Show Bow Accuracy", new Object[0]), this.showBowAccuracy), new C02657_Zi(C01883_LC.b("Show Assists", new Object[0]), this.showAssists), new C02657_Zi(C01883_LC.b("Show Damage Dealt", new Object[0]), this.showDamageDealt), new C02657_Zi(C01883_LC.b("Show Cash Earned", new Object[0]), this.showCashEarned), new C02657_Zi(C01883_LC.b("Show Max Streak", new Object[0]), this.showMaxStreak), new C02657_Zi(C01883_LC.b("Show Time Played", new Object[0]), this.showTimePlayed), new C02657_Zi(C01883_LC.b("Show Rambo Kills", new Object[0]), this.showRamboKills), new C02657_Zi(C01883_LC.b("Show Bounties", new Object[0]), this.showBounties));
    }

    @Override
    public void c(C02587_YR c02587_YR) {
    }

    @Override
    public void kQ(String string) {
    }

    @Override
    public String getPrefix() {
        return "";
    }

    @Override
    public String a(N05954_a n05954_a) {
        return C01883_LC.b("Pit", new Object[0]);
    }

    @Override
    public boolean hh(int n) {
        return false;
    }

    static enum N05954_a {
        PIT("");

        String apiPrefix;

        private N05954_a(String string2) {
            this.apiPrefix = string2;
        }
    }

    static enum N05955_b {
        KILLS("kills"),
        DEATHS("deaths"),
        ARROWFIRED("arrows_fired"),
        ARROWHIT("arrow_hits"),
        ASSISTS("assists"),
        DAMAGEDEALTH("damage_dealt"),
        CASHEARNED("cash_earned"),
        MAXSTREAK("max_streak"),
        PLAYMINUTES("playtime_minutes"),
        RAMBOKILLS("rambo_kills"),
        BOUNTIES500("bounties_of_500g_with_bh");

        String fieldName;

        private N05955_b(String string2) {
            this.fieldName = string2;
        }
    }
}

