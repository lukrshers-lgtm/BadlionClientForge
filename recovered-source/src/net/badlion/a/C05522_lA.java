/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05566_ls;

class C05522_lA
implements C01343_At.N02094_a {
    final /* synthetic */ C05566_ls DN;

    C05522_lA(C05566_ls c05566_ls) {
        this.DN = c05566_ls;
    }

    @Override
    public void onClick() {
        if (!C05566_ls.h(this.DN).isRegistered()) {
            this.DN.p(C05566_ls.h(this.DN));
            this.DN.o(C05566_ls.h(this.DN));
            C05566_ls.b(this.DN).rE();
            C05566_ls.c(this.DN).getChildren().remove(C05566_ls.b(this.DN));
        } else {
            C05566_ls.h(this.DN).rE();
            this.DN.getElements().remove(C05566_ls.h(this.DN));
        }
    }
}

