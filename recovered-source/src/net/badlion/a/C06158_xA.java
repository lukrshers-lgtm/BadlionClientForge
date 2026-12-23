/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01740_IS;
import net.badlion.a.C01824_Jx;
import net.badlion.a.C05125_db;
import net.badlion.a.C06206_xw;

class C06158_xA
implements C01343_At.N02094_a {
    final /* synthetic */ C01740_IS Sg;
    final /* synthetic */ C06206_xw Sf;

    C06158_xA(C06206_xw c06206_xw, C01740_IS c01740_IS) {
        this.Sf = c06206_xw;
        this.Sg = c01740_IS;
    }

    @Override
    public void onClick() {
        String string = C06206_xw.b(this.Sf).Eg().DU();
        if (string == null || string.isEmpty() || this.Sg.cD(string) != null) {
            return;
        }
        String string2 = (String)C06206_xw.c(this.Sf).getSelectedValue();
        C01739_IR c01739_IR = this.Sg.cD(string2);
        if (c01739_IR != null) {
            C01739_IR c01739_IR2 = c01739_IR.Hy();
            String string3 = C05125_db.iR.toJson((Object)c01739_IR);
            C01824_Jx c01824_Jx = (C01824_Jx)C05125_db.iR.fromJson(string3, C01824_Jx.class);
            c01824_Jx.setName(string);
            c01824_Jx.i(c01739_IR2);
            c01824_Jx.cJ(true);
            c01824_Jx.cK(C05125_db.eX());
            c01739_IR2.h(c01824_Jx);
            c01824_Jx.GI();
            this.Sg.j(c01824_Jx);
            this.Sg.l(c01824_Jx);
            this.Sg.cE(c01824_Jx.getName());
            C05125_db.getInstance().fu().O(c01824_Jx.getName());
            C05125_db.getInstance().fB();
            this.Sf.close();
            C06206_xw.a(this.Sf).update(true);
        }
    }
}

