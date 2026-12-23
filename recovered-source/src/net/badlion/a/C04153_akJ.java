/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04146_akC;

public enum C04153_akJ {
    BLOOD_OPEN(C01883_LC.cW("Blood Open")),
    BLOOD_CLEAR(C01883_LC.cW("Blood Cleared")),
    F1_BONZO_1_KILLED(C01883_LC.cW("Bonzo Killed")),
    F1_BONZO_2_KILLED(C01883_LC.cW("Bonzo Respawn")),
    F2_SCARF_FREED(C01883_LC.cW("Scarf Freed")),
    F2_SCARF_KILLED(C01883_LC.cW("Scarf Killed")),
    F3_BOSS_ENTERED(C01883_LC.cW("Boss Entered")),
    F3_PROFESSOR_FREED(C01883_LC.cW("Professor Freed")),
    F3_PROFESSOR_1_KILLED(C01883_LC.cW("Professor 1 Killed")),
    F3_PROFESSOR_2_KILLED(C01883_LC.cW("Professor 2 Killed")),
    F4_THORN_ENTERED(C01883_LC.cW("Thorn Entered")),
    F4_THORN_KILLED(C01883_LC.cW("Thorn Killed")),
    F5_LIVID_ENTERED(C01883_LC.cW("Livid Entered")),
    F5_LIVID_KILLED(C01883_LC.cW("Livid Killed")),
    F6_ENTRY(C01883_LC.cW("Boss Entered")),
    F6_TERRACOTTA(C01883_LC.cW("Terracotta Phase")),
    F6_GIANTS(C01883_LC.cW("Giants Phase")),
    F6_SADAN(C01883_LC.cW("Sadan Phase")),
    F7_ENTRY(C01883_LC.cW("Boss Entered")),
    F7_PHASE1(C01883_LC.cW("Phase 1")),
    F7_PHASE2(C01883_LC.cW("Phase 2")),
    F7_PHASE3(C01883_LC.cW("Phase 3")),
    F7_PHASE4(C01883_LC.cW("Phase 4")),
    F7_PHASE5(C01883_LC.cW("Phase 5"));

    private final String name;
    private static final Map<C04146_akC, List<C04153_akJ>> FLOOR_TIMERS;

    private C04153_akJ(String string2) {
        this.name = string2;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public static List<C04153_akJ> getTimers(C04146_akC c04146_akC) {
        return FLOOR_TIMERS.get((Object)c04146_akC);
    }

    static {
        FLOOR_TIMERS = new HashMap<C04146_akC, List<C04153_akJ>>();
        FLOOR_TIMERS.put(C04146_akC.FLOOR_0, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR));
        FLOOR_TIMERS.put(C04146_akC.FLOOR_I, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR, F1_BONZO_1_KILLED, F1_BONZO_2_KILLED));
        FLOOR_TIMERS.put(C04146_akC.FLOOR_II, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR, F2_SCARF_FREED, F2_SCARF_KILLED));
        FLOOR_TIMERS.put(C04146_akC.FLOOR_III, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR, F3_BOSS_ENTERED, F3_PROFESSOR_FREED, F3_PROFESSOR_1_KILLED, F3_PROFESSOR_2_KILLED));
        FLOOR_TIMERS.put(C04146_akC.FLOOR_IV, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR, F4_THORN_ENTERED, F4_THORN_KILLED));
        FLOOR_TIMERS.put(C04146_akC.FLOOR_V, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR, F5_LIVID_ENTERED, F5_LIVID_KILLED));
        FLOOR_TIMERS.put(C04146_akC.FLOOR_VI, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR, F6_ENTRY, F6_TERRACOTTA, F6_GIANTS, F6_SADAN));
        FLOOR_TIMERS.put(C04146_akC.FLOOR_VII, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR, F7_ENTRY, F7_PHASE1, F7_PHASE2, F7_PHASE3, F7_PHASE4, F7_PHASE5));
    }
}

