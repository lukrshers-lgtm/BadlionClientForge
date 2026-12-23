/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02566_Xx;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04157_akN;
import net.badlion.a.C04163_akT;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04207_alK;
import net.badlion.a.C04208_alL;
import net.badlion.a.C04209_alM;
import net.badlion.a.C04222_alZ;
import net.badlion.a.C04246_alx;
import net.badlion.a.C05125_db;
import org.joml.Vector2i;
import org.joml.Vector3dc;

public class C04161_akR {
    public long btK = 0L;

    public void aKk() {
        C04157_akN.btz = true;
    }

    public void a(C04199_alC c04199_alC, C04205_alI c04205_alI, boolean bl) {
        if (c04199_alC == null || c04205_alI == null || c04205_alI.aLB().is0Secrets() || c04205_alI.aLB() == C04209_alM.UNKNOWN && bl) {
            return;
        }
        Map<C02554_Xl, Integer> map = this.d(c04205_alI);
        N05304_a n05304_a = this.a(c04199_alC, map, c04205_alI);
        if (n05304_a == null || n05304_a.btL == null) {
            return;
        }
        this.a(n05304_a, c04205_alI);
    }

    private void a(N05304_a n05304_a, C04205_alI c04205_alI) {
        Object object;
        ArrayList<N05305_b> arrayList = new ArrayList<N05305_b>();
        TreeSet<C04207_alK> treeSet = new TreeSet<C04207_alK>();
        for (Map.Entry<C04207_alK, List<N05305_b>> entry : n05304_a.btL.entrySet()) {
            object = entry.getValue();
            if (!object.isEmpty()) {
                treeSet.add(entry.getKey());
            }
            arrayList.addAll((Collection<N05305_b>)object);
        }
        if (arrayList.isEmpty()) {
            this.btK = System.currentTimeMillis() + 300L;
        } else if (arrayList.size() == 1 && treeSet.size() == 1) {
            N05305_b n05305_b = (N05305_b)arrayList.get(0);
            c04205_alI.hF(n05305_b.name);
            c04205_alI.a((C04207_alK)((Object)treeSet.first()));
            if (C04083_ait.bhE.aJB().isPresent()) {
                Map.Entry<C04207_alK, List<N05305_b>> entry;
                entry = C04083_ait.bhE.aJB().get();
                object = this.a(n05305_b);
                if (!c04205_alI.getComponents().isEmpty()) {
                    ((C04246_alx)((Object)entry)).aLf().i("ROOMID_ROT", new C04222_alZ(c04205_alI.getComponents().get(0).aMd(), c04205_alI.getComponents().get(0).aMe(), n05305_b.name, (C04207_alK)((Object)treeSet.first()), (C04209_alM)((Object)object)));
                }
                if (C04083_ait.bhE.aJB().get().bvj == null) {
                    c04205_alI.a((C04209_alM)((Object)object));
                    if (c04205_alI.aLI() == C04208_alL.ONE_BY_ONE && !c04205_alI.aLF().isEmpty()) {
                        c04205_alI.aLF().get(0).a((C04209_alM)((Object)object));
                    }
                }
            }
        } else {
            this.btK = System.currentTimeMillis() + 200L;
        }
    }

    private C04209_alM a(N05305_b n05305_b) {
        if (n05305_b.name.startsWith("Blood")) {
            return C04209_alM.BLOOD;
        }
        if (n05305_b.name.startsWith("Miniboss")) {
            return C04209_alM.MINIBOSS;
        }
        if (n05305_b.name.equals("Fairy")) {
            return C04209_alM.FAIRY;
        }
        switch (n05305_b.btN) {
            case PUZZLE: {
                return C04209_alM.PUZZLE;
            }
            case TRAP: {
                return C04209_alM.TRAP;
            }
        }
        return C04209_alM.NORMAL;
    }

