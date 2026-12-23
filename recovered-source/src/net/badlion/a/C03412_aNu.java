/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03411_aNt;

final class C03412_aNu
implements C03354_aMp<C03411_aNt> {
    C03412_aNu() {
    }

    public C03411_aNt H(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        if ((string = string.trim()).startsWith("[") && string.endsWith("]")) {
            return new C03411_aNt(string.replace("[", "").replace("]", ""), C03411_aNt.N04461_a.SCREEN);
        }
        if ("<profile>".equals(string)) {
            return new C03411_aNt(null, C03411_aNt.N04461_a.PROFILE);
        }
        if ("<empty>".equals(string) || "<skip>".equals(string)) {
            return new C03411_aNt(null, C03411_aNt.N04461_a.EMPTY);
        }
        if ("*".equals(string) || "<all>".equals(string)) {
            return new C03411_aNt(null, C03411_aNt.N04461_a.ALL);
        }
        return new C03411_aNt(string, C03411_aNt.N04461_a.OPTION);
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.H(string, c03341_aMc$N04384_a);
    }
}

