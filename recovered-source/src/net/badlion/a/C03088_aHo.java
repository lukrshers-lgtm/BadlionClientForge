/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C03089_aHp;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C03088_aHo {
    private final int cAf;
    private final int cAg;
    private final int cAh;
    private final int numComponents;
    private final List<N04054_d> cAi;
    private final List<N04052_b> cAj;
    private final List<N04051_a> cAk;
    private final List<N04053_c> cAl;
    private List<List<C03089_aHp>> cAm;

    public C03088_aHo(int n, int n2, int n3, int n4, List<N04054_d> list, List<N04052_b> list2, List<N04051_a> list3, List<N04053_c> list4) {
        this.cAf = n;
        this.cAg = n2;
        this.cAh = n3;
        this.numComponents = n4;
        this.cAi = list;
        this.cAj = list2;
        this.cAk = list3;
        this.cAl = list4;
        this.byf();
    }

    private void byf() {
        ArrayList<List<C03089_aHp>> arrayList = new ArrayList<List<C03089_aHp>>();
        for (N04053_c n04053_c : this.cAl) {
            ArrayList<C03089_aHp> arrayList2 = new ArrayList<C03089_aHp>();
            for (int i = 0; i < this.cAi.size(); ++i) {
                int n = 0;
                N04054_d n04054_d = this.cAi.get(i);
                N04051_a n04051_a = this.cAk.get(i);
                C03089_aHp c03089_aHp = new C03089_aHp(n04051_a.cAn, n04051_a.cAo);
                c03089_aHp.cAs = n04054_d.cAs;
                c03089_aHp.cAn.x = n04053_c.cAr.get(n04054_d.cAu + n++).floatValue();
                c03089_aHp.cAn.y = n04053_c.cAr.get(n04054_d.cAu + n++).floatValue();
                c03089_aHp.cAn.z = n04053_c.cAr.get(n04054_d.cAu + n++).floatValue();
                c03089_aHp.cAw.x = n04053_c.cAr.get(n04054_d.cAu + n++).floatValue();
                c03089_aHp.cAw.y = n04053_c.cAr.get(n04054_d.cAu + n++).floatValue();
                c03089_aHp.cAw.z = n04053_c.cAr.get(n04054_d.cAu + n++).floatValue();
                arrayList2.add(c03089_aHp);
                float f2 = 1.0f - c03089_aHp.cAw.x * c03089_aHp.cAw.x - c03089_aHp.cAw.y * c03089_aHp.cAw.y - c03089_aHp.cAw.z * c03089_aHp.cAw.z;
                float f3 = c03089_aHp.cAw.w = f2 < 0.0f ? 0.0f : (float)(-Math.sqrt(f2));
                if (c03089_aHp.cAs < 0) continue;
                C03089_aHp c03089_aHp2 = (C03089_aHp)arrayList2.get(c03089_aHp.cAs);
                Vector3f vector3f = c03089_aHp.cAn.rotate((Quaternionfc)c03089_aHp2.cAw, new Vector3f());
                c03089_aHp.cAn = c03089_aHp2.cAn.add((Vector3fc)vector3f, new Vector3f());
                c03089_aHp.cAw = c03089_aHp2.cAw.mul((Quaternionfc)c03089_aHp.cAw, new Quaternionf());
                c03089_aHp.cAw = c03089_aHp.cAw.normalize();
            }
            arrayList.add(arrayList2);
        }
        this.cAm = arrayList;
    }

    public int byg() {
        return this.cAh;
    }

    public int byh() {
        return this.cAf;
    }

    public int byi() {
        return this.cAg;
    }

    public List<List<C03089_aHp>> byj() {
        return this.cAm;
    }

    public static class N04053_c {
        List<Float> cAr;

        public N04053_c(List<Float> list) {
            this.cAr = list;
        }
    }

    public static class N04051_a {
        private Vector3f cAn;
        private Vector3f cAo;

        public N04051_a(String string) {
            String[] stringArray = string.split("\\s+");
            this.cAn = new Vector3f(Float.parseFloat(stringArray[2]), Float.parseFloat(stringArray[3]), Float.parseFloat(stringArray[4]));
            this.cAo = new Vector3f(Float.parseFloat(stringArray[7]), Float.parseFloat(stringArray[8]), Float.parseFloat(stringArray[9]));
        }
    }

    public static class N04052_b {
        private final Vector3f cAp;
        private final Vector3f cAq;

        public N04052_b(String string) {
            String[] stringArray = string.split("\\s+");
            this.cAp = new Vector3f(Float.parseFloat(stringArray[2]), Float.parseFloat(stringArray[3]), Float.parseFloat(stringArray[4]));
            this.cAq = new Vector3f(Float.parseFloat(stringArray[7]), Float.parseFloat(stringArray[8]), Float.parseFloat(stringArray[9]));
        }
    }

    public static class N04054_d {
        private final String pz;
        private final int cAs;
        private final int cAt;
        private final int cAu;
        private final String cAv;

        public N04054_d(String string) {
            String[] stringArray = string.split("\\s+");
            this.pz = stringArray[1].replace("\"", "");
            this.cAs = Integer.parseInt(stringArray[2]);
            this.cAt = Integer.parseInt(stringArray[3]);
            this.cAu = Integer.parseInt(stringArray[4]);
            this.cAv = stringArray.length == 7 ? stringArray[6] : null;
        }
    }
}

