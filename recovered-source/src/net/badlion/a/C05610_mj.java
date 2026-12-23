/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import java.util.Locale;
import net.badlion.a.C03840_aeO;
import net.badlion.a.C05608_mh;

class C05610_mj
implements Predicate<C03840_aeO> {
    final /* synthetic */ String EX;
    final /* synthetic */ C05608_mh EW;

    C05610_mj(C05608_mh c05608_mh, String string) {
        this.EW = c05608_mh;
        this.EX = string;
    }

    public boolean b(C03840_aeO c03840_aeO) {
        return c03840_aeO.BB().getDisplayName().toLowerCase(Locale.ROOT).contains(this.EX);
    }

    public /* synthetic */ boolean apply(Object object) {
        return this.b((C03840_aeO)object);
    }
}

