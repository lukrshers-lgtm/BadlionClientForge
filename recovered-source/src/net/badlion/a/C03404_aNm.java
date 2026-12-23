/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Locale;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03401_aNj;
import net.badlion.a.C03403_aNl;

final class C03404_aNm
implements C03354_aMp<C03403_aNl> {
    C03404_aNm() {
    }

    public C03403_aNl D(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        String[] stringArray = (string = string.toLowerCase(Locale.ROOT)).split("\\s+");
        if (stringArray.length != 1) {
            C02474_WK c02474_WK = C03401_aNj.cSf.parse(stringArray[0], c03341_aMc$N04384_a);
            String string2 = stringArray[1];
            String string3 = stringArray[2];
            ArrayList<Integer> arrayList = new ArrayList<Integer>();
            String string4 = stringArray[stringArray.length - 2];
            String string5 = stringArray[stringArray.length - 1];
            for (int i = 3; i < stringArray.length - 2; ++i) {
                arrayList.add(Integer.parseInt(stringArray[i]));
            }
            return new C03403_aNl(C03403_aNl.N04450_b.RAW, c02474_WK, new C03403_aNl.N04449_a(string2, string3, arrayList, string4, string5));
        }
        C02474_WK c02474_WK = C03401_aNj.cSf.parse(string, c03341_aMc$N04384_a);
        C03403_aNl.N04450_b n04450_b = c02474_WK.toString().startsWith("shaders/") ? C03403_aNl.N04450_b.SHADER_RESOURCE : C03403_aNl.N04450_b.MC_RESOURCE;
        return new C03403_aNl(n04450_b, c02474_WK, null);
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.D(string, c03341_aMc$N04384_a);
    }
}

