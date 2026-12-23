/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C03275_aLP;
import net.badlion.a.C03279_aLT;
import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03354_aMp;

class C03276_aLQ
implements C03354_aMp<List<C03279_aLT.N04318_b>> {
    final /* synthetic */ C03275_aLP cPB;

    C03276_aLQ(C03275_aLP c03275_aLP) {
        this.cPB = c03275_aLP;
    }

    public List<C03279_aLT.N04318_b> h(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        String[] stringArray = string.split("[ ,]+");
        ArrayList<C03279_aLT.N04318_b> arrayList = new ArrayList<C03279_aLT.N04318_b>();
        C03279_aLT.N04318_b[] n04318_bArray = C03275_aLP.a(this.cPB, (C03279_aLT.N04317_a)((Object)C03275_aLP.a(this.cPB).get()));
        for (String string2 : stringArray) {
            for (C03279_aLT.N04318_b n04318_b : n04318_bArray) {
                if (!n04318_b.name().equalsIgnoreCase(string2)) continue;
                arrayList.add(n04318_b);
            }
        }
        return arrayList;
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.h(string, c03341_aMc$N04384_a);
    }
}

