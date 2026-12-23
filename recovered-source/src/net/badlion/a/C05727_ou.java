/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03890_afL;
import net.badlion.a.C05125_db;
import net.badlion.a.C05720_on;
import net.badlion.a.C05725_os;

class C05727_ou
implements C01343_At.N02094_a {
    final /* synthetic */ C03890_afL HU;
    final /* synthetic */ C05725_os HT;

    C05727_ou(C05725_os c05725_os, C03890_afL c03890_afL) {
        this.HT = c05725_os;
        this.HU = c03890_afL;
    }

    @Override
    public void onClick() {
        this.HT.close();
        C05125_db.getInstance().fI().f(new C05720_on(this.HU));
    }
}

