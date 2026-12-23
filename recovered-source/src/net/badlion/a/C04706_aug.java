/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.EnumSet;
import java.util.Set;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04707_auh;
import net.badlion.clientcommon.mods.render.C06681_bF;

public enum C04706_aug {
    LMB_CPS(C01883_LC.cW("LMB CPS"), "9.9"),
    RMB_CPS(C01883_LC.cW("RMB CPS"), "9.9"),
    COMBINED_CPS(C01883_LC.cW("LMB+RMB CPS"), "99.9 | 99.9"),
    CPS_SEPARATOR(C01883_LC.cW("SEPARATOR"), " \u2758 "),
    HOUR12(C01883_LC.cW("HOUR 0-12"), "12"),
    HOUR24(C01883_LC.cW("HOUR 0-24"), "24"),
    MINUTE(C01883_LC.cW("MINUTE"), "60"),
    AM_PM(C01883_LC.cW("AM/PM"), "AM"),
    FPS(C01883_LC.cW("FPS"), "999"),
    ENCHANT_LIST(C01883_LC.cW("ENCHANT LIST"), null),
    MLG_COBWEB(C01883_LC.cW("MLG COBWEB"), "Impossible"),
    MEMORY_PERCENTAGE(C01883_LC.cW("MEMORY PERCENT"), "50"),
    MEMORY_USED(C01883_LC.cW("MEMORY USED"), "500"),
    MEMORY_TOTAL(C01883_LC.cW("TOTAL MEMORY"), "1000"),
    SERVER_IP(C01883_LC.cW("SERVER IP"), null),
    STOPWATCH(C01883_LC.cW("STOPWATCH"), "999.95"),
    REACH(C01883_LC.cW("REACH"), "9.99"),
    COMBO(C01883_LC.cW("COMBO"), "9"),
    PING(C01883_LC.cW("PING"), "123"),
    EXAMPLE(C01883_LC.cW("EXAMPLE"), "EXAMPLE"),
    PLAYER_COUNTER(C01883_LC.cW("PLAYER COUNTER"), "999999"),
    UPTIME(C01883_LC.cW("UPTIME"), null),
    BLOCK_COUNT(C01883_LC.cW("BLOCK COUNT"), "999"),
    SPEED(C01883_LC.cW("SPEED"), "999.99999"),
    TPS(C01883_LC.cW("TPS"), "20.0");

    private Class<? extends C06681_bF> variableRenderMod;
    private C04707_auh variableCallback;
    private final String niceName;
    private final String longestProbableString;

    private C04706_aug(String string2, String string3) {
        this.niceName = string2;
        this.longestProbableString = string3;
    }

    public static void registerCallback(C06681_bF c06681_bF, C04706_aug c04706_aug, C04707_auh c04707_auh) {
        c04706_aug.variableCallback = c04707_auh;
        c04706_aug.variableRenderMod = c06681_bF.getClass();
    }

    public String getText() {
        return this.variableCallback.getText();
    }

    public static Set<C04706_aug> getVariables(C06681_bF c06681_bF) {
        EnumSet<C04706_aug> enumSet = EnumSet.noneOf(C04706_aug.class);
        for (C04706_aug c04706_aug : C04706_aug.values()) {
            if (c04706_aug.variableRenderMod != c06681_bF.getClass()) continue;
            enumSet.add(c04706_aug);
        }
        return enumSet;
    }

    public String getNiceName() {
        return "%" + C01883_LC.translate(this.niceName, new Object[0]) + "%";
    }

    public String getLongestProbableString() {
        return this.longestProbableString;
    }
}

