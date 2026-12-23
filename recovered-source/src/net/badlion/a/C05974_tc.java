/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05918_sZ;

class C05974_tc
implements Function<Boolean, Boolean> {
    final /* synthetic */ C05918_sZ NY;

    C05974_tc(C05918_sZ c05918_sZ) {
        this.NY = c05918_sZ;
    }

    public Boolean d(Boolean bl) {
        C05918_sZ.a(this.NY).azz().setValue(bl);
        return C05918_sZ.a(this.NY).azz().getValue();
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

