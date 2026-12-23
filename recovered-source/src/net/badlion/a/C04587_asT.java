/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02402_Us;
import net.badlion.a.C02446_Vj;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02539_XW;
import net.badlion.a.C04585_asR;
import net.badlion.a.C04590_asW;
import net.badlion.a.C05125_db;

class C04587_asT
implements Function<Boolean, Boolean> {
    final /* synthetic */ C04585_asR bYh;

    C04587_asT(C04585_asR c04585_asR) {
        this.bYh = c04585_asR;
    }

    public Boolean d(Boolean bl) {
        C02448_Vl c02448_Vl;
        if (!bl.booleanValue() || !this.bYh.a(C04590_asW.LOCK_ITEMS_IN_INVENTORY)) {
            return bl;
        }
        C02402_Us c02402_Us = C05125_db.minecraft;
        C02508_Ws c02508_Ws = c02402_Us.UT();
        C02374_UQ c02374_UQ = c02402_Us.UQ();
        if (c02374_UQ.Zv() != C02539_XW.SURVIVAL) {
            return bl;
        }
        int n = -1;
        if (c02508_Ws == null) {
            if (!c02374_UQ.YL().isEmpty()) {
                n = c02374_UQ.YN().abo();
            }
        } else if (c02508_Ws.afK().isInventoryType() && (c02448_Vl = c02508_Ws.afT()) != null && c02448_Vl.abu() instanceof C02446_Vj) {
            n = c02448_Vl.kX();
        }
        if (n != -1 && !C04585_asR.a(this.bYh).add(n)) {
            C04585_asR.a(this.bYh).remove(n);
        }
        return true;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

