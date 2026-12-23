/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C03363_aMy;

final class C03356_aMr
implements C03354_aMp<C03363_aMy> {
    private final C03354_aMp<Map<String, String>> cQj = C03355_aMq.b(C03355_aMq.cQs, C03355_aMq.cQs);

    C03356_aMr() {
    }

    public C03363_aMy x(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return new C03363_aMy(this.cQj.parse("nbt.", c03341_aMc$N04384_a));
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.x(string, c03341_aMc$N04384_a);
    }
}

