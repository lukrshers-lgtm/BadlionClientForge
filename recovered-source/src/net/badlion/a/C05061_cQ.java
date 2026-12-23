/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Function
 *  com.sun.jna.NativeLibrary
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.sun.jna.Function;
import com.sun.jna.NativeLibrary;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import net.badlion.a.C02521_XE;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05061_cQ {
    private static final Logger LOGGER = LogManager.getLogger(C05061_cQ.class);
    private static final int iA = 0;

    public static void init() {
        if (!SystemUtils.IS_OS_WINDOWS) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("org.lwjgl.opengl.WindowsKeycodes");
            Method method = clazz.getDeclaredMethod("mapVirtualKeyToLWJGLCode", Integer.TYPE);
            method.setAccessible(true);
            Field[] fieldArray = clazz.getDeclaredFields();
            Function function = NativeLibrary.getInstance((String)"User32").getFunction("MapVirtualKeyW");
            HashMap<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
            HashMap<Integer, Integer> hashMap2 = new HashMap<Integer, Integer>();
            for (Field field : fieldArray) {
                field.setAccessible(true);
                int n2 = field.getInt(null);
                int n3 = (Integer)method.invoke(null, n2);
                hashMap.put(n3, n2);
                int n4 = function.invokeInt(new Object[]{n2, 0});
                hashMap2.put(n2, n4);
            }
            C02521_XE.aOl = n -> {
                Integer n2 = (Integer)hashMap.get(n);
                if (n2 == null) {
                    return 0;
                }
                Integer n3 = (Integer)hashMap2.get(n2);
                if (n3 == null) {
                    return 0;
                }
                return n3;
            };
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to setup lwjgl key to scan code convert", throwable);
        }
    }
}

