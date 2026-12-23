/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import net.badlion.a.C03794_adV;

public class C03793_adU {
    public static final int aXe = 512;
    public static volatile int aXf = 1;
    public static final int aXg = 4;
    public static final int aXh = 31 - Integer.numberOfLeadingZeros(4);
    public static final int aXi = 8;
    public static final int aXj = 3;
    public static final ExecutorService aXk = Executors.newSingleThreadExecutor(runnable -> new Thread(runnable, "Distant Horizons Work Queuing Thread"));
    public static volatile int aXl = Math.max(1, aXf / 2);
    public static volatile Semaphore aXm = new Semaphore(aXl);
    public static volatile ExecutorService aXn = Executors.newFixedThreadPool(aXl, runnable -> new Thread(runnable, "Distant Horizons Chunk Loading Thread"));
    public static volatile int aXo = aXf;
    public static volatile Semaphore aXp = new Semaphore(Math.min(aXo, Math.max(1, (int)(Runtime.getRuntime().maxMemory() / 500000000L))));
    public static volatile Semaphore aXq = new Semaphore(Math.max(1, (int)(Runtime.getRuntime().maxMemory() / 2000000000L)));
    public static volatile Semaphore aXr = new Semaphore(Math.max(1, (int)(Runtime.getRuntime().maxMemory() / 500000000L)));
    public static volatile ExecutorService aXs = Executors.newFixedThreadPool(aXo, runnable -> new Thread(runnable, "Distant Horizons Chunk Generation Thread"));
    public static volatile ExecutorService aXt = Executors.newFixedThreadPool(aXo, runnable -> new Thread(runnable, "Distant Horizons MC Thread"));
    private static final int aXu = 128;
    public static final int aXv = 63;

    public static void a(C03794_adV.N04896_a n04896_a) {
        aXl = aXf = n04896_a.getConcurrency();
        aXm = new Semaphore(aXl);
        aXn = Executors.newFixedThreadPool(aXl, runnable -> new Thread(runnable, "Distant Horizons Chunk Loading Thread"));
        aXo = Math.max(1, aXf / 2);
        aXp = new Semaphore(Math.min(aXo, Math.max(1, (int)(Runtime.getRuntime().maxMemory() / 250000000L))));
        aXq = new Semaphore(Math.max(1, (int)(Runtime.getRuntime().maxMemory() / 500000000L)));
        aXr = new Semaphore(Math.max(1, (int)(Runtime.getRuntime().maxMemory() / 250000000L)));
        aXs = Executors.newFixedThreadPool(aXo, runnable -> new Thread(runnable, "Distant Horizons Chunk Generation Thread"));
        aXt = Executors.newFixedThreadPool(aXo, runnable -> new Thread(runnable, "Distant Horizons MC Thread"));
    }
}

