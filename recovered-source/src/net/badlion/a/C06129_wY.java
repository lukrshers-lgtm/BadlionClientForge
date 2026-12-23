/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01688_HT;
import net.badlion.a.C06121_wQ;

class C06129_wY
implements Runnable {
    final /* synthetic */ List RJ;
    final /* synthetic */ C06121_wQ RF;

    C06129_wY(C06121_wQ c06121_wQ, List list) {
        this.RF = c06121_wQ;
        this.RJ = list;
    }

    @Override
    public void run() {
        for (C01688_HT c01688_HT : this.RJ) {
            C06121_wQ.d(this.RF).y(c01688_HT);
            C06121_wQ.e(this.RF).add(c01688_HT);
        }
        C06121_wQ.d(this.RF).Bl();
    }
}

