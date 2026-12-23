/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05333_hX;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.util.C07049_cx;

class C05391_ic
implements C07049_cx<Boolean> {
    final /* synthetic */ C05333_hX AL;

    C05391_ic(C05333_hX c05333_hX) {
        this.AL = c05333_hX;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            C05102_dE c05102_dE = C05125_db.getInstance().fu();
            if (!c05102_dE.hn()) {
                c05102_dE.x(true);
            }
            c05102_dE.ho();
            c05102_dE.w(true);
            C05125_db.getInstance().fB();
            this.AL.close();
            C05125_db.getInstance().fI().k(C06227_yQ.Aj());
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

