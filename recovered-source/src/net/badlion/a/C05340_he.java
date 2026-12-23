/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05273_gQ;

class C05340_he
implements C01343_At.N02094_a {
    final /* synthetic */ C05273_gQ Af;

    C05340_he(C05273_gQ c05273_gQ) {
        this.Af = c05273_gQ;
    }

    @Override
    public void onClick() {
        C05125_db.minecraft.getGameSettings().agp();
        this.Af.close(true);
    }
}

