/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.util.glu.GLU
 */
package net.badlion.clientcommon.manager.buffer;

import java.nio.ByteBuffer;
import net.badlion.a.C01903_LW;
import net.badlion.a.C03245_aKm;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.manager.buffer.C06410_a;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;
import org.lwjgl.util.glu.GLU;

public class C06412_c
extends C06410_a {
    private static final int asM = 128000;
    int asN;
    int size;
    int asO;
    public boolean deleted;
    static int asP;
    static boolean debug;
    boolean asQ;
    Runnable asR;
    private final String owner;

    public C06412_c(String string, Runnable runnable) {
        this(string, true, 1000000, runnable);
    }

    public C06412_c(String string) {
        this(string, true, 1000000, null);
    }

    public C06412_c(String string, boolean bl) {
        this(string, bl, 1000000, null);
    }

    public C06412_c(String string, int n) {
        this(string, true, n, null);
    }

    public C06412_c(String string, boolean bl, int n, Runnable runnable) {
        this.owner = string;
        this.asQ = bl;
        if (bl) {
            this.asO = GL30.glGenVertexArrays();
        }
        this.asN = GL15.glGenBuffers();
        if (bl) {
            GL30.glBindVertexArray((int)this.asO);
        }
        this.size = n;
        GL15.glBindBuffer((int)34962, (int)this.asN);
        if (this.asQ) {
            if (runnable != null) {
                runnable.run();
                this.asR = runnable;
            } else {
                C01903_LW.MX();
            }
        }
        GL15.glBufferData((int)34962, (long)this.size, (int)35044);
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        if (bl) {
            GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        }
        this.Mw();
        C05125_db.getInstance().fp().gj().b(this.owner, n);
    }

    @Override
    public void a(ByteBuffer byteBuffer, int n) {
        if (this.deleted) {
            return;
        }
        if (n + byteBuffer.limit() > this.size) {
            this.bE(n + byteBuffer.limit());
        }
        GL15.glBindBuffer((int)34962, (int)this.asN);
        GL15.glBufferSubData((int)34962, (long)n, (ByteBuffer)byteBuffer);
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        this.Mw();
    }

    @Override
    public void r(int n, int n2, int n3) {
        boolean bl;
        if (this.deleted) {
            return;
        }
        int n4 = n2 - n;
        if (n4 == 0) {
            return;
        }
        if (n3 + n4 > this.size) {
            this.bE(n3 + n4);
        }
        int n5 = n3 + n4;
        boolean bl2 = bl = n3 >= n && n3 <= n2 || n5 >= n && n5 <= n2 || n3 <= n2 && n5 >= n2;
        if (!bl) {
            GL15.glBindBuffer((int)36662, (int)this.asN);
            GL15.glBindBuffer((int)36663, (int)this.asN);
            C03245_aKm.glCopyBufferSubData(36662, 36663, n, n3, n4);
            this.Mw();
        } else {
            int n6;
            int n7;
            int n8;
            if (n3 < n) {
                n8 = n;
                n7 = n3;
                n6 = 1;
            } else {
                n8 = n2 - Math.min(100000, n4);
                n7 = n5 - Math.min(100000, n4);
                n6 = -1;
            }
            while (n4 > 0) {
                int n9 = 100000;
                if (n4 < 100000) {
                    n9 = n4;
                    n4 = 0;
                } else {
                    n4 -= 100000;
                }
                GL15.glBindBuffer((int)36662, (int)this.asN);
                GL15.glBindBuffer((int)36663, (int)asP);
                C03245_aKm.glCopyBufferSubData(36662, 36663, n8, 0L, n9);
                this.Mw();
                GL15.glBindBuffer((int)36662, (int)asP);
                GL15.glBindBuffer((int)36663, (int)this.asN);
                C03245_aKm.glCopyBufferSubData(36662, 36663, 0L, n7, n9);
                this.Mw();
                GL15.glBufferData((int)36662, (long)100000L, (int)35044);
                if (n4 < 100000 && n6 == -1) {
                    n8 -= n4;
                    n7 -= n4;
                    continue;
                }
                n8 += n9 * n6;
                n7 += n9 * n6;
            }
        }
        GL15.glBindBuffer((int)36662, (int)0);
        GL15.glBindBuffer((int)36663, (int)0);
        this.Mw();
    }

    public void bE(int n) {
        if (this.deleted) {
            return;
        }
        int n2 = n - this.size;
        if (n2 < 128000) {
            n = this.size + 128000;
            n2 = 128000;
        }
        C05125_db.getInstance().fp().gj().b(this.owner, n2);
        int n3 = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)n3);
        GL15.glBufferData((int)34962, (long)n, (int)35044);
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        GL15.glBindBuffer((int)36662, (int)this.asN);
        GL15.glBindBuffer((int)36663, (int)n3);
        C03245_aKm.glCopyBufferSubData(36662, 36663, 0L, 0L, this.size);
        GL15.glBindBuffer((int)36662, (int)0);
        GL15.glBindBuffer((int)36663, (int)0);
        GL15.glDeleteBuffers((int)this.asN);
        this.Mw();
        this.size = n;
        this.asN = n3;
        if (this.asQ) {
            GL30.glBindVertexArray((int)this.asO);
        }
        GL15.glBindBuffer((int)34962, (int)this.asN);
        if (this.asQ) {
            if (this.asR != null) {
                this.asR.run();
            } else {
                C01903_LW.MX();
            }
        }
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        if (this.asQ) {
            GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        }
        this.Mw();
    }

    public void Mw() {
        if (debug) {
            int n;
            while ((n = GL11.glGetError()) != 0) {
                String string = GLU.gluErrorString((int)n);
                System.out.println("########## GL BufferManager ERROR ##########");
                System.out.println(n + " message " + string);
                StackTraceElement[] stackTraceElementArray = Thread.currentThread().getStackTrace();
                if (stackTraceElementArray[2].toString().contains("shiftData")) {
                    GL15.glBindBuffer((int)34962, (int)this.asN);
                    int n2 = GL15.glGetBufferParameteri((int)34962, (int)34660);
                    System.out.println("size:" + n2);
                    GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
                }
                System.out.println(stackTraceElementArray[2]);
                System.out.println(stackTraceElementArray[3]);
                System.out.println(stackTraceElementArray[4]);
            }
        }
    }

    public void delete() {
        this.deleted = true;
        GL15.glDeleteBuffers((int)this.asN);
        C05125_db.getInstance().fp().gj().c(this.owner, this.size);
        if (this.asQ) {
            GL30.glDeleteVertexArrays((int)this.asO);
        }
    }

    public int Mx() {
        return this.asN;
    }

    public void bind() {
        if (this.asQ) {
            GL30.glBindVertexArray((int)this.asO);
        }
    }

    public void My() {
        if (this.asQ) {
            GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        }
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
    }

    static {
        debug = false;
        asP = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)asP);
        GL15.glBufferData((int)34962, (long)100000L, (int)35044);
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
    }
}

