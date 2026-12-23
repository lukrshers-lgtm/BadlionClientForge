/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.C06967_b;
import net.badlion.clientcommon.util.C07049_cx;

class C07052_d
implements Runnable {
    final /* synthetic */ String RU;
    final /* synthetic */ String cCm;
    final /* synthetic */ C07049_cx Cd;
    final /* synthetic */ C06967_b cCl;

    C07052_d(C06967_b c06967_b, String string, String string2, C07049_cx c07049_cx) {
        this.cCl = c06967_b;
        this.RU = string;
        this.cCm = string2;
        this.Cd = c07049_cx;
    }

    @Override
    public void run() {
        this.cCl.a(this.RU, this.cCm, this.Cd);
    }
}

