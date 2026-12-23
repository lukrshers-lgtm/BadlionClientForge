/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02717_aAo;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C05125_db;
import net.badlion.a.C06184_xa;
import net.badlion.a.C06197_xn;

class C06196_xm
implements Runnable {
    final /* synthetic */ String RX;
    final /* synthetic */ C06184_xa RV;

    C06196_xm(C06184_xa c06184_xa, String string) {
        this.RV = c06184_xa;
        this.RX = string;
    }

    @Override
    public void run() {
        C02717_aAo c02717_aAo = C05125_db.getInstance().fb().lq(this.RX);
        if (c02717_aAo == null) {
            C05125_db.getInstance().fb().a(C01883_LC.b("Error occurred fetching the users skin", new Object[0]), C03056_aHI.N04018_a.ERROR);
            return;
        }
        if (!C06184_xa.b(this.RV).add(c02717_aAo) || Objects.equals(C06184_xa.d(this.RV), c02717_aAo)) {
            C05125_db.getInstance().fb().a(C01883_LC.b("You already added this skin", new Object[0]), C03056_aHI.N04018_a.WARNING);
            return;
        }
        C05125_db.getInstance().fb().a(C01883_LC.b("Successfully fetched {0}'s skin", c02717_aAo.getName()), C03056_aHI.N04018_a.SUCCESS);
        C05125_db.jp.b(new C06197_xn(this, c02717_aAo), 0L);
    }
}

