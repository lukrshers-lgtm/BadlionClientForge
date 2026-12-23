/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02107_PO;
import net.badlion.a.C02283_Sf;
import net.badlion.a.C02394_Uk;
import net.badlion.a.C05125_db;

class C02302_Sy
implements C02394_Uk {
    final /* synthetic */ C02283_Sf aJs;

    C02302_Sy(C02283_Sf c02283_Sf) {
        this.aJs = c02283_Sf;
    }

    @Override
    public void c(C02107_PO c02107_PO) {
        C05125_db.minecraft.getGameSettings().agp();
        C05125_db.getInstance().fK().save();
        C05125_db.minecraft.VQ();
        C05125_db.minecraft.Vl();
    }
}

