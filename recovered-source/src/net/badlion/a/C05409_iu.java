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

class C05409_iu
implements Function<String, C06310_zu<?>> {
    final /* synthetic */ C05406_ir Bl;

    C05409_iu(C05406_ir c05406_ir) {
        this.Bl = c05406_ir;
    }

    public C06310_zu<?> aw(String string) {
        return new C01331_Ah("\u00a7l" + string).bT("patch-notes-menu-b");
    }

    public /* synthetic */ Object apply(Object object) {
        return this.aw((String)object);
    }
}

