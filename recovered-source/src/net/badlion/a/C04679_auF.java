/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04678_auE;
import net.badlion.a.C04722_auw;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04679_auF
extends C04722_auw<N05958_a> {
    @C02746_aBQ
    protected MutableBoolean showHeadsStats = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean showSoulsStats = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean showLevelStats = new MutableBoolean(true);

    public C04679_auF() {
        super("SkyWars");
        this.lastGameMode = N05958_a.GENERAL;
    }

    @Override
    public String[] bir() {
        String[] stringArray = new String[N05959_b.values().length];
        for (N05959_b n05959_b : N05959_b.values()) {
            stringArray[n05959_b.ordinal()] = n05959_b.fieldName;
        }
        return stringArray;
    }

    @Override
    public String[] bis() {
        String[] stringArray = new String[N05958_a.values().length];
        for (N05958_a n05958_a : N05958_a.values()) {
            stringArray[n05958_a.ordinal()] = n05958_a.gameModeName;
        }
        return stringArray;
    }

    @Override
    public void a(C04678_auE c04678_auE, boolean bl, C02797_aCO c02797_aCO) {
        int n;
        this.chU.b(c04678_auE, bl, c02797_aCO);
        if (this.showLevelStats.getValue().booleanValue() && !bl) {
            this.acc += 12;
            Pair<Integer, Double> pair = this.biH();
            this.chU.a((int)pair.getA(), (float)pair.getB().doubleValue(), C01883_LC.b("Level", new Object[0]) + ": ", C01883_LC.b("Progress", new Object[0]) + ": ", 26, "%", c02797_aCO, true);
        }
        if (this.showHeadsStats.getValue().booleanValue() && !bl) {
            this.acc += 12;
            this.chU.a(2.0f, C01883_LC.b("Total Heads", new Object[0]) + ": ", c02797_aCO);
            n = this.chU.cq(C01883_LC.b("Total Heads", new Object[0]) + ": ");
            this.chU.a((float)(n + 2), String.valueOf(c04678_auE.e(N05959_b.HEADS)), this.chU.numberColorText);
        }
        if (this.showSoulsStats.getValue().booleanValue() && !bl) {
            this.acc += 12;
            this.chU.a(2.0f, C01883_LC.b("Total Souls", new Object[0]) + ": ", c02797_aCO);
            n = this.chU.cq(C01883_LC.b("Total Souls", new Object[0]) + ": ");
            this.chU.a((float)(n + 2), String.valueOf(c04678_auE.e(N05959_b.SOULS)), this.chU.numberColorText);
        }
    }

    @Override
    public void ahV() {
        this.showHeadsStats.setValue(true);
        this.showSoulsStats.setValue(true);
        this.showLevelStats.setValue(true);
        this.lastGameMode = N05958_a.GENERAL;
    }

    @Override
    public void b(C02587_YR c02587_YR) {
        c02587_YR.a(new C02657_Zi(C01883_LC.b("Show Level Info", new Object[0]), this.showLevelStats), new C02657_Zi(C01883_LC.b("Show Heads Stats", new Object[0]), this.showHeadsStats), new C02657_Zi(C01883_LC.b("Show Souls Stats", new Object[0]), this.showSoulsStats));
    }

    @Override
    public void c(C02587_YR c02587_YR) {
    }

    @Override
    public void kQ(String string) {
        if (string.contains("solo_normal")) {
            this.lastGameMode = N05958_a.SOLO_NORMAL;
        } else if (string.contains("teams_normal")) {
            this.lastGameMode = N05958_a.TEAMS_NORMAL;
        } else if (string.contains("ranked_normal")) {
            this.lastGameMode = N05958_a.RANKED;
        } else if (string.contains("mega_normal")) {
            this.lastGameMode = N05958_a.MEGA;
        } else if (string.contains("solo_insane_rush") || string.contains("solo_insane_slime") || string.contains("solo_insane_tnt_madness") || string.contains("solo_insane_lucky")) {
            this.lastGameMode = N05958_a.LABS_SOLO;
        } else if (string.contains("teams_insane_rush") || string.contains("teams_insane_slime") || string.contains("teams_insane_tnt_madness") || string.contains("teams_insane_lucky")) {
            this.lastGameMode = N05958_a.LABS_TEAMS;
        } else if (string.contains("solo_insane")) {
            this.lastGameMode = N05958_a.SOLO_INSANE;
        } else if (string.contains("teams_insane")) {
            this.lastGameMode = N05958_a.TEAMS_INSANE;
        }
    }

    @Override
    public String getPrefix() {
        return "";
    }

    @Override
    public String getSuffix() {
        return ((N05958_a)this.lastGameMode).gameModeName;
    }

    @Override
    public String a(N05958_a n05958_a) {
        String string = C01883_LC.b("General", new Object[0]);
        switch (n05958_a) {
            case SOLO_NORMAL: {
                return C01883_LC.b("Solo Normal", new Object[0]);
            }
            case SOLO_INSANE: {
                return C01883_LC.b("Solo Insane", new Object[0]);
            }
            case TEAMS_NORMAL: {
                return C01883_LC.b("Teams Normal", new Object[0]);
            }
            case TEAMS_INSANE: {
                return C01883_LC.b("Teams Insane", new Object[0]);
            }
            case RANKED: {
                return C01883_LC.b("Ranked", new Object[0]);
            }
            case MEGA: {
                return C01883_LC.b("Mega", new Object[0]);
            }
            case LABS_SOLO: {
                return C01883_LC.b("Solo Labs", new Object[0]);
            }
            case LABS_TEAMS: {
                return C01883_LC.b("Teams Labs", new Object[0]);
            }
        }
        return string;
    }

    @Override
    public boolean hh(int n) {
        return n <= N05959_b.WINSTREAK.ordinal();
    }

    private Pair<Integer, Double> biH() {
        if (this.chU.chE == null) {
            return Pair.of(0, 0.0);
        }
        JsonElement jsonElement = this.chU.chE.get(N05959_b.EXPERIENCE.fieldName);
        if (jsonElement == null) {
            return Pair.of(0, 0.0);
        }
        int n = jsonElement.getAsInt();
        double d2 = -1.0;
        int[] nArray = new int[]{0, 20, 70, 150, 250, 500, 1000, 2000, 3500, 6000, 10000, 15000};
        if (n >= 15000) {
            d2 = ((double)n - 15000.0) / 10000.0 + 12.0;
        } else {
            for (int i = 0; i < nArray.length; ++i) {
                if (n >= nArray[i]) continue;
                d2 = i;
                d2 += (double)(n - nArray[i - 1]) / (double)(nArray[i] - nArray[i - 1]);
                break;
            }
        }
        return new Pair<Integer, Double>((int)d2, (d2 - (double)((int)d2)) * 100.0);
    }

    static enum N05958_a {
        GENERAL(""),
        SOLO_NORMAL("_solo_normal"),
        SOLO_INSANE("_solo_insane"),
        TEAMS_NORMAL("_team_normal"),
        TEAMS_INSANE("_team_insane"),
        RANKED("_ranked"),
        MEGA("_mega"),
        LABS_SOLO("_lab"),
        LABS_TEAMS("_lab_team");

        public String gameModeName;

        private N05958_a(String string2) {
            this.gameModeName = string2;
        }
    }

    static enum N05959_b {
        KILLS("kills"),
        DEATHS("deaths"),
        WINS("wins"),
        LOSSES("losses"),
        COINS("coins"),
        WINSTREAK("win_streak"),
        HEADS("heads"),
        SOULS("souls"),
        EXPERIENCE("skywars_experience");

        public transient String fieldName;

        private N05959_b(String string2) {
            this.fieldName = string2;
        }
    }
}

