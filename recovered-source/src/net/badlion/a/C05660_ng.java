/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01600_Fl;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05691_oK;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05660_ng<T extends C05660_ng<?>>
extends C01325_Ab<T> {
    private final C01299_AB<?> GM;
    private final C06310_zu<?> GN;
    private boolean GO = false;

    public C05660_ng() {
        this(null, new C06310_zu[0]);
    }

    public C05660_ng(String string, C06310_zu<?> ... c06310_zuArray) {
        this(true, "", string, c06310_zuArray);
    }

    public C05660_ng(String string, String string2, C06310_zu<?> ... c06310_zuArray) {
        this(true, string, string2, c06310_zuArray);
    }

    public C05660_ng(boolean bl, String string, String string2, C06310_zu<?> ... c06310_zuArray) {
        boolean bl2;
        boolean bl3 = bl2 = C05125_db.minecraft.kA() != null;
        if (!bl2) {
            this.sp();
        }
        ((C05660_ng)((C05660_ng)this.bT("lite-center-menu-container-title")).bT(string + "-center-menu-container-title")).d(new C06310_zu[]{bl ? new C01600_Fl("center-menu").bT(string + "-center-menu") : null});
        if (string2 != null) {
            this.d(new C06310_zu[]{bl ? ((C01427_CX)new C01427_CX().bT("center-menu-header-divider")).bT(string + "-center-menu-header-divider") : null, ((C01331_Ah)new C01331_Ah(string2).bT("center-menu-header-title")).bT(string + "-center-menu-header-title")});
        }
        this.GN = ((C06309_zt)new C06309_zt().bT("center-menu-right-container")).bT(string + "-center-menu-right-container");
        if (c06310_zuArray != null) {
            for (C06310_zu<?> c06310_zu : c06310_zuArray) {
                this.GN.y(c06310_zu);
            }
        }
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        this.GM = (C01299_AB)new C01299_AB("center-menu-search").f(() -> {
            if (C05125_db.getInstance().fu().hz().isTrue() && C04617_asx.isOnSkyblock()) {
                C05125_db.getInstance().fI().o(C05691_oK.class);
            }
            this.Hv.close(this.GO);
        });
        c06310_zuArray2[0] = this.GM;
        this.GN.d(c06310_zuArray2);
        this.y(this.GN);
    }

    public T a(C01343_At.N02094_a n02094_a) {
        this.GM.f(n02094_a);
        return (T)this;
    }

    public T sp() {
        this.GO = true;
        return (T)this;
    }

    public C06310_zu<?> sq() {
        return this.GN;
    }
}

