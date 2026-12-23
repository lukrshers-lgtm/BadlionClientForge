/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02107_PO;
import net.badlion.a.C02241_Rq;
import net.badlion.a.C02394_Uk;
import net.badlion.a.C05125_db;

class C02243_Rs
implements C02394_Uk {
    final /* synthetic */ C02241_Rq aIo;

    C02243_Rs(C02241_Rq c02241_Rq) {
        this.aIo = c02241_Rq;
    }

    @Override
    public void c(C02107_PO c02107_PO) {
        C05125_db.minecraft.getGameSettings().agp();
        C05125_db.getInstance().fK().save();
    }
}

