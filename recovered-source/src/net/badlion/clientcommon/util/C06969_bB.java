/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Strings
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.util;

import com.google.common.base.Strings;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07004_bk;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06969_bB {
    private static Map<Integer, MutableInt> cHJ = new HashMap<Integer, MutableInt>();
    private static Map<Integer, MutableInt> cHK = new HashMap<Integer, MutableInt>();
    public static int cHL = 0;

    @C02746_aBQ
    public static void renderDebugListLeft(List<String> list) {
        C06969_bB.renderDebugListLeft(list, true);
    }

    @C02746_aBQ
    public static void renderDebugListLeft(List<String> list, boolean bl) {
        int n;
        if (!list.isEmpty()) {
            n = list.size() - 1;
            if (list.get(n).startsWith("Skins Loaded: ")) {
                list.remove(n);
            }
            list.add("Skins Loaded: " + cHL);
        }
        for (n = 0; n < list.size(); ++n) {
            String string = list.get(n);
            if (Strings.isNullOrEmpty((String)string)) continue;
            int n2 = C05125_db.minecraft.UP().abV();
            int n3 = C05125_db.minecraft.UP().cq(string);
            int n4 = 2 + n2 * n;
            if (C05125_db.jn.Mm()) {
                MutableInt mutableInt;
                if (bl) {
                    C05125_db.iY.f(1, n4 - 1, 2 + n3 + 1, n4 + n2 - 1, -1873784752);
                }
                if (cHJ.containsKey(n)) {
                    mutableInt = cHJ.get(n);
                } else {
                    mutableInt = new MutableInt(-1);
                    cHJ.put(n, mutableInt);
                }
                C05125_db.jn.a(C07004_bk.N08588_b.F3_MENU, mutableInt, string, 2, n4, -2039584, false);
                continue;
            }
            if (bl) {
                C05125_db.iY.f(1, n4 - 1, 2 + n3 + 1, n4 + n2 - 1, -1873784752);
            }
            C05125_db.minecraft.UP().c(string, 2.0f, n4, 0xE0E0E0, false);
        }
    }

    @C02746_aBQ
    public static void renderDebugListRight(List<String> list, int n) {
        C06969_bB.renderDebugListRight(list, n, true);
    }

    @C02746_aBQ
    public static void renderDebugListRight(List<String> list, int n, boolean bl) {
        for (int i = 0; i < list.size(); ++i) {
            String string = list.get(i);
            if (Strings.isNullOrEmpty((String)string)) continue;
            int n2 = C05125_db.minecraft.UP().abV();
            int n3 = C05125_db.minecraft.UP().cq(string);
            int n4 = n - 2 - n3;
            int n5 = 2 + n2 * i;
            if (C05125_db.jn.Mm()) {
                MutableInt mutableInt;
                if (bl) {
                    C05125_db.iY.f(n4 - 1, n5 - 1, n4 + n3 + 1, n5 + n2 - 1, -1873784752);
                }
                if (cHK.containsKey(i)) {
                    mutableInt = cHK.get(i);
                } else {
                    mutableInt = new MutableInt(-1);
                    cHK.put(i, mutableInt);
                }
                C05125_db.jn.a(C07004_bk.N08588_b.F3_MENU, mutableInt, string, n4, n5, -2039584, false);
                continue;
            }
            if (bl) {
                C05125_db.iY.f(n4 - 1, n5 - 1, n4 + n3 + 1, n5 + n2 - 1, -1873784752);
            }
            C05125_db.minecraft.UP().c(string, n4, n5, 0xE0E0E0, false);
        }
    }
}

