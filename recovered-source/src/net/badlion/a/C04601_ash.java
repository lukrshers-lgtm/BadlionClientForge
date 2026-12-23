/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04600_asg;
import net.badlion.a.C05203_f;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05362_i;
import net.badlion.clientcommon.util.C07049_cx;

class C04601_ash
implements C07049_cx<Object> {
    final /* synthetic */ C04600_asg bWe;

    C04601_ash(C04600_asg c04600_asg) {
        this.bWe = c04600_asg;
    }

    @Override
    public void update(Object object) {
        C05203_f c05203_f;
        C05203_f c05203_f2 = this.bWe.aDT();
        if (this.bWe.mz() instanceof C05362_i) {
            C05307_gy.a((C05362_i)this.bWe.mz());
        }
        if ((c05203_f = this.bWe.mz()) == null) {
            return;
        }
        if (object instanceof String && object.equals("init")) {
            C04600_asg.a(this.bWe);
            double d = (double)c05203_f.getWidth() * ((double)c05203_f2.getWidth() / (double)c05203_f2.getHeight() / ((double)c05203_f.getWidth() / (double)c05203_f.getHeight()));
            c05203_f.setSize((int)Math.round(d), c05203_f.getHeight());
            return;
        }
        double d = (double)c05203_f.getWidth() / (double)c05203_f2.getWidth();
        double d2 = (double)c05203_f.getHeight() / (double)c05203_f2.getHeight();
        C04600_asg.a(this.bWe);
        c05203_f.setSize((int)Math.round((double)c05203_f2.getWidth() * d), (int)Math.round((double)c05203_f2.getHeight() * d2));
    }
}

