/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C07012_bs {
    private static final Logger LOGGER = LogManager.getLogger(C07012_bs.class);

    private C07012_bs() {
    }

    public static void hB(boolean bl) {
        if (!SystemUtils.IS_OS_WINDOWS || C05125_db.getInstance().fr().is1_14AndUp()) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("org.lwjgl.opengl.WindowsDisplay");
            Field field = clazz.getDeclaredField("current_display");
            field.setAccessible(true);
            Method method = clazz.getDeclaredMethod("toggleRawInput", Boolean.TYPE);
            method.setAccessible(true);
            Object object = field.get(null);
            method.invoke(object, bl);
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
        }
    }
}

