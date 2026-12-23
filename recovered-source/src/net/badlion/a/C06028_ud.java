/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C06027_uc;

class C06028_ud
implements C01343_At.N02094_a {
    final /* synthetic */ C06027_uc OJ;

    C06028_ud(C06027_uc c06027_uc) {
        this.OJ = c06027_uc;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().fC().ayk().azl().remove(this.OJ.value);
        this.OJ.close();
    }
}

