/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class C02777_aBv {
    private static final Executor crD = runnable -> {};
    private static final Executor crE = Runnable::run;

    private C02777_aBv() {
    }

    public static ExecutorService newSingleThreadExecutor(ThreadFactory threadFactory) {
        return new ThreadPoolExecutor(1, 1, 5L, TimeUnit.MINUTES, new LinkedBlockingQueue<Runnable>(), threadFactory);
    }

    public static ExecutorService newFixedThreadPool(int n, ThreadFactory threadFactory) {
        return new ThreadPoolExecutor(n, n, 5L, TimeUnit.MINUTES, new LinkedBlockingQueue<Runnable>(), threadFactory);
    }

    public static Executor bpQ() {
        return crD;
    }

    public static Executor bpR() {
        return crE;
    }
}

