/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05504_kj;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06154_wx;
import net.badlion.a.C06223_yM;

class C05508_kn
implements C01343_At.N02094_a {
    final /* synthetic */ C05504_kj CK;

    C05508_kn(C05504_kj c05504_kj) {
        this.CK = c05504_kj;
    }

    @Override
    public void onClick() {
        try {
            C06223_yM c06223_yM = C05125_db.getInstance().fI().l(C06154_wx.rb());
            if (c06223_yM instanceof C06154_wx) {
                ((C06154_wx)c06223_yM).b(C06110_wF.EMOTES);
                c06223_yM.b(this.CK);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

