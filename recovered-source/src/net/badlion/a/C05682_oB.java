/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05681_oA;
import net.badlion.a.C05729_ow;

class C05682_oB
implements C01343_At.N02094_a {
    final /* synthetic */ C05681_oA HW;

    C05682_oB(C05681_oA c05681_oA) {
        this.HW = c05681_oA;
    }

    @Override
    public void onClick() {
        this.HW.close();
        C05125_db.getInstance().fI().k(C05729_ow.class);
    }
}

