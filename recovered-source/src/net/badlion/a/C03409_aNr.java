/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03408_aNq;

final class C03409_aNr
implements C03354_aMp<C03408_aNq> {
    C03409_aNr() {
    }

    public C03408_aNq G(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        String[] stringArray = (string = string.trim()).split("[:=]");
        if (stringArray.length != 1) {
            String string2 = stringArray[0];
            String string3 = stringArray[1];
            return new C03408_aNq(string2, string3, C03408_aNq.N04457_a.SET_VALUE);
        }
        if (string.startsWith("profile.")) {
            stringArray = string.split("\\.");
            return new C03408_aNq(stringArray[1], null, C03408_aNq.N04457_a.COPY_PROFILE);
        }
        if (string.startsWith("!program.")) {
            stringArray = string.split("\\.");
            return new C03408_aNq(stringArray[1], null, C03408_aNq.N04457_a.DISABLE_PROGRAM);
        }
        String string4 = string;
        String string5 = "ON";
        if (string4.startsWith("!")) {
            string4 = string4.substring(1);
            string5 = "OFF";
        }
        return new C03408_aNq(string4, string5, C03408_aNq.N04457_a.SET_VALUE);
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.G(string, c03341_aMc$N04384_a);
    }
}

