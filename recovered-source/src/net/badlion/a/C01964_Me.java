/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import net.badlion.a.C01903_LW;
import net.badlion.a.C01906_LZ;
import net.badlion.a.C01965_Mf;
import net.badlion.a.C01974_Mo;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.manager.buffer.C06416_g;
import net.badlion.clientcommon.util.C06924_aJ;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C01964_Me {
    private static final int aup = 100000;
    private static final C06924_aJ auq = new C06924_aJ(80000);
    public static final int aur = C01903_LW.atU * C01903_LW.atU * C01903_LW.atU;
    private static final int aus = C01903_LW.atU * C01903_LW.atU;
    public final N02783_d aut = new N02783_d();
    private Vector3i auu = new Vector3i();
    private Vector3i auv = new Vector3i();
    public final Map<Vector3i, N02782_c>[] auw = new HashMap[C01906_LZ.VALUES.length];
    private final int aux = 32;
    private final Runnable auy = auA;
    private boolean auz = false;
    public static final Runnable auA = () -> {
        int n = 32;
        GL20.glEnableVertexAttribArray((int)0);
        GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)n, (long)0L);
        GL20.glEnableVertexAttribArray((int)1);
        GL20.glVertexAttribPointer((int)1, (int)4, (int)5121, (boolean)true, (int)n, (long)12L);
        GL20.glEnableVertexAttribArray((int)2);
        GL20.glVertexAttribPointer((int)2, (int)2, (int)5126, (boolean)false, (int)n, (long)16L);
        int n2 = 0;
        if (C05125_db.getInstance().ft()) {
            n2 = 1;
        }
        GL20.glEnableVertexAttribArray((int)(3 + n2));
        GL30.glVertexAttribIPointer((int)(3 + n2), (int)2, (int)5122, (int)n, (long)24L);
        GL20.glEnableVertexAttribArray((int)(4 + n2));
        GL20.glVertexAttribPointer((int)(4 + n2), (int)4, (int)5120, (boolean)true, (int)n, (long)28L);
    };

    public void a(Vector3i vector3i, C01906_LZ c01906_LZ, ByteBuffer byteBuffer, int[] nArray) {
        Vector3i vector3i2;
        N02782_c n02782_c;
        if (!C05125_db.minecraft.isMainThread()) {
            throw new RuntimeException("World Optimisation upload must be on main thread");
        }
        if (byteBuffer.remaining() == 0) {
            return;
        }
        Map<Vector3i, N02782_c> map = this.auw[c01906_LZ.ordinal()];
        if (map == null) {
            this.auw[c01906_LZ.ordinal()] = map = new HashMap<Vector3i, N02782_c>();
        }
        if ((n02782_c = map.get(vector3i2 = C01965_Mf.i(vector3i.x, vector3i.y, vector3i.z, C01903_LW.atU))) == null) {
            n02782_c = new N02782_c(new C06416_g("world-opti-storage-vertex-" + (Object)((Object)c01906_LZ), C01906_LZ.getSizeForLayer(c01906_LZ, vector3i2), this.auy), c01906_LZ == C01906_LZ.TRANSLUCENT ? new C06416_g("world-opti-storage-indices-" + (Object)((Object)c01906_LZ), 100000L, null) : null, vector3i2);
            map.put(vector3i2, n02782_c);
        }
        int n = vector3i.x - vector3i2.x * 16 * C01903_LW.atU;
        int n2 = vector3i.y - vector3i2.y * 16 * C01903_LW.atU;
        int n3 = vector3i.z - vector3i2.z * 16 * C01903_LW.atU;
        N02781_b n02781_b = n02782_c.auH.s(vector3i.x, vector3i.y, vector3i.z);
        int n4 = byteBuffer.limit() / this.aux;
        ByteOrder byteOrder = byteBuffer.order();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        for (int i = 0; i < n4; ++i) {
            int n5 = i * this.aux;
            float f2 = byteBuffer.getFloat(n5);
            float f3 = byteBuffer.getFloat(n5 + 4);
            float f4 = byteBuffer.getFloat(n5 + 8);
            byteBuffer.putFloat(n5, f2 + (float)n);
            byteBuffer.putFloat(n5 + 4, f3 + (float)n2);
            byteBuffer.putFloat(n5 + 8, f4 + (float)n3);
        }
        byteBuffer.order(byteOrder);
        if (n02781_b != null) {
            n02781_b.e(nArray);
            C06416_g c06416_g = n02782_c.auF;
            c06416_g.a(n02781_b.auD);
            n02781_b.g(c06416_g.c(byteBuffer));
        } else {
            n02781_b = new N02781_b(nArray, n02782_c.auF.c(byteBuffer), null);
            n02782_c.auH.a(vector3i.x, vector3i.y, vector3i.z, n02781_b);
        }
        this.auz = true;
    }

    public void a(Vector3i vector3i, ByteBuffer byteBuffer, int n) {
        if (byteBuffer.remaining() == 0) {
            return;
        }
        Vector3i vector3i2 = C01965_Mf.i(vector3i.x, vector3i.y, vector3i.z, C01903_LW.atU);
        N02782_c n02782_c = this.auw[C01906_LZ.TRANSLUCENT.ordinal()].get(vector3i2);
        if (n02782_c == null) {
            n02782_c = new N02782_c(new C06416_g("world-opti-storage-vertex-" + (Object)((Object)C01906_LZ.TRANSLUCENT), C01906_LZ.getSizeForLayer(C01906_LZ.TRANSLUCENT, vector3i2), this.auy), new C06416_g("world-opti-storage-indices-" + (Object)((Object)C01906_LZ.TRANSLUCENT), 100000L, null), vector3i2);
            this.auw[C01906_LZ.TRANSLUCENT.ordinal()].put(vector3i2, n02782_c);
        }
        N02781_b n02781_b = n02782_c.auH.s(vector3i.x, vector3i.y, vector3i.z);
        byteBuffer = C01964_Me.b(byteBuffer, n);
        if (n02781_b == null) {
            n02781_b = new N02781_b(null, null, n02782_c.auG.c(byteBuffer));
            n02782_c.auH.a(vector3i.x, vector3i.y, vector3i.z, n02781_b);
        } else {
            if (n02781_b.auE != null) {
                n02782_c.auG.a(n02781_b.auE);
            }
            n02781_b.h(n02782_c.auG.c(byteBuffer));
        }
        this.auz = true;
    }

    public static ByteBuffer b(ByteBuffer byteBuffer, int n) {
        if (n == 5125) {
            return byteBuffer;
        }
        int n2 = byteBuffer.remaining();
        int n3 = C01964_Me.bH(n);
        C06924_aJ c06924_aJ = auq;
        ByteOrder byteOrder = byteBuffer.order();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        c06924_aJ.clear();
        int n4 = byteBuffer.position();
        for (int i = 0; i < n2; i += n3) {
            int n5 = 0;
            switch (n3) {
                case 1: {
                    n5 = byteBuffer.get(i + n4) & 0xFF;
                    break;
                }
                case 2: {
                    n5 = byteBuffer.getShort(i + n4) & 0xFFFF;
                }
            }
            c06924_aJ.putInt(n5);
        }
        byteBuffer.order(byteOrder);
        c06924_aJ.flip();
        return c06924_aJ.getByteBuffer();
    }

    public void a(Vector3i vector3i, C01906_LZ c01906_LZ) {
        if (!C05125_db.minecraft.isMainThread()) {
            throw new RuntimeException("World Optimisation delete must be on main thread");
        }
        Map<Vector3i, N02782_c> map = this.auw[c01906_LZ.ordinal()];
        if (map == null) {
            return;
        }
        Vector3i vector3i2 = C01965_Mf.i(vector3i.x, vector3i.y, vector3i.z, C01903_LW.atU);
        N02782_c n02782_c = map.get(vector3i2);
        if (n02782_c != null) {
            N02780_a n02780_a = n02782_c.auH;
            N02781_b n02781_b = n02780_a.s(vector3i.x, vector3i.y, vector3i.z);
            if (n02781_b == null) {
                return;
            }
            this.auz = true;
            C06416_g.N07840_a n07840_a = n02781_b.auD;
            n02782_c.auF.a(n07840_a);
            if (n02782_c.auG != null) {
                n02782_c.auG.a(n02781_b.auE);
            }
            n02780_a.t(vector3i.x, vector3i.y, vector3i.z);
            if (n02780_a.size == 0) {
                if (n02782_c.auG != null) {
                    n02782_c.auG.delete();
                }
                n02782_c.auF.delete();
                map.remove(vector3i2);
            }
        }
    }

    public void MQ() {
        C02367_UJ c02367_UJ = C05125_db.minecraft.Vk();
        if (c02367_UJ == null) {
            return;
        }
        int n = C02524_XH.w(c02367_UJ.lO()) >> 4;
        int n2 = C02524_XH.w(c02367_UJ.lQ()) >> 4;
        int n3 = C05125_db.minecraft.getGameSettings().agr() + 2;
        Vector3i vector3i = new Vector3i(n - n3, 0, n2 - n3);
        Vector3i vector3i2 = new Vector3i(n + n3, 0, n2 + n3);
        if (this.auu.equals((Object)vector3i) && this.auv.equals((Object)vector3i2)) {
            return;
        }
        this.auu = vector3i;
        this.auv = vector3i2;
        ArrayList<Vector3i> arrayList = new ArrayList<Vector3i>();
        Vector3i vector3i3 = new Vector3i();
        for (C01906_LZ c01906_LZ : C01906_LZ.VALUES) {
            Map<Vector3i, N02782_c> map = this.auw[c01906_LZ.ordinal()];
            if (map == null) continue;
            Iterator<Map.Entry<Vector3i, N02782_c>> iterator = map.entrySet().iterator();
            boolean bl = false;
            while (iterator.hasNext()) {
                N02781_b n02781_b;
                Map.Entry<Vector3i, N02782_c> entry = iterator.next();
                N02782_c n02782_c = entry.getValue();
                if (n02782_c == null) continue;
                N02780_a n02780_a = n02782_c.auH;
                N02781_b[] n02781_bArray = n02780_a.auB;
                arrayList.clear();
                int n4 = n02781_bArray.length;
                for (int i = 0; i < n4; ++i) {
                    n02781_b = n02781_bArray[i];
                    if (n02781_b == null) continue;
                    n02780_a.a(i, vector3i3);
                    if (vector3i.x <= vector3i3.x >> 4 && vector3i2.x >= vector3i3.x >> 4 && vector3i.z <= vector3i3.z >> 4 && vector3i2.z >= vector3i3.z >> 4) continue;
                    arrayList.add(new Vector3i(vector3i3.x, vector3i3.y, vector3i3.z));
                }
                if (arrayList.isEmpty()) continue;
                bl = true;
                if (arrayList.size() == n02780_a.size) {
                    if (n02782_c.auG != null) {
                        n02782_c.auG.delete();
                    }
                    n02782_c.auF.delete();
                    iterator.remove();
                    continue;
                }
                for (Vector3i vector3i4 : arrayList) {
                    n02781_b = n02780_a.s(vector3i4.x, vector3i4.y, vector3i4.z);
                    if (n02782_c.auG != null) {
                        n02782_c.auG.a(n02781_b.auE);
                    }
                    n02782_c.auF.a(n02781_b.auD);
                    n02780_a.t(vector3i4.x, vector3i4.y, vector3i4.z);
                }
            }
            if (!bl) continue;
            this.auz = true;
        }
    }

    public void Nk() {
        for (C01906_LZ c01906_LZ : C01906_LZ.VALUES) {
            Map<Vector3i, N02782_c> map = this.auw[c01906_LZ.ordinal()];
            if (map == null) continue;
            for (Map.Entry<Vector3i, N02782_c> entry : map.entrySet()) {
                N02782_c n02782_c = entry.getValue();
                if (n02782_c == null) continue;
                if (n02782_c.auG != null) {
                    n02782_c.auG.delete();
                }
                n02782_c.auF.delete();
            }
            map.clear();
        }
        this.auz = true;
    }

    public void Nl() {
        this.auz = false;
    }

    public boolean isDirty() {
        return this.auz;
    }

    public static int bH(int n) {
        switch (n) {
            case 5121: {
                return 1;
            }
            case 5123: {
                return 2;
            }
            case 5125: {
                return 4;
            }
        }
        throw new UnsupportedOperationException("Type not supported: " + n);
    }

    public static class N02783_d {
        private final LinkedList<C01974_Mo> auI = new LinkedList();

        public C01974_Mo Nu() {
            if (this.auI.isEmpty()) {
                return new C01974_Mo(16);
            }
            C01974_Mo c01974_Mo = this.auI.removeFirst();
            c01974_Mo.clear();
            return c01974_Mo;
        }

        public void a(C01974_Mo c01974_Mo) {
            this.auI.add(c01974_Mo);
        }
    }

    public static class N02781_b {
        private int[] faceVertexCount;
        private C06416_g.N07840_a auD;
        private C06416_g.N07840_a auE;
        private boolean deleted = false;

        public N02781_b(int[] nArray, C06416_g.N07840_a n07840_a, C06416_g.N07840_a n07840_a2) {
            this.faceVertexCount = nArray;
            this.auD = n07840_a;
            this.auE = n07840_a2;
        }

        public void e(int[] nArray) {
            this.faceVertexCount = nArray;
        }

        public int[] No() {
            return this.faceVertexCount;
        }

        public void g(C06416_g.N07840_a n07840_a) {
            this.auD = n07840_a;
        }

        public C06416_g.N07840_a Np() {
            return this.auD;
        }

        public void h(C06416_g.N07840_a n07840_a) {
            this.auE = n07840_a;
        }

        public C06416_g.N07840_a Nq() {
            return this.auE;
        }

        private void delete() {
            this.deleted = true;
        }

        public boolean isDeleted() {
            return this.deleted;
        }
    }

    public static class N02782_c {
        private final C06416_g auF;
        private final C06416_g auG;
        private final N02780_a auH;

        public N02782_c(C06416_g c06416_g, C06416_g c06416_g2, Vector3i vector3i) {
            this.auF = c06416_g;
            this.auG = c06416_g2;
            this.auH = new N02780_a(vector3i);
        }

        public C06416_g Nr() {
            return this.auF;
        }

        public C06416_g Ns() {
            return this.auG;
        }

        public N02780_a Nt() {
            return this.auH;
        }
    }

    public static class N02780_a {
        private final N02781_b[] auB = new N02781_b[aur];
        private final int acb;
        private final int acc;
        private final int auC;
        private int size;

        public N02780_a(Vector3i vector3i) {
            this.acb = vector3i.x * 16 * C01903_LW.atU;
            this.acc = vector3i.y * 16 * C01903_LW.atU;
            this.auC = vector3i.z * 16 * C01903_LW.atU;
        }

        public N02781_b s(int n, int n2, int n3) {
            return this.auB[this.u(n, n2, n3)];
        }

        public void a(int n, int n2, int n3, N02781_b n02781_b) {
            int n4 = this.u(n, n2, n3);
            N02781_b n02781_b2 = this.auB[n4];
            this.auB[n4] = n02781_b;
            if (n02781_b2 == null && n02781_b != null) {
                ++this.size;
            }
        }

        public void t(int n, int n2, int n3) {
            int n4 = this.u(n, n2, n3);
            N02781_b n02781_b = this.auB[n4];
            this.auB[n4] = null;
            if (n02781_b != null) {
                n02781_b.delete();
                --this.size;
            }
        }

        private int u(int n, int n2, int n3) {
            int n4 = n - this.acb >>> 4;
            int n5 = n2 - this.acc >>> 4;
            int n6 = n3 - this.auC >>> 4;
            return aus * n5 + n4 * C01903_LW.atU + n6;
        }

        public void a(int n, Vector3i vector3i) {
            int n2 = n % C01903_LW.atU;
            int n3 = n / aus;
            int n4 = n % aus / C01903_LW.atU;
            vector3i.set(this.acb + (n4 << 4), this.acc + (n3 << 4), this.auC + (n2 << 4));
        }

        public N02781_b[] Nn() {
            return this.auB;
        }
    }
}

