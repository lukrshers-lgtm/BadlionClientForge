/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C02015_Nc;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C05125_db;

final class C02059_OT
implements Function<C02016_Nd, C02016_Nd> {
    C02059_OT() {
    }

    public C02016_Nd a(C02016_Nd c02016_Nd) {
        C05125_db.jm.a(c02016_Nd, C02015_Nc.N02856_b.TEXTURE, C02015_Nc.N02857_c.COLOR, new C02015_Nc.N02855_a(33069, 9728), 0);
        C05125_db.jm.a(c02016_Nd, C02015_Nc.N02856_b.TEXTURE, C02015_Nc.N02857_c.MC_DEPTH, new C02015_Nc.N02855_a(33069, 9728), 0);
        return c02016_Nd;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.a((C02016_Nd)object);
    }
}

