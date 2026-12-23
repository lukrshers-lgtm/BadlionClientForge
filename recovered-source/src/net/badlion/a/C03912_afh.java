/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02481_WR;
import net.badlion.a.C02489_WZ;

public enum C03912_afh {
    S(C02481_WR.aNb + C02481_WR.aNm + "S", C02481_WR.aNb + C02481_WR.aNm + "T1"),
    A_PLUS(C02481_WR.aNg + "A" + C02481_WR.aNb + "+", C02481_WR.aNg + "HT" + C02481_WR.aNb + "2"),
    A(C02481_WR.aNg + "A", C02481_WR.aNg + "LT2"),
    A_MINUS(C02481_WR.aNg + "A" + C02481_WR.aMY + "-", C02481_WR.aNg + "HT" + C02481_WR.aMY + "3"),
    B_PLUS(C02481_WR.aMY + "B" + C02481_WR.aNg + "+", C02481_WR.aMY + "LT3"),
    B_MINUS(C02481_WR.aMY + "B" + C02481_WR.aMX + "-", C02481_WR.aMY + "HT" + C02481_WR.aMX + "4"),
    C_PLUS(C02481_WR.aMX + "C" + C02481_WR.aMY + "+", C02481_WR.aMX + "LT4"),
    C_MINUS(C02481_WR.aMX + "C" + C02481_WR.aNc + "-", C02481_WR.aMX + "HT" + C02481_WR.aNc + "5"),
    D_PLUS(C02481_WR.aNc + "D" + C02481_WR.aMX + "+", C02481_WR.aNc + "LT" + C02481_WR.aNc + "5"),
    D_MINUS(C02481_WR.aNc + "D" + C02481_WR.aNh + "-", C02481_WR.aNc + "HT" + C02481_WR.aNh + "6"),
    F(C02481_WR.aNh + "F", C02481_WR.aNh + "LT6");

    private static final Map<String, C03912_afh> VALUES;
    private final String skillTierDisplay;
    private final String mcTiersDisplay;

    private C03912_afh(String string2, String string3) {
        this.skillTierDisplay = string2;
        this.mcTiersDisplay = string3;
    }

    public String getSkillTierDisplay() {
        return this.skillTierDisplay;
    }

    public String getMcTiersDisplay() {
        return this.mcTiersDisplay;
    }

    public static C03912_afh fromString(String string) {
        return VALUES.get(string);
    }

    static {
        VALUES = new HashMap<String, C03912_afh>();
        for (C03912_afh c03912_afh : C03912_afh.values()) {
            VALUES.put(C02489_WZ.stripColorCodesIncludingInvalid(c03912_afh.getSkillTierDisplay()), c03912_afh);
        }
    }
}

