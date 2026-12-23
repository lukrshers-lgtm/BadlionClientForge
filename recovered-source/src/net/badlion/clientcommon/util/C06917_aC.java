/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.clientcommon.util.C06916_aB;
import net.badlion.clientcommon.util.C06918_aD;
import net.badlion.clientcommon.util.C06919_aE;
import net.badlion.clientcommon.util.C06947_ag;

public final class C06917_aC {
    private static final Callable<?> cFH = new C06918_aD();

    private C06917_aC() {
    }

    public static <V> C06916_aB<V> V(Runnable runnable) {
        return new C06919_aE(runnable);
    }

    public static C06947_ag<?> a(C06947_ag<?> ... c06947_agArray) {
        C06947_ag c06947_ag = new C06947_ag();
        N08484_a n08484_a = new N08484_a(c06947_ag, c06947_agArray.length);
        for (C06947_ag<?> c06947_ag2 : c06947_agArray) {
            c06947_ag2.a(n08484_a);
        }
        return c06947_ag;
    }

    public static C06947_ag<?> w(Collection<? extends C06947_ag<?>> collection) {
        C06947_ag c06947_ag = new C06947_ag();
        N08484_a n08484_a = new N08484_a(c06947_ag, collection.size());
        for (C06947_ag<?> c06947_ag2 : collection) {
            c06947_ag2.a(n08484_a);
        }
        return c06947_ag;
    }

    public static C06947_ag<?> b(C06947_ag<?> ... c06947_agArray) {
        C06947_ag c06947_ag = new C06947_ag();
        N08485_b n08485_b = new N08485_b(c06947_ag, null);
        for (C06947_ag<?> c06947_ag2 : c06947_agArray) {
            c06947_ag2.a(n08485_b);
        }
        return c06947_ag;
    }

    public static C06947_ag<?> x(Collection<? extends C06947_ag<?>> collection) {
        C06947_ag c06947_ag = new C06947_ag();
        N08485_b n08485_b = new N08485_b(c06947_ag, null);
        for (C06947_ag<?> c06947_ag2 : collection) {
            c06947_ag2.a(n08485_b);
        }
        return c06947_ag;
    }

    public static <V> Callable<V> bBy() {
        return cFH;
    }

    private static final class N08485_b
    implements C06916_aB<Object> {
        private final AtomicBoolean cFM = new AtomicBoolean();
        private final C06947_ag<?> cFK;

        private N08485_b(C06947_ag<?> c06947_ag) {
            this.cFK = c06947_ag;
        }

        @Override
        public void a(Object object, Throwable throwable) {
            if (this.cFM.compareAndSet(false, true)) {
                C06947_ag<?> c06947_ag = this.cFK;
                if (throwable != null) {
                    c06947_ag.setException(throwable);
                } else {
                    c06947_ag.set(null);
                }
            }
        }

        /* synthetic */ N08485_b(C06947_ag c06947_ag, C06918_aD c06918_aD) {
            this(c06947_ag);
        }
    }

    private static final class N08484_a
    implements C06916_aB<Object> {
        private final AtomicBoolean cFJ = new AtomicBoolean();
        private final C06947_ag<?> cFK;
        private final AtomicInteger cFL;

        N08484_a(C06947_ag<?> c06947_ag, int n) {
            this.cFK = c06947_ag;
            this.cFL = new AtomicInteger(n);
        }

        @Override
        public void a(Object object, Throwable throwable) {
            if (throwable != null) {
                if (this.cFJ.compareAndSet(false, true)) {
                    this.cFL.set(0);
                    this.cFK.setException(throwable);
                }
            } else if (this.cFL.decrementAndGet() == 0) {
                this.cFK.set(null);
            }
        }
    }
}

