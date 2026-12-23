/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02107_PO;
import net.badlion.a.C02348_Tr;
import net.badlion.a.C02394_Uk;
import net.badlion.a.C05125_db;

class C02306_TB
implements C02394_Uk {
    final /* synthetic */ C02348_Tr aKl;

    C02306_TB(C02348_Tr c02348_Tr) {
        this.aKl = c02348_Tr;
    }

    @Override
    public void c(C02107_PO c02107_PO) {
        C05125_db.getInstance().fM().save();
    }
}

