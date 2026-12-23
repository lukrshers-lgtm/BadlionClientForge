/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01345_Av;
import net.badlion.a.C01564_FB;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07008_bo;

public class C01563_FA
extends C01325_Ab<C01563_FA> {
    private final C05656_nc GV;
    private final C07008_bo GS;

    public C01563_FA(C05656_nc c05656_nc, C07008_bo c07008_bo) {
        this.GV = c05656_nc;
        this.GS = c07008_bo;
        ((C01563_FA)this.bT("mod-category-header")).d(new C06310_zu[]{new C01345_Av(90.0f, !c07008_bo.isOpen(), new C01564_FB(this, c05656_nc, c07008_bo)).bT("mod-category-header-icon"), new C01331_Ah(c07008_bo.getName()).bT("mod-category-header-text")});
        this.c(C01856_Kc.MOUSE_CLICK);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (n3 == 0 && this.H(n, n2)) {
            this.GV.b(this.GS);
            return true;
        }
        return false;
    }

    public C07008_bo getCategory() {
        return this.GS;
    }
}

