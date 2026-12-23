/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05348_hm;
import net.badlion.clientcommon.util.C07040_co;

class C05310_hA
implements C07040_co<C05270_gN> {
    final /* synthetic */ C05348_hm Ap;

    C05310_hA(C05348_hm c05348_hm) {
        this.Ap = c05348_hm;
    }

    public C05270_gN oY() {
        if (C05348_hm.d(this.Ap).isRecording()) {
            return C05272_gP.xh;
        }
        return C05272_gP.xg;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oY();
    }
}

