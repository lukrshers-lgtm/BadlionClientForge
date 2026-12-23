/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06111_wG;

class C06113_wI
implements Function<C06110_wF, String> {
    final /* synthetic */ C06111_wG Rx;

    C06113_wI(C06111_wG c06111_wG) {
        this.Rx = c06111_wG;
    }

    public String h(C06110_wF c06110_wF) {
        return c06110_wF.getName();
    }

    public /* synthetic */ Object apply(Object object) {
        return this.h((C06110_wF)object);
    }
}

