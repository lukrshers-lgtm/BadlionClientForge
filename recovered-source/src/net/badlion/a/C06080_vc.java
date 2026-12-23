/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C06011_uM;
import net.badlion.a.C06018_uT;

class C06080_vc
implements C01343_At.N02094_a {
    final /* synthetic */ C06018_uT PZ;

    C06080_vc(C06018_uT c06018_uT) {
        this.PZ = c06018_uT;
    }

    @Override
    public void onClick() {
        this.PZ.close();
        C05125_db.getInstance().fI().f(new C06011_uM());
    }
}

