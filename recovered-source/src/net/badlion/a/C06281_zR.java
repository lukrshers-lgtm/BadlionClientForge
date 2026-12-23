/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01600_Fl;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C06281_zR<T extends C06281_zR<?>>
extends C01325_Ab<T> {
    private final C01523_EN<?> BI;
    private final C01299_AB<?> GM;
    private final C06310_zu<?> GN;
    private boolean GO = false;

    public C06281_zR() {
        this(null, new C06310_zu[0]);
    }

    public C06281_zR(String string, C06310_zu<?> ... c06310_zuArray) {
        this(true, "", string, c06310_zuArray);
    }

    public C06281_zR(String string, String string2, C06310_zu<?> ... c06310_zuArray) {
        this(true, string, string2, c06310_zuArray);
    }

    public C06281_zR(boolean bl, String string, String string2, C06310_zu<?> ... c06310_zuArray) {
        ((C06281_zR)((C06281_zR)this.bT("lite-center-menu-container-title")).bT(string + "-center-menu-container-title")).d(new C06310_zu[]{bl ? new C01600_Fl("center-menu").bT(string + "-center-menu") : null});
        if (string2 != null) {
            this.d(new C06310_zu[]{bl ? ((C01427_CX)new C01427_CX().bT("center-menu-header-divider")).bT(string + "-center-menu-header-divider") : null, ((C01331_Ah)new C01331_Ah(string2).bT("center-menu-header-title")).bT(string + "-center-menu-header-title")});
        }
        this.GN = ((C06309_zt)new C06309_zt().bT("center-menu-right-container")).bT(string + "-center-menu-right-container");
        if (c06310_zuArray != null) {
            for (C06310_zu<?> c06310_zu : c06310_zuArray) {
                this.GN.y(c06310_zu);
            }
        }
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.BI = (C01523_EN)((C01523_EN)new C01523_EN().bT("center-igm-search")).bT(string + "-center-igm-search");
        c06310_zuArray2[0] = this.BI;
        this.GM = (C01299_AB)new C01299_AB("center-menu-search").f(() -> this.Hv.close(this.GO));
        c06310_zuArray2[1] = this.GM;
        this.GN.d(c06310_zuArray2);
        this.y(this.GN);
    }

    public T c(C01343_At.N02094_a n02094_a) {
        this.GM.f(n02094_a);
        return (T)this;
    }

    public T BI() {
        this.GO = true;
        return (T)this;
    }

    public C01523_EN<?> sk() {
        return this.BI;
    }

    public C06310_zu<?> sq() {
        return this.GN;
    }
}

