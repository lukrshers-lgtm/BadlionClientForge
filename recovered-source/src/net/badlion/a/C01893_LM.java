/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01890_LJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05367_iE;

class C01893_LM
implements Runnable {
    final /* synthetic */ C01890_LJ atq;

    C01893_LM(C01890_LJ c01890_LJ) {
        this.atq = c01890_LJ;
    }

    @Override
    public void run() {
        C05367_iE c05367_iE = C05125_db.getInstance().fI().r(C05367_iE.class);
        if (c05367_iE != null) {
            C05367_iE c05367_iE2 = c05367_iE;
            c05367_iE2.pE();
            c05367_iE2.pF();
            c05367_iE2.pG();
        }
    }
}

