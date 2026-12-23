/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import java.util.Set;
import net.badlion.a.C02538_XV;
import net.badlion.a.C03319_aMG;
import net.badlion.clientcommon.util.C07040_co;

class C03322_aMJ
implements C07040_co<Map<Integer, Set<C02538_XV>>> {
    final /* synthetic */ C03319_aMG cRk;

    C03322_aMJ(C03319_aMG c03319_aMG) {
        this.cRk = c03319_aMG;
    }

    @Override
    public Map<Integer, Set<C02538_XV>> get() {
        return (Map)C03319_aMG.c(this.cRk).get();
    }
}

