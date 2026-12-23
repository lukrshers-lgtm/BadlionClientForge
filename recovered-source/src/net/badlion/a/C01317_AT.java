/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01331_Ah;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02809_aCa;
import net.badlion.a.C02821_aCm;
import net.badlion.a.C05367_iE;

public class C01317_AT
extends C01331_Ah<C01317_AT> {
    private final C02821_aCm YR;

    public C01317_AT(C02821_aCm c02821_aCm) {
        super(c02821_aCm.getMessage());
        this.YR = c02821_aCm;
        if (this.YR.bqk().bqa() == C02809_aCa.BLC) {
            this.c(C01856_Kc.MOUSE_CLICK);
        }
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (n3 != 1 || !this.H(n, n2)) {
            return false;
        }
        ((C05367_iE)this.Hv).a(this.YR, true, n, n2);
        return true;
    }
}

