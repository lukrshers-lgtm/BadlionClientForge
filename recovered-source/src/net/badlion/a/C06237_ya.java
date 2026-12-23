/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C06178_xU;
import net.badlion.a.C06206_xw;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06238_yb;

class C06237_ya
implements C01343_At.N02094_a {
    final /* synthetic */ C06178_xU St;

    C06237_ya(C06178_xU c06178_xU) {
        this.St = c06178_xU;
    }

    @Override
    public void onClick() {
        if (C06178_xU.Sp) {
            C06206_xw c06206_xw = new C06206_xw(new C06238_yb(this));
            C05125_db.getInstance().fI().a((C06223_yM)c06206_xw, true);
        }
    }
}

