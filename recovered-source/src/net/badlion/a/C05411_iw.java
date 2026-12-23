/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05406_ir;

class C05411_iw
implements C01343_At.N02094_a {
    final /* synthetic */ String Bk;
    final /* synthetic */ C05406_ir Bl;

    C05411_iw(C05406_ir c05406_ir, String string) {
        this.Bl = c05406_ir;
        this.Bk = string;
    }

    @Override
    public void onClick() {
        C05125_db.minecraft.dI(this.Bk);
    }
}

