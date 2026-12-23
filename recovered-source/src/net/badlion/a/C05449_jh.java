/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05446_je;
import net.badlion.a.C05450_ji;
import net.badlion.clientcommon.util.C07049_cx;

class C05449_jh
implements C01343_At.N02094_a {
    final /* synthetic */ C05446_je BD;

    C05449_jh(C05446_je c05446_je) {
        this.BD = c05446_je;
    }

    @Override
    public void onClick() {
        this.BD.close();
        if (this.BD.BC != null) {
            C05125_db.getInstance().eY().a(this.BD.BC.buL(), (C07049_cx<Boolean>)new C05450_ji(this));
        }
    }
}

