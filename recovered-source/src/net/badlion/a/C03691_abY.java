/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C03690_abX;

class C03691_abY
implements Function<Boolean, Boolean> {
    final /* synthetic */ C03690_abX aVV;

    C03691_abY(C03690_abX c03690_abX) {
        this.aVV = c03690_abX;
    }

    public Boolean d(Boolean bl) {
        if (C03690_abX.a(this.aVV).isTrue() && bl.booleanValue()) {
            C03690_abX.a(this.aVV, !C03690_abX.b(this.aVV));
        } else if (C03690_abX.a(this.aVV).isFalse()) {
            C03690_abX.a(this.aVV, false);
        }
        return bl;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

