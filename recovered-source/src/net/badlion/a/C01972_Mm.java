/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL45
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.badlion.a.C01973_Mn;
import net.badlion.a.C03202_aJw;
import net.badlion.clientcommon.manager.buffer.C06416_g;
import net.badlion.clientcommon.util.Internals;
import org.lwjgl.opengl.GL45;

public class C01972_Mm {
    private final int avk;
    private final int avl;
    private final int avm;
    private final ByteBuffer avr;
    private final IntBuffer avs;
    private final FloatBuffer avt;
    private final FloatBuffer avu;
    private final IntBuffer avv;
    public final long avw;
    private final C01973_Mn.N02798_b avo;
    private final int[] faceVertexCount;
    private boolean auZ = false;

    public C01972_Mm(int n, int n2, int n3, ByteBuffer byteBuffer, IntBuffer intBuffer, FloatBuffer floatBuffer, FloatBuffer floatBuffer2, IntBuffer intBuffer2, C01973_Mn.N02798_b n02798_b, int[] nArray, long l) {
        this.avk = n;
        this.avl = n2;
        this.avm = n3;
        this.avr = byteBuffer;
        this.avs = intBuffer;
        this.avt = floatBuffer;
        this.avu = floatBuffer2;
        this.avv = intBuffer2;
        this.avo = n02798_b;
        this.faceVertexCount = nArray;
        this.avw = l;
    }

    public void a(C01973_Mn c01973_Mn) {
        C06416_g.N07840_a n07840_a;
        long l;
        int n = this.avo.k(this.avk, this.avl, this.avm, this.avu.remaining() / 12);
        GL45.glNamedBufferSubData((int)this.avo.avT.NU(), (long)n, (FloatBuffer)this.avu);
        int n2 = this.avo.j(this.avk, this.avl, this.avm, this.avv.remaining() / 2);
        GL45.glNamedBufferSubData((int)this.avo.avS.NU(), (long)n2, (IntBuffer)this.avv);
        if (this.avs != null) {
            l = this.avo.avU.bK(this.avs.remaining() * 4);
            GL45.glNamedBufferSubData((int)this.avo.avU.NU(), (long)l, (IntBuffer)this.avs);
        }
        if (this.avt != null) {
            l = this.avo.avV.bK(this.avt.remaining() * 4);
            GL45.glNamedBufferSubData((int)this.avo.avV.NU(), (long)l, (FloatBuffer)this.avt);
        }
        if ((n07840_a = this.avo.B(this.avk, this.avl, this.avm)) != null) {
            c01973_Mn.avB.a(n07840_a);
        }
        int n3 = n / 48;
        int n4 = n2 / 8;
        int n5 = this.avr.remaining() / 8;
        for (int i = 0; i < n5; ++i) {
            int n6 = i * 2;
            int n7 = this.avr.getInt(n6 * 4);
            int n8 = this.avr.getInt((n6 + 1) * 4);
            int n9 = n7 & 0xFC000000;
            int n10 = n8 & 0xFC000000;
            int n11 = (n7 & 0x3FFFFFF) + n3;
            int n12 = (n8 & 0x3FFFFFF) + n4;
            this.avr.putInt(n6 * 4, n9 | n11 & 0x3FFFFFF);
            this.avr.putInt((n6 + 1) * 4, n10 | n12 & 0x3FFFFFF);
        }
        n07840_a = c01973_Mn.avB.c(this.avr);
        this.avo.a(this.avk, this.avl, this.avm, n07840_a);
        this.avo.a(this.avk, this.avl, this.avm, this.faceVertexCount);
        ++this.avo.ie;
    }

    public void free() {
        if (this.auZ) {
            return;
        }
        this.auZ = true;
        Internals.UNSAFE.freeMemory(C03202_aJw.getAddress0(this.avr));
        Internals.UNSAFE.freeMemory(C03202_aJw.getAddress0(this.avu));
        Internals.UNSAFE.freeMemory(C03202_aJw.getAddress0(this.avv));
        if (this.avs != null) {
            Internals.UNSAFE.freeMemory(C03202_aJw.getAddress0(this.avs));
        }
        if (this.avt != null) {
            Internals.UNSAFE.freeMemory(C03202_aJw.getAddress0(this.avt));
        }
    }

    public boolean NI() {
        return this.avo.ie == this.avw;
    }
}

