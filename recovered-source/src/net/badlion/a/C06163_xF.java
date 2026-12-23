/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01740_IS;
import net.badlion.a.C05125_db;
import net.badlion.a.C06159_xB;

class C06163_xF
implements C01343_At.N02094_a {
    final /* synthetic */ C01740_IS Sg;
    final /* synthetic */ C01739_IR Si;
    final /* synthetic */ C06159_xB Sh;

    C06163_xF(C06159_xB c06159_xB, C01740_IS c01740_IS, C01739_IR c01739_IR) {
        this.Sh = c06159_xB;
        this.Sg = c01740_IS;
        this.Si = c01739_IR;
    }

    @Override
    public void onClick() {
        String string = C06159_xB.b(this.Sh).Eg().DU();
        if (string == null || string.isEmpty() || this.Sg.cD(string) != null) {
            this.Sh.close();
            C06159_xB.a(this.Sh).update(false);
            return;
        }
        this.Sg.m(this.Si);
        this.Sg.k(this.Si);
        this.Si.setName(string);
        this.Sg.j(this.Si);
        this.Sg.l(this.Si);
        if (this.Sg.HX() == this.Si) {
            C05125_db.getInstance().fu().O(this.Si.getName());
        }
        this.Sh.close();
        C06159_xB.a(this.Sh).update(true);
    }
}

