/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C05406_ir;
import net.badlion.a.C06310_zu;

class C05408_it
implements Function<String, C06310_zu<?>> {
    final /* synthetic */ C05406_ir Bl;

    C05408_it(C05406_ir c05406_ir) {
        this.Bl = c05406_ir;
    }

    public C06310_zu<?> aw(String string) {
        return new C01331_Ah("\u00a7o" + string).bT("patch-notes-menu-i");
    }

    public /* synthetic */ Object apply(Object object) {
        return this.aw((String)object);
    }
}

