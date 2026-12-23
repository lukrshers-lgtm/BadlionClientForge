/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05989_tr;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public abstract class C05988_tq
extends C06223_yM {
    public C05988_tq() {
        this.aM(true);
    }

    protected final void setup() {
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-common-menu-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("replay-common-menu-main-container")).d(new C06310_zu[]{new C01324_Aa(C01883_LC.b("Create Preset", new Object[0]), new C06310_zu[0]).d(new C05989_tr(this)), ((C06309_zt)new C06309_zt().bT("replay-common-menu-content-container")).l(this.wE())})});
        this.p(c06309_zt);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    protected abstract Collection<C06310_zu<?>> wE();
}

