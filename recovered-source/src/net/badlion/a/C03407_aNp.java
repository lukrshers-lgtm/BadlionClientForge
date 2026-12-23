/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.Map;
import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C03406_aNo;
import net.badlion.a.C03408_aNq;
import net.badlion.a.C03410_aNs;
import net.badlion.a.C03411_aNt;

final class C03407_aNp
implements C03354_aMp<C03406_aNo> {
    C03407_aNp() {
    }

    public C03406_aNo F(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        Map<String, String> map = c03341_aMc$N04384_a.getProperties();
        C03406_aNo c03406_aNo = new C03406_aNo();
        boolean bl = false;
        for (String string2 : map.keySet()) {
            C03410_aNs c03410_aNs;
            Object object;
            if ("sliders".equals(string2)) {
                bl = true;
                c03406_aNo.cSY.addAll((Collection<String>)C03355_aMq.a(C03355_aMq.cQs).parse(map.get(string2), c03341_aMc$N04384_a));
                continue;
            }
            if (string2.startsWith("profile.")) {
                bl = true;
                object = string2.split("\\.");
                String string3 = object[1];
                c03406_aNo.cSZ.put(string3, C03355_aMq.a(C03408_aNq.cNy).parse(map.get(string2), c03341_aMc$N04384_a));
                continue;
            }
            if (string2.equals("screen")) {
                bl = true;
                c03406_aNo.cSW.Ea.addAll((Collection<C03411_aNt>)C03355_aMq.a(C03411_aNt.cNy).parse(map.get(string2), c03341_aMc$N04384_a));
                continue;
            }
            if (string2.equals("screen.columns")) {
                bl = true;
                c03406_aNo.cSW.cTb = Integer.parseInt(map.get(string2));
                continue;
            }
            if (!string2.startsWith("screen.")) continue;
            bl = true;
            object = string2.substring(string2.indexOf(".") + 1);
            boolean bl2 = false;
            if (string2.endsWith("columns")) {
                object = ((String)object).substring(0, ((String)object).indexOf("."));
                bl2 = true;
            }
            if ((c03410_aNs = c03406_aNo.cSX.get(object)) == null) {
                c03410_aNs = new C03410_aNs((String)object);
                c03406_aNo.cSX.put((String)object, c03410_aNs);
            }
            if (bl2) {
                c03410_aNs.cTb = Integer.parseInt(map.get(string2));
                continue;
            }
            c03410_aNs.Ea.addAll((Collection<C03411_aNt>)C03355_aMq.a(C03411_aNt.cNy).parse(map.get(string2), c03341_aMc$N04384_a));
        }
        if (!bl) {
            return null;
        }
        return c03406_aNo;
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.F(string, c03341_aMc$N04384_a);
    }
}

