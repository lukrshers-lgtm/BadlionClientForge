/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.base.Function;
import net.badlion.a.C05285_gc;
import net.badlion.clientcommon.mods.render.C06681_bF;

class C06692_bQ
implements Function<C05285_gc, String> {
    final /* synthetic */ C06681_bF cdh;

    C06692_bQ(C06681_bF c06681_bF) {
        this.cdh = c06681_bF;
    }

    public String c(C05285_gc c05285_gc) {
        return c05285_gc.getExampleString();
    }

    public /* synthetic */ Object apply(Object object) {
        return this.c((C05285_gc)((Object)object));
    }
}

