/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01495_Dm;
import net.badlion.a.C01498_Dp;
import net.badlion.a.C01739_IR;
import net.badlion.a.C05125_db;
import net.badlion.a.C06159_xB;

class C01497_Do
implements C01343_At.N02094_a {
    final /* synthetic */ C01739_IR Si;
    final /* synthetic */ C01495_Dm acE;

    C01497_Do(C01495_Dm c01495_Dm, C01739_IR c01739_IR) {
        this.acE = c01495_Dm;
        this.Si = c01739_IR;
    }

    @Override
    public void onClick() {
        C06159_xB c06159_xB = new C06159_xB(this.Si, new C01498_Dp(this));
        C05125_db.getInstance().fI().d(c06159_xB);
    }
}

