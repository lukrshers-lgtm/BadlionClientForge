/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.HashMap;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C01881_LA;
import net.badlion.a.C01932_Lz;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06916_aB;
import net.badlion.clientcommon.util.C06917_aC;
import net.badlion.clientcommon.util.C06943_ac;
import net.badlion.clientcommon.util.C06947_ag;
import net.badlion.clientcommon.util.C07070_v;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01931_Ly {
    private static final Logger LOGGER = LogManager.getLogger(C01931_Ly.class);
    public static final Thread arM = new Thread("Dummy Thread");
    public static final int arN = 2 * Math.max(8, Runtime.getRuntime().availableProcessors());
    private final ExecutorService arO = Executors.newFixedThreadPool(4, new ThreadFactoryBuilder().setNameFormat("Badlion Pipeline Thread %d").build());
    private final ScheduledExecutorService arP = Executors.newScheduledThreadPool(1, new ThreadFactoryBuilder().setNameFormat("Badlion Scheduler").build());
    private final ExecutorService arQ = C01931_Ly.cV("Badlion Worker Thread %d");
    private final HashMap<String, Future> arR = new HashMap();
    private final Queue<FutureTask<?>> arS = new ConcurrentLinkedQueue();
    private final ExecutorService arT = C01931_Ly.cV("Optifine Worker Thread %d");

    public <T> C06947_ag<T> b(Callable<T> callable) {
        C06947_ag<T> c06947_ag = new C06947_ag<T>(callable);
        this.arQ.submit(c06947_ag);
        return c06947_ag;
    }

    public C06947_ag<Void> l(Runnable runnable) {
        C06947_ag<Void> c06947_ag = new C06947_ag<Void>(Executors.callable(runnable, null));
        this.arQ.submit(c06947_ag);
        return c06947_ag;
    }

    public Future<?> a(Runnable runnable, boolean bl) {
        return this.arO.submit(runnable);
    }

    public Future<?> a(Runnable runnable, long l) {
        N02739_a<Object> n02739_a = new N02739_a<Object>(Executors.callable(runnable), this.arQ);
        this.arP.schedule(n02739_a, l, TimeUnit.MILLISECONDS);
        return n02739_a;
    }

    public C06947_ag<?> b(Runnable runnable, long l) {
        C06947_ag<Object> c06947_ag = new C06947_ag<Object>(Executors.callable(runnable));
        this.arP.schedule(new C01932_Lz(this, c06947_ag), l, TimeUnit.MILLISECONDS);
        return c06947_ag;
    }

    public C06947_ag<?> a(Runnable runnable, long l, TimeUnit timeUnit) {
        C06947_ag<Object> c06947_ag = new C06947_ag<Object>(Executors.callable(runnable));
        this.arP.schedule(runnable, l, timeUnit);
        return c06947_ag;
    }

    public <V> C06947_ag<V> a(Callable<V> callable, String string) {
        C06947_ag<V> c06947_ag = new C06947_ag<V>(callable);
        this.arQ.submit(c06947_ag);
        this.arR.put(string, c06947_ag);
        return c06947_ag;
    }

    public C06947_ag<?> a(Runnable runnable, String string) {
        return this.a(Executors.callable(runnable), string);
    }

    public <V> C06947_ag<V> cT(String string) {
        return (C06947_ag)this.arR.get(string);
    }

    public <V> void a(String string, C06916_aB<V> c06916_aB) {
        Objects.requireNonNull(this.cT(string), string).a(c06916_aB);
    }

    public void Ma() {
        this.arR.clear();
    }

    public void h(String string, boolean bl) {
        try {
            Future future = this.arR.get(string);
            if (future == null) {
                LOGGER.info("Not waiting for task {} as it does not exist", (Object)string);
                return;
            }
            long l = System.nanoTime();
            if (bl && !C05125_db.minecraft.isMainThread()) {
                if (LOGGER.isDebugEnabled()) {
                    LOGGER.debug("Attempt to heartbeat on non-main thread", (Throwable)new Exception("Stack trace"));
                }
                bl = false;
            }
            if (bl) {
                while (!future.isDone()) {
                    int n = this.Mb();
                    if (n > 0) {
                        LOGGER.debug("Ran {} tasks while waiting for {}", (Object)n, (Object)string);
                    }
                    try {
                        Thread.sleep(2L);
                    }
                    catch (InterruptedException interruptedException) {}
                }
            } else {
                future.get();
            }
            LOGGER.debug("$$$ Waited " + (float)(System.nanoTime() - l) / 1000000.0f + "ms for task " + string);
        }
        catch (Exception exception) {
            LOGGER.error("$$$ Failed to complete task " + string);
            LOGGER.catching((Throwable)exception);
        }
    }

    public void cU(String string) {
        this.h(string, false);
    }

    public Future<?> m(Runnable runnable) {
        return this.c(Executors.callable(runnable));
    }

    public <T> Future<T> c(Callable<T> callable) {
        if (C05125_db.minecraft.isMainThread()) {
            try {
                T t = callable.call();
                return Futures.immediateFuture(t);
            }
            catch (Throwable throwable) {
                LOGGER.error("Error executing task on main thread", throwable);
                return Futures.immediateFailedFuture((Throwable)throwable);
            }
        }
        C06947_ag<T> c06947_ag = new C06947_ag<T>(callable);
        this.arS.add(c06947_ag);
        return c06947_ag;
    }

    public void a(FutureTask<?> futureTask) {
        this.arS.add(futureTask);
    }

    public int Mb() {
        FutureTask<?> futureTask;
        C07070_v.a(C07070_v.N08670_b.cDq);
        Queue<FutureTask<?>> queue = this.arS;
        int n = 0;
        while ((futureTask = queue.poll()) != null) {
            C01931_Ly.b(futureTask);
            ++n;
        }
        return n;
    }

    public void shutdown() {
        this.arO.shutdown();
        this.arQ.shutdown();
        this.arP.shutdown();
        this.arT.shutdown();
    }

    public static void b(FutureTask<?> futureTask) {
        try {
            futureTask.run();
            futureTask.get();
        }
        catch (Exception exception) {
            LOGGER.error("Error executing task", (Throwable)exception);
        }
    }

    public static void n(Runnable runnable) {
        if (runnable != null) {
            try {
                runnable.run();
            }
            catch (Exception exception) {
                LOGGER.error("Error executing runnable", (Throwable)exception);
            }
        }
    }

    public static <T> void a(C06943_ac<T> c06943_ac, T t) {
        if (c06943_ac != null) {
            try {
                c06943_ac.accept(t);
            }
            catch (Exception exception) {
                LOGGER.error("Error executing consumer", (Throwable)exception);
            }
        }
    }

    public Executor Mc() {
        return this.arT;
    }

    private static ExecutorService cV(String string) {
        ExecutorService executorService = Executors.newFixedThreadPool(arN, new ThreadFactoryBuilder().setNameFormat(string).build());
        ((ThreadPoolExecutor)executorService).prestartAllCoreThreads();
        return executorService;
    }

    private static final class N02739_a<V>
    extends FutureTask<V> {
        private final Callable<V> arW;
        private final Executor Qz;

        N02739_a(Callable<V> callable, Executor executor) {
            super(C06917_aC.bBy());
            this.arW = callable;
            this.Qz = executor;
        }

        @Override
        public void run() {
            this.Qz.execute(new C01881_LA(this));
        }

        static /* synthetic */ Callable a(N02739_a n02739_a) {
            return n02739_a.arW;
        }

        static /* synthetic */ void a(N02739_a n02739_a, Object object) {
            n02739_a.set(object);
        }

        static /* synthetic */ void a(N02739_a n02739_a, Throwable throwable) {
            n02739_a.setException(throwable);
        }
    }

    public static enum N02740_b {
        SKIN_IMAGE,
        SKIN_CACHE,
        HTTP_SENDER,
        HTTP_RECEIVER,
        FILE_DOWNLOAD;

    }
}

