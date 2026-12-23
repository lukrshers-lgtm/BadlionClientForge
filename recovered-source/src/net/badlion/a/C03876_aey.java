/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL15
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.List;
import java.util.stream.Stream;
import net.badlion.a.C02358_UA;
import net.badlion.a.C02552_Xj;
import net.badlion.a.C03794_adV;
import net.badlion.a.C03830_aeE;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.manager.buffer.C06416_g;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL15;

public class C03876_aey {
    private final int aZr;
    private final N04982_a[] aZs = new N04982_a[C02358_UA.VALUES.length];
    private final N04982_a[] aZt = new N04982_a[C02358_UA.VALUES.length];
    private C06416_g.N07840_a aZu;
    private ByteBuffer aYg;
    private final C02552_Xj aZv;
    private C06416_g aZw;
    private boolean aZx;

    public C03876_aey(List<N04982_a> list, ByteBuffer byteBuffer, C02552_Xj c02552_Xj) {
        int n = 0;
        for (N04982_a n04982_a : list) {
            n += n04982_a.aXG;
            if (n04982_a.transparent) {
                this.aZs[((N04982_a)n04982_a).direction] = n04982_a;
                continue;
            }
            this.aZt[((N04982_a)n04982_a).direction] = n04982_a;
        }
        this.aZr = n;
        this.aYg = byteBuffer;
        this.aZv = c02552_Xj;
    }

    public boolean b(C06416_g c06416_g) {
        if (!C03830_aeE.baf) {
            return this.avn();
        }
        if (this.aZu != null) {
            if (this.aZu.MG()) {
                return true;
            }
            if (this.aYg != null) {
                this.aYg = null;
            }
            return false;
        }
        if (this.aZr == 0) {
            return false;
        }
        this.aZw = c06416_g;
        this.aZu = C03794_adV.auL() ? c06416_g.d(this.aYg) : c06416_g.c(this.aYg);
        return true;
    }

    private boolean avn() {
        if (this.aZx) {
            return false;
        }
        for (N04982_a n04982_a : this.aZt) {
            n04982_a.f(this.aYg);
        }
        for (N04982_a n04982_a : this.aZs) {
            n04982_a.f(this.aYg);
        }
        this.aZx = true;
        return true;
    }

    public void delete() {
        if (this.aZu == null) {
            return;
        }
        this.aZw.a(this.aZu);
        this.aZu = null;
        for (N04982_a n04982_a : this.aZt) {
            n04982_a.delete();
        }
        for (N04982_a n04982_a : this.aZs) {
            n04982_a.delete();
        }
    }

    public boolean a(int n, Vector3dc vector3dc) {
        return N04982_a.a(n, vector3dc, this.aZv);
    }

    public void a(int n, C03830_aeE c03830_aeE) {
        N04982_a n04982_a = this.aZt[n];
        if (C03830_aeE.baf) {
            n04982_a.a(c03830_aeE, this.aZu.getAddress());
        } else {
            n04982_a.a(c03830_aeE);
        }
    }

    public void b(int n, C03830_aeE c03830_aeE) {
        N04982_a n04982_a = this.aZs[n];
        if (C03830_aeE.baf) {
            n04982_a.a(c03830_aeE, this.aZu.getAddress());
        } else {
            n04982_a.a(c03830_aeE);
        }
    }

    public void a(int n, IntBuffer intBuffer, boolean bl) {
        N04982_a n04982_a = this.aZt[n];
        n04982_a.a(intBuffer, this.aZu.getAddress(), bl);
    }

    public void b(int n, IntBuffer intBuffer, boolean bl) {
        N04982_a n04982_a = this.aZs[n];
        n04982_a.a(intBuffer, this.aZu.getAddress(), bl);
    }

    public C02552_Xj avo() {
        return this.aZv;
    }

    public int avp() {
        return this.aZr;
    }

    public boolean avq() {
        return C05125_db.minecraft.getRenderManager().c((float)this.aZv.ajf(), (float)this.aZv.ajg(), (float)this.aZv.ajh(), (float)this.aZv.aji(), (float)this.aZv.ajj(), (float)this.aZv.ajk());
    }

