/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C07044_cs {
    private static int cJq = 0;
    private static final Logger LOGGER = LogManager.getLogger(C07044_cs.class);

    public static void bDl() {
        cJq = Runtime.getRuntime().availableProcessors();
        if (cJq <= 1) {
            if (C05125_db.getInstance().fK().q("ofSmoothWorld", false).booleanValue()) {
                C05125_db.jk.setPriority(10);
                C07044_cs.iE(1);
                C07044_cs.I("Server thread", 1);
            } else {
                C05125_db.jk.setPriority(5);
                C07044_cs.iE(5);
                C07044_cs.I("Server thread", 5);
            }
        } else {
            C05125_db.jk.setPriority(10);
            C07044_cs.iE(5);
            C07044_cs.I("Server thread", 5);
        }
    }

    private static void iE(int n) {
        C05125_db.getInstance().fH().LP().setPriority(n);
        C05125_db.getInstance().fH().LT().setPriority(n);
        C05125_db.getInstance().fH().LR().setPriority(n);
        C05125_db.getInstance().fH().LQ().setPriority(n);
        C05125_db.getInstance().fH().LU().setPriority(n);
        C05125_db.getInstance().fH().LS().setPriority(n);
    }

    private static void I(String string, int n) {
        try {
            ThreadGroup threadGroup = Thread.currentThread().getThreadGroup();
            if (threadGroup == null) {
                return;
            }
            int n2 = (threadGroup.activeCount() + 10) * 2;
            Thread[] threadArray = new Thread[n2];
            threadGroup.enumerate(threadArray, false);
            for (int i = 0; i < threadArray.length; ++i) {
                Thread thread = threadArray[i];
                if (thread == null || !thread.getName().startsWith(string)) continue;
                thread.setPriority(n);
            }
        }
        catch (Throwable throwable) {
            LOGGER.warn(throwable.getClass().getName() + ": " + throwable.getMessage());
        }
    }
}

