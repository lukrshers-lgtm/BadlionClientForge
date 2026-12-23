/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01688_HT;
import net.badlion.a.C01691_HW;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;

class C01690_HV
implements C01343_At.N02094_a {
    final /* synthetic */ C01688_HT ajX;

    C01690_HV(C01688_HT c01688_HT) {
        this.ajX = c01688_HT;
    }

    @Override
    public void onClick() {
        C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Delete Skin", new Object[0]), C01883_LC.b("Are you sure you want to delete this skin?", new Object[0]), C01883_LC.b("Delete", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.DELETE, new C01691_HW(this));
        C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
    }
}

