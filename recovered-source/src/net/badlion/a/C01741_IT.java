/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ThreadFactory;
import net.badlion.a.C01740_IS;

class C01741_IT
implements ThreadFactory {
    final /* synthetic */ C01740_IS ame;

    C01741_IT(C01740_IS c01740_IS) {
        this.ame = c01740_IS;
    }

    @Override
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, "Style Saving Thread");
    }
}

