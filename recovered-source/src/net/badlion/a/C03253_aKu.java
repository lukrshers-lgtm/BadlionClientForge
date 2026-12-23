/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.lwjgl.opengl.ARBVertexArrayObject
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import org.apache.commons.lang3.SystemUtils;
import org.lwjgl.opengl.ARBVertexArrayObject;
import org.lwjgl.opengl.GL30;

public class C03253_aKu {
    private static final boolean aAo = !C05125_db.iW.aeB() && C05125_db.iW.aeT();
    private static final boolean cKA = SystemUtils.IS_OS_MAC || SystemUtils.IS_OS_MAC_OSX;

    public static int bDZ() {
        if (aAo) {
            if (cKA) {
                return C05125_db.jh.glGenVertexArraysAPPLE();
            }
            return ARBVertexArrayObject.glGenVertexArrays();
        }
        return GL30.glGenVertexArrays();
    }

    public static void iO(int n) {
        if (aAo) {
            if (cKA) {
                C05125_db.jh.glBindVertexArrayAPPLE(n);
                return;
            }
            ARBVertexArrayObject.glBindVertexArray((int)n);
        } else {
            GL30.glBindVertexArray((int)n);
        }
    }

    public static void iP(int n) {
        if (aAo) {
            if (cKA) {
                C05125_db.jh.glDeleteVertexArraysAPPLE(n);
                return;
            }
            ARBVertexArrayObject.glDeleteVertexArrays((int)n);
        } else {
            GL30.glDeleteVertexArrays((int)n);
        }
    }

    public static boolean iQ(int n) {
        if (aAo) {
            if (cKA) {
                return C05125_db.jh.glIsVertexArrayAPPLE(n);
            }
            return ARBVertexArrayObject.glIsVertexArray((int)n);
        }
        return GL30.glIsVertexArray((int)n);
    }

    public static boolean isSupported() {
        return C05125_db.iW.aeB() || aAo;
    }
}

