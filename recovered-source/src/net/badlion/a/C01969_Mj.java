/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import net.badlion.a.C01976_Mq;
import org.joml.Vector3fc;

public class C01969_Mj {
    private final N02791_c ava = new N02791_c(null, 0);
    private final N02791_c avb = new N02791_c(null, 0);
    private final N02791_c avc = new N02791_c(null, 0);
    public final Map<N02789_a, List<C01976_Mq>> avd = new HashMap<N02789_a, List<C01976_Mq>>();
    public final Set<C01976_Mq> ave = new LinkedHashSet<C01976_Mq>();
    public C01969_Mj avf;

    public void a(C01976_Mq c01976_Mq) {
        N02791_c n02791_c = this.ava;
        N02791_c n02791_c2 = this.avb;
        Map<N02789_a, List<C01976_Mq>> map = this.avd;
        n02791_c.a(c01976_Mq, 0);
        List<C01976_Mq> list = map.get(n02791_c);
        if (list != null) {
            n02791_c2.a(c01976_Mq, 2);
            switch (this.a(n02791_c, list, c01976_Mq, n02791_c2)) {
                case MERGED: {
                    return;
                }
                case OVERLAY: {
                    this.b(c01976_Mq);
                    return;
                }
            }
        }
        n02791_c.a(c01976_Mq, 1);
        list = map.get(n02791_c);
        if (list != null) {
            n02791_c2.a(c01976_Mq, 3);
            switch (this.a(n02791_c, list, c01976_Mq, n02791_c2)) {
                case MERGED: {
                    return;
                }
                case OVERLAY: {
                    this.b(c01976_Mq);
                    return;
                }
            }
        }
        n02791_c.a(c01976_Mq, 2);
        list = map.get(n02791_c);
        if (list != null) {
            n02791_c2.a(c01976_Mq, 0);
            switch (this.a(n02791_c, list, c01976_Mq, n02791_c2)) {
                case MERGED: {
                    return;
                }
                case OVERLAY: {
                    this.b(c01976_Mq);
                    return;
                }
            }
        }
        n02791_c.a(c01976_Mq, 3);
        list = map.get(n02791_c);
        if (list != null) {
            n02791_c2.a(c01976_Mq, 1);
            switch (this.a(n02791_c, list, c01976_Mq, n02791_c2)) {
                case MERGED: {
                    return;
                }
                case OVERLAY: {
                    this.b(c01976_Mq);
                    return;
                }
            }
        }
        BiFunction<? super N02789_a, ? super List<C01976_Mq>, ? extends List<C01976_Mq>> biFunction = C01969_Mj.c(c01976_Mq);
        map.compute(n02791_c.a(c01976_Mq, 0).NG(), biFunction);
        map.compute(n02791_c.a(c01976_Mq, 1).NG(), biFunction);
        map.compute(n02791_c.a(c01976_Mq, 2).NG(), biFunction);
        map.compute(n02791_c.a(c01976_Mq, 3).NG(), biFunction);
        this.ave.add(c01976_Mq);
    }

