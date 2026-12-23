/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01476_DT;
import net.badlion.a.C03022_aGb;
import net.badlion.a.C05401_im;

class C01478_DV
implements C01343_At.N02094_a {
    final /* synthetic */ C05401_im adl;
    final /* synthetic */ C03022_aGb adm;
    final /* synthetic */ C01476_DT adk;

    C01478_DV(C01476_DT c01476_DT, C05401_im c05401_im, C03022_aGb c03022_aGb) {
        this.adk = c01476_DT;
        this.adl = c05401_im;
        this.adm = c03022_aGb;
    }

    @Override
    public void onClick() {
        this.adl.b(this.adm);
    }
}

