/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Matrix3f
 *  org.joml.Vector3f
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 *  org.joml.Vector4f
 *  org.joml.Vector4i
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.opengl.GL33
 *  org.lwjgl.opengl.GL43
 *  org.lwjgl.opengl.GL45
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.function.Function;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01904_LX;
import net.badlion.a.C01906_LZ;
import net.badlion.a.C01968_Mi;
import net.badlion.a.C01971_Ml;
import net.badlion.a.C01972_Mm;
import net.badlion.a.C01974_Mo;
import net.badlion.a.C01976_Mq;
import net.badlion.a.C01977_Mr;
import net.badlion.a.C01978_Ms;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02524_XH;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03202_aJw;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.manager.buffer.C06416_g;
import net.badlion.clientcommon.util.C06907_T;
import net.badlion.clientcommon.util.C06924_aJ;
import net.badlion.clientcommon.util.Internals;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix3f;
import org.joml.Vector3f;
import org.joml.Vector3i;
import org.joml.Vector3ic;
import org.joml.Vector4f;
import org.joml.Vector4i;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;
import org.lwjgl.opengl.GL43;
import org.lwjgl.opengl.GL45;

public class C01973_Mn
implements C01904_LX {
    public static final Logger LOGGER = LogManager.getLogger(C01973_Mn.class);
    public static final int avx = 8;
    public static final int avy = 8;
    public static final float avz = 0.001953125f;
    public static int avA = -1;
    public boolean initialized = false;
    public C06416_g avB;
    private final Map<Vector3i, N02798_b>[] auw = new HashMap[C01906_LZ.VALUES.length];
    private final int[] avC = new int[C01906_LZ.VALUES.length];
    private final List<N02800_d>[] avD = new List[C01906_LZ.VALUES.length];
    private final C06924_aJ avE = new C06924_aJ();
    private final Consumer<Boolean> atA;
    private boolean auz = false;
    private ExecutorService avF;
    private final Queue<C01972_Mm> avG = new ConcurrentLinkedQueue<C01972_Mm>();
    private int[] avH;
    private final Queue<C01974_Mo> avI = new ArrayDeque<C01974_Mo>();
    private final List<C01974_Mo> avJ = new ArrayList<C01974_Mo>();
    private int avK = 0;
    private Vector3i auu = new Vector3i();
    private Vector3i auv = new Vector3i();

    public C01973_Mn(Consumer<Boolean> consumer) {
        if (avA == -1) {
            avA = GL11.glGetInteger((int)35883);
            LOGGER.info("Max texture buffer size {}", (Object)avA);
        }
        this.atA = consumer;
        int n = this.auw.length;
        for (int i = 0; i < n; ++i) {
            this.auw[i] = new HashMap<Vector3i, N02798_b>();
            this.avD[i] = new ArrayList<N02800_d>();
        }
    }

    public void init() {
        int n;
        if (this.initialized) {
            return;
        }
        int[] nArray = this.avH = new int[14336];
        int n2 = nArray.length;
        for (n = 0; n < n2; ++n) {
            if (n % 4 != 0) continue;
            nArray[n] = 4;
        }
        this.avF = Executors.newFixedThreadPool(Math.max(Runtime.getRuntime().availableProcessors() - 1, 1));
        this.avB = new C06416_g("", 1000000L, () -> {
            GL20.glEnableVertexAttribArray((int)0);
            GL30.glVertexAttribIPointer((int)0, (int)2, (int)5125, (int)8, (long)0L);
            GL33.glVertexAttribDivisor((int)0, (int)1);
        });
        n2 = this.avC.length;
        for (n = 0; n < n2; ++n) {
            this.avC[n] = GL45.glCreateBuffers();
        }
        this.initialized = true;
    }

    @Override
    public void a(Vector3i vector3i, C01906_LZ c01906_LZ, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int n, int[] nArray) {
        if (byteBuffer == null) {
            return;
        }
        this.init();
        long l = Internals.UNSAFE.allocateMemory(byteBuffer.remaining());
        Internals.UNSAFE.copyMemory(C03202_aJw.getAddress(byteBuffer), l, byteBuffer.remaining());
        ByteBuffer byteBuffer3 = C03202_aJw.e(l, byteBuffer.remaining());
        ByteBuffer byteBuffer4 = null;
        if (byteBuffer2 != null) {
            long l2 = Internals.UNSAFE.allocateMemory(byteBuffer2.remaining());
            Internals.UNSAFE.copyMemory(C03202_aJw.getAddress(byteBuffer2), l2, byteBuffer2.remaining());
            byteBuffer4 = C03202_aJw.e(l2, byteBuffer2.remaining());
        }
        N02801_e n02801_e = byteBuffer4 == null ? new N02797_a(byteBuffer) : new N02803_g(byteBuffer4, n);
        C01968_Mi c01968_Mi = new C01968_Mi(byteBuffer3, byteBuffer4);
        this.a(vector3i, c01906_LZ, c01968_Mi, nArray, n02801_e);
    }

    public void a(Vector3i vector3i2, C01906_LZ c01906_LZ, C01968_Mi c01968_Mi, int[] nArray, N02801_e n02801_e) {
        int n = vector3i2.x >> 4;
        int n2 = vector3i2.y >> 4;
        int n3 = vector3i2.z >> 4;
        int n4 = (int)Math.floor((float)n / 8.0f);
        int n5 = (int)Math.floor((float)n2 / 8.0f);
        int n6 = (int)Math.floor((float)n3 / 8.0f);
        N02798_b n02798_b = this.auw[c01906_LZ.ordinal()].computeIfAbsent(new Vector3i(n4, n5, n6), vector3i -> new N02798_b(this::NK));
        int n7 = n - n4 * 8;
        int n8 = n2 - n5 * 8;
        int n9 = n3 - n6 * 8;
        if (c01968_Mi.auX.remaining() == 0) {
            C06416_g.N07840_a n07840_a = n02798_b.A(n7, n8, n9);
            if (n07840_a != null) {
                this.avB.a(n07840_a);
            }
            return;
        }
        int n10 = n02801_e.NB();
        if (n10 == 0) {
            C06416_g.N07840_a n07840_a = n02798_b.A(n7, n8, n9);
            if (n07840_a != null) {
                this.avB.a(n07840_a);
            }
            return;
        }
        C01971_Ml c01971_Ml = new C01971_Ml(n7, n8, n9, c01968_Mi, n02798_b, n02801_e, this.avG, c01906_LZ);
        this.avF.submit(c01971_Ml);
        ++this.avK;
    }

    public void NJ() {
        C01972_Mm c01972_Mm;
        if (this.avG.isEmpty()) {
            return;
        }
        if (this.avG.size() < this.avK / 2 && this.avG.size() < 25) {
            return;
        }
        LinkedList<C01972_Mm> linkedList = new LinkedList<C01972_Mm>();
        while ((c01972_Mm = this.avG.poll()) != null) {
            if (c01972_Mm.NI()) {
                try {
                    c01972_Mm.a(this);
                    this.auz = true;
                    continue;
                }
                finally {
                    c01972_Mm.free();
                    --this.avK;
                    continue;
                }
            }
            linkedList.add(c01972_Mm);
        }
        this.avG.addAll(linkedList);
    }

    @Override
    public void a(Vector3i vector3i, C01906_LZ c01906_LZ) {
        int n = vector3i.x >> 4;
        int n2 = vector3i.y >> 4;
        int n3 = vector3i.z >> 4;
        int n4 = (int)Math.floor((float)n / 8.0f);
        int n5 = (int)Math.floor((float)n2 / 8.0f);
        int n6 = (int)Math.floor((float)n3 / 8.0f);
        N02798_b n02798_b = this.auw[c01906_LZ.ordinal()].get(new Vector3i(n4, n5, n6));
        if (n02798_b == null) {
            return;
        }
        int n7 = n - n4 * 8;
        int n8 = n2 - n5 * 8;
        int n9 = n3 - n6 * 8;
        C06416_g.N07840_a n07840_a = n02798_b.A(n7, n8, n9);
        if (n07840_a != null) {
            this.avB.a(n07840_a);
        }
    }

    @Override
    public void MP() {
        if (!this.initialized) {
            return;
        }
        this.avB.delete();
        int n = this.auw.length;
        for (int i = 0; i < n; ++i) {
            for (N02798_b object : this.auw[i].values()) {
                object.free();
            }
            this.auw[i] = new HashMap<Vector3i, N02798_b>();
        }
        for (List<N02800_d> list : this.avD) {
            list.clear();
        }
        for (List<N02800_d> list : (List<Runnable>)this.avC) {
            GL15.glDeleteBuffers(list);
        }
        List<Runnable> list = this.avF.shutdownNow();
        Object object = list.iterator();
        while (object.hasNext()) {
            Runnable runnable = (Runnable)object.next();
            if (!(runnable instanceof C01971_Ml)) continue;
            ((C01971_Ml)runnable).free();
        }
        while ((object = this.avG.poll()) != null) {
            ((C01972_Mm)object).free();
        }
        this.avH = null;
        this.initialized = false;
        this.avK = 0;
    }

    @Override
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
        Vector3i vector3i3 = new Vector3i();
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        int n4 = C01906_LZ.VALUES.length;
        for (int i = 0; i < n4; ++i) {
            Iterator<Map.Entry<Vector3i, N02798_b>> iterator = this.auw[i].entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<Vector3i, N02798_b> entry = iterator.next();
                Vector3i vector3i4 = entry.getKey();
                Vector3i vector3i5 = new Vector3i();
                vector3i4.mul(8, vector3i5);
                N02798_b n02798_b = entry.getValue();
                C06416_g.N07840_a[] n07840_aArray = n02798_b.avO;
                arrayList.clear();
                int n5 = n02798_b.avO.length;
                for (int j = 0; j < n5; ++j) {
                    if (n07840_aArray[j] == null) continue;
                    N02798_b.b(vector3i3, j);
                    vector3i3.add((Vector3ic)vector3i5);
                    if (vector3i.x < vector3i3.x && vector3i2.x > vector3i3.x && vector3i.z < vector3i3.z && vector3i2.z > vector3i3.z) continue;
                    arrayList.add(j);
                }
                if (n02798_b.size == arrayList.size()) {
                    iterator.remove();
                    n02798_b.free();
                    continue;
                }
                for (Integer n6 : arrayList) {
                    C06416_g.N07840_a n07840_a = n02798_b.bI(n6);
                    this.avB.a(n07840_a);
                }
            }
        }
    }

    @Override
    public void a(C01974_Mo[] c01974_MoArray) {
        C02367_UJ c02367_UJ;
        int n;
        int n2;
        int n3;
        this.init();
        if (C05125_db.minecraft.getGameSettings().ahg() > 0) {
            n3 = C02524_XH.w(C06907_T.cDY / 16.0);
            n2 = C02524_XH.w(C06907_T.cDZ / 16.0);
            n = C02524_XH.w(C06907_T.cEa / 16.0);
        } else {
            c02367_UJ = C05125_db.minecraft.Vk();
            float f2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getAnimations().Zu();
            n3 = C02524_XH.w(c02367_UJ.lO() / 16.0);
            n2 = C02524_XH.w((c02367_UJ.lP() + (double)f2) / 16.0);
            n = C02524_XH.w(c02367_UJ.lQ() / 16.0);
        }
        c02367_UJ = new Vector3i();
        C01978_Ms<N02799_c> c01978_Ms = new C01978_Ms<N02799_c>();
        int n4 = C01906_LZ.VALUES.length;
        for (int i = 0; i < n4; ++i) {
            int n5;
            int n6;
            c01978_Ms.clear();
            C01974_Mo c01974_Mo = c01974_MoArray[i];
            List<N02800_d> list = this.avD[i];
            list.clear();
            if (c01974_Mo.size() == 0) continue;
            int[] nArray = c01974_Mo.data();
            float f3 = 0.125f;
            int n7 = 0;
            int n8 = c01974_Mo.size();
            while (n7 < n8) {
                int n9;
                int n10;
                int n11;
                N02798_b n02798_b;
                C06416_g.N07840_a n07840_a;
                int n12;
                int n13;
                int n14 = nArray[n7] >> 4;
                int n15 = nArray[n7 + 1] >> 4;
                n6 = nArray[n7 + 2] >> 4;
                n7 += 3;
                n5 = (int)Math.floor((float)n14 * f3);
                N02799_c n02799_c = (N02799_c)c01978_Ms.F(n5, n13 = (int)Math.floor((float)n15 * f3), n12 = (int)Math.floor((float)n6 * f3));
                if (n02799_c == null) {
                    N02798_b n02798_b2 = this.auw[i].get(c02367_UJ.set(n5, n13, n12));
                    if (n02798_b2 == null) continue;
                    C01974_Mo c01974_Mo2 = this.avI.poll();
                    if (c01974_Mo2 == null) {
                        c01974_Mo2 = new C01974_Mo(16);
                    } else {
                        c01974_Mo2.clear();
                    }
                    this.avJ.add(c01974_Mo2);
                    n02799_c = new N02799_c(n02798_b2, c01974_Mo2);
                    c01978_Ms.a(n5, n13, n12, n02799_c);
                }
                if ((n07840_a = (n02798_b = n02799_c.avo).B(n11 = n14 - n5 * 8, n10 = n15 - n13 * 8, n9 = n6 - n12 * 8)) == null) continue;
                int[] nArray2 = n02798_b.C(n11, n10, n9);
                C01974_Mo c01974_Mo3 = n02799_c.avY;
                if (nArray2 != null) {
                    int n16 = ~(n15 - n2 >>> 31) & 1;
                    int n17 = (~(n2 - n15 >>> 31) & 1) << 1;
                    int n18 = (~(n6 - n >>> 31) & 1) << 2;
                    int n19 = (~(n - n6 >>> 31) & 1) << 3;
                    int n20 = (~(n14 - n3 >>> 31) & 1) << 4;
                    int n21 = (~(n3 - n14 >>> 31) & 1) << 5;
                    int n22 = n16 | n17 | n18 | n19 | n20 | n21;
                    int n23 = (int)(n07840_a.getAddress() / 8L);
                    for (int j = 0; j < 6 && n22 > 0; n22 >>= 1, ++j) {
                        int n24 = n22 & 1;
                        int n25 = nArray2[j];
                        if (n24 * n25 > 0) {
                            c01974_Mo3.l(4, n25, 0, n23);
                        }
                        n23 += n25;
                    }
                    if (nArray2[6] == 0) continue;
                    c01974_Mo3.l(4, nArray2[6], 0, n23);
                    continue;
                }
                c01974_Mo3.l(4, (int)(n07840_a.getSize() / 8L), 0, (int)(n07840_a.getAddress() / 8L));
            }
            C06924_aJ c06924_aJ = this.avE;
            C01978_Ms.N02811_a n02811_a = c01978_Ms.NW();
            c06924_aJ.clear();
            while (n02811_a.hasNext()) {
                Vector3i vector3i = n02811_a.NX();
                N02799_c n02799_c = (N02799_c)n02811_a.next();
                n6 = n02799_c.avY.size();
                if (n6 == 0) continue;
                n5 = c06924_aJ.getByteBuffer().position();
                c06924_aJ.g(n02799_c.avY.data(), 0, n6);
                c06924_aJ.getByteBuffer().position(n5 + n6 * 4);
                N02800_d n02800_d = new N02800_d(n5, n6 / 4, new Vector3i((Vector3ic)vector3i), n02799_c.avo);
                list.add(n02800_d);
            }
            c06924_aJ.flip();
            GL45.glNamedBufferData((int)this.avC[i], (ByteBuffer)c06924_aJ.getByteBuffer(), (int)35044);
            this.avI.addAll(this.avJ);
            this.avJ.clear();
        }
    }

    @Override
    public void a(C01906_LZ c01906_LZ, int n, double d2, double d3, double d4, boolean bl) {
        List<N02800_d> list;
        this.init();
        if (c01906_LZ == C01906_LZ.SOLID) {
            this.NJ();
            if (this.auz) {
                this.atA.accept(false);
                this.auz = false;
            }
        }
        if ((list = this.avD[c01906_LZ.ordinal()]).isEmpty()) {
            return;
        }
        GL15.glBindBuffer((int)36671, (int)this.avC[c01906_LZ.ordinal()]);
        GL30.glBindVertexArray((int)this.avB.MC());
        for (N02800_d n02800_d : list) {
            N02798_b n02798_b = n02800_d.avo;
            GL45.glBindTextureUnit((int)1, (int)n02798_b.avV.NT());
            GL45.glBindTextureUnit((int)3, (int)n02798_b.avU.NT());
            GL45.glBindTextureUnit((int)4, (int)n02798_b.avT.NT());
            GL45.glBindTextureUnit((int)5, (int)n02798_b.avS.NT());
            Vector3i vector3i = n02800_d.avZ;
            int n2 = vector3i.x * 16 * 8;
            int n3 = vector3i.y * 16 * 8;
            int n4 = vector3i.z * 16 * 8;
            GL20.glUniform3f((int)n, (float)((float)((double)n2 - d2)), (float)((float)((double)n3 - d3)), (float)((float)((double)n4 - d4)));
            GL43.glMultiDrawArraysIndirect((int)5, (long)n02800_d.offset, (int)n02800_d.atL, (int)16);
        }
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        GL15.glBindBuffer((int)36671, (int)0);
        GL45.glBindTextureUnit((int)1, (int)0);
        GL45.glBindTextureUnit((int)3, (int)0);
        GL45.glBindTextureUnit((int)4, (int)0);
        GL45.glBindTextureUnit((int)5, (int)0);
    }

    @Override
    public List<String> MR() {
        return Collections.emptyList();
    }

    public static float bD(float f2) {
        return (float)Math.round(f2 / 0.001953125f) * 0.001953125f;
    }

    public static byte bE(float f2) {
        return (byte)((int)(C02524_XH.v(f2, -1.0f, 1.0f) * 127.0f) & 0xFF);
    }

    public static void a(IntBuffer intBuffer, int n, int n2, int n3, int n4) {
        n2 &= 0x3F;
        n3 &= 0x3F;
        intBuffer.put((n2 <<= 26) | (n &= 0x3FFFFFF));
        intBuffer.put((n3 <<= 26) | (n4 &= 0x3FFFFFF));
    }

    public void NK() {
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        betterFramesConfig.getExperimentalWorldOptimizations().setValue(false);
        C05125_db.jr.onSettingsChanged();
        C05125_db.minecraft.Vh();
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Experimental chunk optimizations disabled!", new Object[0])).lN(C01883_LC.b("Color or texture buffers overflowed!", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
    }

    public static void a(IntBuffer intBuffer, N02802_f n02802_f, int n, int n2) {
        int n3 = n02802_f.awe[0] != n02802_f.awe[2] ? 1 : 0;
        int n4 = n3 << 31 | (n &= Short.MAX_VALUE) << 16 | (n2 &= 0xFFFF);
        intBuffer.put(n4);
        intBuffer.put(n02802_f.asr);
    }

    public static int a(Pair<Float, Float> pair, C01976_Mq c01976_Mq, Matrix3f matrix3f, Vector3f vector3f, int n) {
        float f2 = pair.getA().floatValue();
        float f3 = pair.getB().floatValue();
        float[] fArray = c01976_Mq.amn;
        vector3f.set(fArray[0], fArray[1], fArray[2]);
        matrix3f.transform(vector3f);
        int n2 = Math.round(Math.abs(vector3f.x - f2));
        int n3 = Math.round(Math.abs(vector3f.y - f3));
        int n4 = n3 * n + n2;
        vector3f.set(fArray[3], fArray[4], fArray[5]);
        matrix3f.transform(vector3f);
        n2 = Math.round(Math.abs(vector3f.x - f2));
        n3 = Math.round(Math.abs(vector3f.y - f3));
        int n5 = n3 * n + n2;
        vector3f.set(fArray[6], fArray[7], fArray[8]);
        matrix3f.transform(vector3f);
        n2 = Math.round(Math.abs(vector3f.x - f2));
        n3 = Math.round(Math.abs(vector3f.y - f3));
        int n6 = n3 * n + n2;
        vector3f.set(fArray[9], fArray[10], fArray[11]);
        matrix3f.transform(vector3f);
        n2 = Math.round(Math.abs(vector3f.x - f2));
        n3 = Math.round(Math.abs(vector3f.y - f3));
        int n7 = n3 * n + n2;
        return Math.min(Math.min(n4, n5), Math.min(n6, n7));
    }

    public static Pair<Float, Float> a(C01976_Mq c01976_Mq, Matrix3f matrix3f, Vector3f vector3f, int n) {
        float[] fArray = c01976_Mq.amn;
        int n2 = n * 3;
        vector3f.set(fArray[n2], fArray[n2 + 1], fArray[n2 + 2]);
        matrix3f.transform(vector3f);
        return Pair.of(Float.valueOf(vector3f.x), Float.valueOf(vector3f.y));
    }

    public static int a(C01976_Mq.N02808_a n02808_a, Matrix3f matrix3f, Vector3f vector3f) {
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        boolean bl = false;
        float[] fArray = n02808_a.amn;
        for (int i = 0; i < 4; ++i) {
            int n = i * 3;
            vector3f.set(fArray[n], fArray[n + 1], fArray[n + 2]);
            matrix3f.transform(vector3f);
            if (!bl) {
                f2 = vector3f.x;
                f3 = vector3f.y;
                f4 = vector3f.x;
                f5 = vector3f.y;
                bl = true;
                continue;
            }
            f2 = Math.min(vector3f.x, f2);
            f3 = Math.min(vector3f.y, f3);
            f4 = Math.max(vector3f.x, f4);
            f5 = Math.max(vector3f.y, f5);
        }
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        boolean bl2 = false;
        fArray = n02808_a.awn.get((int)0).amn;
        for (int i = 0; i < 4; ++i) {
            int n = i * 3;
            vector3f.set(fArray[n], fArray[n + 1], fArray[n + 2]);
            matrix3f.transform(vector3f);
            if (!bl2) {
                f6 = vector3f.x;
                f7 = vector3f.y;
                f8 = vector3f.x;
                f9 = vector3f.y;
                bl2 = true;
                continue;
            }
            f6 = Math.min(vector3f.x, f6);
            f7 = Math.min(vector3f.y, f7);
            f8 = Math.max(vector3f.x, f8);
            f9 = Math.max(vector3f.y, f9);
        }
        float f10 = f4 - f2;
        float f11 = f5 - f3;
        float f12 = f8 - f6;
        float f13 = f9 - f7;
        int n = Math.round(f10 / f12);
        int n2 = Math.round(f11 / f13);
        return (n & 0xFFFF) << 16 | n2 & 0xFFFF;
    }

    public static List<String> Nf() {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (!C05125_db.iW.aeH()) {
            arrayList.add(C01883_LC.b("Your machine does not support opengl 4.5", new Object[0]));
        }
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getWorldOptimization().getValue().booleanValue()) {
            arrayList.add(C01883_LC.b("Chunk Optimizations must be enabled.", new Object[0]));
        }
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getShaders().isEnabled()) {
            arrayList.add(C01883_LC.b("BLC Shaders is active", new Object[0]));
        }
        if (C02470_WG.aie()) {
            arrayList.add(C01883_LC.b("Render Regions is active", new Object[0]));
        }
        if (C02470_WG.aig()) {
            arrayList.add(C01883_LC.b("Shaders is active", new Object[0]));
        }
        if (C02470_WG.aif()) {
            arrayList.add(C01883_LC.b("Antialiasing is active", new Object[0]));
        }
        if (C02470_WG.aii()) {
            arrayList.add(C01883_LC.b("Anisotropic Filtering is active", new Object[0]));
        }
        return arrayList;
    }

    public static class N02799_c {
        public N02798_b avo;
        public C01974_Mo avY;

        public N02799_c(N02798_b n02798_b, C01974_Mo c01974_Mo) {
            this.avo = n02798_b;
            this.avY = c01974_Mo;
        }
    }

    public static class N02802_f {
        public int awa;
        public int awb;
        public int awc;
        public int awd;
        public int asr;
        public float[] awe;

        public N02802_f(int n, int n2, int n3, int n4, int n5, float[] fArray) {
            this.awa = n;
            this.awb = n2;
            this.awc = n3;
            this.awd = n4;
            this.asr = n5;
            this.awe = fArray;
        }
    }

    public static class N02800_d {
        public final long offset;
        public final int atL;
        public final Vector3i avZ;
        public N02798_b avo;

        public N02800_d(long l, int n, Vector3i vector3i, N02798_b n02798_b) {
            this.offset = l;
            this.atL = n;
            this.avZ = vector3i;
            this.avo = n02798_b;
        }
    }

    public static class N02797_a
    implements N02801_e {
        int offset;
        int avL;

        public N02797_a(ByteBuffer byteBuffer) {
            int n = byteBuffer.remaining() / 32;
            this.avL = n / 4;
        }

        @Override
        public int getOffset() {
            return this.offset;
        }

        @Override
        public void NL() {
            this.offset += 128;
        }

        @Override
        public int NB() {
            return this.avL;
        }
    }

    public static class N02803_g
    implements N02801_e {
        private final Function<Integer, Integer> awf;
        int avL;
        int awg;

        public N02803_g(ByteBuffer byteBuffer, int n2) {
            switch (n2) {
                case 5121: {
                    this.awf = n -> byteBuffer.get((int)n) & 0xFF;
                    this.avL = byteBuffer.remaining() / 6;
                    break;
                }
                case 5123: {
                    this.awf = n -> byteBuffer.getShort(n * 2) & 0xFFFF;
                    this.avL = byteBuffer.remaining() / 12;
                    break;
                }
                case 5125: {
                    this.awf = n -> byteBuffer.getInt(n * 4);
                    this.avL = byteBuffer.remaining() / 24;
                    break;
                }
                default: {
                    throw new RuntimeException("Invalid index type " + n2);
                }
            }
        }

        @Override
        public int getOffset() {
            int n = this.awf.apply(this.awg * 6);
            return n * 32;
        }

        @Override
        public void NL() {
            ++this.awg;
        }

        @Override
        public int NB() {
            return this.avL;
        }
    }

    public static interface N02801_e {
        public int getOffset();

        public void NL();

        public int NB();
    }

    public static class N02798_b {
        public static final int avM = 64;
        public static final int avN = 512;
        private final C06416_g.N07840_a[] avO = new C06416_g.N07840_a[512];
        private final int[][] avP = new int[512][];
        private final int[] avQ = new int[512];
        private final int[] avR = new int[512];
        public final C01977_Mr avS;
        public final C01977_Mr avT;
        public final C01977_Mr avU;
        public final C01977_Mr avV;
        private final Map<Vector4f, Integer> avW = new HashMap<Vector4f, Integer>();
        private final Map<Vector4i, Integer> avX = new HashMap<Vector4i, Integer>();
        private final ReentrantLock arC = new ReentrantLock();
        public long avw = 0L;
        public long ie = 0L;
        public int size = 0;

        public N02798_b(Runnable runnable) {
            this.avS = new C01977_Mr(33340, 131072, avA, runnable);
            this.avT = new C01977_Mr(34837, 393216, avA, runnable);
            this.avV = new C01977_Mr(34836, 0x100000, 0x100000, runnable);
            this.avU = new C01977_Mr(36208, 524288, 524288, runnable);
            Arrays.fill(this.avQ, -1);
            Arrays.fill(this.avR, -1);
        }

        public int j(int n, int n2, int n3, int n4) {
            int n5;
            int n6 = N02798_b.D(n, n2, n3);
            int n7 = this.avQ[n6];
            if (n7 != -1) {
                this.avS.bM(n7);
            }
            this.avQ[n6] = n5 = this.avS.bK(n4 * 8);
            return n5;
        }

        public int k(int n, int n2, int n3, int n4) {
            int n5;
            int n6 = N02798_b.D(n, n2, n3);
            int n7 = this.avR[n6];
            if (n7 != -1) {
                this.avT.bM(n7);
            }
            this.avR[n6] = n5 = this.avT.bK(n4 * 48);
            return n5;
        }

        public C06416_g.N07840_a A(int n, int n2, int n3) {
            return this.bI(N02798_b.D(n, n2, n3));
        }

        public C06416_g.N07840_a bI(int n) {
            int n2;
            C06416_g.N07840_a n07840_a = this.avO[n];
            if (n07840_a != null) {
                --this.size;
            }
            this.avO[n] = null;
            this.avP[n] = null;
            int n3 = this.avQ[n];
            if (n3 != -1) {
                this.avQ[n] = -1;
                this.avS.bM(n3);
            }
            if ((n2 = this.avR[n]) != -1) {
                this.avR[n] = -1;
                this.avT.bM(n2);
            }
            return n07840_a;
        }

        public C06416_g.N07840_a B(int n, int n2, int n3) {
            int n4 = N02798_b.D(n, n2, n3);
            return this.avO[n4];
        }

        public void a(int n, int n2, int n3, C06416_g.N07840_a n07840_a) {
            int n4 = N02798_b.D(n, n2, n3);
            boolean bl = this.avO[n4] != null;
            this.avO[n4] = n07840_a;
            if (!bl) {
                ++this.size;
            }
        }

        public int[] C(int n, int n2, int n3) {
            int n4 = N02798_b.D(n, n2, n3);
            return this.avP[n4];
        }

        public void a(int n, int n2, int n3, int[] nArray) {
            int n4 = N02798_b.D(n, n2, n3);
            this.avP[n4] = nArray;
        }

        private static int D(int n, int n2, int n3) {
            return n2 * 64 + n3 * 8 + n;
        }

        public static void b(Vector3i vector3i, int n) {
            int n2 = n % 64;
            vector3i.x = n2 % 8;
            vector3i.y = n / 64;
            vector3i.z = n2 / 8;
        }

        public void free() {
            this.avS.delete();
            this.avT.delete();
            this.avU.delete();
            this.avV.delete();
            this.avW.clear();
            this.avX.clear();
        }

        public Map<Vector4i, Integer> NM() {
            return this.avX;
        }

        public Map<Vector4f, Integer> NN() {
            return this.avW;
        }

        public void lock() {
            this.arC.lock();
        }

        public void release() {
            this.arC.unlock();
        }
    }
}

