/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.opengl.GL31
 */
package net.badlion.clientcommon.manager.buffer;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.manager.buffer.C06415_f;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;

public class C06416_g {
    private static final ExecutorService atd = Executors.newSingleThreadExecutor();
    private static int ate = 0;
    private final int id = ate++;
    private static final Logger LOGGER = LogManager.getLogger(C06416_g.class);
    private int asO = -1;
    public long size;
    private int asN;
    private Runnable asR;
    private final C06415_f<N07840_a> atf = new C06415_f();
    private final String owner;
    private long atg = 0L;

    public C06416_g(String string, long l, Runnable runnable) {
        this.owner = string;
        this.size = C06416_g.i(l);
        N07840_a n07840_a = new N07840_a(0L, this.size);
        this.atf.a(n07840_a.MF());
        this.asO = GL30.glGenVertexArrays();
        this.asN = GL15.glGenBuffers();
        GL30.glBindVertexArray((int)this.asO);
        GL15.glBindBuffer((int)34962, (int)this.asN);
        if (runnable != null) {
            this.asR = runnable;
            this.asR.run();
        }
        GL15.glBufferData((int)34962, (long)this.size, (int)35044);
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        C05125_db.getInstance().fp().gj().b(this.owner, this.size);
    }

    public N07840_a c(ByteBuffer byteBuffer) {
        int n = byteBuffer.remaining();
        if (n % 4 != 0) {
            LOGGER.warn("{} Allocating unaligned buffer: {}", (Object)this.id, (Object)n);
        }
        N07840_a n07840_a = this.g(n);
        GL15.glBindBuffer((int)34962, (int)this.asN);
        GL15.glBufferSubData((int)34962, (long)n07840_a.ath, (ByteBuffer)byteBuffer);
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        return n07840_a;
    }

    public N07840_a d(ByteBuffer byteBuffer) {
        int n = byteBuffer.remaining();
        if (n % 4 != 0) {
            LOGGER.warn("{} Allocating unaligned buffer: {}", (Object)this.id, (Object)n);
        }
        N07840_a n07840_a = this.g(n);
        n07840_a.e(byteBuffer);
        return n07840_a;
    }

    private N07840_a g(long l) {
        long l2 = 0L;
        N07840_a n07840_a = null;
        for (C06415_f.N07838_b<N07840_a> n07838_b : this.atf) {
            N07840_a n07840_a2 = n07838_b.getItem();
            if (n07840_a2.ME() || n07840_a2.getSize() < l || n07840_a != null && n07840_a2.getSize() >= l2) continue;
            l2 = n07840_a2.getSize();
            n07840_a = n07840_a2;
        }
        if (n07840_a == null) {
            n07840_a = this.h(l);
        }
        if (n07840_a != null) {
            if (l2 == l) {
                n07840_a.db(true);
                this.atg += n07840_a.getSize();
                return n07840_a;
            }
            N07840_a n07840_a3 = n07840_a.k(l);
            n07840_a3.db(true);
            this.atf.b(n07840_a.MF(), n07840_a3.MF());
            this.atg += n07840_a3.getSize();
            return n07840_a3;
        }
        throw new RuntimeException("Could not allocate memory despite ensuring capacity");
    }

    public void a(N07840_a n07840_a) {
        if (n07840_a == null) {
            return;
        }
        n07840_a.o(() -> this.b(n07840_a));
    }

    public void delete() {
        if (this.asN != -1) {
            GL15.glDeleteBuffers((int)this.asN);
            C05125_db.getInstance().fp().gj().c(this.owner, this.size);
            this.asN = -1;
        }
        if (this.asO != -1) {
            GL30.glDeleteVertexArrays((int)this.asO);
            this.asO = -1;
        }
    }

    private void b(N07840_a n07840_a) {
        C06415_f.N07838_b n07838_b = n07840_a.MF();
        N07840_a n07840_a2 = n07838_b.ata == null ? null : (N07840_a)n07838_b.ata.getItem();
        N07840_a n07840_a3 = n07838_b.atb == null ? null : (N07840_a)n07838_b.atb.getItem();
        this.atg -= n07840_a.getSize();
        if (n07840_a2 != null && !n07840_a2.ME()) {
            N07840_a n07840_a4 = n07840_a2;
            n07840_a4.size = n07840_a4.size + n07840_a.size;
            this.atf.b(n07840_a.MF());
            if (n07840_a3 != null && !n07840_a3.ME()) {
                n07840_a4 = n07840_a2;
                n07840_a4.size = n07840_a4.size + n07840_a3.size;
                this.atf.b(n07840_a3.MF());
            }
        } else if (n07840_a3 != null && !n07840_a3.ME()) {
            N07840_a n07840_a5 = n07840_a;
            n07840_a5.size = n07840_a5.size + n07840_a3.size;
            n07840_a.db(false);
            this.atf.b(n07840_a3.MF());
        } else {
            n07840_a.db(false);
        }
        if (this.size / 4L > this.atg + 409600L) {
            this.h(-this.size / 2L);
        }
    }

