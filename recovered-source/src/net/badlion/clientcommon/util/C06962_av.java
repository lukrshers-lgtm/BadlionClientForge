/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
package net.badlion.clientcommon.util;

import java.lang.reflect.Field;
import net.badlion.clientcommon.util.Internals;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import sun.misc.Unsafe;

public class C06962_av {
    private static final Logger LOGGER = LogManager.getLogger(C06962_av.class);

    public static void bBq() {
        try {
            int n;
            Math.class.getDeclaredMethod("fma", Float.TYPE, Float.TYPE, Float.TYPE);
            Class<?> clazz = Class.forName("org.joml.Runtime");
            Field field = clazz.getField("HAS_Math_fma");
            Unsafe unsafe = Internals.UNSAFE;
            long l = unsafe.staticFieldOffset(field);
            unsafe.putBoolean(clazz, l, false);
            Matrix4f matrix4f = new Matrix4f(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f, 7.0f, 8.0f, 9.0f, 10.0f, 11.0f, 12.0f, 13.0f, 14.0f, 15.0f, 16.0f);
            Matrix4f matrix4f2 = new Matrix4f((Matrix4fc)matrix4f);
            for (int i = 0; i < 100; ++i) {
                matrix4f.mul((Matrix4fc)matrix4f2, matrix4f2);
            }
            long l2 = System.nanoTime();
            for (int i = 0; i < 100; ++i) {
                matrix4f.mul((Matrix4fc)matrix4f2, matrix4f2);
            }
            long l3 = System.nanoTime();
            long l4 = l3 - l2;
            unsafe.putBoolean(clazz, l, true);
            matrix4f = new Matrix4f(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f, 7.0f, 8.0f, 9.0f, 10.0f, 11.0f, 12.0f, 13.0f, 14.0f, 15.0f, 16.0f);
            matrix4f2 = new Matrix4f((Matrix4fc)matrix4f);
            for (n = 0; n < 100; ++n) {
                matrix4f.mul((Matrix4fc)matrix4f2, matrix4f2);
            }
            l2 = System.nanoTime();
            for (n = 0; n < 100; ++n) {
                matrix4f.mul((Matrix4fc)matrix4f2, matrix4f2);
            }
            l3 = System.nanoTime();
            long l5 = l3 - l2;
            boolean bl = l5 * 2L < l4;
            LOGGER.info("fma: {} nofma {}", (Object)l5, (Object)l4);
            LOGGER.info("Setting fma to: {}", (Object)bl);
            if (!bl) {
                unsafe.putBoolean(clazz, l, false);
            }
        }
        catch (Throwable throwable) {
            LOGGER.info("FMA DISABLED");
        }
    }
}