    private N02792_d a(N02789_a n02789_a, List<C01976_Mq> list, C01976_Mq c01976_Mq, N02789_a n02789_a2) {
        int f2;
        C01976_Mq object2 = null;
        for (C01976_Mq object3 : list) {
            f2 = object3.NR().dot((Vector3fc)c01976_Mq.NR()) > 0.999f ? 1 : 0;
            boolean f3 = C01969_Mj.a(object3, c01976_Mq);
            if (f2 == 0 || !f3) continue;
            object2 = object3;
            break;
        }
        if (object2 == null) {
            return N02792_d.FAILED;
        }
        int n2 = -1;
        N02791_c n02791_c = this.avc;
        for (f2 = 0; f2 < 4; ++f2) {
            n02791_c.a(object2, f2);
            if (!n02791_c.equals(n02789_a)) continue;
            n2 = f2;
            break;
        }
        if (n2 == -1) {
            throw new RuntimeException("Failed to get edge index");
        }
        float f3 = Math.min(n02789_a.x(), n02789_a.ND());
        float f4 = Math.min(n02789_a.y(), n02789_a.NE());
        float f5 = Math.min(n02789_a.z(), n02789_a.NF());
        float f6 = Math.min(n02789_a2.x(), n02789_a2.ND()) - f3;
        float f7 = Math.min(n02789_a2.y(), n02789_a2.NE()) - f4;
        float f8 = Math.min(n02789_a2.z(), n02789_a2.NF()) - f5;
        float f9 = f6 * f6 + f7 * f7 + f8 * f8;
        N02791_c n02791_c2 = n02791_c.a(object2, (n2 + 2) % 4);
        float f10 = Math.min(n02791_c2.x(), n02791_c2.ND()) - f3;
        float f11 = Math.min(n02791_c2.y(), n02791_c2.NE()) - f4;
        float f12 = Math.min(n02791_c2.z(), n02791_c2.NF()) - f5;
        float f13 = f10 * f10 + f11 * f11 + f12 * f12;
        float f14 = f6 * f10 + f7 * f11 + f8 * f12;
        if (f13 >= f9 && f14 > 0.0f) {
            return N02792_d.OVERLAY;
        }
        this.ave.remove(object2);
        for (int n02808_a = 0; n02808_a < 4; ++n02808_a) {
            this.a(n02791_c.a(object2, n02808_a), object2);
        }
        n02791_c2 = n02791_c.a(object2, (n2 + 2) % 4);
        C01976_Mq.N02808_a n02808_a = !(object2 instanceof C01976_Mq.N02808_a) ? new C01976_Mq.N02808_a(object2) : (C01976_Mq.N02808_a)object2;
        n02808_a.e(c01976_Mq);
        float[] fArray = n02808_a.amn;
        switch (n02791_c2.avj) {
            case 0: {
                fArray[0] = n02791_c2.x();
                fArray[1] = n02791_c2.y();
                fArray[2] = n02791_c2.z();
                fArray[3] = n02791_c2.ND();
                fArray[4] = n02791_c2.NE();
                fArray[5] = n02791_c2.NF();
                fArray[6] = n02789_a2.x();
                fArray[7] = n02789_a2.y();
                fArray[8] = n02789_a2.z();
                fArray[9] = n02789_a2.ND();
                fArray[10] = n02789_a2.NE();
                fArray[11] = n02789_a2.NF();
                break;
            }
            case 1: {
                fArray[0] = n02789_a2.ND();
                fArray[1] = n02789_a2.NE();
                fArray[2] = n02789_a2.NF();
                fArray[3] = n02791_c2.x();
                fArray[4] = n02791_c2.y();
                fArray[5] = n02791_c2.z();
                fArray[6] = n02791_c2.ND();
                fArray[7] = n02791_c2.NE();
                fArray[8] = n02791_c2.NF();
                fArray[9] = n02789_a2.x();
                fArray[10] = n02789_a2.y();
                fArray[11] = n02789_a2.z();
                break;
            }
            case 2: {
                fArray[0] = n02789_a2.x();
                fArray[1] = n02789_a2.y();
                fArray[2] = n02789_a2.z();
                fArray[3] = n02789_a2.ND();
                fArray[4] = n02789_a2.NE();
                fArray[5] = n02789_a2.NF();
                fArray[6] = n02791_c2.x();
                fArray[7] = n02791_c2.y();
                fArray[8] = n02791_c2.z();
                fArray[9] = n02791_c2.ND();
                fArray[10] = n02791_c2.NE();
                fArray[11] = n02791_c2.NF();
                break;
            }
            case 3: {
                fArray[0] = n02791_c2.ND();
                fArray[1] = n02791_c2.NE();
                fArray[2] = n02791_c2.NF();
                fArray[3] = n02789_a2.x();
                fArray[4] = n02789_a2.y();
                fArray[5] = n02789_a2.z();
                fArray[6] = n02789_a2.ND();
                fArray[7] = n02789_a2.NE();
                fArray[8] = n02789_a2.NF();
                fArray[9] = n02791_c2.x();
                fArray[10] = n02791_c2.y();
                fArray[11] = n02791_c2.z();
            }
        }
        this.a(n02808_a);
        return N02792_d.MERGED;
    }

