/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02608_Ym;
import net.badlion.a.C05874_ri;
import net.badlion.clientcommon.util.C06943_ac;

class C05880_ro
implements C06943_ac<C02608_Ym> {
    final /* synthetic */ C05874_ri Mc;

    C05880_ro(C05874_ri c05874_ri) {
        this.Mc = c05874_ri;
    }

    public void f(C02608_Ym c02608_Ym) {
        C05874_ri.c(this.Mc, c02608_Ym.getModProfileInfo());
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.f((C02608_Ym)object);
    }
}

