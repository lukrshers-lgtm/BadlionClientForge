/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03072_aHY;
import net.badlion.a.C05745_pL;
import net.badlion.a.C05753_pT;

class C05754_pU
implements Runnable {
    final /* synthetic */ C05753_pT KP;

    C05754_pU(C05753_pT c05753_pT) {
        this.KP = c05753_pT;
    }

    @Override
    public void run() {
        C05745_pL.b(this.KP.KM).Ry().a(this.KP.KN.getUuid(), C03072_aHY.LEADER);
    }
}

