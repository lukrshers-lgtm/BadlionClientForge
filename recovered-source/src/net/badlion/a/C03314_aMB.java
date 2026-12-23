/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C03351_aMm;
import net.badlion.a.C03364_aMz;
import net.badlion.a.C05125_db;

class C03314_aMB
extends C03364_aMz {
    private final C03351_aMm cQL;

    C03314_aMB(String string, C03351_aMm c03351_aMm) {
        super(string);
        this.cQL = c03351_aMm;
    }

    @Override
    protected boolean a(C02425_VO c02425_VO, String string) {
        Object object = c02425_VO.get(string);
        return this.cQL.matches(C05125_db.minecraft.Vq().x(object));
    }

    @Override
    protected boolean b(C02426_VP c02426_VP, int n) {
        Object object = c02426_VP.get(n);
        return this.cQL.matches(C05125_db.minecraft.Vq().x(object));
    }
}

