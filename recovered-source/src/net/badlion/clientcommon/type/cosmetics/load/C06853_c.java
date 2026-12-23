/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.load;

import java.util.HashSet;
import java.util.Set;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.type.cosmetics.load.C06854_d;
import net.badlion.clientcommon.type.cosmetics.load.C06855_e;

public abstract class C06853_c
implements C06854_d {
    protected final Set<C02806_aCX> cuU = new HashSet<C02806_aCX>();
    protected final Set<String> cuV = new HashSet<String>();

    @Override
    public void d(C02806_aCX c02806_aCX) {
        this.cuU.remove(c02806_aCX);
    }

    @Override
    public boolean a(C06855_e c06855_e) {
        return C05125_db.jl.md(c06855_e.getAsString());
    }

    @Override
    public C06855_e b(C03379_aNN c03379_aNN) {
        return new C06855_e(c03379_aNN.buJ(), c03379_aNN.brv(), c03379_aNN.bHJ());
    }

    @Override
    public C06855_e b(C03379_aNN c03379_aNN, int n) {
        return new C06855_e(c03379_aNN.buJ(), c03379_aNN.brv(), c03379_aNN.bHJ(), n);
    }

    @Override
    public C06855_e b(C03379_aNN c03379_aNN, String string) {
        return new C06855_e(c03379_aNN.buJ(), c03379_aNN.brv(), c03379_aNN.bHJ(), string);
    }

    @Override
    public C06855_e a(C03379_aNN c03379_aNN, int n, String string) {
        return new C06855_e(c03379_aNN.buJ(), c03379_aNN.brv(), c03379_aNN.bHJ(), n, string);
    }
}

