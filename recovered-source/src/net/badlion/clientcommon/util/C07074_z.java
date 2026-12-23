/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import java.lang.management.ManagementFactory;
import java.lang.management.MonitorInfo;
import java.lang.management.ThreadInfo;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C07074_z
extends Thread {
    private static final Logger LOGGER = LogManager.getLogger(C07074_z.class);
    private static C07074_z cDv;
    private static final long cDw;
    private static final long cDx;
    private final long cDy;
    private long cDz = 0L;
    private volatile long lastTick;
    private volatile boolean cDA;

    private C07074_z(long l) {
        super("Badlion Watchdog Thread");
        this.cDy = l;
    }

    public static void doStart() {
        if (cDv == null) {
            cDv = new C07074_z(Thread.currentThread().getId());
            if (C05125_db.getInstance().getWrapper().getBlcVersion().contains("TEST") || C05125_db.getInstance().getWrapper().getBlcVersion().contains("CUSTOM")) {
                cDv.start();
            }
        }
    }

    public static void tick() {
        if (cDv != null) {
            C07074_z.cDv.lastTick = System.currentTimeMillis();
        }
    }

    public static void doStop() {
        if (cDv != null) {
            C07074_z.cDv.cDA = true;
        }
    }

    @Override
    public void run() {
        while (!this.cDA) {
            long l = System.currentTimeMillis();
            if (this.lastTick != 0L && l > this.lastTick + cDw && l - this.cDz > cDx) {
                int n;
                int n2;
                Object[] objectArray;
                this.cDz = System.currentTimeMillis();
                LOGGER.error("A lag spike on the main thread has been detected!");
                LOGGER.error("Details of the hang are below");
                LOGGER.error("Current Thread State:");
                ThreadInfo threadInfo = ManagementFactory.getThreadMXBean().getThreadInfo(this.cDy, Integer.MAX_VALUE);
                ThreadInfo threadInfo2 = null;
                Thread thread = null;
                if (C05125_db.getInstance().fr().is1_17AndUp() && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getMultiCoreOptimization().getValue().booleanValue()) {
                    objectArray = Thread.currentThread().getThreadGroup();
                    n2 = objectArray.activeCount();
                    Thread[] threadArray = new Thread[n2];
                    int n3 = objectArray.enumerate(threadArray);
                    for (n = 0; n < n3; ++n) {
                        Thread thread2 = threadArray[n];
                        if (!thread2.getName().equals("RenderThread Logic")) continue;
                        thread = thread2;
                        break;
                    }
                    if (thread != null) {
                        threadInfo2 = ManagementFactory.getThreadMXBean().getThreadInfo(thread.getId());
                    }
                }
                LOGGER.error("------------------------------");
                LOGGER.error("Current Thread: {}", (Object)threadInfo.getThreadName());
                LOGGER.error("\tPID: {} | Suspended: {} | Native: {} | State: {}, Locked: {}", (Object)threadInfo.getThreadId(), (Object)threadInfo.isSuspended(), (Object)threadInfo.isInNative(), (Object)threadInfo.getThreadState(), (Object)threadInfo.getLockName());
                if (threadInfo.getLockedMonitors().length != 0) {
                    LOGGER.error("\tThread is waiting on monitor(s):");
                    for (MonitorInfo monitorInfo : threadInfo.getLockedMonitors()) {
                        LOGGER.error("\t\tLocked on: {}", (Object)monitorInfo.getLockedStackFrame());
                    }
                }
                LOGGER.error("\tStack:");
                objectArray = threadInfo.getStackTrace();
                n2 = 0;
                boolean bl = false;
                if (threadInfo2 != null) {
                    StackTraceElement[] stackTraceElementArray;
                    for (StackTraceElement stackTraceElement : stackTraceElementArray = threadInfo2.getStackTrace()) {
                        String string = stackTraceElement.toString();
                        if (string.contains("RenderThread.addTask")) {
                            n2 = 1;
                            continue;
                        }
                        if (!string.contains("<clinit>")) continue;
                        bl = true;
                    }
                }
                Object[] objectArray2 = objectArray;
                n = objectArray2.length;
                for (int i = 0; i < n; ++i) {
                    Object object = objectArray2[i];
                    LOGGER.error("\t\t{}", object);
                }
                LOGGER.error("------------------------------");
                if (n2 != 0 && bl) {
                    LOGGER.error("OpenGL in static context resulting a class loading lock.");
                }
                LOGGER.error("------------------------------");
            }
            try {
                Thread.sleep(1L);
            }
            catch (InterruptedException interruptedException) {
                this.interrupt();
            }
        }
    }

    static {
        cDw = Long.getLong("BADLION_WATCHDOG_TIMEOUT_PERIOD", 500L);
        cDx = Long.getLong("BADLION_WATCHDOG_PRINT_TIME_PERIOD", 3000L);
    }
}

