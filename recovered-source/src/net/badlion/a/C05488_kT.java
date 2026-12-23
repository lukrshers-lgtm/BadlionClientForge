/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05480_kL;
import net.badlion.a.C05486_kR;
import net.badlion.clientcommon.util.C07049_cx;

class C05488_kT
implements C07049_cx<Boolean> {
    final /* synthetic */ C05486_kR Do;

    C05488_kT(C05486_kR c05486_kR) {
        this.Do = c05486_kR;
    }

    public void f(Boolean bl) {
        if (bl != null && bl.booleanValue()) {
            C05125_db.getInstance().fT().c(this.Do.Dl);
            C05480_kL.c(this.Do.Dm).ca(C01883_LC.b("{0} downloads", this.Do.Dl.anO() + 1));
            C05480_kL.b(this.Do.Dm).setLabel(C01883_LC.b("Downloaded Pack", new Object[0]));
            C05480_kL.b(this.Do.Dm).bT("data-pack-view-menu-download-success");
        } else {
            C05480_kL.b(this.Do.Dm).setLabel(C01883_LC.b("Download Pack", new Object[0]));
            C05480_kL.b(this.Do.Dm).bT("data-pack-view-menu-download-error");
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

