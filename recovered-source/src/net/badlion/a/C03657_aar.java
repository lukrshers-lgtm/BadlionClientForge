/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C03651_aal;
import net.badlion.a.C03837_aeL;
import net.badlion.a.C05125_db;
import net.badlion.a.C05656_nc;

class C03657_aar
implements C01343_At.N02094_a {
    final /* synthetic */ C03651_aal aSY;

    C03657_aar(C03651_aal c03651_aal) {
        this.aSY = c03651_aal;
    }

    @Override
    public void onClick() {
        C02444_Vh c02444_Vh = C05125_db.minecraft.UX().b(C02449_Vm.ENCHANTED_BOOK);
        C02444_Vh c02444_Vh2 = C05125_db.minecraft.UQ().YL();
        if (!c02444_Vh2.isEmpty() && !this.aSY.stackHasEnabledCustomSetting(c02444_Vh2.kC().getItem())) {
            c02444_Vh = c02444_Vh2;
        }
        C03837_aeL c03837_aeL = new C03837_aeL(c02444_Vh);
        C03651_aal.access$100(this.aSY).add(c03837_aeL);
        C05656_nc c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb());
        if (c05656_nc != null) {
            c05656_nc.d(this.aSY);
        }
    }
}

