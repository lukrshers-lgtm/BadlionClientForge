/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C03349_aMk;
import net.badlion.a.C03364_aMz;
import net.badlion.a.C05125_db;

class C03315_aMC
extends C03364_aMz {
    private final C03349_aMk cQM;

    C03315_aMC(String string, C03349_aMk c03349_aMk) {
        super(string);
        this.cQM = c03349_aMk;
    }

    @Override
    protected boolean a(C02425_VO c02425_VO, String string) {
        if (!c02425_VO.m(string, 99)) {
            return false;
        }
        String string2 = C05125_db.minecraft.Vq().x(c02425_VO.get(string));
        double d2 = Double.parseDouble(string2);
        return this.cQM.aa((int)d2);
    }

    @Override
    protected boolean b(C02426_VP c02426_VP, int n) {
        String string = C05125_db.minecraft.Vq().x(c02426_VP.get(n));
        double d2 = Double.parseDouble(string);
        return this.cQM.aa((int)d2);
    }
}

