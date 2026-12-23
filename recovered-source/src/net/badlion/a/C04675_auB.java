/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonPrimitive
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.gson.JsonPrimitive;
import java.util.Locale;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04678_auE;
import net.badlion.a.C04722_auw;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04675_auB
extends C04722_auw<N05950_a> {
    @C02746_aBQ
    private final MutableBoolean showDetectiveWins = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showKillsInfected = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showKillsSurvivor = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showTimeSurvivedInfected = new MutableBoolean(true);

    public C04675_auB() {
        super("MurderMystery");
        this.lastGameMode = N05950_a.GENERAL;
    }

    @Override
    public String[] bir() {
        String[] stringArray = new String[N05951_b.values().length];
        for (N05951_b n05951_b : N05951_b.values()) {
            stringArray[n05951_b.ordinal()] = n05951_b.apiField;
        }
        return stringArray;
    }

    @Override
    public String[] bis() {
        String[] stringArray = new String[N05950_a.values().length];
        for (N05950_a n05950_a : N05950_a.values()) {
            stringArray[n05950_a.ordinal()] = n05950_a.postFix;
        }
        return stringArray;
    }

    @Override
    public void a(C04678_auE c04678_auE, boolean bl, C02797_aCO c02797_aCO) {
        if (bl) {
            int n = c04678_auE.c(N05951_b.LOSSES) - c04678_auE.c(N05951_b.WINS);
            c04678_auE.chZ[N05951_b.LOSSES.ordinal()] = new JsonPrimitive((Number)n);
        }
        if (this.lastGameMode == N05950_a.INFECTION) {
            this.chU.a(c04678_auE, bl, c02797_aCO, false, false, false);
        } else {
            this.chU.a(c04678_auE, bl, c02797_aCO, false);
        }
        if ((this.lastGameMode == N05950_a.CLASSIC || this.lastGameMode == N05950_a.DOUBLEUP) && this.showDetectiveWins.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(2, C01883_LC.b("Detective Wins", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N05951_b.DETECTIVEWINS));
        }
        if (this.lastGameMode == N05950_a.INFECTION) {
            if (this.showKillsInfected.getValue().booleanValue()) {
                this.acc += 12;
                this.chU.a(2, C01883_LC.b("Infected Kills", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N05951_b.KILLSINFECTED));
            }
            if (this.showKillsSurvivor.getValue().booleanValue()) {
                this.acc += 12;
                this.chU.a(2, C01883_LC.b("Survivor Kills", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N05951_b.KILLSSURVIVOR));
            }
            if (this.showTimeSurvivedInfected.getValue().booleanValue()) {
                this.acc += 12;
                this.chU.a(2, C01883_LC.b("Time Survived Infected", new Object[0]) + ": ", c02797_aCO, "" + c04678_auE.c(N05951_b.TIMESURVIVED));
            }
        }
    }

    @Override
    public void ahV() {
        this.showDetectiveWins.setValue(true);
        this.showKillsInfected.setValue(true);
        this.showKillsSurvivor.setValue(true);
        this.showTimeSurvivedInfected.setValue(true);
        this.lastGameMode = N05950_a.GENERAL;
    }

    @Override
    public void b(C02587_YR c02587_YR) {
        c02587_YR.a(new C02657_Zi(C01883_LC.b("Show Detective Wins", new Object[0]), this.showDetectiveWins), new C02657_Zi(C01883_LC.b("Show Kills As Infected", new Object[0]), this.showKillsInfected), new C02657_Zi(C01883_LC.b("Show Kills As Survivor", new Object[0]), this.showKillsSurvivor), new C02657_Zi(C01883_LC.b("Show Time Survived Infected", new Object[0]), this.showTimeSurvivedInfected));
    }

    @Override
    public void c(C02587_YR c02587_YR) {
    }

    @Override
    public void kQ(String string) {
        string = string.toLowerCase(Locale.ROOT);
        for (N05950_a n05950_a : N05950_a.values()) {
            String string2;
            if (n05950_a == N05950_a.GENERAL || !string.contains((string2 = n05950_a.postFix.substring(1)).toLowerCase(Locale.ROOT))) continue;
            this.lastGameMode = n05950_a;
            break;
        }
    }

    @Override
    public String getPrefix() {
        return "";
    }

    @Override
    public String getSuffix() {
        return ((N05950_a)this.lastGameMode).postFix;
    }

    @Override
    public String a(N05950_a n05950_a) {
        switch (n05950_a) {
            case ASSASSIN: {
                return C01883_LC.b("Assassin", new Object[0]);
            }
            case CLASSIC: {
                return C01883_LC.b("Classic", new Object[0]);
            }
            case DOUBLEUP: {
                return C01883_LC.b("Double Up", new Object[0]);
            }
            case INFECTION: {
                return C01883_LC.b("Infection", new Object[0]);
            }
        }
        return C01883_LC.b("Murder Mystery", new Object[0]);
    }

    @Override
    public boolean hh(int n) {
        return n <= N05951_b.LOSSES.ordinal();
    }

    static enum N05950_a {
        GENERAL(""),
        ASSASSIN("_MURDER_ASSASSINS"),
        CLASSIC("_MURDER_CLASSIC"),
        DOUBLEUP("_MURDER_DOUBLE_UP"),
        INFECTION("_MURDER_INFECTION");

        String postFix;

        private N05950_a(String string2) {
            this.postFix = string2;
        }
    }

    static enum N05951_b {
        KILLS("kills"),
        DEATHS("deaths"),
        WINS("wins"),
        LOSSES("games"),
        COINS("coins"),
        DETECTIVEWINS("detective_wins"),
        KILLSINFECTED("kills_as_infected_MURDER_INFECTION"),
        KILLSSURVIVOR("kills_as_survivor_MURDER_INFECTION"),
        TIMESURVIVED("total_time_survived_seconds_MURDER_INFECTION");

        String apiField;

        private N05951_b(String string2) {
            this.apiField = string2;
        }
    }
}

