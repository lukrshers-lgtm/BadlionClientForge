/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05249_ft;
import net.badlion.clientcommon.util.C07034_ci;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C04386_aoe
extends C04054_aiQ {
    private static final C02797_aCO bDi = new C02797_aCO(0x66FF0000);
    private final List<N05573_a> bDj = new ArrayList<N05573_a>();

    @C04045_aiH
    public void c(C05228_fY c05228_fY) {
        float f2 = C05125_db.minecraft.US().akf();
        for (N05573_a n05573_a : this.bDj) {
            n05573_a.cM(f2);
        }
    }

    @C04045_aiH
    private void b(C05249_ft c05249_ft) {
        if (!C04617_asx.isInTheRift()) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.riftOrbHelper.isFalse()) {
            return;
        }
        if (c05249_ft.lq().XX() && (double)c05249_ft.lq().Yh() < 0.2 && c05249_ft.lq().Yh() > 0.0f) {
            for (N05573_a n05573_a : this.bDj) {
                if (!n05573_a.O(c05249_ft.lk(), c05249_ft.ll(), c05249_ft.lm())) continue;
                return;
            }
            if ((double)c05249_ft.lq().Yg() > 0.8 && (double)c05249_ft.lq().Yi() > 0.8) {
                this.bDj.add(new N05573_a(c05249_ft.lk(), c05249_ft.ll(), c05249_ft.lm()));
            }
        }
    }

    @C04045_aiH
    public void e(C05223_fT c05223_fT) {
        if (!C04617_asx.isInTheRift()) {
            this.bDj.clear();
            return;
        }
        Iterator<N05573_a> iterator = this.bDj.iterator();
        while (iterator.hasNext()) {
            if (!iterator.next().isDead()) continue;
            iterator.remove();
        }
    }

    private static class N05573_a {
        private static final double bDk = 1.3;
        private static final int bDl = 100;
        private final Vector3dc[] bDm = new Vector3dc[100];
        private double x;
        private double y;
        private double z;
        private long bDn;
        private int bDo = 0;
        private int bDp = 0;

        public N05573_a(double d2, double d3, double d4) {
            this.x = d2;
            this.y = d3;
            this.z = d4;
            this.O(d2, d3, d4);
        }

        public boolean O(double d2, double d3, double d4) {
            if (Math.pow(this.x - d2, 2.0) + Math.pow(this.y - d3, 2.0) + Math.pow(this.z - d4, 2.0) < 6.960000000000001) {
                this.bDn = System.currentTimeMillis();
                this.bDo = (this.bDo + 1) % 99;
                if (this.bDp < 100) {
                    ++this.bDp;
                }
                this.bDm[this.bDo] = new Vector3d(d2, d3, d4);
                this.aQX();
                return true;
            }
            return false;
        }

        private void aQX() {
            if (this.bDp < 4) {
                Vector3dc vector3dc = this.bDm[this.bDo];
                this.x = vector3dc.get(0);
                this.y = vector3dc.get(1);
                this.z = vector3dc.get(2);
                return;
            }
            Vector3dc vector3dc = this.bDm[(this.bDo - (this.bDp - 1) + 100) % 99];
            Vector3dc vector3dc2 = this.bDm[(this.bDo - this.bDp / 3 + 100) % 99];
            Vector3dc vector3dc3 = this.bDm[(this.bDo - this.bDp * 2 / 3 + 100) % 99];
            Vector3dc vector3dc4 = this.bDm[this.bDo];
            if (vector3dc.distanceSquared(vector3dc4) < 0.010000000000000002) {
                return;
            }
            Vector3dc vector3dc5 = N05573_a.a(vector3dc, vector3dc2, vector3dc4, vector3dc3);
            if (Double.isNaN(vector3dc5.get(0))) {
                return;
            }
            this.x = vector3dc5.get(0);
            this.y = vector3dc5.get(1);
            this.z = vector3dc5.get(2);
        }

        private void cM(float f2) {
            if (this.bDp >= 5) {
                C07034_ci.a(this.x, this.y, this.z, 0.65f, bDi, true, f2);
            }
        }

        public boolean isDead() {
            return System.currentTimeMillis() - this.bDn > 500L;
        }

        private static Vector3dc a(Vector3dc vector3dc, Vector3dc vector3dc2, Vector3dc vector3dc3, Vector3dc vector3dc4) {
            Vector3d vector3d = vector3dc2.sub(vector3dc, new Vector3d());
            Vector3d vector3d2 = vector3dc3.sub(vector3dc, new Vector3d());
            Vector3d vector3d3 = vector3d.cross((Vector3dc)vector3d2, new Vector3d());
            double d2 = vector3d3.dot((Vector3dc)vector3d3);
            Vector3d vector3d4 = vector3d2.mul(vector3d.dot((Vector3dc)vector3d), new Vector3d()).sub((Vector3dc)vector3d.mul(vector3d2.dot((Vector3dc)vector3d2), new Vector3d())).cross((Vector3dc)vector3d3, new Vector3d()).div(2.0).div(d2).add(vector3dc);
            Vector3d vector3d5 = vector3d4.sub(vector3dc, new Vector3d());
            double d3 = Math.sqrt((Math.pow(1.3, 2.0) - vector3d5.dot((Vector3dc)vector3d5)) / d2);
            double d4 = -d3;
            Vector3d vector3d6 = vector3d3.mul(d3, new Vector3d()).add((Vector3dc)vector3d4);
            Vector3d vector3d7 = vector3d3.mul(d4, new Vector3d()).add((Vector3dc)vector3d4);
            double d5 = vector3dc4.distance((Vector3dc)vector3d6);
            double d6 = vector3dc4.distance((Vector3dc)vector3d7);
            if (Math.abs(d5 - 1.3) < Math.abs(d6 - 1.3)) {
                return vector3d6;
            }
            return vector3d7;
        }
    }
}

