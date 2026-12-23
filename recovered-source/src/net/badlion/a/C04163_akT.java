/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04207_alK;
import net.badlion.a.C04208_alL;
import net.badlion.a.C04246_alx;
import net.badlion.a.C04277_amb;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06994_ba;
import org.joml.Vector2i;

public class C04163_akT {
    public static final HashSet<Integer> btO = new HashSet<Integer>(Arrays.asList(100, 103, 104, 105, 106, 200, 300, 301, 400, 700, 1800, 3507, 4300, 4800, 7900, 8200, 9800, 9801, 9803, 15907, 15909, 15915));
    public static final double btP = Math.PI / 180;
    public static final double btQ = 57.29577951308232;
    private static final C02442_Vf btR = C05125_db.minecraft.UX().b(C02382_UY.OBSIDIAN).kC();
    private static final C02442_Vf btS = C05125_db.minecraft.UX().b(C02382_UY.STONE).kC();

    public static Vector2i a(C04207_alK c04207_alK, List<C04277_amb> list) {
        if (c04207_alK == null) {
            return null;
        }
        TreeSet<Integer> treeSet = new TreeSet<Integer>();
        TreeSet<Integer> treeSet2 = new TreeSet<Integer>();
        for (C04277_amb c04277_amb : list) {
            treeSet.add((int)c04277_amb.aMb());
            treeSet2.add((int)c04277_amb.aMc());
        }
        switch (c04207_alK) {
            case NORTH_WEST: {
                return new Vector2i(((Integer)treeSet.first()).intValue(), ((Integer)treeSet2.first()).intValue());
            }
            case NORTH_EAST: {
                return new Vector2i((Integer)treeSet.last() + 30, ((Integer)treeSet2.first()).intValue());
            }
            case SOUTH_EAST: {
                return new Vector2i((Integer)treeSet.last() + 30, (Integer)treeSet2.last() + 30);
            }
            case SOUTH_WEST: {
                return new Vector2i(((Integer)treeSet.first()).intValue(), (Integer)treeSet2.last() + 30);
            }
        }
        return null;
    }

    public static C02554_Xl a(C02554_Xl c02554_Xl, C04207_alK c04207_alK, Vector2i vector2i) {
        double d2 = 0.0;
        double d3 = 0.0;
        switch (c04207_alK) {
            case NORTH_WEST: {
                d2 = c02554_Xl.getX() + vector2i.x();
                d3 = c02554_Xl.getZ() + vector2i.y();
                break;
            }
            case NORTH_EAST: {
                d2 = -(c02554_Xl.getZ() - vector2i.x());
                d3 = c02554_Xl.getX() + vector2i.y();
                break;
            }
            case SOUTH_EAST: {
                d2 = -(c02554_Xl.getX() - vector2i.x());
                d3 = -(c02554_Xl.getZ() - vector2i.y());
                break;
            }
            case SOUTH_WEST: {
                d2 = c02554_Xl.getZ() + vector2i.x();
                d3 = -(c02554_Xl.getX() - vector2i.y());
            }
        }
        return C05125_db.minecraft.Vs().T((int)d2, c02554_Xl.getY(), (int)d3);
    }

    public static C02554_Xl b(C02554_Xl c02554_Xl, C04207_alK c04207_alK, Vector2i vector2i) {
        double d2 = 0.0;
        double d3 = 0.0;
        switch (c04207_alK) {
            case NORTH_WEST: {
                d2 = c02554_Xl.getX() - vector2i.x();
                d3 = c02554_Xl.getZ() - vector2i.y();
                break;
            }
            case NORTH_EAST: {
                d2 = c02554_Xl.getZ() - vector2i.y();
                d3 = -(c02554_Xl.getX() - vector2i.x());
                break;
            }
            case SOUTH_EAST: {
                d2 = -(c02554_Xl.getX() - vector2i.x());
                d3 = -(c02554_Xl.getZ() - vector2i.y());
                break;
            }
            case SOUTH_WEST: {
                d2 = -(c02554_Xl.getZ() - vector2i.y());
                d3 = c02554_Xl.getX() - vector2i.x();
            }
        }
        return C05125_db.minecraft.Vs().T((int)d2, c02554_Xl.getY(), (int)d3);
    }

    public static long a(short s, short s2, short s3, short s4) {
        return (long)(s << 16 | s2 & 0xFFFF) << 32 | (long)(s3 << 16 | s4 & 0xFFFF) & 0xFFFFFFFFL;
    }

