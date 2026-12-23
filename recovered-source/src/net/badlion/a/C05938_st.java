/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01705_Hk;
import net.badlion.a.C05936_sr;

class C05938_st
implements Function<Boolean, Boolean> {
    final /* synthetic */ C05936_sr Nn;

    C05938_st(C05936_sr c05936_sr) {
        this.Nn = c05936_sr;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue()) {
            C05936_sr.a((C05936_sr)this.Nn).value = false;
            for (C01705_Hk c01705_Hk : C05936_sr.b(this.Nn)) {
                c01705_Hk.ct(false);
            }
        }
        return true;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

