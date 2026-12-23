/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix3f
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector3ic
 *  org.joml.Vector4f
 *  org.joml.Vector4i
 *  org.joml.Vector4ic
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.C01906_LZ;
import net.badlion.a.C01968_Mi;
import net.badlion.a.C01969_Mj;
import net.badlion.a.C01972_Mm;
import net.badlion.a.C01973_Mn;
import net.badlion.a.C01976_Mq;
import net.badlion.a.C03202_aJw;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.util.Pair;
import org.joml.Matrix3f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector3ic;
import org.joml.Vector4f;
import org.joml.Vector4i;
import org.joml.Vector4ic;

public class C01971_Ml
implements Runnable {
    private final int avk;
    private final int avl;
    private final int avm;
    private final C01968_Mi avn;
    private final C01973_Mn.N02798_b avo;
    private final C01973_Mn.N02801_e avp;
    private final Queue<C01972_Mm> avq;
    private final C01906_LZ atD;

    public C01971_Ml(int n, int n2, int n3, C01968_Mi c01968_Mi, C01973_Mn.N02798_b n02798_b, C01973_Mn.N02801_e n02801_e, Queue<C01972_Mm> queue, C01906_LZ c01906_LZ) {
        this.avk = n;
        this.avl = n2;
        this.avm = n3;
        this.avn = c01968_Mi;
        this.avo = n02798_b;
        this.avp = n02801_e;
        this.avq = queue;
        this.atD = c01906_LZ;
    }

    @Override
    public void run() {
        try {
            this.NH();
        }
        finally {
            this.free();
        }
    }

    public void NH() {
        int n;
        float f2;
        int n2;
        int n3;
        ByteBuffer byteBuffer = this.avn.auX;
        C01973_Mn.N02801_e n02801_e = this.avp;
        C01969_Mj c01969_Mj = new C01969_Mj();
        LinkedList<Vector4f> linkedList = new LinkedList<Vector4f>();
        LinkedList<Vector4i> linkedList2 = new LinkedList<Vector4i>();
        int n4 = this.avk;
        int n5 = this.avl;
        int n6 = this.avm;
        float[] fArray = new float[12];
        C01976_Mq c01976_Mq2 = new C01976_Mq(fArray);
        int n7 = byteBuffer.position();
        int n8 = n02801_e.NB();
        float[] fArray2 = new float[32];
        FloatBuffer floatBuffer = byteBuffer.asFloatBuffer();
        for (n3 = 0; n3 < n8; ++n3) {
            int n9 = n7 + n02801_e.getOffset();
            floatBuffer.position(n9 / 4);
            floatBuffer.get(fArray2);
            float f3 = C01973_Mn.bD(fArray2[0]);
            float f4 = C01973_Mn.bD(fArray2[1]);
            float f5 = C01973_Mn.bD(fArray2[2]);
            n2 = byteBuffer.getInt(n9 + 12);
            float f6 = fArray2[4];
            float f7 = fArray2[5];
            int n10 = byteBuffer.getShort(n9 + 24) >> 4 & 0xF;
            int n11 = byteBuffer.getShort(n9 + 26) >> 4 & 0xF;
            float f8 = C01973_Mn.bD(fArray2[8]);
            float f9 = C01973_Mn.bD(fArray2[9]);
            float f10 = C01973_Mn.bD(fArray2[10]);
            int n12 = byteBuffer.getInt((n9 += 32) + 12);
            float f11 = fArray2[12];
            float f12 = fArray2[13];
            int n13 = byteBuffer.getShort(n9 + 24) >> 4 & 0xF;
            int n14 = byteBuffer.getShort(n9 + 26) >> 4 & 0xF;
            float f13 = C01973_Mn.bD(fArray2[16]);
            float f14 = C01973_Mn.bD(fArray2[17]);
            float f15 = C01973_Mn.bD(fArray2[18]);
            int n15 = byteBuffer.getInt((n9 += 32) + 12);
            float f16 = fArray2[20];
            f2 = fArray2[21];
            int n16 = byteBuffer.getShort(n9 + 24) >> 4 & 0xF;
            n = byteBuffer.getShort(n9 + 26) >> 4 & 0xF;
            float f17 = C01973_Mn.bD(fArray2[24]);
            float f18 = C01973_Mn.bD(fArray2[25]);
            float f19 = C01973_Mn.bD(fArray2[26]);
            int n17 = byteBuffer.getInt((n9 += 32) + 12);
            float f20 = fArray2[28];
            float f21 = fArray2[29];
            int n18 = byteBuffer.getShort(n9 + 24) >> 4 & 0xF;
            int n19 = byteBuffer.getShort(n9 + 26) >> 4 & 0xF;
            fArray[0] = f3 + (float)(n4 << 4);
            fArray[1] = f4 + (float)(n5 << 4);
            fArray[2] = f5 + (float)(n6 << 4);
            fArray[3] = f8 + (float)(n4 << 4);
            fArray[4] = f9 + (float)(n5 << 4);
            fArray[5] = f10 + (float)(n6 << 4);
            fArray[6] = f13 + (float)(n4 << 4);
            fArray[7] = f14 + (float)(n5 << 4);
            fArray[8] = f15 + (float)(n6 << 4);
            fArray[9] = f17 + (float)(n4 << 4);
            fArray[10] = f18 + (float)(n5 << 4);
            fArray[11] = f19 + (float)(n6 << 4);
            C01976_Mq c01976_Mq3 = c01976_Mq2.NS();
            int n20 = n10 << 28 | n11 << 24 | n13 << 20 | n14 << 16 | n16 << 12 | n << 8 | n18 << 4 | n19;
            c01976_Mq3.awl = new C01973_Mn.N02802_f(n2, n12, n15, n17, n20, new float[]{f6, f7, f11, f12, f16, f2, f20, f21});
            c01969_Mj.a(c01976_Mq3);
            n02801_e.NL();
        }
        n3 = c01969_Mj.NB();
        ByteBuffer byteBuffer2 = this.createByteBuffer(n3 * 2 * 4);
        IntBuffer intBuffer = byteBuffer2.asIntBuffer();
        int n21 = 0;
        FloatBuffer floatBuffer2 = this.createFloatBuffer(12 * n3);
        n2 = c01969_Mj.NC();
        int n22 = 0;
        IntBuffer intBuffer2 = this.createIntBuffer(n2 * 2);
        Matrix3f matrix3f = new Matrix3f();
        Vector3f vector3f = new Vector3f();
        List<C01976_Mq> list = this.a(c01969_Mj);
        Vector3f vector3f2 = new Vector3f();
        int[] nArray = null;
        if (this.atD != C01906_LZ.TRANSLUCENT) {
            nArray = new int[7];
            list.sort(Comparator.comparingInt(c01976_Mq -> {
                Vector3f vector3f2 = c01976_Mq.NR();
                int n = 6;
                int n2 = RenderDirection.VALUES.length;
                for (int i = 0; i < n2; ++i) {
                    RenderDirection renderDirection = RenderDirection.VALUES[i];
                    if (!(vector3f2.set((Vector3ic)renderDirection.getVector()).dot((Vector3fc)vector3f2) > 0.999f)) continue;
                    n = i;
                    break;
                }
                c01976_Mq.awm = n;
                return n;
            }));
            for (C01976_Mq c01976_Mq4 : list) {
                int n23 = c01976_Mq4.awm;
                nArray[n23] = nArray[n23] + 1;
            }
        }
        Map<Vector4i, Integer> map = this.avo.NM();
        Map<Vector4f, Integer> map2 = this.avo.NN();
        Vector4i vector4i = new Vector4i();
        this.avo.lock();
        long l = this.avo.avw++;
        for (C01976_Mq c01976_Mq5 : list) {
            Object object;
            Object object2;
            if (c01976_Mq5 instanceof C01976_Mq.N02808_a) {
                object2 = (C01976_Mq.N02808_a)c01976_Mq5;
                object = ((C01976_Mq)object2).NR();
                matrix3f.identity();
                float f22 = (float)Math.toDegrees(Math.atan2(object.z, object.x)) - 90.0f;
                f2 = (float)Math.toDegrees(Math.asin(object.y));
                if (Math.abs(f2) != 90.0f) {
                    matrix3f.rotateY((float)Math.toRadians(-f22));
                }
                matrix3f.rotateX((float)Math.toRadians(-f2));
                matrix3f.invert();
                float[] fArray3 = ((C01976_Mq.N02808_a)object2).amn;
                n = C01973_Mn.a((C01976_Mq.N02808_a)object2, matrix3f, vector3f);
                int n24 = n >> 16;
                int n25 = n & 0xFFFF;
                Pair<Float, Float> pair = C01973_Mn.a((C01976_Mq)object2, matrix3f, vector3f, 0);
                ((C01976_Mq.N02808_a)object2).awn.sort(Comparator.comparingInt(c01976_Mq -> C01973_Mn.a(pair, c01976_Mq, matrix3f, vector3f, n24)));
                floatBuffer2.put(fArray3);
                C01973_Mn.a(intBuffer, n21++, n24, n25, n22);
                for (C01976_Mq c01976_Mq6 : ((C01976_Mq.N02808_a)object2).awn) {
                    C01973_Mn.N02802_f n02802_f = c01976_Mq6.awl;
                    vector4i.set(n02802_f.awa, n02802_f.awb, n02802_f.awc, n02802_f.awd);
                    Integer n26 = map.get(vector4i);
                    if (n26 == null) {
                        n26 = map.size();
                        Vector4i vector4i2 = new Vector4i((Vector4ic)vector4i);
                        map.put(vector4i2, n26);
                        linkedList2.add(vector4i2);
                    }
                    C01973_Mn.a(intBuffer2, n02802_f, n26, this.a(c01976_Mq6.awl.awe, linkedList, map2));
                }
                n22 += ((C01976_Mq.N02808_a)object2).awn.size();
                continue;
            }
            floatBuffer2.put(c01976_Mq5.amn);
            C01973_Mn.a(intBuffer, n21++, 1, 1, n22++);
            object2 = c01976_Mq5.awl;
            vector4i.set(((C01973_Mn.N02802_f)object2).awa, ((C01973_Mn.N02802_f)object2).awb, ((C01973_Mn.N02802_f)object2).awc, ((C01973_Mn.N02802_f)object2).awd);
            object = map.get(vector4i);
            if (object == null) {
                object = map.size();
                Vector4i vector4i3 = new Vector4i((Vector4ic)vector4i);
                map.put(vector4i3, (Integer)object);
                linkedList2.add(vector4i3);
            }
            C01973_Mn.a(intBuffer2, (C01973_Mn.N02802_f)object2, object.intValue(), this.a(c01976_Mq5.awl.awe, linkedList, map2));
        }
        this.avo.release();
        floatBuffer2.clear();
        intBuffer2.clear();
        Object object = null;
        if (!linkedList.isEmpty()) {
            object = this.createFloatBuffer(linkedList.size() * 4);
            int n27 = 0;
            for (Vector4f vector4f : linkedList) {
                vector4f.get(n27, (FloatBuffer)object);
                n27 += 4;
            }
        }
        IntBuffer intBuffer3 = null;
        if (!linkedList2.isEmpty()) {
            intBuffer3 = this.createIntBuffer(linkedList2.size() * 4);
            int n28 = 0;
            for (Vector4i vector4i4 : linkedList2) {
                vector4i4.get(n28, intBuffer3);
                n28 += 4;
            }
        }
        C01972_Mm c01972_Mm = new C01972_Mm(n4, n5, n6, byteBuffer2, intBuffer3, (FloatBuffer)object, floatBuffer2, intBuffer2, this.avo, nArray, l);
        this.avq.add(c01972_Mm);
    }

    public int a(float[] fArray, List<Vector4f> list, Map<Vector4f, Integer> map) {
        Vector4f vector4f = new Vector4f(fArray[0], fArray[1], fArray[4], fArray[5]);
        Integer n = map.get(vector4f);
        if (n == null) {
            n = map.size();
            map.put(vector4f, n);
            list.add(vector4f);
        }
        return n;
    }

    private List<C01976_Mq> a(C01969_Mj c01969_Mj) {
        C01969_Mj c01969_Mj2 = c01969_Mj;
        Stream stream = null;
        do {
            stream = stream == null ? c01969_Mj2.ave.stream() : Stream.concat(stream, c01969_Mj2.ave.stream());
        } while ((c01969_Mj2 = c01969_Mj2.avf) != null);
        return stream.collect(Collectors.toList());
    }

    private ByteBuffer createByteBuffer(int n) {
        return C03202_aJw.iJ(n);
    }

    private FloatBuffer createFloatBuffer(int n) {
        return C03202_aJw.iJ(n * 4).asFloatBuffer();
    }

    private IntBuffer createIntBuffer(int n) {
        return C03202_aJw.iJ(n * 4).asIntBuffer();
    }

    public void free() {
        this.avn.free();
    }
}