    private N07840_a h(long l) {
        Object object;
        long l2 = Math.max(C06416_g.i(409600L + this.size / 4L), C06416_g.i(l));
        if (l >= 0L) {
            if ((this.atg + l) * 2L < this.size) {
                l2 = 0L;
            }
        } else {
            l2 = l;
        }
        this.size += l2;
        C05125_db.getInstance().fp().gj().b(this.owner, l2);
        int n = GL15.glGenBuffers();
        GL15.glBindBuffer((int)36663, (int)n);
        GL15.glBufferData((int)36663, (long)this.size, (int)35044);
        GL15.glBindBuffer((int)36662, (int)this.asN);
        ArrayList<N07840_a> arrayList = new ArrayList<N07840_a>();
        long l3 = 0L;
        for (C06415_f.N07838_b<N07840_a> n07838_b : this.atf) {
            object = n07838_b.getItem();
            if (!((N07840_a)object).ME()) {
                arrayList.add((N07840_a)object);
                continue;
            }
            if (!((N07840_a)object).MG()) {
                GL31.glCopyBufferSubData((int)36662, (int)36663, (long)((N07840_a)object).ath, (long)l3, (long)((N07840_a)object).size);
            }
            ((N07840_a)object).j(l3);
            l3 += ((N07840_a)object).size;
        }
        GL15.glBindBuffer((int)36663, (int)0);
        GL15.glBindBuffer((int)36662, (int)0);
        GL15.glDeleteBuffers((int)this.asN);
        this.asN = n;
        GL30.glBindVertexArray((int)this.asO);
        GL15.glBindBuffer((int)34962, (int)this.asN);
        if (this.asR != null) {
            this.asR.run();
        }
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        long l4 = this.size - l3;
        for (N07840_a n07840_a : arrayList) {
            this.atf.b(n07840_a.MF());
        }
        object = new N07840_a(l3, l4);
        this.atf.a(((N07840_a)object).MF());
        return object;
    }

    private static long i(long l) {
        long l2 = l % 4096L;
        if (l != 0L) {
            l += 4096L - l2;
        }
        return l;
    }

    public int Mx() {
        return this.asN;
    }

    public int MC() {
        return this.asO;
    }

    public class N07840_a {
        private long ath;
        private long size;
        private boolean ati = false;
        private final C06415_f.N07838_b<N07840_a> atj;
        private volatile boolean atk = false;
        private final List<Runnable> atl = new ArrayList<Runnable>();

        public N07840_a(long l, long l2) {
            this.ath = l;
            this.size = l2;
            this.atj = new C06415_f.N07838_b<N07840_a>(this);
        }

        public boolean ME() {
            return this.ati;
        }

        public long getAddress() {
            return this.ath;
        }

        private void j(long l) {
            this.ath = l;
        }

        public long getSize() {
            return this.size;
        }

        private void db(boolean bl) {
            this.ati = bl;
        }

        private C06415_f.N07838_b<N07840_a> MF() {
            return this.atj;
        }

        private N07840_a k(long l) {
            long l2 = this.ath;
            this.ath += l;
            this.size -= l;
            return new N07840_a(l2, l);
        }

        public void o(Runnable runnable) {
            if (!this.atk) {
                runnable.run();
                return;
            }
            this.atl.add(runnable);
        }

        public boolean MG() {
            return this.atk;
        }

        private void e(ByteBuffer byteBuffer) {
            this.atk = true;
            int n = GL15.glGenBuffers();
            GL15.glBindBuffer((int)34962, (int)n);
            GL15.glBufferData((int)34962, (long)byteBuffer.remaining(), (int)35046);
            ByteBuffer byteBuffer2 = GL15.glMapBuffer((int)34962, (int)35001, null);
            atd.execute(() -> {
                byteBuffer2.put(byteBuffer);
                C05125_db.jp.m(() -> {
                    GL15.glBindBuffer((int)36662, (int)n);
                    GL15.glUnmapBuffer((int)36662);
                    GL15.glBindBuffer((int)36663, (int)C06416_g.this.asN);
                    GL31.glCopyBufferSubData((int)36662, (int)36663, (long)0L, (long)this.ath, (long)this.size);
                    GL15.glDeleteBuffers((int)n);
                    this.atk = false;
                    this.atl.forEach(Runnable::run);
                    this.atl.clear();
                });
            });
        }
    }
}

