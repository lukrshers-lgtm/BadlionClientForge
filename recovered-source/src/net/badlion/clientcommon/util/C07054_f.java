/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.C06967_b;

class C07054_f
implements Runnable {
    final /* synthetic */ C06967_b cCl;

    C07054_f(C06967_b c06967_b) {
        this.cCl = c06967_b;
    }

    @Override
    public void run() {
        this.cCl.cancelLoginMicrosoftProfile();
    }
}

