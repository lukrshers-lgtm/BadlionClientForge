/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import net.badlion.a.C01547_El;
import net.badlion.a.C01739_IR;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06310_zu;

final class C05542_lU
implements Runnable {
    final /* synthetic */ List Ee;
    final /* synthetic */ List Ef;
    final /* synthetic */ List Eg;
    final /* synthetic */ C01739_IR Eh;

    C05542_lU(List list, List list2, List list3, C01739_IR c01739_IR) {
        this.Ee = list;
        this.Ef = list2;
        this.Eg = list3;
        this.Eh = c01739_IR;
    }

    @Override
    public void run() {
        for (Object object : this.Ee) {
            this.Ef.add(object.qV());
        }
        for (Object object : this.Eg) {
            Map<String, Map<C06310_zu<?>, String>> map = object.getSettings(this.Eh, 900.0f);
            this.Ef.add(new C01547_El(object.getDisplayName(), null, (C02613_Yr)object, false));
            this.Ef.add(new C01547_El(object.getDescription(), null, (C02613_Yr)object, false));
            for (Map<C06310_zu<?>, String> map2 : map.values()) {
                for (Map.Entry<C06310_zu<?>, String> entry : map2.entrySet()) {
                    String[] stringArray;
                    if (entry.getKey() instanceof C06285_zV.N07684_b) {
                        for (String string : stringArray = ((C06285_zV.N07684_b)((Object)entry.getKey())).BS().split(C06285_zV.Xn)) {
                            this.Ef.add(new C01547_El(string, null, (C02613_Yr)object, true));
                        }
                        continue;
                    }
                    stringArray = entry.getValue().split(C06285_zV.Xn);
                    this.Ef.add(new C01547_El(stringArray[0], stringArray.length > 1 ? stringArray[1] : null, (C02613_Yr)object, true));
                }
            }
        }
    }
}

