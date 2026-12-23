/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public abstract class C05843_rD
extends C05794_qH {
    private final String ED;

    public C05843_rD() {
        this(C05125_db.eX() ? "lite" : "");
    }

    public C05843_rD(String string) {
        this.ED = string;
    }

    protected final void bp(String string) {
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().c("profile-modal-container", this.ED + "-profile-modal-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().c("profile-modal-main-container", this.ED + "-profile-modal-main-container")).d(new C06310_zu[]{((C01324_Aa)new C01324_Aa(string, new C06310_zu[0]).bT(this.ED + "-profile-modal-header")).BU(), ((C06309_zt)new C06309_zt().c("profile-modal-content-container", this.ED + "-profile-modal-content-container")).l(this.vR())})});
        this.p(c01325_Ab);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    public abstract Collection<C06310_zu<?>> vR();
}

