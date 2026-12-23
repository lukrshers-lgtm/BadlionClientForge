/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C06164_xG;
import net.badlion.a.C06171_xN;
import net.badlion.a.C06206_xw;
import net.badlion.a.C06223_yM;

class C06170_xM
implements C01343_At.N02094_a {
    final /* synthetic */ C06164_xG Sj;

    C06170_xM(C06164_xG c06164_xG) {
        this.Sj = c06164_xG;
    }

    @Override
    public void onClick() {
        if (C06164_xG.Sp) {
            C06206_xw c06206_xw = new C06206_xw(new C06171_xN(this));
            C05125_db.getInstance().fI().a((C06223_yM)c06206_xw, true);
        }
    }
}

