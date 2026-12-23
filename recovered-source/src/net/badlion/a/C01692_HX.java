/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01691_HW;
import net.badlion.a.C01693_HY;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.type.cosmetics.response.C06874_f;
import net.badlion.clientcommon.util.C07049_cx;

class C01692_HX
implements C07049_cx<C06874_f> {
    final /* synthetic */ C02807_aCY ajZ;
    final /* synthetic */ C01691_HW aka;

    C01692_HX(C01691_HW c01691_HW, C02807_aCY c02807_aCY) {
        this.aka = c01691_HW;
        this.ajZ = c02807_aCY;
    }

    public void b(C06874_f c06874_f) {
        if (!c06874_f.isSuccess()) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("HD Skins", new Object[0])).lN(C01883_LC.b("An error occurred when attempting to delete this HD skin.", new Object[0])).a(C03056_aHI.N04018_a.ERROR).aC(5000L).byT());
            return;
        }
        this.ajZ.R(new C01693_HY(this));
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.b((C06874_f)object);
    }
}

