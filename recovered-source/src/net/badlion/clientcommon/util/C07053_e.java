/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.C06967_b;
import net.badlion.clientcommon.util.C07049_cx;

class C07053_e
implements Runnable {
    final /* synthetic */ C07049_cx Cd;
    final /* synthetic */ C06967_b cCl;

    C07053_e(C06967_b c06967_b, C07049_cx c07049_cx) {
        this.cCl = c06967_b;
        this.Cd = c07049_cx;
    }

    @Override
    public void run() {
        this.cCl.S(this.Cd);
    }
}

