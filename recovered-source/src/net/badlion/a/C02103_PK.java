/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C02102_PJ;

public class C02103_PK
implements Comparator<C02102_PJ> {
    public int a(C02102_PJ c02102_PJ, C02102_PJ c02102_PJ2) {
        int n = c02102_PJ2.userTalkPower - c02102_PJ.userTalkPower;
        if (n != 0) {
            return n;
        }
        return c02102_PJ.name.compareToIgnoreCase(c02102_PJ2.name);
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C02102_PJ)object, (C02102_PJ)object2);
    }
}

