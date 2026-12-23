/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05681_oA;

class C05683_oC
implements C01343_At.N02094_a {
    final /* synthetic */ C05681_oA HW;

    C05683_oC(C05681_oA c05681_oA) {
        this.HW = c05681_oA;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().getWrapper().getActiveModProfile().getQuickPlay().axP();
    }
}

