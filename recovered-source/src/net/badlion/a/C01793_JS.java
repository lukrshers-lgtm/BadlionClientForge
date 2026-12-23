/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01792_JR;
import net.badlion.a.C02015_Nc;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C05125_db;

class C01793_JS
implements Function<C02016_Nd, C02016_Nd> {
    final /* synthetic */ C01792_JR anL;

    C01793_JS(C01792_JR c01792_JR) {
        this.anL = c01792_JR;
    }

    public C02016_Nd a(C02016_Nd c02016_Nd) {
        C05125_db.jm.a(c02016_Nd, C02015_Nc.N02856_b.TEXTURE, C02015_Nc.N02857_c.COLOR, new C02015_Nc.N02855_a(), 0);
        return c02016_Nd;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.a((C02016_Nd)object);
    }
}

