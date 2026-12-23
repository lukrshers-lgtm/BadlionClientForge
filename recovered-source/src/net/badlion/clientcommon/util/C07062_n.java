/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import com.sun.management.ThreadMXBean;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.util.List;

public final class C07062_n
implements Runnable {
    private static final long cCW = 2000L;
    private long cCX;
    private long cCY = -1L;
    private Thread cCZ;
    private final long cDa;
    private final MemoryMXBean cDb;
    private final ThreadMXBean cDc;
    private final List<GarbageCollectorMXBean> cDd;

    private C07062_n(long l) {
        this.cDa = l;
        this.cDb = ManagementFactory.getMemoryMXBean();
        this.cDc = (ThreadMXBean)ManagementFactory.getThreadMXBean();
        this.cDd = ManagementFactory.getGarbageCollectorMXBeans();
    }

    @Override
    public void run() {
        long l = 0L;
        long l2 = -1L;
        long l3 = -1L;
        long l4 = -1L;
        try {
            while (true) {
                long l5 = System.currentTimeMillis();
                double d2 = 1000.0 / (double)(l5 - l);
                long l6 = this.bAn();
                long l7 = this.bAo();
                long l8 = l6 - l2;
                long l9 = this.bAp();
                long l10 = l9 - l4;
                if (l != 0L) {
                    if (l7 == l3 && l8 >= 0L) {
                        this.cCX = Math.round((double)l8 * d2);
                    } else if ((l9 | l4 | l10) >= 0L) {
                        this.cCX = Math.round((double)l10 * d2);
                    }
                }
                Thread.sleep(this.cDa);
                l = l5;
                l2 = l6;
                l3 = l7;
                l4 = l9;
            }
        }
        catch (InterruptedException interruptedException) {
            return;
        }
    }

    public long bAk() {
        return this.cCX;
    }

    public Thread bAl() {
        long l = this.cCY;
        if (l == -1L) {
            return null;
        }
        Thread thread = this.cCZ;
        if (thread == null) {
            if (l == -2L) {
                return null;
            }
            for (Thread thread2 : Thread.getAllStackTraces().keySet()) {
                if (l != thread2.getId()) continue;
                thread = thread2;
                break;
            }
            if (thread == null) {
                this.cCY = -2L;
            }
            this.cCZ = thread;
        }
        return thread;
    }

    public static C07062_n aE(long l) {
        return new C07062_n(l);
    }

    public static C07062_n bAm() {
        return C07062_n.aE(2000L);
    }

    private long bAn() {
        return this.cDb.getHeapMemoryUsage().getUsed();
    }

    private long bAo() {
        long l = 0L;
        List<GarbageCollectorMXBean> list = this.cDd;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            l += list.get(i).getCollectionCount();
        }
        return l;
    }

    private long bAp() {
        ThreadMXBean threadMXBean = this.cDc;
        long[] lArray = threadMXBean.getAllThreadIds();
        long[] lArray2 = threadMXBean.getThreadAllocatedBytes(lArray);
        long l = 0L;
        long l2 = Long.MIN_VALUE;
        long l3 = 0L;
        int n = lArray2.length;
        for (int i = 0; i < n; ++i) {
            long l4 = lArray2[i];
            l += l4;
            if (l4 <= l2) continue;
            l2 = l4;
            l3 = lArray[i];
        }
        if (this.cCY != l3) {
            this.cCY = l3;
            this.cCZ = null;
        }
        return l;
    }
}

