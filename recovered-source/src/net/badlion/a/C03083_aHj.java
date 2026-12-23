/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03082_aHi;
import net.badlion.a.C05125_db;

class C03083_aHj
implements Runnable {
    final /* synthetic */ String cAd;
    final /* synthetic */ C03082_aHi cAe;

    C03083_aHj(C03082_aHi c03082_aHi, String string) {
        this.cAe = c03082_aHi;
        this.cAd = string;
    }

    @Override
    public void run() {
        C05125_db.getInstance().getWrapper().sendStreamsMessage(this.cAd);
    }
}

