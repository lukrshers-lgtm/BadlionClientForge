/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04678_auE;
import net.badlion.a.C04713_aun;
import net.badlion.a.C04722_auw;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04714_auo
extends C04722_auw<N05998_b> {
    @C02746_aBQ
    private final MutableBoolean showBowStats = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showBowAccuracy = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showMeleeStats = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showMeleeAccuracy = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showBridgeGoals = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showAverageGoalPerGame = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean renderTotalShots = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean renderTotalMelee = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showRankInfo = new MutableBoolean(true);

    public C04714_auo() {
        super("Duels");
        this.lastGameMode = N05998_b.UHCDEATHMATCH;
    }

    @Override
    public String[] bir() {
        String[] stringArray = new String[N05997_a.values().length];
        for (N05997_a n05997_a : N05997_a.values()) {
            stringArray[n05997_a.ordinal()] = n05997_a.fieldName;
        }
        return stringArray;
    }

    @Override
    public String[] bis() {
        String[] stringArray = new String[N05998_b.values().length];
        for (N05998_b n05998_b : N05998_b.values()) {
            stringArray[n05998_b.ordinal()] = n05998_b.fieldName;
        }
        return stringArray;
    }

    @Override
    public void a(C04678_auE c04678_auE, boolean bl, C02797_aCO c02797_aCO) {
        float f2;
        int n;
        int n2;
        if (this.lastGameMode == N05998_b.BOWSPLEEF) {
            this.chU.a(c04678_auE, bl, c02797_aCO, true, false, true);
        } else {
            this.chU.a(c04678_auE, bl, c02797_aCO, false);
        }
        if (((N05998_b)this.lastGameMode).tracksBow) {
            n2 = c04678_auE.c(N05997_a.BOWHITS);
            n = c04678_auE.c(N05997_a.BOWSHOTS) - n2;
            if (this.showBowStats.getValue().booleanValue()) {
                this.acc += 12;
                this.chU.a(n2, n, C01883_LC.b("Bow Hits", new Object[0]) + ": ", C01883_LC.b("Bow Misses", new Object[0]) + ": ", c02797_aCO, (boolean)this.renderTotalShots.getValue());
            }
            if (this.showBowAccuracy.getValue().booleanValue()) {
                this.acc += 12;
                f2 = (float)n2 / (float)(n2 + n);
                this.chU.a(2, C01883_LC.b("Bow Accuracy", new Object[0]) + ": ", c02797_aCO, this.chU.dx(f2 * 100.0f) + "%");
            }
        }
        if (((N05998_b)this.lastGameMode).tracksMelee) {
            n2 = c04678_auE.c(N05997_a.MELEEHITS);
            n = c04678_auE.c(N05997_a.MELEESWINGS) - n2;
            if (this.showMeleeStats.getValue().booleanValue()) {
                this.acc += 12;
                this.chU.a(n2, n, C01883_LC.b("Melee Hits", new Object[0]) + ": ", C01883_LC.b("Melee Misses", new Object[0]) + ": ", c02797_aCO, (boolean)this.renderTotalMelee.getValue());
            }
            if (this.showMeleeAccuracy.getValue().booleanValue()) {
                this.acc += 12;
                f2 = (float)n2 / (float)(n2 + n);
                this.chU.a(2, C01883_LC.b("Melee Accuracy", new Object[0]) + ": ", c02797_aCO, this.chU.dx(f2 * 100.0f) + "%");
            }
        }
        if (this.lastGameMode == N05998_b.BRIDGE) {
            n2 = c04678_auE.c(N05997_a.GOALS);
            if (this.showBridgeGoals.getValue().booleanValue()) {
                this.acc += 12;
                this.chU.a(2, C01883_LC.b("Bridge Goals", new Object[0]) + ": ", c02797_aCO, "" + n2);
            }
            if (this.showAverageGoalPerGame.getValue().booleanValue()) {
                this.acc += 12;
                n = c04678_auE.c(C04713_aun.WINS) + c04678_auE.c(C04713_aun.LOSSES);
                f2 = (float)n2 / (float)n;
                this.chU.a(2, C01883_LC.b("Average Goals Per game", new Object[0]) + ": ", c02797_aCO, this.chU.dx(f2));
            }
        }
        if (this.lastGameMode != N05998_b.GENERAL && this.showRankInfo.getValue().booleanValue() && !bl) {
            Pair<String, Double> pair = this.hk(c04678_auE.c(C04713_aun.WINS));
            this.acc += 12;
            float f3 = this.chU.a(2.0f, C01883_LC.b("Current Rank:", new Object[0]) + " ", c02797_aCO);
            f3 += this.chU.a(2.0f + f3, pair.getA(), this.chU.numberColorText);
            this.chU.width = Math.max((int)f3, this.chU.width);
            this.acc += 12;
            f3 = this.chU.a(2.0f, C01883_LC.b("Rank Progress:", new Object[0]) + " ", c02797_aCO);
            f3 += this.chU.a(2.0f + f3, this.chU.dx((float)(pair.getB() * 100.0)) + "%", this.chU.numberColorText);
            this.chU.width = Math.max((int)f3, this.chU.width);
        }
    }

    @Override
    public void ahV() {
        this.showBowStats.setValue(true);
        this.showBowAccuracy.setValue(true);
        this.showMeleeStats.setValue(true);
        this.showMeleeAccuracy.setValue(true);
        this.showBridgeGoals.setValue(true);
        this.showAverageGoalPerGame.setValue(true);
        this.renderTotalShots.setValue(true);
        this.renderTotalMelee.setValue(true);
        this.showRankInfo.setValue(true);
        this.lastGameMode = N05998_b.UHCDEATHMATCH;
    }

    @Override
    public void b(C02587_YR c02587_YR) {
        c02587_YR.a(new C02657_Zi(C01883_LC.b("Show Bow Stats", new Object[0]), this.showBowStats), new C02657_Zi(C01883_LC.b("Show Bow Accuracy", new Object[0]), this.showBowAccuracy), new C02657_Zi(C01883_LC.b("Show Bow Misses", new Object[0]), this.renderTotalShots), new C02657_Zi(C01883_LC.b("Show Melee Stats", new Object[0]), this.showMeleeStats), new C02657_Zi(C01883_LC.b("Show Melee Accuracy", new Object[0]), this.showMeleeAccuracy), new C02657_Zi(C01883_LC.b("Show Melee Misses", new Object[0]), this.renderTotalMelee), new C02657_Zi(C01883_LC.b("Show Bridge Goals", new Object[0]), this.showBridgeGoals), new C02657_Zi(C01883_LC.b("Show Rank Info", new Object[0]), this.showRankInfo));
    }

    @Override
    public void c(C02587_YR c02587_YR) {
    }

    @Override
    public void kQ(String string) {
        string = string.toLowerCase(Locale.ROOT);
        for (N05998_b n05998_b : N05998_b.values()) {
            String string2;
            if (n05998_b == N05998_b.GENERAL || !string.contains(string2 = n05998_b.fieldName.substring(0, n05998_b.fieldName.length() - 1))) continue;
            this.lastGameMode = n05998_b;
            break;
        }
    }

    @Override
    public String getPrefix() {
        return ((N05998_b)this.lastGameMode).fieldName;
    }

    @Override
    public String a(N05998_b n05998_b) {
        String string = C01883_LC.b("Duels", new Object[0]);
        switch (n05998_b) {
            case BOW: {
                return C01883_LC.b("Bow Duels", new Object[0]);
            }
            case CLASSIC: {
                return C01883_LC.b("Classic", new Object[0]);
            }
            case OPDUELS: {
                return C01883_LC.b("OP Duels", new Object[0]);
            }
            case OPDOUBLES: {
                return C01883_LC.b("OP Doubles", new Object[0]);
            }
            case NODEBUFF: {
                return C01883_LC.b("No Debuff", new Object[0]);
            }
            case BLITZ: {
                return C01883_LC.b("Blitz", new Object[0]);
            }
            case BOWSPLEEF: {
                return C01883_LC.b("Bow Spleef", new Object[0]);
            }
            case BRIDGE: {
                return C01883_LC.b("Bridge", new Object[0]);
            }
            case COMBO: {
                return C01883_LC.b("Combo", new Object[0]);
            }
            case MEGAWALLS: {
                return C01883_LC.b("Mega Walls", new Object[0]);
            }
            case SKYWARS: {
                return C01883_LC.b("Skywars", new Object[0]);
            }
            case SUMO: {
                return C01883_LC.b("Sumo", new Object[0]);
            }
            case UHC: {
                return C01883_LC.b("UHC", new Object[0]);
            }
            case UHCDEATHMATCH: {
                return C01883_LC.b("UHC Deathmatch", new Object[0]);
            }
        }
        return string;
    }

    public Pair<String, Double> hk(int n) {
        double d2;
        String string = "";
        int[] nArray = new int[]{50, 100, 250, 500, 1000, 2000, 5000, 10000};
        int n2 = -1;
        for (int i = nArray.length - 1; i > -1; --i) {
            int n3 = nArray[i];
            if (n < n3) continue;
            n2 = i;
            switch (i) {
                case 7: {
                    string = string + C01883_LC.b("Godlike", new Object[0]);
                    break;
                }
                case 6: {
                    string = string + C01883_LC.b("Grandmaster", new Object[0]);
                    break;
                }
                case 5: {
                    string = string + C01883_LC.b("Legend", new Object[0]);
                    break;
                }
                case 4: {
                    string = string + C01883_LC.b("Master", new Object[0]);
                    break;
                }
                case 3: {
                    string = string + C01883_LC.b("Diamond", new Object[0]);
                    break;
                }
                case 2: {
                    string = string + C01883_LC.b("Gold", new Object[0]);
                    break;
                }
                case 1: {
                    string = string + C01883_LC.b("Iron", new Object[0]);
                    break;
                }
                case 0: {
                    string = string + C01883_LC.b("Rookie", new Object[0]);
                }
            }
            break;
        }
        int[] nArray2 = new int[]{10, 30, 50, 100, 200, 600, 1000, 2000};
        String[] stringArray = new String[]{"II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X"};
        if (n2 != -1) {
            int n4 = nArray2[n2];
            int n5 = n - nArray[n2];
            d2 = (double)(n5 % n4) / (double)n4;
            int n6 = n5 / n4 - 1;
            if (n6 >= 0) {
                string = string + " " + stringArray[n6];
            }
        } else {
            string = string + C01883_LC.b("Unranked", new Object[0]);
            d2 = (double)n / 50.0;
        }
        return Pair.of(string, d2);
    }

    @Override
    public boolean hh(int n) {
        if (n == N05997_a.BOWHITS.ordinal() || n == N05997_a.BOWSHOTS.ordinal()) {
            return ((N05998_b)this.lastGameMode).tracksBow;
        }
        if (n == N05997_a.MELEEHITS.ordinal() || n == N05997_a.MELEESWINGS.ordinal()) {
            return ((N05998_b)this.lastGameMode).tracksMelee;
        }
        return n <= N05997_a.LOSSES.ordinal() || n == N05997_a.WINSTREAK.ordinal();
    }

    static enum N05998_b {
        GENERAL("", true, false),
        BOW("bow_duel_", true, false),
        CLASSIC("classic_duel_", true, true),
        OPDUELS("op_duel_", false, true),
        OPDOUBLES("op_doubles_", false, true),
        NODEBUFF("potion_duel_", false, true),
        BLITZ("blitz_duel_", false, true),
        COMBO("combo_duel_", false, true),
        SUMO("sumo_duel_", false, true),
        UHC("uhc_duel_", true, true),
        SKYWARS("sw_duel_", false, true),
        MEGAWALLS("mw_duel_", true, true),
        BOWSPLEEF("bowspleef_duel_", false, false),
        BRIDGE("bridge_duel_", true, true),
        UHCDEATHMATCH("uhc_meetup_", true, true);

        String fieldName;
        boolean tracksBow;
        boolean tracksMelee;

        private N05998_b(String string2, boolean bl, boolean bl2) {
            this.fieldName = string2;
            this.tracksBow = bl;
            this.tracksMelee = bl2;
        }
    }

    static enum N05997_a {
        KILLS("kills"),
        DEATHS("deaths"),
        WINS("wins"),
        LOSSES("losses"),
        COINS("coins"),
        WINSTREAK("current_winstreak"),
        BOWHITS("bow_hits"),
        BOWSHOTS("bow_shots"),
        MELEEHITS("melee_hits"),
        MELEESWINGS("melee_swings"),
        GOALS("goals");

        public String fieldName;

        private N05997_a(String string2) {
            this.fieldName = string2;
        }
    }
}

