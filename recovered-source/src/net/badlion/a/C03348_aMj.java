/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02369_UL;
import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03347_aMi;
import net.badlion.a.C03347_aMi$N04391_a;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;

final class C03348_aMj
implements C03354_aMp<C03347_aMi> {
    C03348_aMj() {
    }

    public C03347_aMi l(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        C03347_aMi c03347_aMi = new C03347_aMi();
        for (String string2 : C03355_aMq.a(C03355_aMq.cQs).parse(string, c03341_aMc$N04384_a)) {
            C03347_aMi.a(c03347_aMi).add(new C03347_aMi$N04391_a(C02369_UL.N03233_a.byName(string2), null));
        }
        return c03347_aMi;
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.l(string, c03341_aMc$N04384_a);
    }
}

