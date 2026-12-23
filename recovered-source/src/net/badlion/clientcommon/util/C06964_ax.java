/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.util;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ThreadFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C06964_ax
implements ThreadFactory {
    private static final Logger LOGGER = LogManager.getLogger(C06964_ax.class);
    private final Constructor<? extends Thread> cFi;

    public C06964_ax() {
        Constructor<?> constructor = null;
        try {
            Class<?> clazz = Class.forName("io.netty.util.concurrent.FastThreadLocalThread");
            constructor = clazz.getConstructor(Runnable.class);
            constructor.setAccessible(true);
        }
        catch (ClassNotFoundException classNotFoundException) {
        }
        catch (NoSuchMethodException noSuchMethodException) {
            LOGGER.error("Could not find FastThreadLocalThread constructor");
            LOGGER.catching((Throwable)noSuchMethodException);
        }
        this.cFi = constructor;
    }

    @Override
    public Thread newThread(@NotNull Runnable runnable) {
        Constructor<? extends Thread> constructor = this.cFi;
        if (constructor != null) {
            try {
                return constructor.newInstance(runnable);
            }
            catch (IllegalAccessException | InstantiationException | InvocationTargetException reflectiveOperationException) {
                LOGGER.error("Could not instantiate FastThreadLocalThread");
                LOGGER.catching((Throwable)reflectiveOperationException);
            }
        }
        return new Thread(runnable);
    }
}

