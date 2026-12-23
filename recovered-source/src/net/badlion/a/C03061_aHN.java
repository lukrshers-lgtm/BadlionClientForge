/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;

class C03061_aHN
implements C01343_At.N02094_a {
    final /* synthetic */ String cBk;
    final /* synthetic */ C03057_aHJ cBl;

    C03061_aHN(C03057_aHJ c03057_aHJ, String string) {
        this.cBl = c03057_aHJ;
        this.cBk = string;
    }

    @Override
    public void onClick() {
        if (C05125_db.minecraft.UQ() != null) {
            C05125_db.getInstance().getWrapper().suggestCommand(this.cBk);
        }
    }
}

