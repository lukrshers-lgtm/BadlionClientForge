/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.ARBCopyBuffer
 *  org.lwjgl.opengl.GL31
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import org.lwjgl.opengl.ARBCopyBuffer;
import org.lwjgl.opengl.GL31;

public class C03245_aKm {
    public static final boolean aAo = !C05125_db.iW.aeC() && C05125_db.iW.aeW();
    public static final boolean cKu = C05125_db.iW.aeC() || C05125_db.iW.aeW();

    private C03245_aKm() {
    }

    public static void glCopyBufferSubData(int n, int n2, long l, long l2, long l3) {
        if (aAo) {
            ARBCopyBuffer.glCopyBufferSubData((int)n, (int)n2, (long)l, (long)l2, (long)l3);
        } else {
            GL31.glCopyBufferSubData((int)n, (int)n2, (long)l, (long)l2, (long)l3);
        }
    }
}

