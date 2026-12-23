/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05823_qk;

class C05825_qm
implements C01343_At.N02094_a {
    final /* synthetic */ C05823_qk Lp;

    C05825_qm(C05823_qk c05823_qk) {
        this.Lp = c05823_qk;
    }

    @Override
    public void onClick() {
        C05823_qk.a(this.Lp, true);
        this.Lp.close();
    }
}

