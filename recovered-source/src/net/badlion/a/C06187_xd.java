/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C06184_xa;
import net.badlion.a.C06198_xo;

class C06187_xd
implements Function<C06198_xo, String> {
    final /* synthetic */ C06184_xa RV;

    C06187_xd(C06184_xa c06184_xa) {
        this.RV = c06184_xa;
    }

    public String b(C06198_xo c06198_xo) {
        return c06198_xo.toString();
    }

    public /* synthetic */ Object apply(Object object) {
        return this.b((C06198_xo)((Object)object));
    }
}

