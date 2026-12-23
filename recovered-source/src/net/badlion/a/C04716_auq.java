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

public class C04716_auq
extends C04722_auw<N06001_a> {
    @C02746_aBQ
    private final MutableBoolean showArrowsFired = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showDamageTaken = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showGamesPlayed = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showDeaths = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showDamageGiven = new MutableBoolean(true);

    public C04716_auq() {
        super("HungerGames");
        this.lastGameMode = N06001_a.SOLO;
    }

    @Override
    public String[] bir() {
        String[] stringArray = new String[N06002_b.values().length];
        for (N06002_b n06002_b : N06002_b.values()) {
            stringArray[n06002_b.ordinal()] = n06002_b.fieldName;
        }
        return stringArray;
    }

    @Override
    public String[] bis() {
        return new String[]{N06001_a.SOLO.apiSuffix, N06001_a.TEAMS.apiSuffix};
    }

    @Override
    public void a(C04678_auE c04678_auE, boolean bl, C02797_aCO c02797_aCO) {
        boolean bl2;
        c02797_aCO = bl ? this.chU.sessionLabelColor : this.chU.generalLabelColor;
        boolean bl3 = bl2 = this.chU.showKillStats.getValue() != false && !bl || this.chU.showKillStatsSession.getValue() != false && bl || this.chU.showWinStats.getValue() != false;
        if (bl2) {
            this.chU.a(bl, c02797_aCO);
            if (this.chU.showKillStats.getValue().booleanValue() && !bl || this.chU.showKillStatsSession.getValue().booleanValue() && bl) {
                this.acc += 12;
                this.chU.a(2, C01883_LC.b("Kills", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N06002_b.KILLS));
            }
            if (this.chU.showWinStats.getValue().booleanValue()) {
                this.acc += 12;
                this.chU.a(2, C01883_LC.b("Wins", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N06002_b.WINS));
            }
            this.acc += 12;
        }
        this.chU.a(2.0f, bl ? C01883_LC.b("Session Stats", new Object[0]) : "General Stats", c02797_aCO);
        if (this.showDeaths.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(2, C01883_LC.b("Deaths", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N06002_b.DEATHS));
        }
        if (!bl && this.chU.showCoins.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(2, C01883_LC.b("Total Coins", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N06002_b.COINS));
        }
        if (this.showArrowsFired.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(2, C01883_LC.b("Arrows Fired", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N06002_b.ARROWS_FIRED));
        }
        if (this.showDamageTaken.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(2, C01883_LC.b("Damage Taken", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N06002_b.DAMAGE_TAKEN));
        }
        if (this.showDamageGiven.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(2, C01883_LC.b("Damage Given", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N06002_b.DAMAGE_GIVEN));
        }
        if (this.showGamesPlayed.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(2, C01883_LC.b("Games Played", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N06002_b.GAMES_PLAYED));
        }
    }

    @Override
    public void ahV() {
        this.showArrowsFired.setValue(true);
        this.showDamageTaken.setValue(true);
        this.showGamesPlayed.setValue(true);
        this.showDeaths.setValue(true);
        this.lastGameMode = N06001_a.SOLO;
    }

    @Override
    public void b(C02587_YR c02587_YR) {
        c02587_YR.a(new C02657_Zi(C01883_LC.b("Show Arrows Fired", new Object[0]), this.showArrowsFired), new C02657_Zi(C01883_LC.b("Show Damage Taken", new Object[0]), this.showDamageTaken), new C02657_Zi(C01883_LC.b("Show Games Played", new Object[0]), this.showGamesPlayed), new C02657_Zi(C01883_LC.b("Show Deaths", new Object[0]), this.showDeaths));
    }

    @Override
    public void c(C02587_YR c02587_YR) {
    }

    @Override
    public void kQ(String string) {
        if (string.equals("solo_normal")) {
            this.lastGameMode = N06001_a.SOLO;
        } else if (string.equals("teams_normal")) {
            this.lastGameMode = N06001_a.TEAMS;
        }
    }

    @Override
    public String getPrefix() {
        return "";
    }

    @Override
    public String getSuffix() {
        return ((N06001_a)this.lastGameMode).apiSuffix;
    }

    @Override
    public boolean hh(int n) {
        return n == 0 || n == 2;
    }

    @Override
    public String a(N06001_a n06001_a) {
        if (n06001_a == N06001_a.TEAMS) {
            return C01883_LC.b("Teams", new Object[0]);
        }
        return C01883_LC.b("Solo", new Object[0]);
    }

    static enum N06001_a {
        SOLO("_solo_normal"),
        TEAMS("_teams_normal");

        String apiSuffix;

        private N06001_a(String string2) {
            this.apiSuffix = string2;
        }
    }

    static enum N06002_b {
        KILLS("kills"),
        DEATHS("deaths"),
        WINS("wins"),
        COINS("coins"),
        ARROWS_FIRED("arrows_fired"),
        DAMAGE_TAKEN("damage_taken"),
        GAMES_PLAYED("games_played"),
        DAMAGE_GIVEN("damage");

        public String fieldName;

        private N06002_b(String string2) {
            this.fieldName = string2;
        }
    }
}

