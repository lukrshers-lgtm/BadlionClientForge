/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04571_asD;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05172_eV;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05227_fX;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.util.C07034_ci;
import net.badlion.clientcommon.util.C07045_ct;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class C04515_arA
extends C04054_aiQ {
    private final transient List<N05721_a> bIO = new ArrayList<N05721_a>();
    private final transient C04571_asD<C02367_UJ> bTP = new C04571_asD(1);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(true);

    public C04515_arA() {
        super(C04053_aiP.MINING_OTHER);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C02657_Zi(C01883_LC.b("(Approximate) Key Guardian Timer", new Object[0]), this.enabled);
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.isTrue() && C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isCrystalHollows();
    }

    @C04045_aiH
    private void e(C05172_eV c05172_eV) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null || !c05172_eV.kw().WP() || c05172_eV.kw().f(c02374_UQ) > 225.0) {
            return;
        }
        this.bTP.add(c05172_eV.kw());
    }

    @C04045_aiH
    private void f(C05223_fT c05223_fT) {
        for (C02367_UJ c02367_UJ : this.bTP.bbg()) {
            if (!c02367_UJ.WQ() || !C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.WR()).contains("Key Guardian")) {
                return;
            }
            this.d(new Vector3i((int)c02367_UJ.lO(), (int)c02367_UJ.lP(), (int)c02367_UJ.lQ())).aZp();
        }
    }

    @C04045_aiH
    private void d(C05228_fY c05228_fY) {
        this.bIO.forEach(n05721_a -> n05721_a.cM(c05228_fY.lY()));
    }

    private N05721_a d(Vector3i vector3i) {
        for (N05721_a n05721_a : this.bIO) {
            if (!n05721_a.e(vector3i)) continue;
            n05721_a.f(vector3i);
            return n05721_a;
        }
        N05721_a n05721_a = new N05721_a(vector3i);
        this.bIO.add(n05721_a);
        return n05721_a;
    }

    @C04045_aiH
    private void f(C05227_fX c05227_fX) {
        this.bTP.clear();
        this.bIO.clear();
    }

    @C04049_aiL(aDU=20)
    private void NL() {
        long l = System.currentTimeMillis();
        this.bIO.removeIf(n05721_a -> n05721_a.aj(l));
    }

    private static class N05721_a {
        private Vector3i bTQ;
        private long bTR;

        public N05721_a(Vector3i vector3i) {
            this.bTQ = vector3i;
        }

        public void aZp() {
            if (System.currentTimeMillis() - this.bTR < 10000L) {
                return;
            }
            this.bTR = System.currentTimeMillis();
        }

        private long aZq() {
            return this.bTR + 110000L;
        }

        public boolean aj(long l) {
            return this.bTR + 300000L < l;
        }

        public void cM(float f2) {
            C07034_ci.a((double)this.bTQ.x() + 0.5, (double)this.bTQ.y(), (double)this.bTQ.z() + 0.5, this.ak(this.aZq()), false, true, false, f2);
        }

        private String ak(long l) {
            long l2 = System.currentTimeMillis();
            if (l2 > l) {
                return (Object)((Object)C02489_WZ.GREEN) + "READY! (Approx)";
            }
            return (Object)((Object)C02489_WZ.YELLOW) + C07045_ct.formatTime(l - l2);
        }

        public boolean e(Vector3i vector3i) {
            return this.bTQ.distanceSquared((Vector3ic)vector3i) < 100L;
        }

        public void f(Vector3i vector3i) {
            this.bTQ = vector3i;
        }
    }
}

