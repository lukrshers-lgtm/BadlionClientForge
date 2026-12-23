/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01890_LJ;
import net.badlion.a.C02821_aCm;
import net.badlion.a.C05367_iE;
import net.badlion.a.C06223_yM;

class C01894_LN
implements Runnable {
    final /* synthetic */ C06223_yM atr;
    final /* synthetic */ C02821_aCm ats;
    final /* synthetic */ C01890_LJ atq;

    C01894_LN(C01890_LJ c01890_LJ, C06223_yM c06223_yM, C02821_aCm c02821_aCm) {
        this.atq = c01890_LJ;
        this.atr = c06223_yM;
        this.ats = c02821_aCm;
    }

    @Override
    public void run() {
        ((C05367_iE)this.atr).b(this.ats);
    }
}

