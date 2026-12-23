/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02107_PO;
import net.badlion.a.C02184_Qm;
import net.badlion.a.C02394_Uk;
import net.badlion.a.C05125_db;

class C02191_Qt
implements C02394_Uk {
    final /* synthetic */ C02184_Qm aHF;

    C02191_Qt(C02184_Qm c02184_Qm) {
        this.aHF = c02184_Qm;
    }

    @Override
    public void c(C02107_PO c02107_PO) {
        C05125_db.minecraft.getGameSettings().agp();
        C05125_db.getInstance().fK().save();
    }
}

