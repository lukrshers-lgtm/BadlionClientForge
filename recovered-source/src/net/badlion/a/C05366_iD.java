/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01634_GS;
import net.badlion.a.C05406_ir;
import net.badlion.a.C06310_zu;

class C05366_iD
implements Function<String, C06310_zu<?>> {
    final /* synthetic */ C05406_ir Bl;

    C05366_iD(C05406_ir c05406_ir) {
        this.Bl = c05406_ir;
    }

    public C06310_zu<?> aw(String string) {
        return new C01634_GS(string);
    }

    public /* synthetic */ Object apply(Object object) {
        return this.aw((String)object);
    }
}

