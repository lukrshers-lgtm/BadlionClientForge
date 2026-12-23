/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01890_LJ;
import net.badlion.a.C05268_gL;
import net.badlion.a.C05367_iE;
import net.badlion.a.C06223_yM;

class C01896_LP
implements Runnable {
    final /* synthetic */ C06223_yM atr;
    final /* synthetic */ boolean att;
    final /* synthetic */ boolean atu;
    final /* synthetic */ boolean atv;
    final /* synthetic */ C01890_LJ atq;

    C01896_LP(C01890_LJ c01890_LJ, C06223_yM c06223_yM, boolean bl, boolean bl2, boolean bl3) {
        this.atq = c01890_LJ;
        this.atr = c06223_yM;
        this.att = bl;
        this.atu = bl2;
        this.atv = bl3;
    }

    @Override
    public void run() {
        C05367_iE c05367_iE = (C05367_iE)this.atr;
        if (this.att) {
            c05367_iE.b(this.atu ? C05268_gL.N06630_a.START : null);
        }
        if (this.atv) {
            c05367_iE.pE();
        }
    }
}

