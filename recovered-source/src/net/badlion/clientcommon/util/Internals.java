/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import java.lang.reflect.Field;
import net.badlion.a.C02746_aBQ;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sun.misc.Unsafe;

@C02746_aBQ
public final class Internals {
    private static final Logger LOGGER = LogManager.getLogger(Internals.class);
    public static final Unsafe UNSAFE;

    static {
        try {
            Field field = Unsafe.class.getDeclaredField("theUnsafe");
            field.setAccessible(true);
            UNSAFE = (Unsafe)field.get(null);
        }
        catch (Exception exception) {
            LOGGER.error("Could not set up internal utilities!", (Throwable)exception);
            throw new RuntimeException(exception);
        }
    }
}

