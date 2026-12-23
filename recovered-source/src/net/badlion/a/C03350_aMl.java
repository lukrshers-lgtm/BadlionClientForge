/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03349_aMk;
import net.badlion.a.C03354_aMp;
import net.badlion.clientcommon.util.C07038_cm;
import net.badlion.clientcommon.util.Pair;

final class C03350_aMl
implements C03354_aMp<C03349_aMk> {
    C03350_aMl() {
    }

    public C03349_aMk m(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        C03349_aMk c03349_aMk = new C03349_aMk();
        for (String string2 : string.split(", +|, |,|\\s+")) {
            String[] stringArray = C03349_aMk.wG().matcher(string2).replaceAll("$1&$2").split("&");
            if (stringArray.length == 2) {
                String string3 = stringArray[0];
                string3 = C07038_cm.a(string3, '(');
                string3 = C07038_cm.a(string3, ')');
                String string4 = stringArray[1];
                string4 = C07038_cm.a(string4, '(');
                string4 = C07038_cm.a(string4, ')');
                int n = Integer.parseInt(string3);
                int n2 = Integer.parseInt(string4);
                c03349_aMk.ranges.add(Pair.of(n, n2));
                continue;
            }
            string2 = C07038_cm.a(string2, '(');
            if ((string2 = C07038_cm.a(string2, ')')).endsWith("-")) {
                string2 = string2.substring(0, string2.length() - 1);
                int n = Integer.parseInt(string2);
                c03349_aMk.ranges.add(Pair.of(n, Integer.MAX_VALUE));
                continue;
            }
            int n = Integer.parseInt(string2);
            c03349_aMk.ranges.add(Pair.of(n, n));
        }
        return c03349_aMk;
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.m(string, c03341_aMc$N04384_a);
    }
}