    public int NB() {
        return this.ave.size() + (this.avf != null ? this.avf.NB() : 0);
    }

    public int NC() {
        return this.ave.stream().mapToInt(c01976_Mq -> {
            if (c01976_Mq instanceof C01976_Mq.N02808_a) {
                return ((C01976_Mq.N02808_a)c01976_Mq).awn.size();
            }
            return 1;
        }).sum() + (this.avf != null ? this.avf.NC() : 0);
    }

    private void b(C01976_Mq c01976_Mq) {
        if (this.avf == null) {
            this.avf = new C01969_Mj();
        }
        this.avf.a(c01976_Mq);
    }

    private void a(N02789_a n02789_a, C01976_Mq c01976_Mq) {
        List<C01976_Mq> list = this.avd.get(n02789_a);
        list.remove(c01976_Mq);
        if (list.isEmpty()) {
            this.avd.remove(n02789_a);
        }
    }

    private static BiFunction<? super N02789_a, ? super List<C01976_Mq>, ? extends List<C01976_Mq>> c(C01976_Mq c01976_Mq) {
        return (n02789_a, list) -> {
            if (list == null) {
                LinkedList<C01976_Mq> linkedList = new LinkedList<C01976_Mq>();
                linkedList.add(c01976_Mq);
                return linkedList;
            }
            list.add(c01976_Mq);
            return list;
        };
    }

    private static boolean a(C01976_Mq c01976_Mq, C01976_Mq c01976_Mq2) {
        if (c01976_Mq instanceof C01976_Mq.N02808_a) {
            c01976_Mq = ((C01976_Mq.N02808_a)c01976_Mq).awn.get(0);
        }
        if (c01976_Mq2 instanceof C01976_Mq.N02808_a) {
            c01976_Mq2 = ((C01976_Mq.N02808_a)c01976_Mq2).awn.get(0);
        }
        float[] fArray = c01976_Mq.amn;
        float f2 = Math.min(Math.min(fArray[0], fArray[3]), Math.min(fArray[6], fArray[9]));
        float f3 = Math.min(Math.min(fArray[1], fArray[4]), Math.min(fArray[7], fArray[10]));
        float f4 = Math.min(Math.min(fArray[2], fArray[5]), Math.min(fArray[8], fArray[11]));
        float f5 = Math.max(Math.max(fArray[0], fArray[3]), Math.max(fArray[6], fArray[9]));
        float f6 = Math.max(Math.max(fArray[1], fArray[4]), Math.max(fArray[7], fArray[10]));
        float f7 = Math.max(Math.max(fArray[2], fArray[5]), Math.max(fArray[8], fArray[11]));
        float f8 = f5 - f2;
        float f9 = f6 - f3;
        float f10 = f7 - f4;
        float[] fArray2 = c01976_Mq2.amn;
        float f11 = Math.min(Math.min(fArray2[0], fArray2[3]), Math.min(fArray2[6], fArray2[9]));
        float f12 = Math.min(Math.min(fArray2[1], fArray2[4]), Math.min(fArray2[7], fArray2[10]));
        float f13 = Math.min(Math.min(fArray2[2], fArray2[5]), Math.min(fArray2[8], fArray2[11]));
        float f14 = Math.max(Math.max(fArray2[0], fArray2[3]), Math.max(fArray2[6], fArray2[9]));
        float f15 = Math.max(Math.max(fArray2[1], fArray2[4]), Math.max(fArray2[7], fArray2[10]));
        float f16 = Math.max(Math.max(fArray2[2], fArray2[5]), Math.max(fArray2[8], fArray2[11]));
        float f17 = f14 - f11;
        float f18 = f15 - f12;
        float f19 = f16 - f13;
        return f8 == f17 && f9 == f18 && f10 == f19;
    }

