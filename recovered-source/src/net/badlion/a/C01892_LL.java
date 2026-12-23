/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01890_LJ;
import net.badlion.a.C05125_db;

class C01892_LL
implements Runnable {
    final /* synthetic */ String aqX;
    final /* synthetic */ C01890_LJ atq;

    C01892_LL(C01890_LJ c01890_LJ, String string) {
        this.atq = c01890_LJ;
        this.aqX = string;
    }

    @Override
    public void run() {
        C05125_db.getInstance().getWrapper().sendStreamsMessage(this.aqX);
    }
}

