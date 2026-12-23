/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import net.badlion.a.C02766_aBk;
import net.badlion.a.C06241_ye;

class C02767_aBl
implements Predicate<C06241_ye> {
    final /* synthetic */ C02766_aBk cru;

    C02767_aBl(C02766_aBk c02766_aBk) {
        this.cru = c02766_aBk;
    }

    public boolean c(C06241_ye c06241_ye) {
        return c06241_ye.yR();
    }

    public /* synthetic */ boolean apply(Object object) {
        return this.c((C06241_ye)object);
    }
}

