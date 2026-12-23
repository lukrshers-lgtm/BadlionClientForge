/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05799_qM;

class C05802_qP
implements C01343_At.N02094_a {
    final /* synthetic */ C05799_qM LJ;

    C05802_qP(C05799_qM c05799_qM) {
        this.LJ = c05799_qM;
    }

    @Override
    public void onClick() {
        C05799_qM.a(this.LJ, false);
        this.LJ.close();
    }
}

