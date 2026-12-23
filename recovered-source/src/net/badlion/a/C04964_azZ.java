/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C02704_aAb;
import net.badlion.a.C02708_aAf;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class C04964_azZ {
    private static final Logger LOGGER = LogManager.getLogger(C04964_azZ.class);
    private final ScheduledExecutorService cpF;
    private final C02708_aAf cpG;
    private final C02704_aAb cpH;
    private boolean menuOpened = false;
    private final List<Integer> cpI = new ArrayList<Integer>();
    private final List<Integer> cpJ = new ArrayList<Integer>();
    private volatile ScheduledFuture<?> cpK;

    public C04964_azZ() {
        this.cpF = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryBuilder().setNameFormat("badlion-trace-profiler").build());
        this.cpG = new C02708_aAf();
        this.cpH = new C02704_aAb();
    }

    private void a(Collection<Thread> collection, long l) {
        C05125_db.jp.m(this::boK);
        for (Thread thread : collection) {
            String string = thread.getName();
            StackTraceElement[] stackTraceElementArray = thread.getStackTrace();
            this.cpG.lp(string).a(stackTraceElementArray, l);
        }
    }

    public void boK() {
        this.menuOpened |= C05125_db.minecraft.UT() != null;
        int n = C05125_db.minecraft.kA() == null ? 0 : C05125_db.minecraft.kA().getEntities().size();
        this.cpI.add(n);
        this.cpJ.add(C05125_db.minecraft.VV());
    }

    public int boL() {
        int n = 0;
        for (int n2 : this.cpI) {
            n += n2;
        }
        return this.cpI.isEmpty() ? 0 : n / this.cpI.size();
    }

    public int boM() {
        int n = 0;
        for (int n2 : this.cpJ) {
            n += n2;
        }
        return this.cpI.isEmpty() ? 0 : n / this.cpJ.size();
    }

    public CompletableFuture<Boolean> a(long l, TimeUnit timeUnit) {
        return this.a(l, -1L, timeUnit);
    }

    public CompletableFuture<Boolean> a(long l, long l2, TimeUnit timeUnit) {
        return this.a(l, l2, timeUnit, Collections.singletonList(C05125_db.jk));
    }

    public CompletableFuture<Boolean> a(long l, long l2, TimeUnit timeUnit, Collection<Thread> collection) {
        if (this.cpK != null) {
            LOGGER.warn("Tried to start profiler while running!");
            return CompletableFuture.completedFuture(false);
        }
        this.cpG.reset();
        this.menuOpened = false;
        this.cpI.clear();
        this.cpJ.clear();
        this.cpK = this.cpF.scheduleAtFixedRate(() -> this.a(collection, l), 0L, l, timeUnit);
        CompletableFuture<Boolean> completableFuture = new CompletableFuture<Boolean>();
        if (l2 > 0L) {
            this.cpF.schedule(() -> {
                this.stop();
                completableFuture.complete(true);
            }, l2, timeUnit);
        }
        LOGGER.info(String.format("Started trace profiler - interval: %d duration: %d unit: %s", new Object[]{l, l2, timeUnit}));
        return completableFuture;
    }

    public void stop() {
        if (this.cpK == null) {
            LOGGER.warn("Tried to stop profiler while not running!");
            return;
        }
        this.cpK.cancel(false);
        this.cpK = null;
        LOGGER.info("Stopped trace profiler");
        this.cpH.a(this.cpG);
    }

    public C02708_aAf boN() {
        return this.cpG;
    }

    public boolean boO() {
        return this.menuOpened;
    }
}

