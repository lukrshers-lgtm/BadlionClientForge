/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05729_ow;

class C05732_oz
implements C01343_At.N02094_a {
    final /* synthetic */ C05729_ow HV;

    C05732_oz(C05729_ow c05729_ow) {
        this.HV = c05729_ow;
    }

    @Override
    public void onClick() {
        C05729_ow.a(this.HV, false);
        C05125_db.getInstance().fI().o(C05729_ow.class);
        C05125_db.getInstance().fI().d(new C05729_ow());
    }
}

