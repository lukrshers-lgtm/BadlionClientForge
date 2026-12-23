/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import java.nio.ByteOrder;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06972_bE {
    private static final Logger LOGGER = LogManager.getLogger(C06972_bE.class);
    private static final float[] cIn = new float[28];
    public static boolean cIo = false;
    private static int index = 0;
    private static float r;
    private static float g;
    private static float b;
    private static float a;
    private static Object cIp;

    public static void Q(Object object) {
        if (C05125_db.getInstance().fr().is1_21AndUp()) {
            return;
        }
        if (object != null) {
            cIo = true;
            cIp = object;
        } else {
            LOGGER.error("Supplied worldrenderer should not be null!");
        }
    }

    public static void bCz() {
        cIo = false;
    }

    public static boolean R(Object object) {
        if (C05125_db.getInstance().fr().is1_21AndUp()) {
            return false;
        }
        return cIo && cIp != null && cIp.equals(object);
    }

    public static void a(float f2, float f3, float f4, float f5, int n) {
        int n2 = (int)(f2 * 255.0f) & 0xFF;
        int n3 = (int)(f3 * 255.0f) & 0xFF;
        int n4 = (int)(f4 * 255.0f) & 0xFF;
        int n5 = (int)(f5 * 255.0f) & 0xFF;
        int n6 = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? n5 << 24 | n4 << 16 | n3 << 8 | n2 : n2 << 24 | n3 << 16 | n4 << 8 | n5;
        float f6 = Float.intBitsToFloat(n6);
        float f7 = Float.intBitsToFloat(n);
        for (int i = 0; i < 4; ++i) {
            C06972_bE.cIn[i * 7 + 5] = f6;
            C06972_bE.cIn[i * 7 + 6] = f7;
        }
    }

    public static void O(float f2, float f3, float f4) {
        C06972_bE.cIn[C06972_bE.index] = f2;
        C06972_bE.cIn[C06972_bE.index + 1] = f3;
        C06972_bE.cIn[C06972_bE.index + 2] = f4;
    }

    public static void af(float f2, float f3) {
        C06972_bE.cIn[C06972_bE.index + 3] = f2;
        C06972_bE.cIn[C06972_bE.index + 4] = f3;
    }

    public static void I(float f2, float f3, float f4, float f5) {
        if (index == 0) {
            r = f2;
            g = f3;
            b = f4;
            a = f5;
        }
    }

    public static void cd(int n, int n2) {
        if (index == 0) {
            int n3 = C05125_db.getInstance().fr().is1_15AndUp() ? n2 << 16 | n : n << 16 | n2;
            C06972_bE.a(r, g, b, a, n3);
        }
        index += 7;
    }

    public static boolean bCA() {
        return index == 28;
    }

    public static float[] bCB() {
        index = 0;
        return cIn;
    }
}

