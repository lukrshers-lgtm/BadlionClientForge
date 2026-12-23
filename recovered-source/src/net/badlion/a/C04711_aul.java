/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04678_auE;
import net.badlion.a.C04722_auw;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04711_aul
extends C04722_auw<N05992_a> {
    @C02746_aBQ
    protected MutableBoolean showLevelStats = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean showFinalKillStats = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean showFinalKillStatsSession = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean showBedStats = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean showBedStatsSession = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean showBedsRatio = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean showFKDRatio = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean showFKDRationSession = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean showBedsRatioSession = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean showLevelsGained = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean showExperiencedGained = new MutableBoolean(true);
    private final transient String chh = C01883_LC.cW("Show Level Info");
    private final transient String chi = C01883_LC.cW("Show Final Kill Stats");
    private final transient String chj = C01883_LC.cW("Show FKDR");
    private final transient String chk = C01883_LC.cW("Show Bed Stats");
    private final transient String chl = C01883_LC.cW("Show B/L Ratio");
    private final transient String chm = C01883_LC.cW("Show Levels Gained");
    private final transient String chn = C01883_LC.cW("Show Experience Gained");

    public C04711_aul() {
        super("Bedwars");
        this.lastGameMode = N05992_a.GENERAL;
    }

    @Override
    public String[] bir() {
        String[] stringArray = new String[N05993_b.values().length];
        for (N05993_b n05993_b : N05993_b.values()) {
            stringArray[n05993_b.ordinal()] = n05993_b.fieldName;
        }
        return stringArray;
    }

    @Override
    public String[] bis() {
        String[] stringArray = new String[N05992_a.values().length];
        for (N05992_a n05992_a : N05992_a.values()) {
            stringArray[n05992_a.ordinal()] = n05992_a.gameModeName;
        }
        return stringArray;
    }

    @Override
    public void a(C04678_auE c04678_auE, boolean bl, C02797_aCO c02797_aCO) {
        int n = c04678_auE.c(N05993_b.BEDSLOST);
        float f2 = c04678_auE.d(N05993_b.BEDSBROKEN) / (float)n;
        if (Float.isInfinite(f2)) {
            f2 = c04678_auE.d(N05993_b.BEDSBROKEN);
        }
        int n2 = c04678_auE.c(N05993_b.FINALDEATHS);
        float f3 = c04678_auE.d(N05993_b.FINALKILLS) / (float)n2;
        if (Float.isInfinite(f3)) {
            f3 = c04678_auE.d(N05993_b.FINALKILLS);
        }
        String string = N05993_b.EXPERIENCE.fieldName;
        this.chU.b(c04678_auE, bl, c02797_aCO);
        if (this.showFinalKillStats.getValue().booleanValue() && !bl || bl && this.showFinalKillStatsSession.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(c04678_auE.c(N05993_b.FINALKILLS), f3, C01883_LC.b("Final Kills", new Object[0]) + ": ", " FK/D: ", this.chU.cq("F"), "", c02797_aCO, (boolean)(bl ? this.showFKDRationSession.getValue() : this.showFKDRatio.getValue()));
        }
        if (this.showBedStats.getValue().booleanValue() && !bl || bl && this.showBedStatsSession.getValue().booleanValue()) {
            this.acc += 12;
            this.chU.a(c04678_auE.c(N05993_b.BEDSBROKEN), f2, C01883_LC.b("Beds Broken", new Object[0]) + ": ", " B/L: ", c02797_aCO, (boolean)(bl ? this.showBedsRatioSession.getValue() : this.showBedsRatio.getValue()));
        }
        if (this.showLevelStats.getValue().booleanValue() && !bl) {
            this.acc += 12;
            if (this.chU.chE.has(string)) {
                Pair<Integer, Double> pair = this.hj(this.chU.chE.get(string).getAsInt());
                this.chU.a((int)pair.getA(), (float)pair.getB().doubleValue(), C01883_LC.b("Level", new Object[0]) + ": ", C01883_LC.b("Progress", new Object[0]) + ": ", 26, "%", c02797_aCO, true);
            }
        }
        if (bl && this.chV.has(string) && this.chU.chE.has(string)) {
            int n3;
            String string2;
            int n4 = this.chV.get(string).getAsInt();
            int n5 = this.chU.chE.get(string).getAsInt();
            Pair<Integer, Double> pair = this.hj(n4);
            Pair<Integer, Double> pair2 = this.hj(n5);
            int n6 = pair2.getA() - pair.getA();
            int n7 = n5 - n4;
            if (this.showLevelsGained.getValue().booleanValue()) {
                this.acc += 12;
                string2 = C01883_LC.b("Levels Gained", new Object[0]);
                this.chU.a(2.0f, string2 + ": ", c02797_aCO);
                n3 = this.chU.cq(string2 + ": ");
                this.chU.a((float)(n3 + 2), String.valueOf(n6), this.chU.numberColorText);
            }
            if (this.showExperiencedGained.getValue().booleanValue()) {
                this.acc += 12;
                string2 = C01883_LC.b("Experience Gained", new Object[0]);
                this.chU.a(2.0f, string2 + ": ", c02797_aCO);
                n3 = this.chU.cq(string2 + ": ");
                this.chU.a((float)(n3 + 2), String.valueOf(n7), this.chU.numberColorText);
            }
        }
    }

    @Override
    public void ahV() {
        this.showLevelStats.setValue(true);
        this.showFinalKillStats.setValue(true);
        this.showFKDRatio.setValue(true);
        this.showBedStats.setValue(true);
        this.showBedsRatio.setValue(true);
        this.showLevelsGained.setValue(true);
        this.showExperiencedGained.setValue(true);
        this.showBedStatsSession.setValue(true);
        this.showFinalKillStatsSession.setValue(true);
        this.showBedsRatioSession.setValue(true);
        this.showFKDRationSession.setValue(true);
        this.lastGameMode = N05992_a.GENERAL;
    }

    @Override
    public void b(C02587_YR c02587_YR) {
        c02587_YR.a(new C02657_Zi(C01883_LC.translate(this.chh, new Object[0]), this.showLevelStats), new C02657_Zi(C01883_LC.translate(this.chi, new Object[0]), this.showFinalKillStats, this.chU.chz));
        if (this.showFinalKillStats.getValue().booleanValue()) {
            c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.translate(this.chj, new Object[0]), this.showFKDRatio));
        }
        c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.translate(this.chk, new Object[0]), this.showBedStats, this.chU.chz));
        if (this.showBedStats.getValue().booleanValue()) {
            c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.translate(this.chl, new Object[0]), this.showBedsRatio));
        }
    }

    @Override
    public void c(C02587_YR c02587_YR) {
        c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.translate(this.chi, new Object[0]), this.showFinalKillStatsSession, this.chU.chz)});
        if (this.showFinalKillStatsSession.getValue().booleanValue()) {
            c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.translate(this.chj, new Object[0]), this.showFKDRationSession));
        }
        c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.translate(this.chk, new Object[0]), this.showBedStatsSession, this.chU.chz));
        if (this.showBedStats.getValue().booleanValue()) {
            c02587_YR.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.translate(this.chl, new Object[0]), this.showBedsRatioSession));
        }
        c02587_YR.a(new C02657_Zi(C01883_LC.translate(this.chm, new Object[0]), this.showLevelsGained), new C02657_Zi(C01883_LC.translate(this.chn, new Object[0]), this.showExperiencedGained));
    }

    @Override
    public void kQ(String string) {
        if ((string = string.toLowerCase(Locale.ROOT)).contains("eight_one")) {
            this.lastGameMode = N05992_a.SOLO;
        } else if (string.contains("eight_two")) {
            this.lastGameMode = N05992_a.DOUBLES;
        } else if (string.contains("four_three")) {
            this.lastGameMode = N05992_a.TRIPLES;
        } else if (string.contains("four_four")) {
            this.lastGameMode = N05992_a.QUADS;
        }
    }

    @Override
    public String getPrefix() {
        return ((N05992_a)this.lastGameMode).gameModeName;
    }

    @Override
    public String a(N05992_a n05992_a) {
        String string = C01883_LC.b("General", new Object[0]);
        switch (n05992_a) {
            case SOLO: {
                return C01883_LC.b("Solo", new Object[0]);
            }
            case DOUBLES: {
                return C01883_LC.b("Doubles", new Object[0]);
            }
            case TRIPLES: {
                return "3v3v3v3";
            }
            case QUADS: {
                return "4v4v4v4";
            }
        }
        return string;
    }

    @Override
    public boolean hh(int n) {
        return n != N05993_b.EXPERIENCE.ordinal();
    }

    private double hi(int n) {
        if (n == 0) {
            return 0.0;
        }
        double d2 = this.av(n);
        if (d2 > 4.0) {
            return 5000.0;
        }
        switch ((int)d2) {
            case 1: {
                return 500.0;
            }
            case 2: {
                return 1000.0;
            }
            case 3: {
                return 2000.0;
            }
            case 4: {
                return 3500.0;
            }
        }
        return 5000.0;
    }

    private double av(double d2) {
        if (d2 > 1000.0) {
            return d2 - 1000.0;
        }
        return d2 % 100.0;
    }

    protected Pair<Integer, Double> hj(int n) {
        double d2;
        int n2 = (int)Math.floor((float)n / 487000.0f);
        int n3 = n2 * 100;
        double d3 = n - n2 * 487000;
        for (int i = 1; i <= 4 && !(d3 < (d2 = this.hi(i))); d3 -= d2, ++i) {
            ++n3;
        }
        return new Pair<Integer, Double>(n3 + (int)Math.floor(d3 / 5000.0), d3 % 5000.0 / 50.0);
    }

    static enum N05992_a {
        GENERAL(""),
        SOLO("eight_one_"),
        DOUBLES("eight_two_"),
        TRIPLES("four_three_"),
        QUADS("four_four_");

        public String gameModeName;

        private N05992_a(String string2) {
            this.gameModeName = string2;
        }
    }

    static enum N05993_b {
        KILLS("kills_bedwars"),
        DEATHS("deaths_bedwars"),
        WINS("wins_bedwars"),
        LOSSES("losses_bedwars"),
        COINS("coins"),
        WINSTREAK("winstreak"),
        EXPERIENCE("Experience"),
        BEDSBROKEN("beds_broken_bedwars"),
        BEDSLOST("beds_lost_bedwars"),
        FINALKILLS("final_kills_bedwars"),
        FINALDEATHS("final_deaths_bedwars");

        public transient String fieldName;

        private N05993_b(String string2) {
            this.fieldName = string2;
        }
    }
}

