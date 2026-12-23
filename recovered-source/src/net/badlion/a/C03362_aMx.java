/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C03361_aMw;

final class C03362_aMx
implements C03354_aMp<C03361_aMw> {
    C03362_aMx() {
    }

    public C03361_aMw A(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        C03361_aMw c03361_aMw = new C03361_aMw();
        for (String string2 : C03355_aMq.a(C03355_aMq.cQs).parse(string, c03341_aMc$N04384_a)) {
            String[] stringArray = string2.split(":");
            if (stringArray.length == 1) {
                c03361_aMw.names.add(stringArray[0]);
                continue;
            }
            c03361_aMw.names.add(stringArray[1]);
        }
        return c03361_aMw;
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.A(string, c03341_aMc$N04384_a);
    }
}

