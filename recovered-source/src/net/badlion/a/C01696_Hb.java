/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01636_GU;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;

class C01696_Hb
implements C07049_cx<Boolean> {
    final /* synthetic */ C01636_GU aiJ;

    C01696_Hb(C01636_GU c01636_GU) {
        this.aiJ = c01636_GU;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Mod Profile Delete", new Object[0])).lN(C01883_LC.b("Deleting mod profile...", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
            C05125_db.getInstance().fU().L(C01636_GU.e(this.aiJ).anI());
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

