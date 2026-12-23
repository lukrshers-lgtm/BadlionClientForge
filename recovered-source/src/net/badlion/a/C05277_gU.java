/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05273_gQ;

class C05277_gU
implements Function<Boolean, String> {
    final /* synthetic */ C05273_gQ Af;

    C05277_gU(C05273_gQ c05273_gQ) {
        this.Af = c05273_gQ;
    }

    public String e(Boolean bl) {
        return C05273_gQ.a(this.Af, bl);
    }

    public /* synthetic */ Object apply(Object object) {
        return this.e((Boolean)object);
    }
}

