/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05692_oL;

class C05697_oQ
implements C01343_At.N02094_a {
    final /* synthetic */ C05692_oL Jq;

    C05697_oQ(C05692_oL c05692_oL) {
        this.Jq = c05692_oL;
    }

    @Override
    public void onClick() {
        this.Jq.close();
        String string = "/echest ";
        C05125_db.minecraft.UQ().dP(string);
    }
}

