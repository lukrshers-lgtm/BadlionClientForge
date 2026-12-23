/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.clientcommon.util;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import net.badlion.clientcommon.util.C06916_aB;
import net.badlion.clientcommon.util.C06917_aC;
import net.badlion.clientcommon.util.C06943_ac;
import net.badlion.clientcommon.util.C06948_ah;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C06947_ag<V>
extends FutureTask<V> {
    private static final Logger LOGGER = LogManager.getLogger(C06947_ag.class);
    private final List<C06916_aB<V>> cEG = new ArrayList<C06916_aB<V>>();
    private volatile V value;
    private volatile Throwable cEH;

    public C06947_ag(@NotNull Callable<V> callable) {
        super(callable);
    }

    public C06947_ag(@NotNull Runnable runnable, @Nullable V v) {
        super(runnable, v);
    }

    public C06947_ag() {
        super(C06917_aC.bBy());
    }

    @Override
    public final void set(V v) {
        this.value = v;
        super.set(v);
    }

    @Override
    public final void setException(Throwable throwable) {
        this.cEH = throwable;
        super.setException(throwable);
    }

    @Override
    protected void done() {
        super.done();
        this.bBe();
    }

    public final V getNow(V v) {
        return this.cEH != null ? v : this.value;
    }

    public final C06947_ag<Void> U(Runnable runnable) {
        C06947_ag<Void> c06947_ag = new C06947_ag<Void>();
        this.a(new N08520_c(c06947_ag, runnable));
        return c06947_ag;
    }

    public final C06947_ag<Void> f(C06943_ac<V> c06943_ac) {
        C06947_ag<Void> c06947_ag = new C06947_ag<Void>();
        this.a(new N08518_a(c06947_ag, c06943_ac, null));
        return c06947_ag;
    }

    public final <U> C06947_ag<U> b(Function<? super V, ? extends U> function) {
        C06947_ag<V> c06947_ag = new C06947_ag<V>();
        this.a(new N08519_b<V, U>(c06947_ag, function));
        return c06947_ag;
    }

    public final C06947_ag<V> c(Function<Throwable, ? extends V> function) {
        C06947_ag<V> c06947_ag = new C06947_ag<V>();
        this.a(new N08521_d<V>(c06947_ag, function));
        return c06947_ag;
    }

    public final synchronized C06947_ag<V> a(C06916_aB<V> c06916_aB) {
        if (this.isDone()) {
            this.b(c06916_aB);
        } else {
            this.cEG.add(c06916_aB);
        }
        return this;
    }

    private synchronized void bBe() {
        List<C06916_aB<V>> list = this.cEG;
        if (!list.isEmpty()) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                this.b(list.get(i));
            }
            list.clear();
        }
    }

    private void b(C06916_aB<V> c06916_aB) {
        try {
            c06916_aB.a(this.value, this.cEH);
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to fire listener {}", c06916_aB, (Object)throwable);
        }
    }

    public static <V> C06947_ag<V> N(V v) {
        C06947_ag<V> c06947_ag = new C06947_ag<V>();
        c06947_ag.set(v);
        return c06947_ag;
    }

    public static <V> C06947_ag<V> a(Throwable throwable) {
        C06947_ag<V> c06947_ag = new C06947_ag<V>();
        c06947_ag.setException(throwable);
        return c06947_ag;
    }

    private static final class N08519_b<V, U>
    implements C06916_aB<V> {
        private final C06947_ag<U> cEI;
        private final Function<? super V, ? extends U> cEJ;

        N08519_b(C06947_ag<U> c06947_ag, Function<? super V, ? extends U> function) {
            this.cEI = c06947_ag;
            this.cEJ = function;
        }

        @Override
        public void a(V v, Throwable throwable) {
            C06947_ag<U> c06947_ag = this.cEI;
            if (throwable == null) {
                try {
                    c06947_ag.set(this.cEJ.apply(v));
                    return;
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                }
            }
            c06947_ag.setException(throwable);
        }
    }

    private static final class N08518_a<V>
    implements C06916_aB<V> {
        private final C06947_ag<Void> cEI;
        private final C06943_ac<V> cBJ;

        private N08518_a(C06947_ag<Void> c06947_ag, C06943_ac<V> c06943_ac) {
            this.cEI = c06947_ag;
            this.cBJ = c06943_ac;
        }

        @Override
        public void a(V v, Throwable throwable) {
            C06947_ag<Void> c06947_ag = this.cEI;
            if (throwable == null) {
                try {
                    this.cBJ.accept(v);
                    c06947_ag.set(null);
                    return;
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                }
            }
            c06947_ag.setException(throwable);
        }

        /* synthetic */ N08518_a(C06947_ag c06947_ag, C06943_ac c06943_ac, C06948_ah c06948_ah) {
            this(c06947_ag, c06943_ac);
        }
    }

    private static final class N08520_c<V>
    implements C06916_aB<V> {
        private final C06947_ag<Void> cEI;
        private final Runnable cEK;

        N08520_c(C06947_ag<Void> c06947_ag, Runnable runnable) {
            this.cEI = c06947_ag;
            this.cEK = runnable;
        }

        @Override
        public void a(V v, Throwable throwable) {
            C06947_ag<Void> c06947_ag = this.cEI;
            if (throwable == null) {
                try {
                    this.cEK.run();
                    c06947_ag.set(null);
                    return;
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                }
            }
            c06947_ag.setException(throwable);
        }
    }

    private static final class N08521_d<V>
    implements C06916_aB<V> {
        private final C06947_ag<V> cEI;
        private final Function<Throwable, ? extends V> cEL;

        N08521_d(C06947_ag<V> c06947_ag, Function<Throwable, ? extends V> function) {
            this.cEI = c06947_ag;
            this.cEL = function;
        }

        @Override
        public void a(V object, Throwable throwable) {
            C06947_ag<V> c06947_ag = this.cEI;
            if (throwable != null) {
                object = this.cEL.apply((Object)throwable);
            }
            c06947_ag.set(object);
        }
    }
}

