/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C02423_VM;
import net.badlion.a.C02474_WK;

public interface C02412_VB {
    public void a(C02423_VM var1, N03280_a var2, boolean var3);

    public static enum N03281_b {
        SKIN,
        CAPE,
        ELYTRA;

    }

    public static interface N03280_a {
        public void a(N03281_b var1, C02474_WK var2, Map<String, String> var3);
    }
}

