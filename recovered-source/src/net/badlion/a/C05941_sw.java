/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05940_sv;

class C05941_sw
implements Function<Boolean, Boolean> {
    final /* synthetic */ C05940_sv Nw;

    C05941_sw(C05940_sv c05940_sv) {
        this.Nw = c05940_sv;
    }

    public Boolean d(Boolean bl) {
        C05940_sv.a(this.Nw).cu(bl);
        return bl;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

