/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.Callable;
import net.badlion.a.C02717_aAo;
import net.badlion.a.C05125_db;
import net.badlion.a.C06184_xa;

class C06185_xb
implements Callable<C02717_aAo> {
    final /* synthetic */ String RU;
    final /* synthetic */ C06184_xa RV;

    C06185_xb(C06184_xa c06184_xa, String string) {
        this.RV = c06184_xa;
        this.RU = string;
    }

    public C02717_aAo yh() {
        return C05125_db.getInstance().fb().lq(this.RU);
    }

    @Override
    public /* synthetic */ Object call() {
        return this.yh();
    }
}

