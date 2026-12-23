/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.LWJGLUtil
 */
package net.badlion.a;

import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.AccessController;
import net.badlion.a.C05064_cT;
import net.badlion.a.C05065_cU;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.LWJGLUtil;

public class C05063_cS
extends OutputStream {
    private static final Logger LOGGER = LogManager.getLogger(C05063_cS.class);
    private final StringBuilder buffer = new StringBuilder();
    private boolean iB = LWJGLUtil.DEBUG;

    public C05063_cS() {
        this.p(true);
    }

    private void p(boolean bl) {
        try {
            Class<?> clazz = Class.forName("jdk.internal.misc.Unsafe");
            Field field = clazz.getDeclaredField("theUnsafe");
            AccessController.doPrivileged(new C05064_cT(this, field));
            Object object = field.get(null);
            Field field2 = LWJGLUtil.class.getDeclaredField("DEBUG");
            Method method = clazz.getDeclaredMethod("staticFieldBase", Field.class);
            Object object2 = method.invoke(object, field2);
            Method method2 = clazz.getDeclaredMethod("staticFieldOffset", Field.class);
            long l = (Long)method2.invoke(object, field2);
            Method method3 = clazz.getDeclaredMethod("putObject", Object.class, Long.TYPE, Object.class);
            method3.invoke(object, object2, l, bl);
        }
        catch (Exception exception) {
            LOGGER.info("Unsafe class not accessible (" + exception.getMessage() + "), trying legacy method");
            Field field = LWJGLUtil.class.getDeclaredField("DEBUG");
            Field field3 = Field.class.getDeclaredField("modifiers");
            AccessController.doPrivileged(new C05065_cU(this, field3, field));
            field3.setInt(field, field.getModifiers() & 0xFFFFFFEF);
            field.setBoolean(null, bl);
        }
    }

    @Override
    public void write(int n) {
        this.buffer.append((char)n);
        if (n == 10) {
            String string = this.buffer.toString();
            if (string.startsWith("[LWJGL] ")) {
                C05125_db.jZ = C05125_db.jZ + string;
            }
            this.buffer.setLength(0);
        }
    }

    @Override
    public void close() {
        super.close();
        try {
            this.p(this.iB);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

