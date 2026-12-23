/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01673_HE;

class C01674_HF
implements Runnable {
    final /* synthetic */ C01673_HE ajD;

    C01674_HF(C01673_HE c01673_HE) {
        this.ajD = c01673_HE;
    }

    @Override
    public void run() {
        String string = C01673_HE.a(this.ajD);
        C01673_HE.b(this.ajD).set(string);
    }
}

