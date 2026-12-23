/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Iterator;
import net.badlion.a.C02371_UN;
import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03349_aMk;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C03357_aMs;
import net.badlion.a.C03357_aMs$N04402_a;

final class C03358_aMt
implements C03354_aMp<C03357_aMs> {
    C03358_aMt() {
    }

    public C03357_aMs y(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        C03357_aMs c03357_aMs = new C03357_aMs();
        Iterator<String> iterator = C03355_aMq.a(C03355_aMq.cQs).parse(string, c03341_aMc$N04384_a).iterator();
        while (iterator.hasNext()) {
            String string2;
            String string3 = string2 = iterator.next();
            C03349_aMk c03349_aMk = null;
            if (string2.contains(":")) {
                String[] stringArray = string2.split(":");
                string3 = stringArray[0];
                c03349_aMk = C03349_aMk.cNy.parse(string2.substring(string3.length() + 1), c03341_aMc$N04384_a);
            }
            C03357_aMs.a(c03357_aMs).add(new C03357_aMs$N04402_a(C02371_UN.N03236_a.byName(string3), c03349_aMk, null));
        }
        return c03357_aMs;
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.y(string, c03341_aMc$N04384_a);
    }
}