    public static enum N02792_d {
        FAILED,
        MERGED,
        OVERLAY;

    }

    public static class N02791_c
    extends N02789_a {
        private C01976_Mq avi;
        private int avj;

        public N02791_c(C01976_Mq c01976_Mq, int n) {
            this.avi = c01976_Mq;
            this.avj = n;
        }

        public N02791_c a(C01976_Mq c01976_Mq, int n) {
            this.avi = c01976_Mq;
            this.avj = n;
            return this;
        }

        @Override
        public final float x() {
            return this.avi.amn[this.avj * 3];
        }

        @Override
        public final float y() {
            return this.avi.amn[this.avj * 3 + 1];
        }

        @Override
        public final float z() {
            return this.avi.amn[this.avj * 3 + 2];
        }

        @Override
        public final float ND() {
            return this.avi.amn[(this.avj + 1) % 4 * 3];
        }

        @Override
        public final float NE() {
            return this.avi.amn[(this.avj + 1) % 4 * 3 + 1];
        }

        @Override
        public final float NF() {
            return this.avi.amn[(this.avj + 1) % 4 * 3 + 2];
        }

        public N02790_b NG() {
            return new N02790_b(this.x(), this.y(), this.z(), this.ND(), this.NE(), this.NF());
        }
    }

    public static class N02790_b
    extends N02789_a {
        public float x;
        public float y;
        public float z;
        public float x1;
        public float y1;
        public float avh;

        public N02790_b(float f2, float f3, float f4, float f5, float f6, float f7) {
            this.x = f2;
            this.y = f3;
            this.z = f4;
            this.x1 = f5;
            this.y1 = f6;
            this.avh = f7;
        }

        @Override
        public final float x() {
            return this.x;
        }

        @Override
        public final float y() {
            return this.y;
        }

        @Override
        public final float z() {
            return this.z;
        }

        @Override
        public final float ND() {
            return this.x1;
        }

        @Override
        public final float NE() {
            return this.y1;
        }

        @Override
        public final float NF() {
            return this.avh;
        }
    }

    public static abstract class N02789_a {
        public abstract float x();

        public abstract float y();

        public abstract float z();

        public abstract float ND();

        public abstract float NE();

        public abstract float NF();

        public final boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof N02789_a)) {
                return false;
            }
            N02789_a n02789_a = (N02789_a)object;
            return Float.compare(this.x(), n02789_a.x()) == 0 && Float.compare(this.y(), n02789_a.y()) == 0 && Float.compare(this.z(), n02789_a.z()) == 0 && Float.compare(this.ND(), n02789_a.ND()) == 0 && Float.compare(this.NE(), n02789_a.NE()) == 0 && Float.compare(this.NF(), n02789_a.NF()) == 0 || Float.compare(this.x(), n02789_a.ND()) == 0 && Float.compare(this.y(), n02789_a.NE()) == 0 && Float.compare(this.z(), n02789_a.NF()) == 0 && Float.compare(this.ND(), n02789_a.x()) == 0 && Float.compare(this.NE(), n02789_a.y()) == 0 && Float.compare(this.NF(), n02789_a.z()) == 0;
        }

        public int hashCode() {
            int n = Float.hashCode(Math.min(this.x(), this.ND()));
            n = 31 * n + Float.hashCode(Math.min(this.y(), this.NE()));
            n = 31 * n + Float.hashCode(Math.min(this.z(), this.NF()));
            n = 31 * n + Float.hashCode(Math.max(this.ND(), this.x()));
            n = 31 * n + Float.hashCode(Math.max(this.NE(), this.y()));
            n = 31 * n + Float.hashCode(Math.max(this.NF(), this.z()));
            return n;
        }

        public String toString() {
            return String.format("x=%.2f, y=%.2f, z=%.2f, x1=%.2f, y1=%.2f, z1=%.2f", Float.valueOf(this.x()), Float.valueOf(this.y()), Float.valueOf(this.z()), Float.valueOf(this.ND()), Float.valueOf(this.NE()), Float.valueOf(this.NF()));
        }
    }
}

