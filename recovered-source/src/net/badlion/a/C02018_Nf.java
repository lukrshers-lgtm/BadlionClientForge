/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.ARBFramebufferObject
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import org.lwjgl.opengl.ARBFramebufferObject;
import org.lwjgl.opengl.GL30;

public class C02018_Nf {
    private static final boolean aAo = !C05125_db.iW.aeB() && C05125_db.iW.aeI();
    public static final int GL_FRAMEBUFFER = aAo ? 36160 : 36160;
    public static final int GL_RENDERBUFFER = aAo ? 36161 : 36161;
    public static final int GL_COLOR_ATTACHMENT0 = aAo ? 36064 : 36064;
    public static final int GL_COLOR_ATTACHMENT1 = aAo ? 36065 : 36065;
    public static final int GL_DEPTH_ATTACHMENT = aAo ? 36096 : 36096;
    public static final int GL_STENCIL_ATTACHMENT = aAo ? 36128 : 36128;
    public static final int GL_STENCIL_INDEX16 = aAo ? 36169 : 36169;
    public static final int GL_DEPTH24_STENCIL8 = aAo ? 35056 : 35056;
    public static final int GL_READ_FRAMEBUFFER = aAo ? 36008 : 36008;
    public static final int GL_DRAW_FRAMEBUFFER = aAo ? 36009 : 36009;

    private C02018_Nf() {
    }

    public static int Qe() {
        if (aAo) {
            return ARBFramebufferObject.glGenFramebuffers();
        }
        return GL30.glGenFramebuffers();
    }

    public static void at(int n, int n2) {
        if (aAo) {
            ARBFramebufferObject.glBindFramebuffer((int)n, (int)n2);
        } else {
            GL30.glBindFramebuffer((int)n, (int)n2);
        }
    }

    public static int Qf() {
        if (aAo) {
            return ARBFramebufferObject.glGenRenderbuffers();
        }
        return GL30.glGenRenderbuffers();
    }

    public static void ce(int n) {
        if (aAo) {
            ARBFramebufferObject.glBindRenderbuffer((int)GL_RENDERBUFFER, (int)n);
        } else {
            GL30.glBindRenderbuffer((int)GL_RENDERBUFFER, (int)n);
        }
    }

    public static void a(boolean bl, int n, int n2, int n3, int n4) {
        if (bl) {
            if (aAo) {
                ARBFramebufferObject.glRenderbufferStorageMultisample((int)GL_RENDERBUFFER, (int)n, (int)n2, (int)n3, (int)n4);
            } else {
                GL30.glRenderbufferStorageMultisample((int)GL_RENDERBUFFER, (int)n, (int)n2, (int)n3, (int)n4);
            }
            return;
        }
        if (aAo) {
            ARBFramebufferObject.glRenderbufferStorage((int)GL_RENDERBUFFER, (int)n2, (int)n3, (int)n4);
        } else {
            GL30.glRenderbufferStorage((int)GL_RENDERBUFFER, (int)n2, (int)n3, (int)n4);
        }
    }

    public static void au(int n, int n2) {
        if (aAo) {
            ARBFramebufferObject.glFramebufferRenderbuffer((int)GL_FRAMEBUFFER, (int)n2, (int)GL_RENDERBUFFER, (int)n);
        } else {
            GL30.glFramebufferRenderbuffer((int)GL_FRAMEBUFFER, (int)n2, (int)GL_RENDERBUFFER, (int)n);
        }
    }

    public static void av(int n, int n2) {
        if (aAo) {
            ARBFramebufferObject.glFramebufferTexture2D((int)GL_FRAMEBUFFER, (int)n, (int)3553, (int)n2, (int)0);
        } else {
            GL30.glFramebufferTexture2D((int)GL_FRAMEBUFFER, (int)n, (int)3553, (int)n2, (int)0);
        }
    }

    public static void cf(int n) {
        if (aAo) {
            ARBFramebufferObject.glDeleteFramebuffers((int)n);
        } else {
            GL30.glDeleteFramebuffers((int)n);
        }
    }

    public static void cg(int n) {
        if (aAo) {
            ARBFramebufferObject.glDeleteRenderbuffers((int)n);
        } else {
            GL30.glDeleteRenderbuffers((int)n);
        }
    }

    public static void b(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10) {
        if (aAo) {
            ARBFramebufferObject.glBlitFramebuffer((int)n, (int)n2, (int)n3, (int)n4, (int)n5, (int)n6, (int)n7, (int)n8, (int)n9, (int)n10);
        } else {
            GL30.glBlitFramebuffer((int)n, (int)n2, (int)n3, (int)n4, (int)n5, (int)n6, (int)n7, (int)n8, (int)n9, (int)n10);
        }
    }

    public static boolean isSupported() {
        return C05125_db.iW.aeB() || aAo;
    }
}

