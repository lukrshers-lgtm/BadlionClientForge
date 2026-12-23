/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL43
 */
package net.badlion.a;

import java.nio.IntBuffer;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06924_aJ;
import net.badlion.clientcommon.util.C06927_aM;
import net.badlion.clientcommon.util.C07000_bg;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL43;

public class C03830_aeE {
    public static final boolean bae = C05125_db.iW.aeG();
    public static final boolean baf = C05125_db.iW.aeD();
    private final C06927_aM bag = new C06927_aM(128);
    private final C06927_aM bah = new C06927_aM(128);
    private final C06924_aJ bai = new C06924_aJ(128);
    private final C06927_aM baj = new C06927_aM(128);
    private boolean bak = false;
    private C07000_bg bal;
    private boolean bam;

    public void eO(boolean bl) {
        this.bam = bl;
        if (bl) {
            return;
        }
        this.bag.clear();
        this.bah.clear();
        this.bai.clear();
        this.baj.clear();
    }

    public void eP(boolean bl) {
        this.bak = bl;
    }

    public boolean auK() {
        return this.bak;
    }

    public void g(int[] nArray) {
        if (bae) {
            this.bag.h(nArray, 0, nArray.length);
        } else {
            for (int i = 0; i < nArray.length / 5; ++i) {
                this.bah.addInt(nArray[i * 5]);
                this.baj.addInt(nArray[i * 5 + 3]);
                this.bai.aG(0L);
            }
        }
    }

    public void bk(int n, int n2) {
        this.bag.addInt(n);
        this.bag.addInt(n2);
    }

    public void flip() {
        this.bag.flip();
        this.bah.flip();
        this.baj.flip();
        this.bai.flip();
    }

    public void avI() {
        if (bae) {
            IntBuffer intBuffer = this.bag.bBB();
            int n = intBuffer.position();
            for (int i = 0; i < n / 10; ++i) {
                int n2 = i * 5;
                int n3 = n - n2 - 5;
                for (int j = 0; j < 5; ++j) {
                    int n4 = intBuffer.get(n2 + j);
                    intBuffer.put(n2 + j, intBuffer.get(n3 + j));
                    intBuffer.put(n3 + j, n4);
                }
            }
        } else {
            this.bah.reverse();
            this.baj.reverse();
            this.bai.reverse();
        }
    }

    public void eQ(int n) {
        if (!bae) {
            this.eR(n);
            return;
        }
        if (this.bal == null) {
            this.bal = new C07000_bg(36671, 35048);
        }
        if (!this.bam) {
            this.bal.b(this.bag.bBB());
        } else {
            this.bal.aWE();
        }
        if (this.bag.bBB().remaining() == 0) {
            return;
        }
        if (this.auK()) {
            GL43.glMultiDrawArraysIndirect((int)5, (long)0L, (int)(this.bag.bBB().remaining() >> 2), (int)16);
        } else {
            GL43.glMultiDrawElementsIndirect((int)4, (int)n, (long)0L, (int)(this.bag.bBB().remaining() / 5), (int)20);
        }
    }

    private void eR(int n) {
        if (!baf) {
            for (int i = 0; i < this.bag.bBB().remaining() >> 1; ++i) {
                int n2 = this.bag.bBB().get(i << 1);
                int n3 = this.bag.bBB().get((i << 1) + 1);
                GL15.glBindBuffer((int)34962, (int)n2);
                int n4 = 10;
                GL20.glEnableVertexAttribArray((int)0);
                GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)n4, (long)0L);
                GL20.glEnableVertexAttribArray((int)1);
                GL20.glVertexAttribPointer((int)1, (int)4, (int)5121, (boolean)true, (int)n4, (long)12L);
                GL11.glDrawElements((int)4, (int)n3, (int)n, (long)0L);
            }
            return;
        }
        if (this.bah.bBB().remaining() == 0) {
            return;
        }
        C05125_db.jh.a(4, this.bah.bBB(), n, this.bai.getByteBuffer(), this.baj.bBB());
    }

    public void delete() {
        if (this.bal != null) {
            this.bal.delete();
            this.bal = null;
        }
        this.bag.clear();
    }
}

