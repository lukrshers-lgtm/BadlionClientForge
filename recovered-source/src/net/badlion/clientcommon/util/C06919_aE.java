/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.C06916_aB;

final class C06919_aE
implements C06916_aB<V> {
    final /* synthetic */ Runnable cFI;

    C06919_aE(Runnable runnable) {
        this.cFI = runnable;
    }

    @Override
    public void a(V v, Throwable throwable) {
        this.cFI.run();
    }
}

