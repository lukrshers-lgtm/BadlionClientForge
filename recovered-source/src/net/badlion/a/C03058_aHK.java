/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.URI;
import java.net.URISyntaxException;
import net.badlion.a.C01343_At;
import net.badlion.a.C02510_Wu;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03059_aHL;
import net.badlion.a.C05125_db;

class C03058_aHK
implements C01343_At.N02094_a {
    final /* synthetic */ String cBk;
    final /* synthetic */ C03057_aHJ cBl;

    C03058_aHK(C03057_aHJ c03057_aHJ, String string) {
        this.cBl = c03057_aHJ;
        this.cBk = string;
    }

    @Override
    public void onClick() {
        if (C05125_db.minecraft.getGameSettings().agz()) {
            try {
                URI uRI = new URI(this.cBk);
                if (C05125_db.minecraft.getGameSettings().agA()) {
                    C05125_db.minecraft.k(C05125_db.jd.abQ().a((C02510_Wu)new C03059_aHL(this, uRI), this.cBk, 0, false));
                } else {
                    C05125_db.minecraft.b(uRI);
                }
            }
            catch (URISyntaxException uRISyntaxException) {
                // empty catch block
            }
        }
    }
}

