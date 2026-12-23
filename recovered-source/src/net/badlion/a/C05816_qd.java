/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05758_pY;
import net.badlion.a.C05815_qc;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.Pair;

class C05816_qd
implements C07049_cx<Pair<String, String>> {
    final /* synthetic */ C05815_qc Le;

    C05816_qd(C05815_qc c05815_qc) {
        this.Le = c05815_qc;
    }

    public void a(Pair<String, String> pair) {
        if (pair != null) {
            C05758_pY.a(this.Le.Lc, pair.getA(), pair.getB());
        } else {
            C05758_pY.a(this.Le.Lc, null, null);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((Pair)object);
    }
}

