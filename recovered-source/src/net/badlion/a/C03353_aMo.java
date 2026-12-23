/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03349_aMk;
import net.badlion.a.C03352_aMn;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;
import net.badlion.clientcommon.util.Pair;

final class C03353_aMo
implements C03354_aMp<C03352_aMn> {
    C03353_aMo() {
    }

    public C03352_aMn n(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        C03352_aMn c03352_aMn = new C03352_aMn();
        for (String string2 : C03355_aMq.a(C03355_aMq.cQs).parse(string, c03341_aMc$N04384_a)) {
            boolean bl = false;
            if (string2.contains("%")) {
                string2 = string2.replace("%", "");
                bl = true;
            }
            C03349_aMk c03349_aMk = C03349_aMk.cNy.parse(string2, c03341_aMc$N04384_a);
            C03352_aMn.a(c03352_aMn).add(Pair.of(c03349_aMk, bl));
        }
        return c03352_aMn;
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.n(string, c03341_aMc$N04384_a);
    }
}

