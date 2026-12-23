/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01740_IS;
import net.badlion.a.C05125_db;
import net.badlion.a.C06178_xU;
import net.badlion.clientcommon.util.C07049_cx;

class C06179_xV
implements C07049_cx<C01739_IR> {
    final /* synthetic */ C01740_IS Sg;
    final /* synthetic */ C06178_xU St;

    C06179_xV(C06178_xU c06178_xU, C01740_IS c01740_IS) {
        this.St = c06178_xU;
        this.Sg = c01740_IS;
    }

    public void d(C01739_IR c01739_IR) {
        this.St.Sq.i(c01739_IR);
        this.St.Sq.setTitle(c01739_IR.getName());
        C06178_xU.a(this.St, c01739_IR);
        this.Sg.cE(c01739_IR.getName());
        C05125_db.getInstance().fu().O(c01739_IR.getName());
        C05125_db.getInstance().fB();
        this.St.yl();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.d((C01739_IR)object);
    }
}

