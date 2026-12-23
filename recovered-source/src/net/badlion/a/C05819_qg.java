/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05758_pY;

class C05819_qg
implements Runnable {
    final /* synthetic */ String Lf;
    final /* synthetic */ String Lg;
    final /* synthetic */ C05758_pY Lc;

    C05819_qg(C05758_pY c05758_pY, String string, String string2) {
        this.Lc = c05758_pY;
        this.Lf = string;
        this.Lg = string2;
    }

    @Override
    public void run() {
        C05758_pY.a(this.Lc, this.Lf, this.Lg);
    }
}

