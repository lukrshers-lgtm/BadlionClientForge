/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04367_aoL;
import net.badlion.a.C04368_aoM;
import net.badlion.a.C04369_aoN;
import net.badlion.a.C04370_aoO;
import net.badlion.a.C04371_aoP;
import net.badlion.a.C04372_aoQ;
import net.badlion.a.C04373_aoR;
import net.badlion.a.C04374_aoS;

public enum C04366_aoK {
    WEAPON(C01883_LC.cW("Weapons"), new C04367_aoL()),
    ARMOR(C01883_LC.cW("Armor"), new C04368_aoM()),
    ACCESSORY(C01883_LC.cW("Accessory"), new C04369_aoN()),
    PET(C01883_LC.cW("Pets"), new C04370_aoO()),
    DUNGEON(C01883_LC.cW("Dungeon"), new C04371_aoP()),
    COSMETIC(C01883_LC.cW("Cosmetic"), new C04372_aoQ()),
    REFORGE(C01883_LC.cW("Reforge"), new C04373_aoR()),
    ALL(C01883_LC.cW("All Items"), new C04374_aoS());

    public static final Set<C04366_aoK> SET_ALL;
    private static final C04366_aoK[] VALUES;
    private final String name;
    private final Function<List<String>, Boolean> filter;

    private C04366_aoK(String string2, Function<List<String>, Boolean> function) {
        this.name = string2;
        this.filter = function;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    private boolean matches(List<String> list) {
        return (Boolean)this.filter.apply(list);
    }

    public static int fromLore(List<String> list) {
        int n = 1 << ALL.ordinal();
        if (list.isEmpty()) {
            return n;
        }
        for (C04366_aoK c04366_aoK : VALUES) {
            if (!c04366_aoK.matches(list)) continue;
            n |= 1 << c04366_aoK.ordinal();
        }
        return n;
    }

    public static boolean has(int n, C04366_aoK c04366_aoK) {
        return (n & 1 << c04366_aoK.ordinal()) != 0;
    }

    public static Set<C04366_aoK> fromMask(int n) {
        EnumSet<C04366_aoK> enumSet = EnumSet.of(ALL);
        for (C04366_aoK c04366_aoK : VALUES) {
            if (!C04366_aoK.has(n, c04366_aoK)) continue;
            enumSet.add(c04366_aoK);
        }
        return enumSet;
    }

    static {
        SET_ALL = EnumSet.of(ALL);
        VALUES = C04366_aoK.values();
    }
}