    private Map<C02554_Xl, Integer> d(C04205_alI c04205_alI) {
        HashMap<C02554_Xl, Integer> hashMap = new HashMap<C02554_Xl, Integer>();
        List<Vector3dc> list = this.fw(32);
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02374_UQ == null || c02599_Yd == null) {
            return hashMap;
        }
        Vector3dc vector3dc = c02374_UQ.bU(C05125_db.minecraft.US().akf());
        HashSet<C02554_Xl> hashSet = new HashSet<C02554_Xl>();
        for (Vector3dc vector3dc2 : list) {
            C02541_XY c02541_XY;
            int n;
            C02554_Xl c02554_Xl;
            C02566_Xx c02566_Xx = c02599_Yd.a(c02374_UQ, vector3dc, vector3dc2, 64, false);
            if (c02566_Xx == null || c02566_Xx.ajV() == null || c02566_Xx.ajV() != C02566_Xx.N03457_a.BLOCK || !hashSet.add(c02554_Xl = c02566_Xx.kx()) || C04163_akT.v(c02554_Xl) || !C04163_akT.btO.contains(n = C04163_akT.c(c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl), c02554_Xl))) continue;
            hashMap.put(c02554_Xl, n);
        }
        return hashMap;
    }

    private List<Vector3dc> fw(int n) {
        ArrayList<Vector3dc> arrayList = new ArrayList<Vector3dc>();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return arrayList;
        }
        float f2 = (float)C05125_db.minecraft.UG() / (float)C05125_db.minecraft.UH();
        double d2 = C05125_db.minecraft.getGameSettings().ahn() * c02374_UQ.Zt();
        double d3 = Math.atan((double)f2 * Math.tan(d2 * (Math.PI / 180) / 2.0)) * 2.0 * 57.29577951308232;
        float f3 = (float)(d2 * 0.8 / (double)n);
        float f4 = (float)(d3 * 0.9 / (double)n);
        float f5 = c02374_UQ.WK();
        float f6 = c02374_UQ.WL();
        if (C05125_db.minecraft.getGameSettings().ahg() == 2) {
            f5 += 180.0f;
            f6 = -f6;
        }
        for (float f7 = (float)(-(n - 1)) / 2.0f; f7 <= (float)(n - 1) / 2.0f; f7 += 1.0f) {
            for (float f8 = (float)(-(n - 1)) / 2.0f; f8 <= (float)(n - 1) / 2.0f; f8 += 1.0f) {
                float f9 = f7 * f4;
                float f10 = f8 * f3;
                float f11 = f9 * (f6 * f6 / 8100.0f + 1.0f) / (Math.abs(f8 / (float)n) + 1.0f);
                arrayList.add(C02524_XH.M(f11 + f5, f10 + f6));
            }
        }
        return arrayList;
    }

    private Map<C04207_alK, List<N05305_b>> a(C04205_alI c04205_alI, Map<C02554_Xl, Integer> map, C04208_alL ... c04208_alLArray) {
        HashMap<C04207_alK, List<N05305_b>> hashMap = new HashMap<C04207_alK, List<N05305_b>>();
        if (map.isEmpty()) {
            return hashMap;
        }
        Map<C04208_alL, Map<String, long[]>> map2 = C04157_akN.aKf();
        if (map2.isEmpty()) {
            C04083_ait.bhE.bsX.aKg();
        }
        ArrayList<N05305_b> arrayList = new ArrayList<N05305_b>();
        for (C04208_alL object : c04208_alLArray) {
            arrayList.addAll(this.a(map2, object));
        }
        List<C04207_alK> list = C04163_akT.e(c04205_alI);
        Map<C04207_alK, Vector2i> map3 = C04163_akT.a(list, c04205_alI);
        Iterator<Object> iterator = list.iterator();
        while (iterator.hasNext()) {
            C04207_alK c04207_alK = (C04207_alK)((Object)iterator.next());
            hashMap.put(c04207_alK, arrayList);
        }
        for (Map.Entry entry : map.entrySet()) {
            C02554_Xl c02554_Xl = (C02554_Xl)entry.getKey();
            Iterator iterator2 = list.iterator();
            while (iterator2.hasNext()) {
                C04207_alK c04207_alK = (C04207_alK)((Object)iterator2.next());
                C02554_Xl c02554_Xl2 = C04163_akT.b(c02554_Xl, c04207_alK, map3.get((Object)c04207_alK));
                long l = C04163_akT.a((short)c02554_Xl2.getX(), (short)c02554_Xl2.getY(), (short)c02554_Xl2.getZ(), ((Integer)entry.getValue()).shortValue());
                ArrayList<N05305_b> arrayList2 = new ArrayList<N05305_b>();
                for (N05305_b n05305_b : (List)hashMap.get((Object)c04207_alK)) {
                    for (C04208_alL c04208_alL : c04208_alLArray) {
                        int n;
                        long[] lArray;
                        Map<String, long[]> map4 = map2.get((Object)c04208_alL);
                        if (map4 == null || (lArray = map4.get(n05305_b.name)) == null || (n = Arrays.binarySearch(lArray, l)) <= -1) continue;
                        arrayList2.add(n05305_b);
                    }
                }
                hashMap.put(c04207_alK, arrayList2);
            }
        }
        return hashMap;
    }

    private List<N05305_b> a(Map<C04208_alL, Map<String, long[]>> map, C04208_alL c04208_alL) {
        ArrayList<N05305_b> arrayList = new ArrayList<N05305_b>();
        if (map == null || map.get((Object)c04208_alL) == null) {
            return arrayList;
        }
        for (String string : map.get((Object)c04208_alL).keySet()) {
            arrayList.add(new N05305_b(c04208_alL, string));
        }
        return arrayList;
    }

    private N05304_a a(C04199_alC c04199_alC, Map<C02554_Xl, Integer> map, C04205_alI c04205_alI) {
        if (c04199_alC == null || c04205_alI == null || !C04083_ait.bhE.aJB().isPresent()) {
            return null;
        }
        C04208_alL c04208_alL = c04205_alI.aLI();
        N05304_a n05304_a = new N05304_a();
        n05304_a.btL = c04205_alI.aLB() == C04209_alM.PUZZLE ? this.a(c04205_alI, map, C04208_alL.PUZZLE) : (c04205_alI.aLB() == C04209_alM.TRAP ? this.a(c04205_alI, map, C04208_alL.TRAP) : (c04205_alI.aLI() == C04208_alL.ONE_BY_ONE && C04083_ait.bhE.aJB().get().bvj == null ? this.a(c04205_alI, map, C04208_alL.ONE_BY_ONE, C04208_alL.TRAP, C04208_alL.PUZZLE) : this.a(c04205_alI, map, c04208_alL)));
        return n05304_a;
    }

    public void a(C04205_alI c04205_alI) {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        switch (c04205_alI.aLM()) {
            case "Ice-Path": {
                c04083_ait.aDn().k(c04205_alI);
                break;
            }
            case "Water Board": 
            case "Water-Puzzle": {
                c04083_ait.aDo().j(c04205_alI);
                break;
            }
            case "Boulder": 
            case "Boxes-Room": {
                c04083_ait.aCy().j(c04205_alI);
            }
        }
    }

    private class N05305_b {
        public String name;
        public C04208_alL btN;

        public N05305_b(C04208_alL c04208_alL, String string) {
            this.btN = c04208_alL;
            this.name = string;
        }

        public String toString() {
            return "RoomTypeAndName{name='" + this.name + '\'' + ", type=" + (Object)((Object)this.btN) + '}';
        }
    }

    private class N05304_a {
        public Map<C04207_alK, List<N05305_b>> btL = new HashMap<C04207_alK, List<N05305_b>>();

        public String toString() {
            return "PotentialRooms{roomNames=" + this.btL + '}';
        }
    }
}

