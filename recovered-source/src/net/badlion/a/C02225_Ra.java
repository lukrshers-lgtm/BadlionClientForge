/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02169_QX;
import net.badlion.a.C02171_QZ;
import net.badlion.a.C02283_Sf;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06943_ac;

class C02225_Ra
implements C06943_ac<Boolean> {
    final /* synthetic */ C02171_QZ aIl;

    C02225_Ra(C02171_QZ c02171_QZ) {
        this.aIl = c02171_QZ;
    }

    public void o(Boolean bl) {
        if (bl.booleanValue()) {
            C05125_db.minecraft.getGameSettings().ahV();
            C02283_Sf c02283_Sf = new C02283_Sf(this.aIl.aIj.aJq);
            new C02169_QX(c02283_Sf);
        } else {
            C05125_db.minecraft.k((C02508_Ws)this.aIl.aIk.get());
        }
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.o((Boolean)object);
    }
}

