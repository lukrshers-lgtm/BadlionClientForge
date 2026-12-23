/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class C02764_aBi {
    private static final Logger LOGGER = LogManager.getLogger(C02764_aBi.class);
    private static long startTime;
    private static long cro;

    private C02764_aBi() {
    }

    public static void lt(String string) {
        long l = System.currentTimeMillis();
        if (startTime == 0L) {
            startTime = l;
        }
        LOGGER.info("STARTUP: {} : {} ms total: {}", (Object)string, (Object)(l - cro), (Object)(l - startTime));
        cro = l;
    }

    public static void bpN() {
        cro = System.currentTimeMillis();
    }
}

