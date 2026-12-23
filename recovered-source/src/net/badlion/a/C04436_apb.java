/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.collect.ImmutableSet
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C04437_apc;

public abstract class C04436_apb {
    private final Set<String> bER;
    private final Cache<C02374_UQ, C04437_apc> bES;

    protected C04436_apb(String ... stringArray) {
        this.bER = ImmutableSet.copyOf((Object[])stringArray);
        this.bES = Caffeine.newBuilder().expireAfterAccess(30L, TimeUnit.SECONDS).build();
    }

    protected boolean isEnabled() {
        return true;
    }

    protected boolean m(C02374_UQ c02374_UQ) {
        return true;
    }

    public final void a(C02374_UQ c02374_UQ, double d2, double d3, double d4) {
        if (this.m(c02374_UQ)) {
            C04437_apc c04437_apc = (C04437_apc)this.bES.getIfPresent((Object)c02374_UQ);
            if (c04437_apc == null) {
                c04437_apc = new C04437_apc();
            }
            this.bES.put((Object)c02374_UQ, (Object)c04437_apc);
            c04437_apc.S(d2, d3, d4);
        }
    }

    public final boolean a(String string, double d2, double d3, double d4) {
        if (!this.isEnabled() || !this.bER.contains(string)) {
            return true;
        }
        for (C04437_apc c04437_apc : this.bES.asMap().values()) {
            if (!c04437_apc.i(d2, d3, d4, 0.5)) continue;
            return false;
        }
        for (C04437_apc c04437_apc : this.bES.asMap().values()) {
            if (!c04437_apc.i(d2, d3, d4, 0.5)) continue;
            return false;
        }
        return true;
    }
}

