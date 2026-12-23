/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Iterator;
import net.badlion.a.C02555_Xm;

class C02556_Xn
implements Iterable<C02555_Xm> {
    final /* synthetic */ boolean aNK;
    final /* synthetic */ C02555_Xm aNL;

    C02556_Xn(C02555_Xm c02555_Xm, boolean bl) {
        this.aNL = c02555_Xm;
        this.aNK = bl;
    }

    @Override
    public Iterator<C02555_Xm> iterator() {
        C02555_Xm c02555_Xm = this.aNL;
        return C02555_Xm.b(null, c02555_Xm, this.aNK && !c02555_Xm.ajo() && C02555_Xm.aNH);
    }
}

