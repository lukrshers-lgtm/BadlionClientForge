/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03688_abV;
import net.badlion.clientcommon.util.C07049_cx;

class C03689_abW
implements C07049_cx<C03688_abV.N04774_a> {
    final /* synthetic */ C03688_abV aVL;

    C03689_abW(C03688_abV c03688_abV) {
        this.aVL = c03688_abV;
    }

    public void a(C03688_abV.N04774_a n04774_a) {
        C03688_abV.a(this.aVL).setValue(n04774_a.getVal());
        C03688_abV.a(this.aVL, n04774_a);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C03688_abV.N04774_a)((Object)object));
    }
}

