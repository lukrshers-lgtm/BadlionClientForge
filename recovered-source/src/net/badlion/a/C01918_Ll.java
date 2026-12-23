/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01917_Lk;
import net.badlion.a.C02015_Nc;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C05125_db;

class C01918_Ll
implements Function<C02016_Nd, C02016_Nd> {
    final /* synthetic */ C01917_Lk arp;

    C01918_Ll(C01917_Lk c01917_Lk) {
        this.arp = c01917_Lk;
    }

    public C02016_Nd a(C02016_Nd c02016_Nd) {
        C05125_db.jm.a(c02016_Nd, C02015_Nc.N02856_b.TEXTURE, C02015_Nc.N02857_c.COLOR, new C02015_Nc.N02855_a(), 0);
        C05125_db.jm.a(c02016_Nd, C02015_Nc.N02856_b.TEXTURE, C02015_Nc.N02857_c.COLOR, new C02015_Nc.N02855_a(), 1);
        C05125_db.jm.a(c02016_Nd, C02015_Nc.N02856_b.TEXTURE, C02015_Nc.N02857_c.MC_DEPTH, new C02015_Nc.N02855_a(33071, 9729), 0);
        return c02016_Nd;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.a((C02016_Nd)object);
    }
}

