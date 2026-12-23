/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04636_atP;
import net.badlion.a.C04696_auW;
import net.badlion.a.C05125_db;

@C02744_aBO
public class C05138_do {
    private static final Set<String> IGNORED_MODS = new HashSet<String>();
    private Map<String, Boolean> mods = new HashMap<String, Boolean>();

    public C05138_do() {
        for (C02613_Yr c02613_Yr : C05125_db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            if (IGNORED_MODS.contains(c02613_Yr.getName()) || c02613_Yr instanceof C04636_atP || c02613_Yr instanceof C04696_auW) continue;
            this.mods.put(c02613_Yr.getName(), c02613_Yr.isEnabled());
        }
    }

    static {
        IGNORED_MODS.add("Notifications");
    }
}

