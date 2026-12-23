/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05566_ls;

class C05568_lu
implements C01343_At.N02094_a {
    final /* synthetic */ C05566_ls DN;

    C05568_lu(C05566_ls c05566_ls) {
        this.DN = c05566_ls;
    }

    @Override
    public void onClick() {
        C05566_ls.a(this.DN, !C05566_ls.a(this.DN));
        if (C05566_ls.a(this.DN)) {
            C05566_ls.c(this.DN).y(C05566_ls.b(this.DN));
            C05566_ls.b(this.DN).k(this.DN);
        } else {
            C05566_ls.b(this.DN).rE();
            C05566_ls.c(this.DN).getChildren().remove(C05566_ls.b(this.DN));
        }
        C05566_ls.c(this.DN).Bl();
    }
}

