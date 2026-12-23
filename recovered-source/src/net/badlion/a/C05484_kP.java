/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C05480_kL;
import net.badlion.a.C05482_kN;
import net.badlion.clientcommon.util.C07049_cx;

class C05484_kP
implements C07049_cx<Boolean> {
    final /* synthetic */ C05482_kN Dn;

    C05484_kP(C05482_kN c05482_kN) {
        this.Dn = c05482_kN;
    }

    public void f(Boolean bl) {
        if (bl != null && bl.booleanValue()) {
            C05480_kL.a(this.Dn.Dm).setLabel(C01883_LC.b("Downloaded Resource Pack", new Object[0]));
            C05480_kL.a(this.Dn.Dm).bT("data-pack-view-menu-download-success");
        } else {
            C05480_kL.a(this.Dn.Dm).setLabel(C01883_LC.b("Download Resource Pack", new Object[0]));
            C05480_kL.a(this.Dn.Dm).bT("data-pack-view-menu-download-error");
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

