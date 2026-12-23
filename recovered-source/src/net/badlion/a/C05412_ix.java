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

class C05412_ix
implements Function<String, C06310_zu<?>> {
    final /* synthetic */ C05406_ir Bl;

    C05412_ix(C05406_ir c05406_ir) {
        this.Bl = c05406_ir;
    }

    public C06310_zu<?> aw(String string) {
        return new C01331_Ah(string).bT("patch-notes-menu-h1");
    }

    public /* synthetic */ Object apply(Object object) {
        return this.aw((String)object);
    }
}

