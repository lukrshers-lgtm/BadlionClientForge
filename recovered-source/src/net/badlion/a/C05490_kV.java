/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C05480_kL;
import net.badlion.a.C05489_kU;
import net.badlion.clientcommon.util.C07049_cx;

class C05490_kV
implements C07049_cx<Boolean> {
    final /* synthetic */ C05489_kU Dp;

    C05490_kV(C05489_kU c05489_kU) {
        this.Dp = c05489_kU;
    }

    public void f(Boolean bl) {
        if (bl == null) {
            return;
        }
        String[] stringArray = C05480_kL.d(this.Dp.Dm).getText().split(" ");
        int n = stringArray.length > 1 ? Integer.parseInt(stringArray[0]) : this.Dp.Dl.bxf();
        if ((n += bl != false ? 1 : -1) < 0) {
            n = 0;
        }
        C05480_kL.d(this.Dp.Dm).ca(C01883_LC.b("{0} likes", n));
        C05480_kL.e(this.Dp.Dm).setLabel(bl != false ? C01883_LC.b("Unlike Pack", new Object[0]) : C01883_LC.b("Like Pack", new Object[0]));
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

