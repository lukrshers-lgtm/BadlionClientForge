/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import com.mlomb.freetypejni.Library;
import net.badlion.a.C02525_XI;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06894_I;

public final class C05129_df {
    private static final C05129_df kW = new C05129_df();
    private static final ThreadLocal<C05129_df> kX = new ThreadLocal();
    public final C06894_I kY = new C06894_I();
    public final C02525_XI kZ = new C02525_XI();
    public Object la;
    public Library lb;
    public boolean lc;

    public static C05129_df gf() {
        if (C05125_db.minecraft.isMainThread()) {
            return kW;
        }
        return C05129_df.gg();
    }

    private static C05129_df gg() {
        ThreadLocal<C05129_df> threadLocal = kX;
        C05129_df c05129_df = threadLocal.get();
        if (c05129_df == null) {
            c05129_df = new C05129_df();
            threadLocal.set(c05129_df);
        }
        return c05129_df;
    }
}

