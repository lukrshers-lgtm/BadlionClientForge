/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05285_gc;
import net.badlion.a.C05844_rE;

class C05849_rJ
implements Function<C05285_gc, String> {
    final /* synthetic */ C05844_rE Mv;

    C05849_rJ(C05844_rE c05844_rE) {
        this.Mv = c05844_rE;
    }

    public String c(C05285_gc c05285_gc) {
        return c05285_gc.getExampleString();
    }

    public /* synthetic */ Object apply(Object object) {
        return this.c((C05285_gc)((Object)object));
    }
}

