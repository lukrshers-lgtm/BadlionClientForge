/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Matrix4f
 *  org.joml.Vector2f
 *  org.joml.Vector3f
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05152_eB;
import net.badlion.a.C05153_eC;
import net.badlion.a.C05154_eD;
import net.badlion.a.C05155_eE;
import net.badlion.a.C05157_eG;
import net.badlion.a.C05202_ez;
import net.badlion.clientcommon.util.C06926_aL;
import net.badlion.clientcommon.util.C07017_bx;
import net.badlion.clientcommon.util.C07037_cl;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;

public class C05156_eF {
    public static void a(N06506_a n06506_a, List<N06506_a> list) {
        for (N06506_a n06506_a2 : list) {
            int n = n06506_a.pX.size();
            int n2 = n06506_a.pZ.size();
            int n3 = n06506_a.pY.size();
            n06506_a.pX.addAll(n06506_a2.pX);
            n06506_a.pZ.addAll(n06506_a2.pZ);
            n06506_a.pY.addAll(n06506_a2.pY);
            n06506_a.qb.putAll(n06506_a2.qb);
            for (N06507_b n06507_b : n06506_a2.oZ) {
                N06507_b n06507_b2 = n06507_b.j(n, n2, n3);
                n06507_b2.pc = n06506_a.qb.get(n06507_b2.qd);
                n06506_a.oZ.add(n06507_b2);
            }
        }
    }

