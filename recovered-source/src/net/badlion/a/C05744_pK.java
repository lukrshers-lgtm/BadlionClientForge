/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02753_aBX;
import net.badlion.a.C05743_pJ;
import net.badlion.clientcommon.util.C07049_cx;

class C05744_pK
implements C07049_cx<String> {
    final /* synthetic */ C05743_pJ KI;

    C05744_pK(C05743_pJ c05743_pJ) {
        this.KI = c05743_pJ;
    }

    public void av(String string) {
        C05743_pJ.a(this.KI, string);
        C02753_aBX c02753_aBX = C05743_pJ.d(this.KI).hx();
        if (c02753_aBX == C02753_aBX.OWN || c02753_aBX == C02753_aBX.ALL) {
            this.KI.vo();
        } else if (c02753_aBX == C02753_aBX.POCKETHOST) {
            C05743_pJ.e(this.KI).aK(string);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

