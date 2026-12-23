/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Set;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05125_db;
import net.badlion.a.C05299_gq;
import net.badlion.a.C05566_ls;
import net.badlion.a.C06306_zq;
import net.badlion.clientcommon.mods.render.C06647_aY;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06802_dq;

class C05567_lt
implements C06306_zq.N07708_a {
    final /* synthetic */ C05566_ls DN;

    C05567_lt(C05566_ls c05566_ls) {
        this.DN = c05566_ls;
    }

    @Override
    public void a(C06647_aY c06647_aY, C06802_dq c06802_dq) {
        Set<C05299_gq> set = C05125_db.getInstance().fD().mV().mN();
        if (set == null || set.size() == 0) {
            C05566_ls.d(this.DN).b((C06647_aY)null, (C06802_dq)null);
            this.DN.af(true);
            return;
        }
        block0: for (C05299_gq c05299_gq : set) {
            for (C02613_Yr c02613_Yr : C05125_db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
                C06681_bF c06681_bF;
                if (c02613_Yr == null || !c02613_Yr.isEnabled() || !(c02613_Yr instanceof C06681_bF) || (c06681_bF = (C06681_bF)c02613_Yr).mz() != c05299_gq.mz()) continue;
                c06681_bF.a(c06647_aY);
                c06681_bF.a(c06802_dq);
                continue block0;
            }
        }
    }
}

