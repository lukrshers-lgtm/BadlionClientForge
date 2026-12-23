/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01764_Iq;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05273_gQ;

class C05281_gY
implements C01764_Iq.N02551_a {
    final /* synthetic */ C05273_gQ Af;

    C05281_gY(C05273_gQ c05273_gQ) {
        this.Af = c05273_gQ;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        C05125_db.minecraft.getGameSettings().q(f);
        if (C05273_gQ.b(this.Af) != null) {
            C05273_gQ.b(this.Af).ca(C01883_LC.b("Scroll Sensitivity: {0}", C05273_gQ.a(this.Af, C05125_db.minecraft.getGameSettings().ahB())));
        }
    }
}

