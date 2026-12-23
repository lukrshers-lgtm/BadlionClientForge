/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04598_ase;
import net.badlion.a.C05203_f;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05362_i;
import net.badlion.clientcommon.util.C07049_cx;

class C04599_asf
implements C07049_cx<Object> {
    final /* synthetic */ C04598_ase bWb;

    C04599_asf(C04598_ase c04598_ase) {
        this.bWb = c04598_ase;
    }

    @Override
    public void update(Object object) {
        boolean bl;
        C05203_f c05203_f;
        C05203_f c05203_f2 = this.bWb.aDT();
        if (this.bWb.mz() instanceof C05362_i) {
            C05307_gy.a((C05362_i)this.bWb.mz());
        }
        if ((c05203_f = this.bWb.mz()) == null) {
            return;
        }
        boolean bl2 = bl = object instanceof String && object.equals("init");
        if (bl) {
            C04598_ase.c(this.bWb).setSize(C04598_ase.a(this.bWb), C04598_ase.b(this.bWb));
            double d = (double)c05203_f.getWidth() * ((double)c05203_f2.getWidth() / (double)c05203_f2.getHeight() / ((double)c05203_f.getWidth() / (double)c05203_f.getHeight()));
            c05203_f.setSize((int)Math.round(d), c05203_f.getHeight());
            return;
        }
        double d = (double)c05203_f.getWidth() / (double)c05203_f2.getWidth();
        double d2 = (double)c05203_f.getHeight() / (double)c05203_f2.getHeight();
        C04598_ase.d(this.bWb).setSize(C04598_ase.a(this.bWb), C04598_ase.b(this.bWb));
        c05203_f.setSize((int)Math.round((double)c05203_f2.getWidth() * d), (int)Math.round((double)c05203_f2.getHeight() * d2));
    }
}

