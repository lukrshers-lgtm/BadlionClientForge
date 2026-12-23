/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C03849_aeX;
import net.badlion.a.C03850_aeY;
import net.badlion.a.C05125_db;

class C03851_aeZ
implements Runnable {
    final /* synthetic */ String[] baQ;
    final /* synthetic */ C03850_aeY baR;

    C03851_aeZ(C03850_aeY c03850_aeY, String[] stringArray) {
        this.baR = c03850_aeY;
        this.baQ = stringArray;
    }

    @Override
    public void run() {
        ArrayList<C03849_aeX> arrayList = C05125_db.getInstance().fd().fJ(this.baQ[0]);
        this.baR.nameHistory.a(arrayList, this.baQ[0]);
    }
}

