/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04678_auE;
import net.badlion.a.C04722_auw;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04725_auz
extends C04722_auw<N06012_a> {
    @C02746_aBQ
    protected MutableBoolean showFinalKillStats = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean showFinalKillStatsSession = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean showFKDRatio = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean showFKDRationSession = new MutableBoolean(true);
    private final transient String chi = C01883_LC.cW("Show Final Kill Stats");
    private final transient String chj = C01883_LC.cW("Show FKDR");

    public C04725_auz() {
        super("Walls3");
        this.lastGameMode = N06012_a.GENERAL;
    }

    @Override
    public String[] bir() {
        N06013_b[] n06013_bArray = N06013_b.values();
        String[] stringArray = new String[n06013_bArray.length];
        for (int i = 0; i < n06013_bArray.length; ++i) {
            stringArray[i] = n06013_bArray[i].fieldName;
        }
        return stringArray;
    }

    @Override
    public String[] bis() {
        N06012_a[] n06012_aArray = N06012_a.values();
        String[] stringArray = new String[n06012_aArray.length];
        for (int i = 0; i < n06012_aArray.length; ++i) {
            stringArray[i] = n06012_aArray[i].name;
        }
        return stringArray;
    }

    @Override
    public void a(C04678_auE c04678_auE, boolean bl, C02797_aCO c02797_aCO) {
        this.chU.a(c04678_auE, bl, c02797_aCO, false, true, true);
        if (bl ? this.showFinalKillStatsSession.booleanValue() : this.showFinalKillStats.booleanValue()) {
            int n = c04678_auE.c(N06013_b.FINAL_DEATHS);
            int n2 = c04678_auE.c(N06013_b.FINAL_KILLS);
            float f2 = (float)n2 / (float)n;
            if (Float.isInfinite(f2)) {
                f2 = n2;
            }
            this.acc += 12;
            this.chU.a(c04678_auE.c(N06013_b.FINAL_KILLS), f2, C01883_LC.b("Final Kills", new Object[0]) + ": ", " FK/D: ", this.chU.cq("F"), "", c02797_aCO, (boolean)(bl ? this.showFKDRationSession.getValue() : this.showFKDRatio.getValue()));
        }
    }

    @Override
    public void ahV() {
        this.showFinalKillStats.setValue(true);
        this.showFinalKillStatsSession.setValue(true);
        this.showFKDRatio.setValue(true);
        this.showFKDRationSession.setValue(true);
        this.lastGameMode = N06012_a.GENERAL;
    }

    @Override
    public void b(C02587_YR c02587_YR) {
        c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.translate(this.chi, new Object[0]), this.showFinalKillStats, this.chU.chz)});
        if (this.showFinalKillStats.getValue().booleanValue()) {
            c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.translate(this.chj, new Object[0]), this.showFKDRatio, this.chU.chz)});
        }
    }

    @Override
    public void c(C02587_YR c02587_YR) {
    }

    @Override
    public void kQ(String string) {
        switch (string) {
            case "face_off": {
                this.lastGameMode = N06012_a.FACEOFF;
                break;
            }
            case "standard": {
                this.lastGameMode = N06012_a.STANDARD;
                break;
            }
            case "challenge": {
                this.lastGameMode = N06012_a.CHALLENGE;
            }
        }
    }

    @Override
    public String getPrefix() {
        return "";
    }

    @Override
    public String getSuffix() {
        return ((N06012_a)this.lastGameMode).name;
    }

    @Override
    public String a(N06012_a n06012_a) {
        switch (n06012_a) {
            case FACEOFF: {
                return C01883_LC.b("Face Off", new Object[0]);
            }
            case STANDARD: {
                return C01883_LC.b("Standard", new Object[0]);
            }
            case CHALLENGE: {
                return C01883_LC.b("Challenge", new Object[0]);
            }
        }
        return C01883_LC.b("General", new Object[0]);
    }

    @Override
    public boolean hh(int n) {
        return n <= N06012_a.GENERAL.ordinal();
    }

    static enum N06012_a {
        FACEOFF("_face_off"),
        STANDARD("_standard"),
        CHALLENGE("_challenge"),
        GENERAL("");

        final String name;

        private N06012_a(String string2) {
            this.name = string2;
        }
    }

    static enum N06013_b {
        KILLS("kills"),
        DEATHS("deaths"),
        WINS("wins"),
        LOSSES("losses"),
        COINS("coins"),
        FINAL_KILLS("final_kills"),
        FINAL_DEATHS("final_deaths");

        final String fieldName;

        private N06013_b(String string2) {
            this.fieldName = string2;
        }
    }
}

