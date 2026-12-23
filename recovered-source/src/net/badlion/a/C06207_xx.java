/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C06206_xw;

class C06207_xx
implements C01343_At.N02094_a {
    final /* synthetic */ C06206_xw Sf;

    C06207_xx(C06206_xw c06206_xw) {
        this.Sf = c06206_xw;
    }

    @Override
    public void onClick() {
        this.Sf.close();
        C06206_xw.a(this.Sf).update(false);
    }
}

