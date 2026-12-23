/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C05203_f;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05362_i;
import net.badlion.clientcommon.mods.render.C06621_Z;
import net.badlion.clientcommon.util.C07049_cx;

class C06649_aa
implements C07049_cx<Object> {
    final /* synthetic */ C06621_Z cbb;

    C06649_aa(C06621_Z c06621_Z) {
        this.cbb = c06621_Z;
    }

    @Override
    public void update(Object object) {
        C06621_Z.a(this.cbb);
        if (!(!(this.cbb.mz() instanceof C05362_i) || object instanceof String && object.equals("init"))) {
            C05307_gy.a((C05362_i)this.cbb.mz());
        }
        C05203_f c05203_f = this.cbb.aDT();
        C05203_f c05203_f2 = this.cbb.mz();
        if (c05203_f2 == null) {
            return;
        }
        if (object instanceof String && object.equals("init")) {
            C06621_Z.b(this.cbb);
            if (c05203_f2 instanceof C05362_i) {
                C06621_Z.a(this.cbb, true);
                return;
            }
            C06621_Z.c(this.cbb);
        } else {
            double d = (double)c05203_f2.getWidth() / (double)c05203_f.getWidth();
            double d2 = (double)c05203_f2.getHeight() / (double)c05203_f.getHeight();
            C06621_Z.b(this.cbb);
            c05203_f2.setSize((int)Math.round((double)c05203_f.getWidth() * d), (int)Math.round((double)c05203_f.getHeight() * d2));
        }
    }
}

