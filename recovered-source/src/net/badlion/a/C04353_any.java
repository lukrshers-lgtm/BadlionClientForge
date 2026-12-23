/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import net.badlion.a.C04304_anB;
import net.badlion.a.C04354_anz;

public class C04353_any {
    public static <Point extends C04304_anB<Point>> C04354_anz<Point> a(Point Point2, Point Point3, double d2) {
        if (Point2.a(Point3) > d2) {
            return C04354_anz.aPV();
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        PriorityQueue<C04304_anB> priorityQueue = new PriorityQueue<C04304_anB>(Comparator.comparingDouble(c04304_anB2 -> Point3.a(c04304_anB2) + (Double)hashMap2.get(c04304_anB2)));
        hashMap2.put(Point2, 0.0);
        hashMap.put(Point2, null);
        priorityQueue.add(Point2);
        while (!priorityQueue.isEmpty()) {
            C04304_anB c04304_anB = priorityQueue.poll();
            if (c04304_anB.equals(Point3)) {
                return C04353_any.a(c04304_anB, hashMap);
            }
            double d3 = (Double)hashMap2.get(c04304_anB);
            if (d3 + c04304_anB.a(Point3) > d2) {
                return C04354_anz.aPV();
            }
            c04304_anB.aPZ().forEach(c04304_anB2 -> {
                if (hashMap.containsKey(c04304_anB2)) {
                    return;
                }
                hashMap.put((C04304_anB)c04304_anB2, c04304_anB);
                hashMap2.put((C04304_anB)c04304_anB2, d3 + c04304_anB.a(c04304_anB2));
                priorityQueue.add((C04304_anB)c04304_anB2);
            });
        }
        return C04354_anz.aPV();
    }

    private static <Point extends C04304_anB<Point>> C04354_anz<Point> a(Point object, Map<Point, Point> map) {
        ArrayList<Point> arrayList = new ArrayList<Point>();
        while (object != null) {
            arrayList.add((Point)object);
            object = (C04304_anB)map.get(object);
        }
        return C04354_anz.am(Lists.reverse(arrayList));
    }
}

