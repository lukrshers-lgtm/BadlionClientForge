/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04288_amm;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.util.C07034_ci;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04480_aqS
extends C04054_aiQ {
    private final transient List<N05684_a> bxn = new ArrayList<N05684_a>();
    @C04051_aiN
    @C02746_aBQ
    private MutableBoolean enabled = new MutableBoolean(false);

    public C04480_aqS() {
        super(C04053_aiP.SECRETS_OTHER);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C02657_Zi(C01883_LC.b("Show Indicator When Secret Is Interacted With", new Object[0]), this.enabled);
    }

    @C04045_aiH
    private void d(C05228_fY c05228_fY) {
        long l = System.currentTimeMillis();
        Iterator<N05684_a> iterator = this.bxn.iterator();
        while (iterator.hasNext()) {
            N05684_a n05684_a = iterator.next();
            if (n05684_a.ah(l)) {
                iterator.remove();
                return;
            }
            n05684_a.cM(c05228_fY.lY());
        }
    }

    public void b(int[] nArray, C04288_amm c04288_amm) {
        if (!this.isEnabled()) {
            return;
        }
        for (N05684_a n05684_a : this.bxn) {
            if (!n05684_a.p(nArray)) continue;
            return;
        }
        this.bxn.add(new N05684_a(nArray, c04288_amm));
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && C04617_asx.isInDungeon() && this.enabled.getValue() != false;
    }

    public static C04480_aqS aXH() {
        return C04054_aiQ.getSkyblockAddons().secretCollectIndicator;
    }

    private static class N05684_a {
        private final int[] bQG;
        private final C04288_amm bQH;
        private final long time;

        public N05684_a(int[] nArray, C04288_amm c04288_amm) {
            this.bQG = nArray;
            this.bQH = c04288_amm;
            this.time = System.currentTimeMillis();
        }

        public void cM(float f2) {
            C07034_ci.a((double)this.bQG[0], (double)this.bQG[1], (double)this.bQG[2], 1.0, 1.0, 1.0, this.bQH.getColor(), false, false, f2);
            C07034_ci.a((double)this.bQG[0], (double)this.bQG[1], (double)this.bQG[2], 1.0, 1.0, 1.0, this.bQH.getColorAlpha(), true, false, f2);
        }

        public boolean ah(long l) {
            return l - this.time > 5000L;
        }

        public boolean p(int[] nArray) {
            return this.bQG[0] == nArray[0] && this.bQG[1] == nArray[1] && this.bQG[2] == nArray[2];
        }
    }
}