    public static List<C04207_alK> a(C04208_alL c04208_alL, List<Vector2i> list) {
        ArrayList<C04207_alK> arrayList = new ArrayList<C04207_alK>();
        if (c04208_alL == C04208_alL.ONE_BY_ONE || c04208_alL == C04208_alL.ONE_BY_TWO || c04208_alL == C04208_alL.TWO_BY_TWO) {
            arrayList.add(C04207_alK.NORTH_WEST);
            arrayList.add(C04207_alK.NORTH_EAST);
            arrayList.add(C04207_alK.SOUTH_EAST);
            arrayList.add(C04207_alK.SOUTH_WEST);
        } else {
            TreeSet<Integer> treeSet = new TreeSet<Integer>();
            TreeSet<Integer> treeSet2 = new TreeSet<Integer>();
            for (Vector2i object : list) {
                treeSet.add(object.x);
                treeSet2.add(object.y);
            }
            if (c04208_alL == C04208_alL.L_SHAPE) {
                ArrayList arrayList2 = new ArrayList(treeSet);
                ArrayList arrayList3 = new ArrayList(treeSet2);
                if (arrayList2.size() == 1 || arrayList3.size() == 1) {
                    return arrayList;
                }
                if (!list.contains(new Vector2i(((Integer)arrayList2.get(0)).intValue(), ((Integer)arrayList3.get(0)).intValue()))) {
                    arrayList.add(C04207_alK.SOUTH_WEST);
                } else if (!list.contains(new Vector2i(((Integer)arrayList2.get(0)).intValue(), ((Integer)arrayList3.get(1)).intValue()))) {
                    arrayList.add(C04207_alK.SOUTH_EAST);
                } else if (!list.contains(new Vector2i(((Integer)arrayList2.get(1)).intValue(), ((Integer)arrayList3.get(0)).intValue()))) {
                    arrayList.add(C04207_alK.NORTH_WEST);
                } else if (!list.contains(new Vector2i(((Integer)arrayList2.get(1)).intValue(), ((Integer)arrayList3.get(1)).intValue()))) {
                    arrayList.add(C04207_alK.NORTH_EAST);
                }
            } else if (c04208_alL.toString().startsWith("ONE")) {
                if (treeSet.size() >= 2 && treeSet2.size() == 1) {
                    arrayList.add(C04207_alK.NORTH_WEST);
                    arrayList.add(C04207_alK.SOUTH_EAST);
                } else if (treeSet.size() == 1 && treeSet2.size() >= 2) {
                    arrayList.add(C04207_alK.NORTH_EAST);
                    arrayList.add(C04207_alK.SOUTH_WEST);
                }
            }
        }
        return arrayList;
    }

