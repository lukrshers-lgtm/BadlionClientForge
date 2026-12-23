/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.ARBSync
 *  org.lwjgl.opengl.GL32
 *  org.lwjgl.opengl.GLSync
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import org.lwjgl.opengl.ARBSync;
import org.lwjgl.opengl.GL32;
import org.lwjgl.opengl.GLSync;

public class C03247_aKo {
    private static final boolean cKv = C05125_db.iW.aeD();
    private static final boolean aAo = C05125_db.iW.aeV();

    public static GLSync bDS() {
        if (cKv) {
            return GL32.glFenceSync((int)37143, (int)0);
        }
        if (aAo) {
            return ARBSync.glFenceSync((int)37143, (int)0);
        }
        return null;
    }

    public static int a(GLSync gLSync) {
        if (cKv) {
            return GL32.glGetSynci((GLSync)gLSync, (int)37140);
        }
        if (aAo) {
            return ARBSync.glGetSynci((GLSync)gLSync, (int)37140);
        }
        return -1;
    }

    public static void glDeleteSync(GLSync gLSync) {
        if (cKv) {
            GL32.glDeleteSync((GLSync)gLSync);
        } else if (aAo) {
            ARBSync.glDeleteSync((GLSync)gLSync);
        }
    }
}

