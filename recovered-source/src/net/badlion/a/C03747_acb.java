/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C03690_abX;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C03747_acb
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C03690_abX aVV;

    C03747_acb(C03690_abX c03690_abX) {
        this.aVV = c03690_abX;
    }

    public void g(MutableBoolean mutableBoolean) {
        C03690_abX.a(this.aVV).setValue(mutableBoolean.getValue());
        if (mutableBoolean.isFalse()) {
            C03690_abX.a(this.aVV, false);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

