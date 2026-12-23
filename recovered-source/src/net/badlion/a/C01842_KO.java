/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ThreadFactory;
import net.badlion.a.C01841_KN;

class C01842_KO
implements ThreadFactory {
    final /* synthetic */ C01841_KN aqz;

    C01842_KO(C01841_KN c01841_KN) {
        this.aqz = c01841_KN;
    }

    @Override
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, "Custom-Font-Loader-Thread");
    }
}

