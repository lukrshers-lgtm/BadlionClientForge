/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C02361_UD;

final class C01422_CS
implements Comparator<C02361_UD> {
    C01422_CS() {
    }

    public int a(C02361_UD c02361_UD, C02361_UD c02361_UD2) {
        if (c02361_UD.Wq() == C02361_UD.N03224_a.DIRECTORY && c02361_UD2.Wq() != C02361_UD.N03224_a.DIRECTORY) {
            return -1;
        }
        if (c02361_UD.Wq() != C02361_UD.N03224_a.DIRECTORY && c02361_UD2.Wq() == C02361_UD.N03224_a.DIRECTORY) {
            return 1;
        }
        return c02361_UD.getName().compareTo(c02361_UD2.getName());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C02361_UD)object, (C02361_UD)object2);
    }
}

