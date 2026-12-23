/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C06227_yQ;

class C06229_yS
implements Function<Boolean, Boolean> {
    final /* synthetic */ Class UU;
    final /* synthetic */ C06227_yQ UT;

    C06229_yS(C06227_yQ c06227_yQ, Class clazz) {
        this.UT = c06227_yQ;
        this.UU = clazz;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue()) {
            return this.UT.h(this.UU);
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

