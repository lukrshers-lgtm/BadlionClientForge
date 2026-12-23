/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.Iterator;
import net.badlion.a.C02555_Xm;

final class C02562_Xt
implements Function<C02555_Xm, Iterator<C02555_Xm>> {
    final /* synthetic */ C02555_Xm aNY;
    final /* synthetic */ boolean aNK;

    C02562_Xt(C02555_Xm c02555_Xm, boolean bl) {
        this.aNY = c02555_Xm;
        this.aNK = bl;
    }

    public Iterator<C02555_Xm> t(C02555_Xm c02555_Xm) {
        return C02555_Xm.b(this.aNY, c02555_Xm, this.aNK);
    }

    public /* synthetic */ Object apply(Object object) {
        return this.t((C02555_Xm)object);
    }
}

