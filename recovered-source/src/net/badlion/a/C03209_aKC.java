/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.common.collect.Sets;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02553_Xk;
import org.jetbrains.annotations.Nullable;

public class C03209_aKC {
    private static final Set<Object> cKY = Sets.newSetFromMap(new ConcurrentHashMap());
    private static final Map<C02474_WK, C02553_Xk.N03437_a> cKZ = new ConcurrentHashMap<C02474_WK, C02553_Xk.N03437_a>();

    private C03209_aKC() {
    }

    public static void z(C02474_WK c02474_WK) {
        cKY.add(c02474_WK.getResourceLocation());
        cKZ.remove(c02474_WK);
    }

    public static void A(C02474_WK c02474_WK) {
        cKY.remove(c02474_WK.getResourceLocation());
        cKZ.remove(c02474_WK);
    }

    @Nullable
    public static C02553_Xk.N03437_a a(C02474_WK c02474_WK, C02553_Xk c02553_Xk) {
        C02553_Xk.N03437_a n03437_a = cKZ.get(c02474_WK);
        if (n03437_a == null) {
            n03437_a = c02553_Xk.u(c02474_WK);
            cKZ.put(c02474_WK, n03437_a);
        }
        return n03437_a;
    }

    public static <S> Set<S> bEy() {
        return cKY;
    }

    public static void reset() {
        cKY.clear();
        cKZ.clear();
    }
}

