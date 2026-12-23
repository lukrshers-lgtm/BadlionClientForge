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

public class C07070_v {
    private static final Logger LOGGER = LogManager.getLogger(C07070_v.class);
    private static final Object cDn = new Object();

    public static N08669_a mj(String string) {
        return new N08669_a(string);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void a(N08669_a n08669_a) {
        if (!C05125_db.minecraft.isMainThread()) {
            Object object = cDn;
            synchronized (object) {
                if (n08669_a.cDo) {
                    return;
                }
                n08669_a.cDo = true;
            }
            LOGGER.fatal("Asynchronous {}!", (Object)n08669_a.message, (Object)new RuntimeException("Stack trace"));
        }
    }

    public static final class N08670_b {
        public static final N08669_a cDp = C07070_v.mj("setWorldAndLoadRenders call");
        public static final N08669_a cDq = C07070_v.mj("mainThreadHeartbeat");
    }

    public static final class N08669_a {
        volatile boolean cDo;
        final String message;

        N08669_a(String string) {
            this.message = string;
        }
    }
}

