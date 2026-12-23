/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 *  org.joml.Vector4i
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C02358_UA;
import net.badlion.a.C02769_aBn;
import org.joml.Vector2i;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class C02774_aBs {
    public static final String[] crC = new String[]{"layer0", "layer1", "layer2", "layer3", "layer4"};

    public static void a(N03694_a n03694_a, int n, int n2, BitSet bitSet) {
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n2; ++j) {
                if (n03694_a.isTransparent(i, j)) continue;
                bitSet.set(C02774_aBs.ao(n, i, j));
            }
        }
    }

    public static BitSet a(BitSet[] bitSetArray, int n, int n2) {
        BitSet bitSet = new BitSet(n * n2);
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n2; ++j) {
                int n3 = 0;
                int n4 = C02774_aBs.ao(n, i, j);
                for (BitSet bitSet2 : bitSetArray) {
                    if (bitSet2 == null || !bitSet2.get(n4)) continue;
                    ++n3;
                }
                if (n3 <= true) continue;
                bitSet.set(n4);
            }
        }
        return bitSet;
    }

    public static List<Vector4i> a(BitSet bitSet, int n, int n2, BitSet bitSet2) {
        BitSet bitSet3 = new BitSet(n2 * n);
        bitSet3.or(bitSet2);
        ArrayList<Vector4i> arrayList = new ArrayList<Vector4i>();
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n2; ++j) {
                int n3;
                int n4 = C02774_aBs.ao(n, i, j);
                if (!bitSet.get(n4)) continue;
                if (bitSet2.get(n4)) {
                    arrayList.add(new Vector4i(i, j, 1, 1));
                    continue;
                }
                if (bitSet3.get(n4)) continue;
                int n5 = 1;
                int n6 = 1;
                while (i + n5 < n && !bitSet3.get(n3 = C02774_aBs.ao(n, i + n5, j)) && bitSet.get(C02774_aBs.ao(n, i + n5, j))) {
                    bitSet3.set(n3);
                    ++n5;
                }
                block3: while (j + n6 < n2) {
                    for (n3 = 0; n3 < n5; ++n3) {
                        int n7 = C02774_aBs.ao(n, n3 + i, j + n6);
                        if (bitSet3.get(n7) || !bitSet.get(C02774_aBs.ao(n, n3 + i, j + n6))) break block3;
                    }
                    for (n3 = 0; n3 < n5; ++n3) {
                        bitSet3.set(C02774_aBs.ao(n, n3 + i, j + n6));
                    }
                    ++n6;
                }
                arrayList.add(new Vector4i(i, j, n5, n6));
            }
        }
        return arrayList;
    }

    public static List<C02769_aBn> a(BitSet[][] bitSetArray, int n, int n2) {
        int n3;
        BitSet[] bitSetArray2 = new BitSet[bitSetArray.length];
        int n4 = 0;
        int n5 = bitSetArray.length;
        for (int i = 0; i < n5; ++i) {
            if (bitSetArray[i] == null) continue;
            ++n4;
            bitSetArray2[i] = new BitSet(n * n2);
            BitSet[] bitSetArray3 = bitSetArray[i];
            int n6 = bitSetArray3.length;
            for (n3 = 0; n3 < n6; ++n3) {
                BitSet bitSet = bitSetArray3[n3];
                if (bitSetArray2[i] == null) {
                    bitSetArray2[i] = bitSet;
                    continue;
                }
                bitSetArray2[i].or(bitSet);
            }
        }
        BitSet bitSet = n4 > 1 ? C02774_aBs.a(bitSetArray2, n, n2) : new BitSet(n * n2);
        ArrayList<C02769_aBn> arrayList = new ArrayList<C02769_aBn>();
        float f2 = 16.0f / (float)n;
        float f3 = 16.0f / (float)n2;
        int n7 = crC.length;
        for (n3 = 0; n3 < n7; ++n3) {
            if (bitSetArray[n3] == null) continue;
            List<Vector4i> list2 = C02774_aBs.a(bitSetArray2[n3], n, n2, bitSet);
            List<Vector4f> list3 = C02774_aBs.a(list2, n, n2);
            for (Vector4f vector4f : list3) {
                Vector4f vector4f2 = C02774_aBs.e(vector4f);
                vector4f.y = 16.0f - vector4f.y;
                vector4f.w = 16.0f - vector4f.w;
                ArrayList<C02769_aBn.N03688_a> arrayList2 = new ArrayList<C02769_aBn.N03688_a>();
                C02769_aBn c02769_aBn = new C02769_aBn(new Vector3f(vector4f.z, vector4f.y, 7.5f), new Vector3f(vector4f.x, vector4f.w, 8.5f), arrayList2);
                arrayList2.add(new C02769_aBn.N03688_a(C02358_UA.NORTH, n3, new float[]{vector4f2.x, vector4f2.w, vector4f2.z, vector4f2.y}));
                arrayList2.add(new C02769_aBn.N03688_a(C02358_UA.SOUTH, n3, new float[]{vector4f2.z, vector4f2.w, vector4f2.x, vector4f2.y}));
                arrayList.add(c02769_aBn);
            }
            EnumMap enumMap = new EnumMap(C02358_UA.class);
            for (BitSet bitSet2 : bitSetArray[n3]) {
                Map<C02358_UA, List<Vector2i>> map = C02774_aBs.a(bitSet2, n, n2);
                map.forEach((c02358_UA2, list) -> enumMap.computeIfAbsent((C02358_UA)((Object)((Object)c02358_UA2)), c02358_UA -> new HashSet()).addAll(list));
            }
            for (Map.Entry entry : enumMap.entrySet()) {
                C02358_UA c02358_UA = (C02358_UA)((Object)entry.getKey());
                Set set = (Set)entry.getValue();
                for (Vector2i vector2i : set) {
                    float f4;
                    float f5;
                    float f6;
                    float f7;
                    switch (c02358_UA) {
                        case EAST: {
                            f6 = f7 = (float)vector2i.x;
                            f5 = vector2i.y;
                            f4 = f5 + 1.0f;
                            break;
                        }
                        case WEST: {
                            f6 = f7 = (float)(vector2i.x + 1);
                            f5 = vector2i.y;
                            f4 = f5 + 1.0f;
                            break;
                        }
                        case UP: {
                            f7 = vector2i.x;
                            f6 = vector2i.x + 1;
                            f4 = f5 = (float)vector2i.y;
                            break;
                        }
                        case DOWN: {
                            f7 = vector2i.x;
                            f6 = vector2i.x + 1;
                            f4 = f5 = (float)(vector2i.y + 1);
                            break;
                        }
                        default: {
                            throw new RuntimeException("Invalid direction " + (Object)((Object)c02358_UA));
                        }
                    }
                    f7 *= f2;
                    f6 *= f2;
                    f5 *= f3;
                    f4 *= f3;
                    f5 = 16.0f - f5;
                    f4 = 16.0f - f4;
                    Vector4f vector4f = C02774_aBs.R(vector2i.x, vector2i.y, n, n2);
                    vector4f = C02774_aBs.e(vector4f);
                    ArrayList<C02769_aBn.N03688_a> arrayList3 = new ArrayList<C02769_aBn.N03688_a>();
                    C02769_aBn c02769_aBn = new C02769_aBn(new Vector3f(f7, f5, 7.5f), new Vector3f(f6, f4, 8.5f), arrayList3);
                    arrayList3.add(new C02769_aBn.N03688_a(c02358_UA, n3, new float[]{vector4f.x, vector4f.y, vector4f.z, vector4f.w}));
                    arrayList.add(c02769_aBn);
                }
            }
        }
        return arrayList;
    }

    public static int ao(int n, int n2, int n3) {
        return n3 * n + n2;
    }

    public static Map<C02358_UA, List<Vector2i>> a(BitSet bitSet, int n, int n2) {
        ArrayList<Vector2i> arrayList = new ArrayList<Vector2i>();
        ArrayList<Vector2i> arrayList2 = new ArrayList<Vector2i>();
        ArrayList<Vector2i> arrayList3 = new ArrayList<Vector2i>();
        ArrayList<Vector2i> arrayList4 = new ArrayList<Vector2i>();
        int n3 = n - 1;
        int n4 = n2 - 1;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n2; ++j) {
                boolean bl;
                if (!bitSet.get(C02774_aBs.ao(n, i, j))) continue;
                boolean bl2 = i == 0 || !bitSet.get(C02774_aBs.ao(n, i - 1, j));
                boolean bl3 = i == n3 || !bitSet.get(C02774_aBs.ao(n, i + 1, j));
                boolean bl4 = j == 0 || !bitSet.get(C02774_aBs.ao(n, i, j - 1));
                boolean bl5 = bl = j == n4 || !bitSet.get(C02774_aBs.ao(n, i, j + 1));
                if (!bl2 && !bl3 && !bl4 && !bl) continue;
                Vector2i vector2i = new Vector2i(i, j);
                if (bl2) {
                    arrayList.add(vector2i);
                }
                if (bl3) {
                    arrayList2.add(vector2i);
                }
                if (bl4) {
                    arrayList3.add(vector2i);
                }
                if (!bl) continue;
                arrayList4.add(vector2i);
            }
        }
        EnumMap<C02358_UA, List<Vector2i>> enumMap = new EnumMap<C02358_UA, List<Vector2i>>(C02358_UA.class);
        enumMap.put(C02358_UA.EAST, arrayList);
        enumMap.put(C02358_UA.WEST, arrayList2);
        enumMap.put(C02358_UA.UP, arrayList3);
        enumMap.put(C02358_UA.DOWN, arrayList4);
        return enumMap;
    }

    public static List<Vector4f> a(Collection<Vector4i> collection, int n, int n2) {
        ArrayList<Vector4f> arrayList = new ArrayList<Vector4f>(collection.size());
        float f2 = 16.0f / (float)n;
        float f3 = 16.0f / (float)n2;
        for (Vector4i vector4i : collection) {
            arrayList.add(new Vector4f((float)vector4i.x * f2, (float)vector4i.y * f3, (float)(vector4i.x + vector4i.z) * f2, (float)(vector4i.y + vector4i.w) * f3));
        }
        return arrayList;
    }

    public static Vector4f R(int n, int n2, int n3, int n4) {
        float f2 = 16.0f / (float)n3;
        float f3 = 16.0f / (float)n4;
        return new Vector4f((float)n * f2, (float)n2 * f3, (float)(n + 1) * f2, (float)(n2 + 1) * f3);
    }

    public static Vector4f e(Vector4f vector4f) {
        float f2 = 0.01f;
        float f3 = vector4f.z - vector4f.x;
        f3 *= f2 / f3;
        float f4 = f3 + vector4f.x;
        float f5 = -f3 + vector4f.z;
        float f6 = vector4f.w - vector4f.y;
        f6 *= f2 / f6;
        float f7 = f6 + vector4f.y;
        float f8 = -f6 + vector4f.w;
        return new Vector4f(f4, f7, f5, f8);
    }

    public static interface N03694_a {
        public boolean isTransparent(int var1, int var2);
    }
}

