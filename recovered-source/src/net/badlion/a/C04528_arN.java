/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C04527_arM;

class C04528_arN
implements Comparator<C02367_UJ> {
    final /* synthetic */ C04527_arM bUo;

    C04528_arN(C04527_arM c04527_arM) {
        this.bUo = c04527_arM;
    }

    public int a(C02367_UJ c02367_UJ, C02367_UJ c02367_UJ2) {
        if (C04527_arM.a(this.bUo)) {
            C02367_UJ c02367_UJ3 = c02367_UJ;
            c02367_UJ = c02367_UJ2;
            c02367_UJ2 = c02367_UJ3;
        }
        if (c02367_UJ.Xw() > c02367_UJ2.Xw()) {
            return 1;
        }
        if (c02367_UJ2.Xw() > c02367_UJ.Xw()) {
            return -1;
        }
        return 0;
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C02367_UJ)object, (C02367_UJ)object2);
    }
}

