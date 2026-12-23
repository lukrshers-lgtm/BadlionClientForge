/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C06018_uT;

class C06087_vj
implements C01343_At.N02094_a {
    final /* synthetic */ C06018_uT PZ;

    C06087_vj(C06018_uT c06018_uT) {
        this.PZ = c06018_uT;
    }

    @Override
    public void onClick() {
        if (C05125_db.minecraft.kA() != null) {
            boolean bl = C05125_db.getInstance().fu().hD();
            C05125_db.getInstance().fu().y(!bl);
            this.PZ.aN(bl);
            this.PZ.zJ();
        }
    }
}

