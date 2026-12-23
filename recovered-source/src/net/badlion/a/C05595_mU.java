/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C05592_mR;

class C05595_mU
implements Function<C02618_Yw, String> {
    final /* synthetic */ C05592_mR Gd;

    C05595_mU(C05592_mR c05592_mR) {
        this.Gd = c05592_mR;
    }

    public String e(C02618_Yw c02618_Yw) {
        return c02618_Yw.getName();
    }

    public /* synthetic */ Object apply(Object object) {
        return this.e((C02618_Yw)object);
    }
}

