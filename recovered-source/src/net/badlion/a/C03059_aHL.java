/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.URI;
import net.badlion.a.C02510_Wu;
import net.badlion.a.C03058_aHK;
import net.badlion.a.C05125_db;

class C03059_aHL
implements C02510_Wu {
    final /* synthetic */ URI cBm;
    final /* synthetic */ C03058_aHK cBn;

    C03059_aHL(C03058_aHK c03058_aHK, URI uRI) {
        this.cBn = c03058_aHK;
        this.cBm = uRI;
    }

    @Override
    public void e(boolean bl, int n) {
        if (n == 0) {
            if (bl) {
                C05125_db.minecraft.b(this.cBm);
            }
            C05125_db.minecraft.UQ().Zp();
        }
    }
}

