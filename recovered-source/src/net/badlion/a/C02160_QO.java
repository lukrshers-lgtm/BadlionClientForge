/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02107_PO;
import net.badlion.a.C02194_Qw;
import net.badlion.a.C02394_Uk;
import net.badlion.a.C05125_db;

class C02160_QO
implements C02394_Uk {
    final /* synthetic */ C02194_Qw aHN;

    C02160_QO(C02194_Qw c02194_Qw) {
        this.aHN = c02194_Qw;
    }

    @Override
    public void c(C02107_PO c02107_PO) {
        C05125_db.minecraft.getGameSettings().agp();
        C05125_db.getInstance().fK().save();
    }
}