    public static boolean v(C02554_Xl c02554_Xl) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null || c02599_Yd.k(c02554_Xl).akL()) {
            return false;
        }
        if (c02554_Xl.getY() < 66 || c02554_Xl.getY() > 73) {
            return false;
        }
        int n = C04163_akT.bo(c02554_Xl.getX() - 8, 32);
        int n2 = C04163_akT.bo(c02554_Xl.getZ() - 8, 32);
        if (n >= 13 && n <= 17) {
            if (n2 <= 2) {
                return true;
            }
            if (n2 >= 28) {
                return true;
            }
        }
        if (n2 >= 13 && n2 <= 17) {
            if (n <= 2) {
                return true;
            }
            return n >= 28;
        }
        return false;
    }

    public static int mod(int n, int n2) {
        return n < 0 ? (n % n2 + n2) % n2 : n % n2;
    }

    public static int bo(int n, int n2) {
        return n2 < 0 ? -C04163_akT.bo(-n, -n2) : C04163_akT.mod(n, n2);
    }

    public static int c(C02541_XY c02541_XY, C02554_Xl c02554_Xl) {
        int n = c02541_XY.amg();
        if (n == -1) {
            if (C05125_db.getInstance().fr().is1_14AndUp()) {
                String string = c02541_XY.alX().e(c02554_Xl);
                if (c02541_XY.alX().alQ()) {
                    return 15900;
                }
                if (string.equals("Smooth Stone Slab")) {
                    return 4300;
                }
                try {
                    return C06994_ba.valueOf(c02541_XY.alX().e(c02554_Xl).replace(" ", "_").toUpperCase(Locale.ROOT)).getID() * 100;
                }
                catch (Exception exception) {
                    return -1;
                }
            }
            return c02541_XY.alX().akE().aaq() * 100;
        }
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            String string = c02541_XY.alX().e(c02554_Xl);
            if (c02541_XY.alX().alQ()) {
                return 15900 + n;
            }
            if (string.equals("Smooth Stone Slab")) {
                return 4300;
            }
            try {
                return C06994_ba.valueOf(c02541_XY.alX().e(c02554_Xl).replace(" ", "_").toUpperCase(Locale.ROOT)).getID() * 100 + n;
            }
            catch (Exception exception) {
                return -1;
            }
        }
        return c02541_XY.alX().akE().aaq() * 100 + c02541_XY.amg();
    }

    public static int bp(int n, int n2) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return -1;
        }
        return C04163_akT.b(c02599_Yd, n, n2) - C04163_akT.a(c02599_Yd, n, n2);
    }

    public static int a(C02599_Yd c02599_Yd, int n, int n2) {
        C02525_XI c02525_XI = new C02525_XI();
        for (int i = 0; i < 69; ++i) {
            C02525_XI c02525_XI2 = c02525_XI.Q(n, i, n2);
            C02540_XX c02540_XX = c02599_Yd.k(c02525_XI2).alX();
            if (c02540_XX.akE() != btS && c02540_XX.akE() != btR) continue;
            return i;
        }
        return -1;
    }

    public static int a(C02599_Yd c02599_Yd, Vector2i vector2i) {
        return C04163_akT.b(c02599_Yd, vector2i.x, vector2i.y);
    }

    public static int b(C02599_Yd c02599_Yd, int n, int n2) {
        C02525_XI c02525_XI = new C02525_XI();
        for (int i = 254; i > 77; --i) {
            C02525_XI c02525_XI2 = c02525_XI.Q(n, i, n2);
            C02541_XY c02541_XY = c02599_Yd.k(c02525_XI2);
            if (c02541_XY == null) {
                return -1;
            }
            C02540_XX c02540_XX = c02541_XY.alX();
            if (c02540_XX.akL() || !C04163_akT.a(c02599_Yd, n, i, n2)) continue;
            return i;
        }
        return -1;
    }

    public static Vector2i a(C04246_alx c04246_alx, int n, int n2) {
        return new Vector2i(c04246_alx.bvk.x + (n * 32 + 15), c04246_alx.bvk.y + (n2 * 32 + 15));
    }

    public static Vector2i a(C04246_alx c04246_alx, Vector2i vector2i) {
        return new Vector2i(c04246_alx.bvk.x + (vector2i.x * 32 + 15), c04246_alx.bvk.y + (vector2i.y * 32 + 15));
    }

    public static Vector2i b(C04246_alx c04246_alx, int n, int n2) {
        return C04163_akT.a(c04246_alx, (200 + n) / 32, (200 + n2) / 32);
    }

    public static Vector2i b(C04246_alx c04246_alx, Vector2i vector2i) {
        return C04163_akT.a(c04246_alx, (200 + vector2i.x) / 32, (200 + vector2i.y) / 32);
    }

    public static Vector2i w(C02554_Xl c02554_Xl) {
        return new Vector2i((200 + c02554_Xl.getX()) / 32, (200 + c02554_Xl.getZ()) / 32);
    }

    public static Vector2i bq(int n, int n2) {
        return new Vector2i((200 + n) / 32, (200 + n2) / 32);
    }

    public static Vector2i aKl() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return null;
        }
        return C04163_akT.bq((int)c02374_UQ.lO(), (int)c02374_UQ.lQ());
    }

    public static Vector2i c(C04246_alx c04246_alx, Vector2i vector2i) {
        int n = vector2i.x * 32 + c04246_alx.bvk.x();
        int n2 = vector2i.y * 32 + c04246_alx.bvk.y();
        if (n < -200) {
            n = -201;
        }
        if (n2 < -200) {
            n2 = -201;
        }
        return new Vector2i(n, n2);
    }

    private static boolean a(C02599_Yd c02599_Yd, int n, int n2, int n3) {
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T(n, n2, n3);
        for (int i = 0; i < 10; ++i) {
            if (!c02599_Yd.k(c02554_Xl.M(0, 0, -i)).alX().akL()) {
                ++n4;
            }
            if (!c02599_Yd.k(c02554_Xl.M(0, 0, i)).alX().akL()) {
                ++n5;
            }
            if (!c02599_Yd.k(c02554_Xl.M(i, 0, 0)).alX().akL()) {
                ++n6;
            }
            if (c02599_Yd.k(c02554_Xl.M(-i, 0, 0)).alX().akL()) continue;
            ++n7;
        }
        return n4 == 10 || n5 == 10 || n6 == 10 || n7 == 10;
    }

    public static List<C04207_alK> e(C04205_alI c04205_alI) {
        ArrayList<Vector2i> arrayList = new ArrayList<Vector2i>();
        for (C04277_amb c04277_amb : c04205_alI.getComponents()) {
            arrayList.add(new Vector2i(c04277_amb.aMd(), c04277_amb.aMe()));
        }
        return C04163_akT.a(c04205_alI.aLI(), arrayList);
    }

    public static Map<C04207_alK, Vector2i> a(List<C04207_alK> list, C04205_alI c04205_alI) {
        HashMap<C04207_alK, Vector2i> hashMap = new HashMap<C04207_alK, Vector2i>();
        for (C04207_alK c04207_alK : list) {
            hashMap.put(c04207_alK, C04163_akT.a(c04207_alK, c04205_alI.getComponents()));
        }
        return hashMap;
    }
}

