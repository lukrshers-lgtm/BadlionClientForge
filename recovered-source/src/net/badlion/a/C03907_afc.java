/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C07049_cx;

final class C03907_afc
implements C07049_cx<C02797_aCO> {
    C03907_afc() {
    }

    public void f(C02797_aCO c02797_aCO) {
        c02797_aCO.d(C02797_aCO.N03726_a.STATIC);
        int n = c02797_aCO.brd();
        int n2 = 0x40000000;
        int n3 = n >> 24 & 0xFF;
        int n4 = n2 >> 24 & 0xFF;
        int n5 = Math.min(n3, n4);
        n = n & 0xFFFFFF | n5 << 24;
        c02797_aCO.setColor(n);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((C02797_aCO)object);
    }
}

