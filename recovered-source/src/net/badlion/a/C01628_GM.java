/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01627_GL;
import net.badlion.a.C01629_GN;
import net.badlion.a.C03069_aHV;
import net.badlion.a.C05125_db;

class C01628_GM
implements C01343_At.N02094_a {
    final /* synthetic */ C03069_aHV aiw;
    final /* synthetic */ C01627_GL aix;

    C01628_GM(C01627_GL c01627_GL, C03069_aHV c03069_aHV) {
        this.aix = c01627_GL;
        this.aiw = c03069_aHV;
    }

    @Override
    public void onClick() {
        C05125_db.jp.l(new C01629_GN(this));
    }
}

