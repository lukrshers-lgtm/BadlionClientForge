/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05125_db;
import net.badlion.a.C05936_sr;

class C05937_ss
implements Function<Boolean, Boolean> {
    final /* synthetic */ C05936_sr Nn;

    C05937_ss(C05936_sr c05936_sr) {
        this.Nn = c05936_sr;
    }

    public Boolean d(Boolean bl) {
        C05125_db.getInstance().getActiveModProfile().getReplay().azv().setValue(bl);
        return null;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

