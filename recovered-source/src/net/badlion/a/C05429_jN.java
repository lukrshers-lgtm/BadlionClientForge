/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05427_jL;
import net.badlion.a.C05430_jO;
import net.badlion.clientcommon.util.C07049_cx;

class C05429_jN
implements C01343_At.N02094_a {
    final /* synthetic */ C05427_jL Cb;

    C05429_jN(C05427_jL c05427_jL) {
        this.Cb = c05427_jL;
    }

    @Override
    public void onClick() {
        this.Cb.close(true);
        if (this.Cb.BC != null) {
            C05125_db.getInstance().eY().a(this.Cb.BC.buL(), (C07049_cx<Boolean>)new C05430_jO(this));
        }
    }
}

