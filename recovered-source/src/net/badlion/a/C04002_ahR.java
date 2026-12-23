/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03936_agE;
import net.badlion.a.C03979_agv;
import net.badlion.a.C03981_agx;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C04004_ahT;
import net.badlion.a.C04005_ahU;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C04002_ahR {
    private C03935_agD OL;
    private List<C03989_ahE> pS = Collections.emptyList();
    private C04005_ahU OU = C04005_ahU.QUADRATIC;
    private boolean bfS = true;
    private boolean bfT = false;
    private boolean bfU = false;

    public C04002_ahR b(C03935_agD c03935_agD) {
        this.OL = c03935_agD;
        return this;
    }

    public C04002_ahR P(List<C03989_ahE> list) {
        this.pS = list;
        return this;
    }

    public C04002_ahR a(C04005_ahU c04005_ahU) {
        this.OU = c04005_ahU;
        return this;
    }

    public C04002_ahR eV(boolean bl) {
        this.bfS = bl;
        return this;
    }

    public C04002_ahR eW(boolean bl) {
        this.bfT = bl;
        return this;
    }

    public C04002_ahR eX(boolean bl) {
        this.bfU = bl;
        return this;
    }

    public Collection<C03989_ahE> aAY() {
        return this.pS;
    }

    public C04005_ahU aBz() {
        return this.OU;
    }

    public void aBA() {
        switch (this.OU) {
            default: 
        }
        this.aBB();
    }

    private void aBB() {
        this.bm(0, this.pS.size() - 1);
    }

    private void bm(int n, int n2) {
        C03989_ahE c03989_ahE = this.pS.get(n);
        C03989_ahE c03989_ahE2 = this.pS.get(n2);
        Vector3d vector3d = c03989_ahE.d(C03936_agE.bdW).get();
        Vector3d vector3d2 = c03989_ahE2.d(C03936_agE.bdW).get();
        C03979_agv c03979_agv = c03989_ahE.d(C03936_agE.bdX).get();
        C03979_agv c03979_agv2 = c03989_ahE2.d(C03936_agE.bdX).get();
        long l = c03989_ahE.getTime();
        long l2 = c03989_ahE2.getTime();
        Vector3d vector3d3 = new Vector3d(vector3d.x, vector3d.y, vector3d.z);
        Vector3d vector3d4 = new Vector3d(vector3d2.x, vector3d2.y, vector3d2.z);
        Quaternionf quaternionf = new Quaternionf(c03979_agv.aAd(), c03979_agv.aAe(), c03979_agv.aAf(), 1.0f);
        Quaternionf quaternionf2 = new Quaternionf(c03979_agv2.aAd(), c03979_agv2.aAe(), c03979_agv2.aAf(), 1.0f);
        double d2 = -1.7976931348623157E308;
        Vector3dc vector3dc = null;
        for (int i = n; i <= n2; ++i) {
            C03989_ahE c03989_ahE3 = this.pS.get(i);
            Vector3dc vector3dc2 = (Vector3dc)c03989_ahE3.d(C03936_agE.bdW).get();
            double d3 = vector3dc2.distance((Vector3dc)vector3d3) + vector3dc2.distance((Vector3dc)vector3d4);
            if (c03989_ahE3 == c03989_ahE || c03989_ahE3 == c03989_ahE2 || !(d3 > d2)) continue;
            d2 = d3;
            vector3dc = vector3dc2;
        }
        Preconditions.checkNotNull(vector3dc);
        float f2 = 1.0f / (float)(this.pS.size() - 1);
        float f3 = 0.0f;
        for (int i = n; i <= n2; ++i) {
            C03989_ahE c03989_ahE4 = this.pS.get(i);
            Vector3dc vector3dc3 = (Vector3dc)c03989_ahE4.d(C03936_agE.bdW).get();
            C03979_agv c03979_agv3 = c03989_ahE4.d(C03936_agE.bdX).get();
            Integer n3 = c03989_ahE4.d(C03936_agE.bdZ).orElse(-1);
            Integer n4 = c03989_ahE4.d(C03936_agE.bea).orElse(0);
            Quaternionf quaternionf3 = new Quaternionf(c03979_agv3.aAd(), c03979_agv3.aAf(), c03979_agv3.aAe(), 1.0f);
            long l3 = c03989_ahE4.getTime();
            if (this.bfS) {
                vector3dc3 = C04004_ahT.a((Vector3dc)vector3d3, vector3dc, (Vector3dc)vector3d4, f3);
            }
            if (this.bfT) {
                quaternionf3 = new Quaternionf((Quaternionfc)quaternionf).slerp((Quaternionfc)quaternionf2, f3);
            }
            if (this.bfU) {
                long l4 = l2 - l;
                long l5 = (long)((float)l4 * f3);
                l3 = l + l5;
            }
            this.OL.b(this.OL.aAp(), c03989_ahE4);
            this.OL.a(l3, new C03981_agx(new Vector3d(vector3dc3), new C03979_agv(quaternionf3.x, quaternionf3.y, quaternionf3.z)), n3, n4);
            f3 += f2;
        }
    }
}

