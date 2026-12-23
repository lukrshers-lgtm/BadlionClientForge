/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C05125_db;
import org.joml.Vector3ic;

public class C03416_aNy {
    private static final Map<N04467_a, Set<Object>> cTg = new ConcurrentHashMap<N04467_a, Set<Object>>();
    private static final Map<Vector3ic, Set<Object>> cTh = new ConcurrentHashMap<Vector3ic, Set<Object>>();
    private static long cTi = -1L;
    private static volatile boolean active = false;

    public static boolean isActive() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null && c02374_UQ.getDimension() != 0) {
            return false;
        }
        return active;
    }

    public static void update(boolean bl) {
        active = bl;
        C03416_aNy.bHa();
    }

    public static boolean aa(Object object) {
        if (!C03416_aNy.isActive()) {
            return true;
        }
        for (Set<Object> set : cTh.values()) {
            if (!set.contains(object)) continue;
            return true;
        }
        for (Set<Object> set : cTg.values()) {
            if (!set.contains(object)) continue;
            return true;
        }
        return false;
    }

    public static void a(Vector3ic vector3ic, Object object) {
        Set<Object> set = cTh.get(vector3ic);
        if (set == null) {
            set = Collections.newSetFromMap(new ConcurrentHashMap());
            cTh.put(vector3ic, set);
        }
        set.add(object);
    }

    public static void d(Vector3ic vector3ic) {
        Set<Object> set = cTh.get(vector3ic);
        if (set != null) {
            set.clear();
        }
    }

    public static void a(N04467_a n04467_a, Object object) {
        Set<Object> set = cTg.get((Object)n04467_a);
        if (set == null) {
            set = Collections.newSetFromMap(new ConcurrentHashMap());
            cTg.put(n04467_a, set);
        }
        set.add(object);
    }

    public static void a(N04467_a n04467_a) {
        Set<Object> set = cTg.get((Object)n04467_a);
        if (set != null) {
            set.clear();
        }
    }

    public static void bGZ() {
        long l = System.currentTimeMillis();
        if (cTi == -1L) {
            cTi = l;
        } else if (l - cTi >= 500L) {
            cTi = l;
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ != null) {
                int n = C05125_db.minecraft.getGameSettings().agr() + 1;
                int n2 = c02374_UQ.Zl();
                int n3 = c02374_UQ.Zm();
                Iterator<Map.Entry<Vector3ic, Set<Object>>> iterator = cTh.entrySet().iterator();
                while (iterator.hasNext()) {
                    Map.Entry<Vector3ic, Set<Object>> entry = iterator.next();
                    Vector3ic vector3ic = entry.getKey();
                    int n4 = Math.abs(vector3ic.x() - n2);
                    int n5 = Math.abs(vector3ic.z() - n3);
                    if (n4 <= n && n5 <= n) continue;
                    entry.getValue().clear();
                    iterator.remove();
                }
            }
        }
        C03416_aNy.a(N04467_a.IMMEDIATE);
    }

    public static void bHa() {
        for (Set<Object> set : cTg.values()) {
            set.clear();
        }
        cTg.clear();
        for (Set<Object> set : cTh.values()) {
            set.clear();
        }
        cTh.clear();
    }

    public static enum N04467_a {
        IMMEDIATE,
        BUFFER,
        CHUNK;

    }
}

