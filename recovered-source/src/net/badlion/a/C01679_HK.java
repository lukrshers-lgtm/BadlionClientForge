/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01678_HJ;

class C01679_HK
implements C01343_At.N02094_a {
    final /* synthetic */ C01343_At.N02094_a ajO;
    final /* synthetic */ C01678_HJ ajP;

    C01679_HK(C01678_HJ c01678_HJ, C01343_At.N02094_a n02094_a) {
        this.ajP = c01678_HJ;
        this.ajO = n02094_a;
    }

    @Override
    public void onClick() {
        if (this.ajO != null) {
            C01678_HJ.a(this.ajP).onClick();
            this.ajO.onClick();
        }
    }
}

