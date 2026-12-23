/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C05807_qU;
import net.badlion.a.C05808_qV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C05806_qT
extends C05794_qH {
    private final String LM;
    private final String LN;
    private final C01312_AO<?> LO;
    private final C01312_AO<?> LP;
    private final C07049_cx<Boolean> Ln;
    private final long LQ;
    private final boolean LR;
    private long LS;

    public C05806_qT(String string, String string2, String string3, C07049_cx<Boolean> c07049_cx, long l) {
        this(string, string2, string3, null, c07049_cx, l, false);
    }

    public C05806_qT(String string, String string2, String string3, String string4, C07049_cx<Boolean> c07049_cx, long l, boolean bl) {
        super(false);
        this.LM = string3;
        this.LN = string4;
        this.Ln = c07049_cx;
        this.LQ = l;
        this.LR = this.LN != null && bl;
        this.LP = string4 != null ? (C01312_AO)((C01312_AO)new C01312_AO(string4).f(new C05807_qU(this))).bT("popup-menu-btn") : null;
        this.LO = string3 != null ? (C01312_AO)((C01312_AO)new C01312_AO(string3).f(new C05808_qV(this))).bT("popup-menu-btn") : null;
        Object t = ((C01325_Ab)new C01325_Ab().bT("popup-menu")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(string).bT("popup-menu-header-title")}), ((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).y((C06310_zu<?>)new C01331_Ah(string2).bT("popup-menu-label")), ((C01325_Ab)new C01325_Ab().bT("popup-menu-footer")).d(this.LP, this.LO)});
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void render() {
        long l = System.currentTimeMillis();
        String string = l - this.LS > this.LQ ? (this.LR ? this.LN : this.LM) : C01883_LC.b("Please Wait ...", new Object[0]) + "  " + (int)Math.ceil((double)(this.LQ - (l - this.LS)) / 1000.0);
        if (this.LR) {
            this.LP.setLabel(string);
            this.LP.bm(true);
        } else {
            this.LO.setLabel(string);
            this.LO.bm(true);
        }
        super.render();
    }

    @Override
    protected void open() {
        this.LS = System.currentTimeMillis();
        super.open();
    }

    public void at(boolean bl) {
        boolean bl2;
        long l = System.currentTimeMillis();
        boolean bl3 = bl2 = !this.LR || !bl;
        if (!bl2 || l - this.LS > this.LQ) {
            super.close(true);
            if (this.Ln != null) {
                this.Ln.update(bl);
            }
        }
    }
}

