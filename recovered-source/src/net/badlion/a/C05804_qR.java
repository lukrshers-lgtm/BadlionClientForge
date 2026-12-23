/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05799_qM;

class C05804_qR
implements Function<Boolean, Boolean> {
    final /* synthetic */ C05799_qM.N07182_a LL;
    final /* synthetic */ C05799_qM LJ;

    C05804_qR(C05799_qM c05799_qM, C05799_qM.N07182_a n07182_a) {
        this.LJ = c05799_qM;
        this.LL = n07182_a;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue()) {
            C05799_qM.a(this.LJ).add(this.LL);
        } else {
            C05799_qM.a(this.LJ).remove((Object)this.LL);
        }
        C05799_qM.b(this.LJ).bD(!C05799_qM.a(this.LJ).isEmpty());
        return bl;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

