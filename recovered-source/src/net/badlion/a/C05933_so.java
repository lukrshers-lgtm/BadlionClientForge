/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05925_sg;
import net.badlion.a.C05931_sm;

class C05933_so
implements Runnable {
    final /* synthetic */ C05931_sm MU;

    C05933_so(C05931_sm c05931_sm) {
        this.MU = c05931_sm;
    }

    @Override
    public void run() {
        C05925_sg.a(this.MU.MT, false);
        C05925_sg.b(this.MU.MT, true);
        if (C05925_sg.a(this.MU.MT) == null && !C05925_sg.d(this.MU.MT).isEmpty()) {
            C05925_sg.a(this.MU.MT, (C05925_sg.N07312_a)C05925_sg.d(this.MU.MT).get(0));
        }
    }
}

