/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01386_Bj
extends C01348_Ay<C01386_Bj> {
    private C07049_cx<Boolean> Ln;

    public C01386_Bj() {
        this.c(C01856_Kc.MOUSE_HOVER);
        ((C01386_Bj)this.bT("cosmetics-outfit-menu-outfit-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("cosmetics-outfit-menu-add-outfit-anchor")).d(new C06310_zu[]{((C01328_Ae)new C01328_Ae(C05272_gP.vt).bT("cosmetics-outfit-menu-add-outfit-icon")).bx(true), new C01331_Ah(C01883_LC.b("Add Outfit", new Object[0])).bT("cosmetics-outfit-menu-add-outfit-label")})});
    }

    @Override
    public void onClick() {
        if (this.Ln != null) {
            this.Ln.update(true);
        }
    }

    public C01386_Bj j(C07049_cx<Boolean> c07049_cx) {
        this.Ln = c07049_cx;
        return this;
    }
}

