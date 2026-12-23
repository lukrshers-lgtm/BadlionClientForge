/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01610_Fv;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;

class C01611_Fw
implements C07049_cx<Boolean> {
    final /* synthetic */ C01610_Fv agh;

    C01611_Fw(C01610_Fv c01610_Fv) {
        this.agh = c01610_Fv;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            this.agh.agg.GR.setModAdded(false);
            this.agh.agg.GR.setEnabled(false);
            this.agh.agg.GV.sd();
            this.agh.agg.GV.sa();
            this.agh.agg.GV.sh();
            C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.SUCCESS).lM(C01883_LC.b("Mods", new Object[0])).lN(C01883_LC.b("Successfully removed {0}", this.agh.agg.GR.getDisplayName())).byT());
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

