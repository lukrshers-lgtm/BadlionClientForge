/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.badlion.a;

import com.google.common.collect.Sets;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04264_amO;
import net.badlion.a.C04266_amQ;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06998_be;
import net.badlion.clientcommon.util.C07034_ci;

public class C04265_amP
extends C04054_aiQ {
    private final Set<C04264_amO> byV = Sets.newConcurrentHashSet();
    private List<C04266_amQ> byW = new ArrayList<C04266_amQ>();
    private List<C04266_amQ> byX = new ArrayList<C04266_amQ>();

    @C04049_aiL(aDU=20)
    private void aNl() {
        this.byW = this.byX;
        this.byX = new ArrayList<C04266_amQ>();
        this.byV.clear();
        this.aj(this.byW);
    }

    public void a(C04266_amQ c04266_amQ) {
        this.byX.add(c04266_amQ);
    }

    public void db(float f2) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (C04617_asx.isOnSkyblock() && c04083_ait.healingCircleOverlay.isTrue()) {
            for (C04264_amO c04264_amO : this.byV) {
                int n = c04083_ait.healingCircleOverlayColor.brd();
                if (c04083_ait.healingCircleOverlayColor.bqV() == C02797_aCO.N03726_a.CHROMA) {
                    n = C06910_W.getChromaColor(c04083_ait.healingCircleOverlayColor.bre(), 0, 0);
                }
                C06910_W.bindHexColorRGBA(n);
                C07034_ci.a(c04264_amO.getX(), 0.0, c04264_amO.getY(), (float)c04264_amO.aOv(), 255.0f, f2);
                C06910_W.aer();
            }
        }
    }

    private void aj(List<C04266_amQ> list) {
        int n = 0;
        do {
            Object object;
            if (list.size() < 20) {
                return;
            }
            N05423_b n05423_b = this.ak(list);
            for (int i = 0; i < 19; ++i) {
                object = this.ak(list);
                if (object == null || n05423_b != null && !(n05423_b.byY < ((N05423_b)object).byY)) continue;
                n05423_b = object;
            }
            if (n05423_b == null) {
                ++n;
                continue;
            }
            n = 0;
            N05422_a n05422_a = n05423_b.byZ;
            object = n05423_b.bza.iterator();
            while (object.hasNext()) {
                int n2 = (Integer)object.next();
                C06998_be.d(list, n2);
            }
            this.byV.add(new C04264_amO(n05422_a.x, n05422_a.y, n05422_a.r));
        } while (n < 50);
    }

    private N05423_b ak(List<C04266_amQ> list) {
        C04266_amQ c04266_amQ = list.get((int)((double)list.size() * Math.random()));
        C04266_amQ c04266_amQ2 = list.get((int)((double)list.size() * Math.random()));
        C04266_amQ c04266_amQ3 = list.get((int)((double)list.size() * Math.random()));
        if (c04266_amQ == c04266_amQ2 || c04266_amQ == c04266_amQ3 || c04266_amQ2 == c04266_amQ3) {
            return null;
        }
        N05422_a n05422_a = N05422_a.a(c04266_amQ.aOw(), c04266_amQ2.aOw(), c04266_amQ3.aOw());
        if (n05422_a == null || Double.isNaN(n05422_a.r) || n05422_a.r > 50.0 || n05422_a.r < 3.0) {
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        int n = 0;
        double d2 = 0.0;
        for (C04266_amQ c04266_amQ4 : list) {
            double d3 = n05422_a.a(c04266_amQ4.aOw());
            double d4 = Math.abs(d3 - n05422_a.r);
            if (d4 < 1.0) {
                arrayList.add(n);
                d2 += 1.0 - d4;
            }
            ++n;
        }
        if (arrayList.size() >= 20) {
            Collections.reverse(arrayList);
            return new N05423_b(d2, n05422_a, arrayList);
        }
        return null;
    }

    private static class N05422_a {
        public double x;
        public double y;
        public double r;

        public N05422_a(double d2, double d3, double d4) {
            this.x = d2;
            this.y = d3;
            this.r = d4;
        }

        public static N05422_a a(Point2D.Double double_, Point2D.Double double_2, Point2D.Double double_3) {
            double d2 = double_.getX();
            double d3 = double_.getY();
            double d4 = double_2.getX();
            double d5 = double_2.getY();
            double d6 = double_3.getX();
            double d7 = double_3.getY();
            double d8 = d2 - d4;
            double d9 = d3 - d5;
            double d10 = d2 - d6;
            double d11 = d3 - d7;
            double d12 = (d8 * (d2 + d4) + d9 * (d3 + d5)) / 2.0;
            double d13 = (d10 * (d2 + d6) + d11 * (d3 + d7)) / 2.0;
            double d14 = d8 * d11 - d9 * d10;
            if (d14 == 0.0) {
                return null;
            }
            double d15 = (d11 * d12 - d9 * d13) / d14;
            double d16 = (d8 * d13 - d10 * d12) / d14;
            double d17 = Math.sqrt(Math.pow(d2 - d15, 2.0) + Math.pow(d3 - d16, 2.0));
            return new N05422_a(d15, d16, d17);
        }

        public double a(Point2D.Double double_) {
            return double_.distance(this.x, this.y);
        }
    }

    private static class N05423_b {
        public double byY;
        public N05422_a byZ;
        public ArrayList<Integer> bza;

        public N05423_b(double d2, N05422_a n05422_a, ArrayList<Integer> arrayList) {
            this.byY = d2;
            this.byZ = n05422_a;
            this.bza = arrayList;
        }
    }
}

