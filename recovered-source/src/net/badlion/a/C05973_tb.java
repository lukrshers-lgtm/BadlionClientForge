/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05918_sZ;

class C05973_tb
implements Function<Boolean, Boolean> {
    final /* synthetic */ C05918_sZ NY;

    C05973_tb(C05918_sZ c05918_sZ) {
        this.NY = c05918_sZ;
    }

    public Boolean d(Boolean bl) {
        C05918_sZ.a(this.NY).azA().setValue(bl);
        return bl;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

