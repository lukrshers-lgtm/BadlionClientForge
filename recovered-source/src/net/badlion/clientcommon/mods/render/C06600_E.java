/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C05203_f;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05362_i;
import net.badlion.clientcommon.mods.render.C06599_D;
import net.badlion.clientcommon.util.C07049_cx;

class C06600_E
implements C07049_cx<Object> {
    final /* synthetic */ C06599_D cak;

    C06600_E(C06599_D c06599_D) {
        this.cak = c06599_D;
    }

    @Override
    public void update(Object object) {
        C05203_f c05203_f;
        C05203_f c05203_f2 = this.cak.aDT();
        if (this.cak.mz() instanceof C05362_i) {
            C05307_gy.a((C05362_i)this.cak.mz());
        }
        if ((c05203_f = this.cak.mz()) == null) {
            return;
        }
        if (object instanceof String && object.equals("init")) {
            this.cak.defaultBox.setSize(C06599_D.a(this.cak), C06599_D.b(this.cak));
            double d = (double)c05203_f.getHeight() / ((double)c05203_f2.getWidth() / (double)c05203_f2.getHeight() / ((double)c05203_f.getWidth() / (double)c05203_f.getHeight()));
            c05203_f.setSize(c05203_f.getWidth(), (int)Math.round(d));
            return;
        }
        double d = (double)c05203_f.getWidth() / (double)c05203_f2.getWidth();
        double d2 = (double)c05203_f.getHeight() / (double)c05203_f2.getHeight();
        this.cak.defaultBox.setSize(C06599_D.a(this.cak), C06599_D.b(this.cak));
        c05203_f.setSize((int)Math.round((double)c05203_f2.getWidth() * d), (int)Math.round((double)c05203_f2.getHeight() * d2));
    }
}

