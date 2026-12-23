/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01482_DZ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public abstract class C01626_GK
extends C01325_Ab<C01626_GK> {
    private final UUID uuid;
    protected boolean Hx;
    protected C01325_Ab<?> adb;

    public C01626_GK(UUID uUID, String string, C02797_aCO c02797_aCO) {
        this.uuid = uUID;
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.adb = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("party-menu-member-container-entry-container")).d(new C06310_zu[]{new C01482_DZ(this.Fm(), c02797_aCO).bT("party-menu-member-container-entry-head")});
        c06310_zuArray[0] = this.adb;
        ((C01626_GK)this.bT("party-menu-member-container-entry")).d(c06310_zuArray);
        this.adb.d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("party-menu-member-container-text-container")).d(new C06310_zu[]{new C01331_Ah(string).bT("party-menu-member-container-entry-name")})});
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_HOVER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (this.Hx) {
            C02797_aCO c02797_aCO = this.nv().oh();
            C05265_gI.a(this.x, this.y, this.width, this.height, c02797_aCO);
        }
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (bl) {
            this.Hx = false;
            return false;
        }
        this.Hx = this.H(n, n2);
        return this.Hx;
    }

    public C02474_WK Fm() {
        C02474_WK c02474_WK = C05125_db.getInstance().fo().Q(this.uuid);
        if (c02474_WK != null) {
            return c02474_WK;
        }
        return C05125_db.jl.eN();
    }
}

