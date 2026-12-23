/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02361_UD;
import net.badlion.a.C05125_db;
import net.badlion.a.C05491_kW;
import net.badlion.clientcommon.util.C07049_cx;

class C05550_lc
implements C07049_cx<Boolean> {
    final /* synthetic */ C02361_UD Dz;
    final /* synthetic */ C05491_kW Dx;

    C05550_lc(C05491_kW c05491_kW, C02361_UD c02361_UD) {
        this.Dx = c05491_kW;
        this.Dz = c02361_UD;
    }

    public void f(Boolean bl) {
        boolean bl2;
        if (!bl.booleanValue()) {
            return;
        }
        boolean bl3 = bl2 = this.Dz.Wt() || C05125_db.minecraft.VN().b(C05491_kW.qP(), this.Dz);
        if (bl2) {
            C02361_UD c02361_UD = this.Dz.Wp();
            if (c02361_UD == null) {
                C05491_kW.qQ().remove(this.Dz);
            } else {
                c02361_UD.getChildren().remove(this.Dz);
            }
            C05491_kW.b(this.Dx).a(C05491_kW.qP(), C05491_kW.qQ());
            this.Dx.qK();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

