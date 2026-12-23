/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03228_aKV;
import net.badlion.a.C03231_aKY;
import net.badlion.a.C03287_aLb;

public abstract class C03288_aLc
implements C03287_aLb {
    public abstract int e(C03228_aKV var1);

    @Override
    public void d(C03228_aKV c03228_aKV) {
        int n = this.e(c03228_aKV);
        if (n == -1) {
            return;
        }
        List<C02474_WK> list = c03228_aKV.bFb();
        if (n >= list.size()) {
            return;
        }
        C03231_aKY c03231_aKY = c03228_aKV.cMl;
        c03231_aKY.iT(n);
        c03231_aKY.a(null, list.get(n));
    }

    @Override
    public boolean isOverlay() {
        return false;
    }
}

