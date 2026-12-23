/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C03359_aMu;

final class C03360_aMv
implements C03354_aMp<C03359_aMu> {
    C03360_aMv() {
    }

    public C03359_aMu z(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        C03359_aMu c03359_aMu = new C03359_aMu();
        C03359_aMu.a(c03359_aMu).addAll((Collection)C03355_aMq.a(C03355_aMq.cQp).parse(string, c03341_aMc$N04384_a));
        return c03359_aMu;
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.z(string, c03341_aMc$N04384_a);
    }
}

