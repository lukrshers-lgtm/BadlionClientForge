/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05790_qD;

class C05792_qF
implements C01343_At.N02094_a {
    final /* synthetic */ C05790_qD LD;

    C05792_qF(C05790_qD c05790_qD) {
        this.LD = c05790_qD;
    }

    @Override
    public void onClick() {
        C05125_db.minecraft.dI("https://www.nvidia.com/en-gb/geforce/drivers/");
        this.LD.close(true);
    }
}

