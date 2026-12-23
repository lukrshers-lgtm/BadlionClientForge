/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05828_qp;
import net.badlion.clientcommon.util.C07049_cx;

class C05829_qq
implements C01343_At.N02094_a {
    final /* synthetic */ C07049_cx Ls;
    final /* synthetic */ C05828_qp Lt;

    C05829_qq(C05828_qp c05828_qp, C07049_cx c07049_cx) {
        this.Lt = c05828_qp;
        this.Ls = c07049_cx;
    }

    @Override
    public void onClick() {
        if (this.Ls != null) {
            this.Ls.update(C05828_qp.a(this.Lt));
        }
        this.Lt.close(true);
    }
}

