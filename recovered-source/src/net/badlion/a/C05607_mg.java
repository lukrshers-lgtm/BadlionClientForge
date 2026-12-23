/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.C01558_Ew;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01860_Kg;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05543_lV;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05607_mg
extends C05543_lV {
    public C05607_mg() {
        super("sidebar-insider-menu");
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.Ew = ((C06285_zV)new C06285_zV().bT("sidebar-insider-menu-container-search")).n((Collection<C06285_zV.N07683_a>)this.qW());
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("sidebar-insider-menu-container")).y(this.Ew);
        C01558_Ew c01558_Ew = (C01558_Ew)new C01558_Ew().d(c06310_zuArray);
        c01558_Ew.a(C03084_aHk.PREMIUM);
        this.BI = c01558_Ew.sk();
        this.BI.a(new C01860_Kg());
        this.BI.B(string -> this.Ew.aK((String)string));
        this.p(c01558_Ew);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.aL(true);
        this.a(new C06234_yX(C06292_zc.RIGHT, 100L));
    }

    @Override
    protected C01731_IJ.N02504_a qZ() {
        return C01731_IJ.N02504_a.LEFT;
    }
}

