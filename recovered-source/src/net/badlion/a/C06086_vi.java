/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06018_uT$N07406_a;

class C06086_vi
implements Function<C06018_uT$N07406_a, String> {
    final /* synthetic */ C06018_uT PZ;

    C06086_vi(C06018_uT c06018_uT) {
        this.PZ = c06018_uT;
    }

    public String c(C06018_uT$N07406_a c06018_uT$N07406_a) {
        return c06018_uT$N07406_a.getNiceName();
    }

    public /* synthetic */ Object apply(Object object) {
        return this.c((C06018_uT$N07406_a)((Object)object));
    }
}

