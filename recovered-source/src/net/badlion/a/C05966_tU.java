/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C05967_tV;
import net.badlion.a.C05968_tW;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public abstract class C05966_tU
extends C05794_qH {
    protected C01324_Aa<?> Oq;
    protected String title;
    protected String Or;
    protected String Os;
    private boolean Ot;

    public C05966_tU(String string, String string2, String string3) {
        this(string, string2, string3, false);
    }

    public C05966_tU(String string, String string2, String string3, boolean bl) {
        this.title = string;
        this.Or = string2;
        this.Os = string3;
        this.Ot = bl;
        this.aM(true);
    }

    protected void setup() {
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        this.Oq = new C01324_Aa(this.title, new C06310_zu[0]).BU();
        c06310_zuArray2[0] = this.Oq;
        c06310_zuArray2[1] = ((C01325_Ab)new C01325_Ab().bT("replay-edit-popup-center-container")).l(this.wI());
        c06310_zuArray2[2] = ((C01325_Ab)new C01325_Ab().bT("replay-edit-popup-bottom-container")).l(this.wJ());
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-main-container" + (this.Ot ? "-corner" : ""))).d(c06310_zuArray2);
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-edit-popup-container" + (this.Ot ? "-corner" : ""))).d(c06310_zuArray);
        this.p(c06309_zt);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C05125_db.minecraft.k((C02508_Ws)null);
    }

    public abstract Collection<C06310_zu<?>> wI();

    public Collection<C06310_zu<?>> wJ() {
        return Arrays.asList(((C01312_AO)new C01312_AO(this.Or).f(new C05967_tV(this))).bT("replay-edit-popup-button"), ((C01312_AO)new C01312_AO(this.Os).f(new C05968_tW(this))).bT("replay-edit-popup-button"));
    }

    public void wK() {
        this.close();
    }

    public void wL() {
        this.close();
    }
}

