/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02107_PO;
import net.badlion.a.C02201_RC;
import net.badlion.a.C02394_Uk;
import net.badlion.a.C05125_db;

class C02220_RV
implements C02394_Uk {
    final /* synthetic */ C02201_RC aIO;

    C02220_RV(C02201_RC c02201_RC) {
        this.aIO = c02201_RC;
    }

    @Override
    public void c(C02107_PO c02107_PO) {
        C05125_db.minecraft.getGameSettings().agp();
        C05125_db.getInstance().fK().save();
    }
}

