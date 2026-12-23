/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02361_UD;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05491_kW;
import net.badlion.clientcommon.util.C07049_cx;

class C05549_lb
implements C07049_cx<String> {
    final /* synthetic */ C02361_UD Dz;
    final /* synthetic */ C05491_kW Dx;

    C05549_lb(C05491_kW c05491_kW, C02361_UD c02361_UD) {
        this.Dx = c05491_kW;
        this.Dz = c02361_UD;
    }

    public void av(String string) {
        boolean bl;
        boolean bl2 = bl = this.Dz.Wt() || C05125_db.minecraft.VN().a(C05491_kW.qP(), this.Dz, string);
        if (bl) {
            this.Dz.setName(string);
            C05491_kW.b(this.Dx).a(C05491_kW.qP(), C05491_kW.qQ());
            this.Dx.qK();
        } else {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.ERROR).lM(C01883_LC.b("Data Packs", new Object[0])).lN(C01883_LC.b("Failed to rename the file", new Object[0])).byT());
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

