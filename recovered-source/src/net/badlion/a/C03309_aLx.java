/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03308_aLw;
import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C05125_db;

final class C03309_aLx
implements C03354_aMp<C03308_aLw> {
    C03309_aLx() {
    }

    public C03308_aLw e(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        C03308_aLw c03308_aLw = new C03308_aLw();
        for (String string2 : C03355_aMq.a(C03355_aMq.cQs).parse(string, c03341_aMc$N04384_a)) {
            String string3 = "minecraft";
            String string4 = string2;
            if (string2.contains(":")) {
                String[] stringArray = string2.split(":");
                string3 = stringArray[0];
                string4 = string2.substring(string2.indexOf(":") + 1);
            }
            C03308_aLw.a(c03308_aLw).add(C05125_db.jd.dY(string3 + ":block/" + string4));
        }
        return c03308_aLw;
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.e(string, c03341_aMc$N04384_a);
    }
}

