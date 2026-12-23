/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06184_xa;
import net.badlion.a.C06198_xo;
import net.badlion.clientcommon.util.C07049_cx;

class C06186_xc
implements C07049_cx<C06198_xo> {
    final /* synthetic */ C06184_xa RV;

    C06186_xc(C06184_xa c06184_xa) {
        this.RV = c06184_xa;
    }

    public void a(C06198_xo c06198_xo) {
        C06184_xa.a(this.RV, c06198_xo);
        this.RV.BX.BN();
        this.RV.ya();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C06198_xo)((Object)object));
    }
}

