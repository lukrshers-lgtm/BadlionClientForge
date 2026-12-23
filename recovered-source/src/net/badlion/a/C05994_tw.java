/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05993_tv;
import net.badlion.a.C06038_un;

class C05994_tw
implements C01343_At.N02094_a {
    final /* synthetic */ C05993_tv Of;

    C05994_tw(C05993_tv c05993_tv) {
        this.Of = c05993_tv;
    }

    @Override
    public void onClick() {
        this.Of.close();
        C05125_db.getInstance().fI().f(new C06038_un(C05993_tv.a(this.Of), C05993_tv.b(this.Of)));
    }
}