    public static N06506_a c(InputStream inputStream) {
        ArrayList<N06511_f> arrayList = new ArrayList<N06511_f>();
        ArrayList<Vector2f> arrayList2 = new ArrayList<Vector2f>();
        ArrayList<Vector3f> arrayList3 = new ArrayList<Vector3f>();
        ArrayList<N06507_b> arrayList4 = new ArrayList<N06507_b>();
        HashMap<String, C05202_ez> hashMap = new HashMap<String, C05202_ez>();
        HashMap<String, C05151_eA> hashMap2 = new HashMap<String, C05151_eA>();
        N06507_b n06507_b = null;
        C05202_ez c05202_ez = null;
        C05154_eD c05154_eD = null;
        C05153_eC c05153_eC = null;
        C05151_eA c05151_eA = null;
        N06511_f n06511_f = null;
        int n = 0;
        MutableInt mutableInt = new MutableInt();
        ArrayList<C07037_cl> arrayList5 = new ArrayList<C07037_cl>(8);
        C07037_cl c07037_cl = new C07037_cl();
        try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
            String string;
            while ((string = bufferedReader.readLine()) != null) {
                mutableInt.setValue(-1);
                switch (C05157_eG.a(string, mutableInt)) {
                    case "o": {
                        n06507_b = new N06507_b(C05157_eG.a(string, mutableInt));
                        arrayList4.add(n06507_b);
                        c05151_eA = null;
                        n06511_f = null;
                        break;
                    }
                    case "o_arm": {
                        n06507_b.qd = C05157_eG.a(string, mutableInt);
                        break;
                    }
                    case "v": {
                        if (n06511_f != null) {
                            n06511_f.kq();
                        }
                        c07037_cl.mG(string);
                        n06511_f = new N06511_f(C05157_eG.a(c07037_cl, mutableInt).bDh(), C05157_eG.a(c07037_cl, mutableInt).bDh(), C05157_eG.a(c07037_cl, mutableInt).bDh());
                        arrayList.add(n06511_f);
                        break;
                    }
                    case "vw": {
                        c07037_cl.mG(string);
                        C05157_eG.a(c07037_cl, mutableInt);
                        int n2 = c07037_cl.startIndex;
                        int n3 = c07037_cl.endIndex;
                        float f2 = C05157_eG.a(c07037_cl, mutableInt).bDh();
                        if (f2 == 0.0f) break;
                        n06511_f.qp.add(new N06512_g(string.substring(n2, n3), f2));
                        break;
                    }
                    case "vt": {
                        c07037_cl.mG(string);
                        arrayList2.add(new Vector2f(C05157_eG.a(c07037_cl, mutableInt).bDh(), C05157_eG.a(c07037_cl, mutableInt).bDh()));
                        break;
                    }
                    case "vn": {
                        c07037_cl.mG(string);
                        arrayList3.add(new Vector3f(C05157_eG.a(c07037_cl, mutableInt).bDh(), C05157_eG.a(c07037_cl, mutableInt).bDh(), C05157_eG.a(c07037_cl, mutableInt).bDh()));
                        break;
                    }
                    case "f": {
                        n06507_b.qc.add(new N06509_d(C05157_eG.a(string, mutableInt), C05157_eG.a(string, mutableInt), C05157_eG.a(string, mutableInt)));
                        break;
                    }
                    case "arm_name": {
                        n = 0;
                        c05151_eA = new C05151_eA(C05157_eG.a(string, mutableInt));
                        hashMap2.put(c05151_eA.name, c05151_eA);
                        break;
                    }
                    case "arm_action": {
                        c05151_eA.action = C05157_eG.a(string, mutableInt);
                        break;
                    }
                    case "arm_bone": {
                        c07037_cl.mG(string);
                        String string2 = C05157_eG.a(string, mutableInt);
                        String string3 = C05157_eG.a(string, mutableInt);
                        Vector3f vector3f = new Vector3f(C05157_eG.a(c07037_cl, mutableInt).bDh(), C05157_eG.a(c07037_cl, mutableInt).bDh(), C05157_eG.a(c07037_cl, mutableInt).bDh());
                        Matrix4f matrix4f = new Matrix4f();
                        float[] fArray = new float[16];
                        for (int i = 6; i < 22; ++i) {
                            fArray[i - 6] = C05157_eG.a(c07037_cl, mutableInt).bDh();
                        }
                        matrix4f.set(fArray).transpose();
                        c05151_eA.b(new C05152_eB(n++, string2, string3, vector3f, matrix4f));
                        break;
                    }
                    case "an": {
                        if (c05202_ez != null) {
                            c05202_ez.pD.trimToSize();
                        }
                        String string4 = C05157_eG.a(string, mutableInt);
                        c05202_ez = new C05202_ez();
                        hashMap.put(string4, c05202_ez);
                        break;
                    }
                    case "ao": {
                        String string5 = C05157_eG.a(string, mutableInt);
                        c05154_eD = new C05154_eD(string5);
                        c05202_ez.pD.add(c05154_eD);
                        break;
                    }
                    case "ag": {
                        c07037_cl.mG(string);
                        c05153_eC = new C05153_eC(C05157_eG.a(string, mutableInt), C05157_eG.a(c07037_cl, mutableInt).parseInt());
                        c05154_eD.channels.add(c05153_eC);
                        break;
                    }
                    case "kf": {
                        arrayList5.clear();
                        C05157_eG.a(string, arrayList5);
                        c05153_eC.pS.add(C05155_eE.d(arrayList5));
                    }
                }
            }
        }
        return new N06506_a(arrayList, arrayList2, arrayList3, arrayList4, hashMap, hashMap2);
    }

    public static Map<String, N06508_c> c(N06506_a n06506_a) {
        HashMap<String, N06508_c> hashMap = new HashMap<String, N06508_c>();
        for (N06507_b n06507_b : n06506_a.oZ) {
            C06926_aL c06926_aL = new C06926_aL();
            List<N06509_d> list = n06507_b.qc;
            int[] nArray = new int[list.size() * 3 * 4];
            float[] fArray = new float[list.size() * 3 * 4];
            float[] fArray2 = new float[list.size() * 3 * 4];
            float[] fArray3 = new float[list.size() * 3 * 2];
            float[] fArray4 = new float[list.size() * 3 * 3];
            Arrays.fill(nArray, -1);
            Arrays.fill(fArray, -1.0f);
            int n = 0;
            for (N06509_d n06509_d : list) {
                for (N06510_e n06510_e : n06509_d.qk) {
                    C05156_eF.a(n, n06510_e, n06507_b, n06506_a, c06926_aL, fArray2, fArray3, fArray4, fArray, nArray);
                    ++n;
                }
            }
            Object object = c06926_aL.toArray();
            hashMap.put(n06507_b.name, new N06508_c(fArray2, fArray3, fArray4, fArray, nArray, (int[])object, n06507_b));
        }
        return hashMap;
    }

    public static N06508_c d(N06506_a n06506_a) {
        C06926_aL c06926_aL = new C06926_aL();
        ArrayList<N06509_d> arrayList = new ArrayList<N06509_d>();
        for (N06507_b object2 : n06506_a.oZ) {
            arrayList.addAll(object2.qc);
        }
        Object object3 = new float[arrayList.size() * 3 * 4];
        float[] fArray = new float[arrayList.size() * 3 * 2];
        float[] fArray2 = new float[arrayList.size() * 3 * 3];
        int n = 0;
        for (N06509_d n06509_d : arrayList) {
            for (N06510_e n06510_e : n06509_d.qk) {
                C05156_eF.a(n, n06510_e, null, n06506_a, c06926_aL, (float[])object3, fArray, fArray2, null, null);
                ++n;
            }
        }
        Object object = c06926_aL.toArray();
        return new N06508_c((float[])object3, fArray, fArray2, null, null, (int[])object, null);
    }

    private static void a(int n, N06510_e n06510_e, N06507_b n06507_b, N06506_a n06506_a, C06926_aL c06926_aL, float[] fArray, float[] fArray2, float[] fArray3, float[] fArray4, int[] nArray) {
        N06511_f n06511_f;
        c06926_aL.add(n);
        if (n06510_e.qm >= 0) {
            n06511_f = n06506_a.pX.get(n06510_e.qm);
            fArray[n * 4] = n06511_f.x;
            fArray[n * 4 + 1] = n06511_f.y;
            fArray[n * 4 + 2] = n06511_f.z;
            fArray[n * 4 + 3] = 1.0f;
            if (n06507_b != null) {
                int n2 = Math.min(n06511_f.qp.size(), 4);
                for (int i = 0; i < n2; ++i) {
                    N06512_g n06512_g = n06511_f.qp.get(i);
                    C05152_eB c05152_eB = n06507_b.pc.pF.get(n06512_g.name);
                    fArray4[n * 4 + i] = n06512_g.qq;
                    nArray[n * 4 + i] = c05152_eB.index;
                }
            }
        }
        if (n06510_e.qn >= 0) {
            n06511_f = n06506_a.pY.get(n06510_e.qn);
            fArray2[n * 2] = ((Vector2f)n06511_f).x;
            fArray2[n * 2 + 1] = 1.0f - ((Vector2f)n06511_f).y;
        }
        if (n06510_e.qo >= 0) {
            n06511_f = n06506_a.pZ.get(n06510_e.qo);
            fArray3[n * 3] = ((Vector3f)n06511_f).x;
            fArray3[n * 3 + 1] = ((Vector3f)n06511_f).y;
            fArray3[n * 3 + 2] = ((Vector3f)n06511_f).z;
        }
    }

    public static class N06508_c {
        private final float[] qe;
        private final float[] qf;
        private float[] qg;
        private float[] qh;
        private int[] qi;
        private int[] qj;
        private C05151_eA pc;

        public N06508_c(float[] fArray, float[] fArray2, float[] fArray3, float[] fArray4, int[] nArray, int[] nArray2, N06507_b n06507_b) {
            this.qe = fArray;
            this.qg = fArray2;
            this.qf = fArray3;
            this.qh = fArray4;
            this.qi = nArray;
            this.qj = nArray2;
            this.pc = n06507_b.pc;
        }

        public void free() {
            this.qg = null;
            this.qh = null;
            this.qi = null;
            this.qj = null;
            this.pc = null;
        }

        public float[] kj() {
            return this.qe;
        }

        public float[] kk() {
            return this.qg;
        }

        public float[] kl() {
            return this.qf;
        }

        public float[] km() {
            return this.qh;
        }

        public int[] kn() {
            return this.qi;
        }

        public int[] ko() {
            return this.qj;
        }

        public C05151_eA kp() {
            return this.pc;
        }
    }

    public static class N06506_a {
        public List<N06511_f> pX;
        public List<Vector2f> pY;
        public List<Vector3f> pZ;
        public List<N06507_b> oZ;
        public Map<String, C05202_ez> qa;
        public Map<String, C05151_eA> qb;

        public N06506_a(List<N06511_f> list, List<Vector2f> list2, List<Vector3f> list3, List<N06507_b> list4, Map<String, C05202_ez> map, Map<String, C05151_eA> map2) {
            this.pX = list;
            this.pY = list2;
            this.pZ = list3;
            this.oZ = list4;
            this.qa = map;
            this.qb = map2;
            for (N06507_b n06507_b : list4) {
                n06507_b.pc = map2.get(n06507_b.qd);
            }
        }

        public boolean ki() {
            return !this.oZ.isEmpty();
        }

        public void release() {
            this.pX = null;
            this.pY = null;
            this.pZ = null;
            this.oZ = null;
        }
    }

    public static class N06512_g {
        public String name;
        public float qq;

        public N06512_g(String string, float f2) {
            this.name = string;
            this.qq = f2;
        }
    }

    public static class N06511_f {
        public float x;
        public float y;
        public float z;
        public List<N06512_g> qp = new ArrayList<N06512_g>();

        public N06511_f(float f2, float f3, float f4) {
            this.x = f2;
            this.y = f3;
            this.z = f4;
        }

        public void kq() {
            List<N06512_g> list = this.qp;
            Iterator<N06512_g> iterator = list.iterator();
            while (iterator.hasNext()) {
                N06512_g n06512_g = iterator.next();
                if (!((double)n06512_g.qq < 0.05)) continue;
                iterator.remove();
            }
            if (list.size() > 0) {
                float f2 = 0.0f;
                int n = list.size();
                for (int i = 0; i < n; ++i) {
                    f2 += list.get((int)i).qq;
                }
                if (f2 < 1.0f) {
                    list.get((int)(list.size() - 1)).qq += 1.0f - f2;
                }
            }
        }
    }

    public static class N06510_e {
        public static final int ql = -1;
        public int qm = -1;
        public int qn = -1;
        public int qo = -1;

        public N06510_e(int n, int n2, int n3) {
            this.qm = n;
            this.qn = n2;
            this.qo = n3;
        }

        public N06510_e() {
        }
    }

    public static class N06509_d {
        public final N06510_e[] qk;

        public N06509_d(String string, String string2, String string3) {
            this.qk = new N06510_e[]{this.al(string), this.al(string2), this.al(string3)};
        }

        public N06509_d() {
            this.qk = new N06510_e[3];
        }

        private N06510_e al(String string) {
            N06510_e n06510_e = new N06510_e();
            int n = string.indexOf(47);
            n06510_e.qm = C07017_bx.parseInt(string, 0, n) - 1;
            int n2 = string.indexOf(47, n + 1);
            if (n2 != -1) {
                int n3;
                if (n2 != n + 1) {
                    n06510_e.qn = C07017_bx.parseInt(string, n + 1, n2) - 1;
                }
                if ((n3 = string.indexOf(47, n2)) != -1) {
                    n06510_e.qo = C07017_bx.parseInt(string, n3 + 1, string.length()) - 1;
                }
            }
            return n06510_e;
        }

        public N06509_d k(int n, int n2, int n3) {
            N06509_d n06509_d = new N06509_d();
            for (int i = 0; i < n06509_d.qk.length; ++i) {
                N06510_e n06510_e = this.qk[i];
                n06509_d.qk[i] = new N06510_e(n06510_e.qm + n, n06510_e.qn + n3, n06510_e.qo + n2);
            }
            return n06509_d;
        }
    }

    public static class N06507_b {
        public String name;
        public List<N06509_d> qc = new ArrayList<N06509_d>();
        public String qd;
        public C05151_eA pc;

        public N06507_b(String string) {
            this.name = string;
        }

        public N06507_b j(int n, int n2, int n3) {
            N06507_b n06507_b = new N06507_b(this.name);
            n06507_b.qd = this.qd;
            n06507_b.pc = this.pc;
            for (N06509_d n06509_d : this.qc) {
                n06507_b.qc.add(n06509_d.k(n, n2, n3));
            }
            return n06507_b;
        }
    }
}

