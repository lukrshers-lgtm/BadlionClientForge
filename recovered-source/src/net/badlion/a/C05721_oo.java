/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05720_on;

class C05721_oo
implements C01343_At.N02094_a {
    final /* synthetic */ C05295_gm HN;
    final /* synthetic */ C01348_Ay HO;
    final /* synthetic */ C05720_on HP;

    C05721_oo(C05720_on c05720_on, C05295_gm c05295_gm, C01348_Ay c01348_Ay) {
        this.HP = c05720_on;
        this.HN = c05295_gm;
        this.HO = c01348_Ay;
    }

    @Override
    public void onClick() {
        this.HN.reset();
        this.HO.bj(true);
    }
}

