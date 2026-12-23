/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02421_VK;
import net.badlion.a.C05125_db;
import net.badlion.a.C05777_pr;

class C05783_px
implements C01343_At.N02094_a {
    final /* synthetic */ C02421_VK Kj;
    final /* synthetic */ C05777_pr Ki;

    C05783_px(C05777_pr c05777_pr, C02421_VK c02421_VK) {
        this.Ki = c05777_pr;
        this.Kj = c02421_VK;
    }

    @Override
    public void onClick() {
        if (C05777_pr.a(this.Ki).isEmpty()) {
            return;
        }
        if (!C05777_pr.b(this.Ki)) {
            C05125_db.jf.c(C05777_pr.c(this.Ki), C05777_pr.a(this.Ki), false);
        } else {
            C05125_db.jf.a(this.Kj, C05777_pr.c(this.Ki), C05777_pr.a(this.Ki), C05777_pr.d(this.Ki));
        }
        this.Ki.close(true);
    }
}

