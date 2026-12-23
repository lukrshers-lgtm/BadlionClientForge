/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.redirect;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

public class C06842_c<T>
implements Runnable {
    T cpU;
    public volatile boolean bBC = false;
    Callable<T> task;

    public C06842_c(Callable<T> callable) {
        this.task = callable;
    }

    public C06842_c(Runnable runnable, T t) {
        this.task = Executors.callable(runnable, t);
        this.cpU = t;
    }

    @Override
    public void run() {
        try {
            this.cpU = this.task.call();
            this.bBC = true;
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    public boolean isDone() {
        return this.bBC;
    }

    public T get() {
        return this.cpU;
    }
}

