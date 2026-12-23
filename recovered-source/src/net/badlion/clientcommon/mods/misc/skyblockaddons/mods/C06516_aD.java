/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.C05203_f;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05362_i;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06515_aC;
import net.badlion.clientcommon.util.C07049_cx;

class C06516_aD
implements C07049_cx<Object> {
    final /* synthetic */ C06515_aC bLS;

    C06516_aD(C06515_aC c06515_aC) {
        this.bLS = c06515_aC;
    }

    @Override
    public void update(Object object) {
        C05203_f c05203_f;
        C05203_f c05203_f2 = this.bLS.aDT();
        if (this.bLS.mz() instanceof C05362_i) {
            C05307_gy.a((C05362_i)this.bLS.mz());
        }
        if ((c05203_f = this.bLS.mz()) == null) {
            return;
        }
        if (object instanceof String && object.equals("init")) {
            C06515_aC.c(this.bLS).setSize(C06515_aC.a(this.bLS), C06515_aC.b(this.bLS));
            double d = (double)c05203_f.getWidth() * ((double)c05203_f2.getWidth() / (double)c05203_f2.getHeight() / ((double)c05203_f.getWidth() / (double)c05203_f.getHeight()));
            c05203_f.setSize((int)Math.round(d), c05203_f.getHeight());
            return;
        }
        double d = (double)c05203_f.getWidth() / (double)c05203_f2.getWidth();
        double d2 = (double)c05203_f.getHeight() / (double)c05203_f2.getHeight();
        C06515_aC.d(this.bLS).setSize(C06515_aC.a(this.bLS), C06515_aC.b(this.bLS));
        c05203_f.setSize((int)Math.round((double)c05203_f2.getWidth() * d), (int)Math.round((double)c05203_f2.getHeight() * d2));
    }
}

