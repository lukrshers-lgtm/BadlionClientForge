/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02107_PO;
import net.badlion.a.C02169_QX;
import net.badlion.a.C02394_Uk;
import net.badlion.a.C05125_db;

class C02226_Rb
implements C02394_Uk {
    final /* synthetic */ C02169_QX aIi;

    C02226_Rb(C02169_QX c02169_QX) {
        this.aIi = c02169_QX;
    }

    @Override
    public void c(C02107_PO c02107_PO) {
        C05125_db.minecraft.getGameSettings().agp();
        C05125_db.getInstance().fK().save();
        C05125_db.minecraft.VQ();
    }
}

