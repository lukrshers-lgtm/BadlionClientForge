/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C06000_uB;
import net.badlion.a.C06018_uT$N07406_a;

class C06008_uJ
implements Function<C06018_uT$N07406_a, String> {
    final /* synthetic */ C06000_uB Pq;

    C06008_uJ(C06000_uB c06000_uB) {
        this.Pq = c06000_uB;
    }

    public String c(C06018_uT$N07406_a c06018_uT$N07406_a) {
        return c06018_uT$N07406_a.getNiceName();
    }

    public /* synthetic */ Object apply(Object object) {
        return this.c((C06018_uT$N07406_a)((Object)object));
    }
}

