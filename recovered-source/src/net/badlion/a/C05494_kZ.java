/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02361_UD;
import net.badlion.a.C05125_db;
import net.badlion.a.C05491_kW;
import net.badlion.clientcommon.util.C07049_cx;

class C05494_kZ
implements C07049_cx<String> {
    final /* synthetic */ C02361_UD Dz;
    final /* synthetic */ C05491_kW Dx;

    C05494_kZ(C05491_kW c05491_kW, C02361_UD c02361_UD) {
        this.Dx = c05491_kW;
        this.Dz = c02361_UD;
    }

    public void av(String string) {
        C02361_UD c02361_UD = new C02361_UD(string, C05125_db.minecraft.VN().a(false, string));
        c02361_UD.setPath(this.Dz.getPath() + "/");
        c02361_UD.h(this.Dz);
        c02361_UD.dN("");
        c02361_UD.dy(true);
        this.Dz.getChildren().add(c02361_UD);
        this.Dx.a(c02361_UD);
        C05491_kW.b(this.Dx).a(C05491_kW.qP(), C05491_kW.qQ());
        this.Dx.qK();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

