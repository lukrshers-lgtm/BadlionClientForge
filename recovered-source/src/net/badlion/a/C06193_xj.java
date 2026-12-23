/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.LinkedHashSet;
import net.badlion.a.C02717_aAo;
import net.badlion.a.C05125_db;
import net.badlion.a.C06184_xa;
import net.badlion.a.C06194_xk;

class C06193_xj
implements Runnable {
    final /* synthetic */ C06184_xa RV;

    C06193_xj(C06184_xa c06184_xa) {
        this.RV = c06184_xa;
    }

    @Override
    public void run() {
        try {
            if (C06184_xa.b(this.RV) == null) {
                C06184_xa.a(this.RV, new LinkedHashSet((Collection)C06184_xa.c(this.RV).get()));
            }
        }
        catch (Exception exception) {
            C06184_xa.qI().error("Failed to load get skin future", (Throwable)exception);
            C06184_xa.a(this.RV, new LinkedHashSet());
        }
        try {
            if (C06184_xa.d(this.RV) == null) {
                C06184_xa.a(this.RV, (C02717_aAo)C06184_xa.e(this.RV).get());
            }
        }
        catch (Exception exception) {
            C06184_xa.qI().error("Failed to load default skin future", (Throwable)exception);
        }
        C05125_db.jp.b(new C06194_xk(this), 0L);
    }
}

