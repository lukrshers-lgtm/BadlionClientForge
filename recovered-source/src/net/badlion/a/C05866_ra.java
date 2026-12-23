/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05809_qW;
import net.badlion.a.C05812_qZ;
import net.badlion.a.C06223_yM;

class C05866_ra
implements C01343_At.N02094_a {
    final /* synthetic */ C05812_qZ LV;

    C05866_ra(C05812_qZ c05812_qZ) {
        this.LV = c05812_qZ;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().getWrapper().getModProfileManager().aoc();
        this.LV.close();
        C06223_yM c06223_yM = C05125_db.getInstance().fI().k(C05809_qW.rb());
        c06223_yM.b(this.LV.zH());
    }
}

