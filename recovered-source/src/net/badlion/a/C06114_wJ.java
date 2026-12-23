/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06110_wF;
import net.badlion.a.C06111_wG;
import net.badlion.clientcommon.util.C07049_cx;

class C06114_wJ
implements C07049_cx<String> {
    final /* synthetic */ C06111_wG Rx;

    C06114_wJ(C06111_wG c06111_wG) {
        this.Rx = c06111_wG;
    }

    public void av(String string) {
        if (string.isEmpty()) {
            if (this.Rx.Rm) {
                this.Rx.xv();
                if (this.Rx.Rk == C06110_wF.NONE) {
                    this.Rx.a(false, C06110_wF.NONE);
                }
            }
            return;
        }
        if (!this.Rx.Rm) {
            this.Rx.Rl = this.Rx.Rk;
            this.Rx.Rm = true;
            this.Rx.aA(true);
            this.Rx.Ew.n(this.Rx.xw());
        }
        this.Rx.Ew.aK(string);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

