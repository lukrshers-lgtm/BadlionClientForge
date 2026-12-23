/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01549_En;
import net.badlion.a.C05125_db;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06154_wx;
import net.badlion.a.C06227_yQ;

class C01550_Eo
implements C01343_At.N02094_a {
    final /* synthetic */ Class adB;
    final /* synthetic */ C06110_wF Rq;
    final /* synthetic */ C01549_En adC;

    C01550_Eo(C01549_En c01549_En, Class clazz, C06110_wF c06110_wF) {
        this.adC = c01549_En;
        this.adB = clazz;
        this.Rq = c06110_wF;
    }

    @Override
    public void onClick() {
        C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
        C06154_wx c06154_wx = (C06154_wx)c06227_yQ.k(this.adB);
        c06154_wx.b(this.Rq);
    }
}

