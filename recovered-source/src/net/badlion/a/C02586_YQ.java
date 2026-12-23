/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import java.util.Map;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;

class C02586_YQ
implements Comparator<Map.Entry<String, C02587_YR>> {
    final /* synthetic */ C02585_YP aSe;

    C02586_YQ(C02585_YP c02585_YP) {
        this.aSe = c02585_YP;
    }

    @Override
    public int compare(Map.Entry<String, C02587_YR> entry, Map.Entry<String, C02587_YR> entry2) {
        return Boolean.compare(entry.getValue().aoz(), entry2.getValue().aoz());
    }
}

