/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05367_iE;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06154_wx;
import net.badlion.a.C06223_yM;

class C05375_iM
implements C01343_At.N02094_a {
    final /* synthetic */ C05367_iE Bx;

    C05375_iM(C05367_iE c05367_iE) {
        this.Bx = c05367_iE;
    }

    @Override
    public void onClick() {
        C06223_yM c06223_yM = C05125_db.getInstance().fI().l(C06154_wx.rb());
        if (c06223_yM != null) {
            C06154_wx c06154_wx = (C06154_wx)c06223_yM;
            c06154_wx.b(this.Bx);
            c06154_wx.b(C06110_wF.FRIENDS);
        }
    }
}

