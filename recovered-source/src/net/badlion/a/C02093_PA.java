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
import net.badlion.a.C02144_Pz;
import net.badlion.a.C05125_db;

class C02093_PA
implements Function<C02016_Nd, C02016_Nd> {
    final /* synthetic */ C02144_Pz aFL;

    C02093_PA(C02144_Pz c02144_Pz) {
        this.aFL = c02144_Pz;
    }

    public C02016_Nd a(C02016_Nd c02016_Nd) {
        C05125_db.jm.a(c02016_Nd, C02015_Nc.N02856_b.TEXTURE, C02015_Nc.N02857_c.COLOR, new C02015_Nc.N02855_a(33071, 9729), 0);
        return c02016_Nd;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.a((C02016_Nd)object);
    }
}

