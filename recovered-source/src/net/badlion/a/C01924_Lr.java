/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import net.badlion.a.C01925_Ls;

public class C01924_Lr {
    private static final Map<String, N02731_a> arB = new HashMap<String, N02731_a>();

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void cP(String string) {
        N02731_a n02731_a;
        Map<String, N02731_a> map = arB;
        synchronized (map) {
            n02731_a = arB.get(string);
            if (n02731_a == null) {
                n02731_a = new N02731_a(new ReentrantLock(true), null);
                arB.put(string, n02731_a);
            }
            n02731_a.arD.add(Thread.currentThread());
        }
        n02731_a.arC.lock();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void cQ(String string) {
        N02731_a n02731_a;
        Map<String, N02731_a> map = arB;
        synchronized (map) {
            n02731_a = arB.get(string);
            if (n02731_a == null) {
                return;
            }
            n02731_a.arD.remove(Thread.currentThread());
            if (n02731_a.arD.isEmpty()) {
                arB.remove(string);
            }
        }
        n02731_a.arC.unlock();
    }

    public static AutoCloseable cR(String string) {
        C01924_Lr.cP(string);
        return () -> C01924_Lr.cQ(string);
    }

    private static class N02731_a {
        private final ReentrantLock arC;
        private final List<Thread> arD;

        private N02731_a(ReentrantLock reentrantLock) {
            this.arC = reentrantLock;
            this.arD = new ArrayList<Thread>(1);
        }

        /* synthetic */ N02731_a(ReentrantLock reentrantLock, C01925_Ls c01925_Ls) {
            this(reentrantLock);
        }
    }
}

