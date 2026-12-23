/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02781_aBz;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C05125_db;

class C02730_aBA
implements Runnable {
    final /* synthetic */ C02781_aBz.N03706_b crJ;
    final /* synthetic */ UUID crK;
    final /* synthetic */ String crL;
    final /* synthetic */ C02781_aBz crM;

    C02730_aBA(C02781_aBz c02781_aBz, C02781_aBz.N03706_b n03706_b, UUID uUID, String string) {
        this.crM = c02781_aBz;
        this.crJ = n03706_b;
        this.crK = uUID;
        this.crL = string;
    }

    @Override
    public void run() {
        C03255_aKw.N04286_a n04286_a = C05125_db.iS.bEe();
        if (n04286_a == null) {
            n04286_a = new C03255_aKw.N04286_a();
            C05125_db.iS.a(n04286_a);
        }
        n04286_a.cKT.clear();
        for (UUID uUID2 : this.crJ.data.guildMembers) {
            C03255_aKw.N04285_a_a n04285_a_a = new C03255_aKw.N04285_a_a(uUID2);
            n04286_a.cKT.add(n04285_a_a);
            if (this.crK.equals(uUID2)) {
                n04285_a_a.setUsername(this.crL);
                continue;
            }
            C05125_db.getInstance().fH().LU().a(uUID2, (uUID, string) -> C05125_db.jp.m(() -> n04285_a_a.setUsername(string)));
        }
    }
}