    public boolean JV() {
        if (!C03830_aeE.baf) {
            return this.aZx;
        }
        return this.aZu != null && !this.aZu.MG();
    }

    public int avr() {
        int n = Stream.of(this.aZt).mapToInt(n04982_a -> ((N04982_a)n04982_a).aXG * 6).max().orElse(0);
        int n2 = Stream.of(this.aZt).mapToInt(n04982_a -> ((N04982_a)n04982_a).aXG * 6).max().orElse(0);
        return Math.max(n, n2);
    }

    public static class N04982_a {
        private final int direction;
        private final boolean transparent;
        private final int aXG;
        private final int aZy;
        private final int[] data;
        private final int[] aZz;
        private int aZA;

        public N04982_a(C02358_UA c02358_UA, boolean bl, int n, int n2) {
            this.direction = c02358_UA.ordinal();
            this.transparent = bl;
            this.aXG = n;
            this.aZy = n2;
            this.data = new int[]{n * 6, 1, 0, 0, 0};
            this.aZz = new int[]{4, this.aXG, 0, 0};
        }

        public static boolean a(int n, Vector3dc vector3dc, C02552_Xj c02552_Xj) {
            switch (n) {
                case 0: {
                    return vector3dc.y() < c02552_Xj.ajj();
                }
                case 1: {
                    return vector3dc.y() > c02552_Xj.ajg();
                }
                case 2: {
                    return vector3dc.z() < c02552_Xj.ajk();
                }
                case 3: {
                    return vector3dc.z() > c02552_Xj.ajh();
                }
                case 4: {
                    return vector3dc.x() < c02552_Xj.aji();
                }
                case 5: {
                    return vector3dc.x() > c02552_Xj.ajf();
                }
            }
            return false;
        }

        public static boolean b(int n, Vector3dc vector3dc, C02552_Xj c02552_Xj) {
            switch (n) {
                case 0: {
                    return vector3dc.y() < c02552_Xj.ajj();
                }
                case 1: {
                    return vector3dc.y() > c02552_Xj.ajg();
                }
                case 2: {
                    return vector3dc.z() < c02552_Xj.ajh();
                }
                case 3: {
                    return vector3dc.z() > c02552_Xj.ajk();
                }
                case 4: {
                    return vector3dc.x() < c02552_Xj.ajf();
                }
                case 5: {
                    return vector3dc.x() > c02552_Xj.aji();
                }
            }
            return false;
        }

        public void a(C03830_aeE c03830_aeE, long l) {
            if (this.aXG == 0) {
                return;
            }
            if (c03830_aeE.auK()) {
                this.aZz[3] = (int)(l / 17L) + this.aZy;
                c03830_aeE.g(this.aZz);
            } else {
                this.data[3] = (int)(l / 10L) + this.aZy * 4;
                c03830_aeE.g(this.data);
            }
        }

        public void a(IntBuffer intBuffer, long l, boolean bl) {
            if (this.aXG == 0) {
                return;
            }
            if (bl) {
                this.aZz[3] = (int)(l / 17L) + this.aZy;
                intBuffer.put(this.aZz);
            } else {
                this.data[3] = (int)(l / 10L) + this.aZy * 4;
                intBuffer.put(this.data);
            }
        }

        public void f(ByteBuffer byteBuffer) {
            if (this.aXG == 0) {
                return;
            }
            int n = this.aZy * 4 * 10;
            int n2 = this.aXG * 4 * 10;
            ByteBuffer byteBuffer2 = byteBuffer.asReadOnlyBuffer();
            byteBuffer2.position(n);
            byteBuffer2.limit(n2 + n);
            this.aZA = GL15.glGenBuffers();
            GL15.glBindBuffer((int)34962, (int)this.aZA);
            GL15.glBufferData((int)34962, (ByteBuffer)byteBuffer2, (int)35044);
        }

        public void a(C03830_aeE c03830_aeE) {
            if (this.aXG == 0 || this.aZA == 0) {
                return;
            }
            c03830_aeE.bk(this.aZA, this.aXG * 6);
        }

        public void delete() {
            if (this.aXG == 0 || this.aZA == 0) {
                return;
            }
            GL15.glDeleteBuffers((int)this.aZA);
            this.aZA = 0;
        }
    }
}

