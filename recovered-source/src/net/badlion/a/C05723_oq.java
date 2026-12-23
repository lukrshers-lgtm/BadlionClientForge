/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01348_Ay;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05720_on;
import net.badlion.clientcommon.util.C07049_cx;

class C05723_oq
implements C07049_cx<C05295_gm> {
    final /* synthetic */ C01348_Ay HO;
    final /* synthetic */ C05720_on HP;

    C05723_oq(C05720_on c05720_on, C01348_Ay c01348_Ay) {
        this.HP = c05720_on;
        this.HO = c01348_Ay;
    }

    public void d(C05295_gm c05295_gm) {
        this.HO.bj(!c05295_gm.mn());
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.d((C05295_gm)object);
    }
}

